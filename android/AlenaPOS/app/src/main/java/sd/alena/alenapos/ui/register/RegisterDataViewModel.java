package sd.alena.alenapos.ui.register;

import android.app.Application;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.TooManyListenersException;

import sd.alena.alenapos.data.model.register.RegisterDataRequest;
import sd.alena.alenapos.data.model.register.RegisterDataResponse;
import sd.alena.alenapos.data.model.register.RegisterRequest;
import sd.alena.alenapos.data.model.register.RegisterResponse;
import sd.alena.alenapos.data.repository.RegisterRepository;
import sd.alena.alenapos.utils.NetworkUtil;
import sd.alena.alenapos.utils.UiState;

public class RegisterDataViewModel extends AndroidViewModel {

    private final RegisterRepository repository;
    private final MediatorLiveData<UiState<RegisterDataResponse>> uiState =
            new MediatorLiveData<>();

    private boolean isLoading = false;

    public RegisterDataViewModel(@NonNull Application application,
                             RegisterRepository repository) {
        super(application);
        this.repository = repository;
    }

    public LiveData<UiState<RegisterDataResponse>> getUiState() {
        return uiState;
    }

    public void registerData(String phone,
                         String merchantId,
                         String terminalId,
                         String deviceSerial, String deviceToken, String actCode) {

        if (isLoading) return;

        // ✅ Validation
        if (phone == null || phone.length() < 10) {
            uiState.setValue(UiState.error("Invalid Phone Number"));
            return;
        }
        if (merchantId == null || merchantId.isEmpty()) {
            uiState.setValue(UiState.error("Merchant ID Required"));
            return;
        }
        if (terminalId == null || terminalId.isEmpty()) {
            uiState.setValue(UiState.error("Terminal ID Required"));
            return;
        }
        if (deviceSerial == null || deviceSerial.isEmpty()) {
            uiState.setValue(UiState.error("Device Serial Required"));
            return;
        }
        if (deviceToken == null || deviceToken.isEmpty()) {
            uiState.setValue(UiState.error("Device Token Required"));
            return;
        }
        if (actCode == null || actCode.isEmpty()) {
            actCode = "0000";
        }


        // ✅ Network check
        if (!NetworkUtil.isOnline(getApplication())) {
            uiState.setValue(UiState.error("No Internet Connection"));
            return;
        }

        isLoading = true;

        RegisterDataRequest request = new RegisterDataRequest(
                phone, merchantId, terminalId, deviceSerial, deviceToken , actCode
        );

        LiveData<UiState<RegisterDataResponse>> source =
                repository.registerData(request);

        uiState.addSource(source, state -> {
            uiState.setValue(state);

            if (state.status != UiState.Status.LOADING) {
                isLoading = false;
                uiState.removeSource(source); // ✅ VERY IMPORTANT
            }
        });
    }
}

package sd.alena.alenapos.ui.register;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;

import sd.alena.alenapos.data.model.register.RegisterRequest;
import sd.alena.alenapos.data.model.register.RegisterResponse;
import sd.alena.alenapos.data.repository.RegisterRepository;
import sd.alena.alenapos.utils.NetworkUtil;
import sd.alena.alenapos.utils.UiState;

public class RegisterViewModel extends AndroidViewModel {

    private final RegisterRepository repository;
    private final MediatorLiveData<UiState<RegisterResponse>> uiState =
            new MediatorLiveData<>();

    private boolean isLoading = false;

    public RegisterViewModel(@NonNull Application application,
                             RegisterRepository repository) {
        super(application);
        this.repository = repository;
    }

    public LiveData<UiState<RegisterResponse>> getUiState() {
        return uiState;
    }

    public void register(String phone,
                         String merchantId,
                         String terminalId,
                         String deviceSerial) {

        if (isLoading) return;

        // ✅ Validation
        if (phone == null || phone.length() < 10) {
            uiState.setValue(UiState.error("Invalid Phone Number"));
            return;
        }
        if (merchantId == null || merchantId.isEmpty()) {
            uiState.setValue(UiState.error("Merchant ID required"));
            return;
        }
        if (terminalId == null || terminalId.isEmpty()) {
            uiState.setValue(UiState.error("Terminal ID required"));
            return;
        }
        if (deviceSerial == null || deviceSerial.isEmpty()) {
            uiState.setValue(UiState.error("Device Serial required"));
            return;
        }

        // ✅ Network check
        if (!NetworkUtil.isOnline(getApplication())) {
            uiState.setValue(UiState.error("No Internet Connection"));
            return;
        }

        isLoading = true;

        RegisterRequest request = new RegisterRequest(
                phone, merchantId, terminalId, deviceSerial
        );

        LiveData<UiState<RegisterResponse>> source =
                repository.register(request);

        uiState.addSource(source, state -> {
            uiState.setValue(state);

            if (state.status != UiState.Status.LOADING) {
                isLoading = false;
                uiState.removeSource(source); // ✅ VERY IMPORTANT
            }
        });
    }
}

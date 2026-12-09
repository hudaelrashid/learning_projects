package sd.alena.alenapos.ui.register;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;

import sd.alena.alenapos.data.model.lookup.GetLookupsRequest;
import sd.alena.alenapos.data.model.lookup.GetLookupsResponse;
import sd.alena.alenapos.data.model.register.RegisterRequest;
import sd.alena.alenapos.data.model.register.RegisterResponse;
import sd.alena.alenapos.data.repository.LookupsRepository;
import sd.alena.alenapos.data.repository.RegisterRepository;
import sd.alena.alenapos.utils.NetworkUtil;
import sd.alena.alenapos.utils.UiState;

public class LookupsViewModel extends AndroidViewModel {

    private final LookupsRepository repository;
    private final MediatorLiveData<UiState<GetLookupsResponse>> uiState =
            new MediatorLiveData<>();

    private boolean isLoading = false;

    public LookupsViewModel(@NonNull Application application,
                             LookupsRepository repository) {
        super(application);
        this.repository = repository;
    }

    public LiveData<UiState<GetLookupsResponse>> getUiState() {
        return uiState;
    }

    public void lookups(String terminalId) {

        if (isLoading) return;

        // ✅ Validation

        if (terminalId == null || terminalId.isEmpty()) {
            uiState.setValue(UiState.error("Terminal ID required"));
            return;
        }

        // ✅ Network check
        if (!NetworkUtil.isOnline(getApplication())) {
            uiState.setValue(UiState.error("No Internet Connection"));
            return;
        }

        isLoading = true;

        GetLookupsRequest request = new GetLookupsRequest(terminalId
        );

        LiveData<UiState<GetLookupsResponse>> source =
                repository.lookups(request);

        uiState.addSource(source, state -> {
            uiState.setValue(state);

            if (state.status != UiState.Status.LOADING) {
                isLoading = false;
                uiState.removeSource(source); // ✅ VERY IMPORTANT
            }
        });
    }
}


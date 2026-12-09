/**
 * Repository responsible for handling terminal registration operations.
 *
 * <p>This repository communicates with the remote registration APIs through
 * Retrofit and provides the results to the ViewModel using LiveData wrapped
 * in {@link UiState}. It also handles common network and server errors.</p>
 */
package sd.alena.alenapos.data.repository;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.io.IOException;
import java.net.SocketTimeoutException;

import sd.alena.alenapos.data.model.register.RegisterDataRequest;
import sd.alena.alenapos.data.model.register.RegisterDataResponse;
import sd.alena.alenapos.data.model.register.RegisterRequest;
import sd.alena.alenapos.data.model.register.RegisterResponse;
import sd.alena.alenapos.data.remote.ApiService;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import sd.alena.alenapos.utils.UiState;

public class RegisterRepository {

    private final ApiService apiService;

    public RegisterRepository(ApiService apiService) {
        this.apiService = apiService;
    }

    public  LiveData<UiState<RegisterResponse>>  register(RegisterRequest request) {

        MutableLiveData<UiState<RegisterResponse>> result = new MutableLiveData<>();
        result.setValue(UiState.loading());

        apiService.register(request).enqueue(new Callback<RegisterResponse>() {

            @Override
            public void onResponse(Call<RegisterResponse> call,
                                   Response<RegisterResponse> response) {

                if (response.isSuccessful() && response.body() != null) {
                    result.setValue(UiState.success(response.body()));
                } else {
                    result.setValue(UiState.error("Server error"));
                }
            }

            @Override
            public void onFailure(Call<RegisterResponse> call, Throwable t) {

                if (t instanceof SocketTimeoutException) {
                    result.setValue(UiState.error("Request Timeout"));
                } else if (t instanceof IOException) {
                    result.setValue(UiState.error("Network Error"));
                } else {
                    result.setValue(UiState.error("Unexpected Error"));
                }
            }
        });

        return result;
    }

    public  LiveData<UiState<RegisterDataResponse>>  registerData(RegisterDataRequest request) {

        MutableLiveData<UiState<RegisterDataResponse>> result = new MutableLiveData<>();
        result.setValue(UiState.loading());

        apiService.registerData(request).enqueue(new Callback<RegisterDataResponse>() {

            @Override
            public void onResponse(@NonNull Call<RegisterDataResponse> call,
                                   @NonNull Response<RegisterDataResponse> response) {

                if (response.isSuccessful() && response.body() != null) {
                    result.setValue(UiState.success(response.body()));
                } else {
                    result.setValue(UiState.error("Server error"));
                }
            }


            @Override
            public void onFailure(Call<RegisterDataResponse> call, Throwable t) {

                if (t instanceof SocketTimeoutException) {
                    result.setValue(UiState.error("Request Timeout"));
                } else if (t instanceof IOException) {
                    result.setValue(UiState.error("Network Error"));
                } else {
                    result.setValue(UiState.error("Unexpected Error"));
                }
            }
        });

        return result;
    }
}

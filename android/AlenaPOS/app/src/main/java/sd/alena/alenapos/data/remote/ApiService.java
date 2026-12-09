package sd.alena.alenapos.data.remote;

import retrofit2.http.Headers;
import sd.alena.alenapos.data.model.lookup.GetLookupsRequest;
import sd.alena.alenapos.data.model.lookup.GetLookupsResponse;
import sd.alena.alenapos.data.model.register.RegisterDataRequest;
import sd.alena.alenapos.data.model.register.RegisterDataResponse;
import sd.alena.alenapos.data.model.register.RegisterRequest;
import sd.alena.alenapos.data.model.register.RegisterResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface ApiService {

    @Headers("Content-Type: application/json")
    @POST("01Register.php")
    Call<RegisterResponse> register(
            @Body RegisterRequest request
    );

    @Headers("Content-Type: application/json")
    @POST("01Register.php")
    Call<RegisterDataResponse> registerData(
            @Body RegisterDataRequest request
    );

    @Headers("Content-Type: application/json")
    @POST("03Sync.php")
    Call<GetLookupsResponse> getLookups(
            @Body GetLookupsRequest request
    );
}

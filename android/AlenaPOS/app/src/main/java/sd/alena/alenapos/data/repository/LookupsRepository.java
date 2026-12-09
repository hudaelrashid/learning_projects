
/**
 * Repository responsible for retrieving lookup data from the remote API
 * and storing it in the local Room database.
 *
 * <p>This repository acts as the data source for all lookup information
 * required by the application, including organization types, organizations,
 * services, banks, and fees. After a successful API call, the retrieved
 * data is saved locally for offline access.</p>
 */
package sd.alena.alenapos.data.repository;

import android.content.Context;
import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

import sd.alena.alenapos.data.local.db.AppDatabase;
import sd.alena.alenapos.data.local.entity.BankEntity;
import sd.alena.alenapos.data.local.entity.FeesEntity;
import sd.alena.alenapos.data.local.entity.OrgEntity;
import sd.alena.alenapos.data.local.entity.OrgTypeEntity;
import sd.alena.alenapos.data.local.entity.ServiceEntity;

import sd.alena.alenapos.data.model.lookup.*;

import sd.alena.alenapos.data.remote.ApiService;
import sd.alena.alenapos.utils.UiState;

public class   LookupsRepository {

    private final ApiService apiService;
    private final AppDatabase db;
    private final Executor executor = Executors.newSingleThreadExecutor();
    public LookupsRepository(Context context, ApiService apiService) {
        this.apiService = apiService;
        this.db = AppDatabase.getInstance(context);
    }

    public LookupsRepository(Context context) {
        this.apiService = null;
        this.db = AppDatabase.getInstance(context);
    }

    public LiveData<UiState<GetLookupsResponse>> lookups(GetLookupsRequest request) {
        MutableLiveData<UiState<GetLookupsResponse>> result = new MutableLiveData<>();
        result.setValue(UiState.loading());
        apiService.getLookups(request)
                .enqueue(new Callback<GetLookupsResponse>() {
                    @Override
                    public void onResponse(Call<GetLookupsResponse> call, Response<GetLookupsResponse> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            saveLookups(response.body());
                            result.setValue(UiState.success(response.body()));

                        } else {
                            result.setValue(UiState.error("Server Error"));
                        }
                    }

                    @Override
                    public void onFailure(Call<GetLookupsResponse> call, Throwable t) {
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

    private void saveLookups(GetLookupsResponse response) {
        executor.execute(() -> {
            saveOrgTypes(response.getOrgTypes());
            saveOrgs(response.getOrgs());
            saveServices(response.getServices());
            saveBanks(response.getBanks());
            saveFees(response.getFees());
        });
    }

    private void saveOrgTypes(List<OrgTypeResponse> list) {
        List<OrgTypeEntity> entities = new ArrayList<>();
        for (OrgTypeResponse item : list) {
            OrgTypeEntity entity = new OrgTypeEntity();
            entity.OrgTypeID = Integer.parseInt(item.getOrgTypeID());
            entity.OrgTypeName = item.getOrgTypeName();
            entity.OrgTypeNameEn = item.getOrgTypeNameEn();
            Log.i("LookupsRepository", "saveOrgTypes: " + entity.OrgTypeID+" "+entity.OrgTypeName+" "+entity.OrgTypeNameEn);
            entities.add(entity);
        }
        db.OrgTypeDao().insertAll(entities);
    }

    private void saveOrgs(List<OrgResponse> list) {
        List<OrgEntity> entities = new ArrayList<>();
        for (OrgResponse item : list) {
            OrgEntity entity = new OrgEntity();
            entity.OrgID = Integer.parseInt(item.getOrgID());
            entity.OrgTypeID = Integer.parseInt(item.getOrgTypeID());
            entity.OrgName = item.getOrgName();
            entity.OrgNameEn = item.getOrgNameEn();
            Log.i("LookupsRepository", "saveOrgs: " + entity.OrgID+" "+entity.OrgTypeID+" "+entity.OrgName+" "+entity.OrgNameEn);
            entities.add(entity);
        }
        db.OrgDao().insertAll(entities);
    }

    private void saveServices(List<ServiceResponse> list) {
        List<ServiceEntity> entities = new ArrayList<>();
        for (ServiceResponse item : list) {
            ServiceEntity entity = new ServiceEntity();
            entity.ServiceID = Integer.parseInt(item.getServiceID());
            entity.OrgID = Integer.parseInt(item.getOrgID());
            entity.ServiceName = item.getServiceName();
            entity.ServiceNameEn = item.getServiceNameEn();
            entity.Fees = Double.parseDouble(item.getFees());
            Log.i("LookupsRepository", "saveServices: " + entity.ServiceID+" "+entity.OrgID+" "+entity.ServiceName+" "+entity.ServiceNameEn+" "+entity.Fees );
            entities.add(entity);
        }
        db.ServiceDao().insertAll(entities);
    }

    private void saveBanks(List<BankResponse> list) {

        List<BankEntity> entities = new ArrayList<>();
        for (BankResponse item : list) {
            BankEntity entity = new BankEntity();
            entity.BankID = Integer.parseInt(item.getBankID());
            entity.BankName = item.getBankName();
            entity.BankNameEn = item.getBankNameEn();
            Log.i("LookupsRepository", "saveBanks: " + entity.BankID+" "+entity.BankName+" "+entity.BankNameEn);
            entities.add(entity);
        }

        db.BankDao().insertAll(entities);
    }

    private void saveFees(List<FeesResponse> list) {
        List<FeesEntity> entities = new ArrayList<>();
        for (FeesResponse item : list) {
            FeesEntity entity = new FeesEntity();
            entity.FeesID = Integer.parseInt(item.getFeesID());
            entity.FeesStartLimit = Double.parseDouble(item.getFeesStartLimit());
            entity.FeesEndLimit = Double.parseDouble(item.getFeesEndLimit());
            entity.FeesValue = Double.parseDouble(item.getFeesValue());
            Log.i("LookupsRepository", "saveFees: " + entity.FeesID+" "+entity.FeesStartLimit+" "+String.valueOf((long) entity.FeesEndLimit)+" "+entity.FeesValue);
            entities.add(entity);
        }
        db.FeesDao().insertAll(entities);
    }

    public LiveData<List<FeesEntity>> getFees() {

        return  db.FeesDao().getAll();
    }
}
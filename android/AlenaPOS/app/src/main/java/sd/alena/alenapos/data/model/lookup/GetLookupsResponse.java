package sd.alena.alenapos.data.model.lookup;


import com.google.gson.annotations.SerializedName;

import java.util.List;

public class GetLookupsResponse {

    @SerializedName("ResponseCode")
    private String responseCode;

    @SerializedName("ResponseMessage")
    private String responseMessage;

    @SerializedName("ResponseMessageEn")
    private String responseMessageEn;

    @SerializedName("OrgTypes")
    private List<OrgTypeResponse> orgTypes;

    @SerializedName("Orgs")
    private List<OrgResponse> orgs;

    @SerializedName("Services")
    private List<ServiceResponse> services;

    @SerializedName("Banks")
    private List<BankResponse> banks;

    @SerializedName("Fees")
    private List<FeesResponse> fees;

    // ================= GETTERS =================

    public String getResponseCode() {
        return responseCode;
    }

    public String getResponseMessage() {
        return responseMessage;
    }

    public String getResponseMessageEn() {
        return responseMessageEn;
    }

    public List<OrgTypeResponse> getOrgTypes() {
        return orgTypes;
    }

    public List<OrgResponse> getOrgs() {
        return orgs;
    }

    public List<ServiceResponse> getServices() {
        return services;
    }

    public List<BankResponse> getBanks() {
        return banks;
    }

    public List<FeesResponse> getFees() {
        return fees;
    }
}

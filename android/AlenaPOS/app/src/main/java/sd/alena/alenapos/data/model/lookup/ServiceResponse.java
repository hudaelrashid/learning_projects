package sd.alena.alenapos.data.model.lookup;

import com.google.gson.annotations.SerializedName;

public class ServiceResponse {

    @SerializedName("ServiceID")
    private String serviceID;

    @SerializedName("OrgID")
    private String orgID;

    @SerializedName("ServiceName")
    private String serviceName;

    @SerializedName("ServiceNameEn")
    private String serviceNameEn;

    @SerializedName("Fees")
    private String fees;

    public String getServiceID() {
        return serviceID;
    }

    public String getOrgID() {
        return orgID;
    }

    public String getServiceName() {
        return serviceName;
    }

    public String getServiceNameEn() {
        return serviceNameEn;
    }

    public String getFees() {
        return fees;
    }
}

package sd.alena.alenapos.data.model.lookup;

import com.google.gson.annotations.SerializedName;

public class OrgResponse {

    @SerializedName("OrgID")
    private String orgID;

    @SerializedName("OrgTypeID")
    private String orgTypeID;

    @SerializedName("OrgName")
    private String orgName;

    @SerializedName("OrgNameEn")
    private String orgNameEn;

    public String getOrgID() {
        return orgID;
    }

    public String getOrgTypeID() {
        return orgTypeID;
    }

    public String getOrgName() {
        return orgName;
    }

    public String getOrgNameEn() {
        return orgNameEn;
    }
}

package sd.alena.alenapos.data.model.lookup;

import com.google.gson.annotations.SerializedName;

public class OrgTypeResponse {

    @SerializedName("OrgTypeID")
    private String orgTypeID;

    @SerializedName("OrgTypeName")
    private String orgTypeName;

    @SerializedName("OrgTypeNameEn")
    private String orgTypeNameEn;

    public String getOrgTypeID() {
        return orgTypeID;
    }

    public String getOrgTypeName() {
        return orgTypeName;
    }

    public String getOrgTypeNameEn() {
        return orgTypeNameEn;
    }
}

package sd.alena.alenapos.data.model.register;

import com.google.gson.annotations.SerializedName;

public class AccountInfo {

    @SerializedName("MainAccAccNo")
    private String mainAccAccNo;

    @SerializedName("MainAccBankCode")
    private String mainAccBankCode;

    @SerializedName("MainAccBranchCode")
    private String mainAccBranchCode;

    @SerializedName("MainAccBBAN")
    private String mainAccBBAN;

    public String getMainAccAccNo() {
        return mainAccAccNo;
    }

    public String getMainAccBankCode() {
        return mainAccBankCode;
    }

    public String getMainAccBranchCode() {
        return mainAccBranchCode;
    }

    public String getMainAccBBAN() {
        return mainAccBBAN;
    }
}

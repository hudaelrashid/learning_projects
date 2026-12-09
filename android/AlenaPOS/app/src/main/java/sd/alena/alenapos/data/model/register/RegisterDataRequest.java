package sd.alena.alenapos.data.model.register;

import com.google.gson.annotations.SerializedName;

public class RegisterDataRequest {
    @SerializedName("MainJsonChoice")
    private String mainJsonChoice;

    @SerializedName("PhoneNo")
    private String phoneNo;

    @SerializedName("MerchantID")
    private String merchantID;

    @SerializedName("TerminalID")
    private String terminalID;

    @SerializedName("DeviceSerial")
    private String deviceSerial;

    @SerializedName("DeviceToken")
    private String deviceToken;
    @SerializedName("ActCode")
    private String actCode;

    public RegisterDataRequest(String phoneNo,
                           String merchantID,
                           String terminalID,
                           String deviceSerial,
                               String deviceToken,
                               String actCode) {

        this.mainJsonChoice = "RegData";
        this.phoneNo = phoneNo;
        this.merchantID = merchantID;
        this.terminalID = terminalID;
        this.deviceSerial = deviceSerial;
        this.deviceToken = deviceToken;
        this.actCode = actCode;
    }
}

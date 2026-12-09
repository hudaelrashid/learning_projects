package sd.alena.alenapos.data.model.register;
import com.google.gson.annotations.SerializedName;

public class RegisterRequest {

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

    public RegisterRequest(String phoneNo,
                           String merchantID,
                           String terminalID,
                           String deviceSerial) {

        this.mainJsonChoice = "RegRequest";
        this.phoneNo = phoneNo;
        this.merchantID = merchantID;
        this.terminalID = terminalID;
        this.deviceSerial = deviceSerial;
    }
}

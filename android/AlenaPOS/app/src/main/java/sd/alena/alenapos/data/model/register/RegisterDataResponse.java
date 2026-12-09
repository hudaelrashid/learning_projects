package sd.alena.alenapos.data.model.register;

import com.google.gson.annotations.SerializedName;

public class RegisterDataResponse {
    @SerializedName("ResponseCode")
    private String responseCode;

    @SerializedName("ResponseMessage")
    private String responseMessage;

    @SerializedName("MerchantName")
    private String merchantName;

    @SerializedName("MerchantNameAr")
    private String merchantNameAR;

    @SerializedName("ServiceID")
    private String serviceID;
    @SerializedName("TerminalName")
    private String terminalName;

    @SerializedName("TerminalNameAr")
    private String terminalNameAR;

    @SerializedName("MerchantCity")
    private String merchantCity;

    @SerializedName("CategoryCode")
    private String categoryCode;
    @SerializedName("BankID")
    private String bankID;
    @SerializedName("ActivationID")
    private String activationID;
    @SerializedName("AccountInfo")
    private String accountInfo;
    @SerializedName("ResponseMessageEn")
    private String responseMessageEn;

    public String getResponseCode() {
        return responseCode;
    }

    public String getResponseMessage() {
        return responseMessage;
    }

    public String getResponseMessageEn() {
        return responseMessageEn;
    }

    public String getTerminalName() { return terminalName;}
    public String getTerminalNameAR() { return terminalNameAR;}
    public String getMerchantNameAR() { return merchantNameAR;}
    public String getMerchantCity() { return merchantCity;}

    public String getMerchantName() { return merchantName;}
    public String getServiceID() { return serviceID;}
    public String getCategoryCode() { return categoryCode;}
    public String getBankID() { return bankID;}
    public String getActivationID() { return activationID;}
    public String getAccountInfo() { return accountInfo;}


}

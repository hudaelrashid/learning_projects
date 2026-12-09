package sd.alena.alenapos.data.model.register;

import com.google.gson.annotations.SerializedName;

public class RegisterResponse {

    @SerializedName("ResponseCode")
    private String responseCode;

    @SerializedName("ResponseMessage")
    private String responseMessage;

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
}

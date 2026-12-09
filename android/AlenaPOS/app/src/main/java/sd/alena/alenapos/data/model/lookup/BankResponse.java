/**
 * representing a bank returned by the backend lookup API.
 *
 * <p>This class is used by Gson to deserialize the JSON response
 * received from the server. It contains the basic information
 * required to identify and display a bank within the application.
 * The response is later mapped to a {@link sd.alena.alenapos.data.local.entity.BankEntity}
 * before being stored in the local Room database.</p>
 */
package sd.alena.alenapos.data.model.lookup;

import com.google.gson.annotations.SerializedName;

public class BankResponse {

    @SerializedName("BankID")
    private String bankID;

    @SerializedName("BankName")
    private String bankName;

    @SerializedName("BankNameEn")
    private String bankNameEn;

    public String getBankID() {
        return bankID;
    }

    public String getBankName() {
        return bankName;
    }

    public String getBankNameEn() {
        return bankNameEn;
    }
}

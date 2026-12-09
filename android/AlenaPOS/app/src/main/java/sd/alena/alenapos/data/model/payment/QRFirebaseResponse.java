package sd.alena.alenapos.data.model.payment;

import com.google.gson.annotations.SerializedName;

public class QRFirebaseResponse {

    @SerializedName("InvoiceNo")
    private String invoiceNo;

    @SerializedName("PublicInvoiceID")
    private int publicInvoiceID;

    @SerializedName("BankID")
    private String bankID;

    @SerializedName("VoucherNo")
    private String voucherNo;

    public String getInvoiceNo() {
        return invoiceNo;
    }

    public int getPublicInvoiceID() {
        return publicInvoiceID;
    }

    public String getBankID() {
        return bankID;
    }

    public String getVoucherNo() {
        return voucherNo;
    }
}

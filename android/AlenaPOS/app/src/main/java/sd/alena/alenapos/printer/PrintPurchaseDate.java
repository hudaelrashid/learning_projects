/**
 * Model containing the information required to print
 * a purchase transaction receipt.
 *
 * <p>This class serves as a data container that holds all
 * merchant, terminal, card, and transaction information
 * required by the receipt printing module.</p>
 */
package sd.alena.alenapos.printer;

public class PrintPurchaseDate {
    public String merchantName;
    public String terminalName;
    public String amount;
    public String date;
    public String merchantId;
    public String terminalId;
    public String time;
    public String cardNo;
    public String holder;
    public String expiry;
    public String ReceiptNo;
    public String ReferenceNo;
    public String authCode;




    public PrintPurchaseDate(String merchantName, String terminalName, String merchantId,
                             String terminalId, String time,
                             String date, String cardNo, String holder,
                             String expiry, String amount, String ReceiptNo,String ReferenceNo, String authCode) {
        this.merchantName = merchantName;
        this.terminalName = terminalName;
        this.amount = amount;
        this.date = date;
        this.merchantId = merchantId;
        this.terminalId = terminalId;
        this.time = time;
        this.cardNo = cardNo;
        this.holder = holder;
        this.expiry = expiry;
        this.ReceiptNo = ReceiptNo;
        this.ReferenceNo = ReferenceNo;
        this.authCode = authCode;

    }
}

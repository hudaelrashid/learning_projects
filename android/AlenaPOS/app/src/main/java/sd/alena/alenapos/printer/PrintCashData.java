/**
 * Model containing the information required to print
 * a cash payment receipt.
 *
 * <p>This class acts as a data container that holds all
 * values needed by the receipt printing module.</p>
 */
package sd.alena.alenapos.printer;

public class PrintCashData {
    public String merchantName;
    public String terminalName;
    public String amount;
    public String date;
    public String merchantId;
    public String terminalId;
    public String invoiceNo;


    public PrintCashData(String merchantName, String terminalName,
                         String date, String merchantId, String terminalId,
                         String invoiceNo, String amount) {
        this.merchantName = merchantName;
        this.terminalName = terminalName;
        this.amount = amount;
        this.date = date;
        this.merchantId = merchantId;
        this.terminalId = terminalId;
        this.invoiceNo = invoiceNo;
    }
}

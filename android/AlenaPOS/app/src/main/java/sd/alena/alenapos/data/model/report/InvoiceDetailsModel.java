
/**
 * Represents a single invoice record in the Detailed Report.
 *
 * <p>This model is used by the reporting module to display invoice
 * information retrieved from the local database. Each instance contains
 * the essential details required for the detailed report, including the
 * invoice number, invoice date, payment type, and transaction amount.</p>
 */
package sd.alena.alenapos.data.model.report;

public class InvoiceDetailsModel {

    private String invoiceNo;
    private String invoiceDate;
    private String paymentType;
    private double amount;

    public InvoiceDetailsModel(
            String invoiceNo,
            String invoiceDate,
            String paymentType,
            double amount) {

        this.invoiceNo = invoiceNo;
        this.invoiceDate = invoiceDate;
        this.paymentType = paymentType;
        this.amount = amount;
    }
    public String getInvoiceNo() {
        return invoiceNo;
    }
    public String getInvoiceDate() {
        return invoiceDate;
    }
    public String getPaymentType() {
        return paymentType;
    }
    public double getAmount() {
        return amount;
    }
}
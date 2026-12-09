/**
 * Model representing the filter criteria used to generate reports.
 *
 * <p>This model stores all user-selected filter values required for
 * generating summary and detailed reports. It is passed between
 * activities using the {@link Serializable} interface and contains
 * both the display values shown in the UI and their corresponding
 * database identifiers.</p>
 */

package sd.alena.alenapos.data.model.report;

import java.io.Serializable;

public class ReportFilterModel implements Serializable {

    private String reportType;
    private String paymentType;
    private String bank;
    private String user;
    private String invoiceStatus;
    private String fromDate;
    private String toDate;
    private String grouping;
    private int bankId;
    private int userId;

    public int getBankId() {
        return bankId;
    }


    public void setBankId(int bankId) {
        this.bankId = bankId;
    }


    public int getUserId() {
        return userId;
    }


    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getReportType() {
        return reportType;
    }
    public void setReportType(String reportType) {
        this.reportType = reportType;
    }
    public String getPaymentType() {
        return paymentType;
    }
    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }
    public String getBank() {
        return bank;
    }
    public void setBank(String bank) {
        this.bank = bank;
    }
    public String getUser() {
        return user;
    }
    public void setUser(String user) {
        this.user = user;
    }
    public String getInvoiceStatus() {
        return invoiceStatus;
    }
    public void setInvoiceStatus(String invoiceStatus) {
        this.invoiceStatus = invoiceStatus;
    }
    public String getFromDate() {
        return fromDate;
    }
    public void setFromDate(String fromDate) {
        this.fromDate = fromDate;
    }
    public String getToDate() {
        return toDate;
    }
    public void setToDate(String toDate) {
        this.toDate = toDate;
    }
    public String getGrouping() {
        return grouping;
    }
    public void setGrouping(String grouping) {
        this.grouping = grouping;
    }
}
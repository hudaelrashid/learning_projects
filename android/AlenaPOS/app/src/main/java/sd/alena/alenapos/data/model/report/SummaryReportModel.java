/**
 * Model representing the summary totals of a report.
 *
 * <p>This model contains the aggregated transaction amounts grouped
 * by payment method, along with the overall total amount. It is used
 * by the reporting module to display summary reports generated from
 * the invoice data.</p>
 */
package sd.alena.alenapos.data.model.report;

public class SummaryReportModel {
    public double qrTotal;

    public double cardTotal;

    public double cashTotal;

    public double manualTotal;

    public double totalAmount;
}

/**
 * Repository responsible for retrieving detailed invoice reports
 * from the local database.
 *
 * <p>This repository serves as an abstraction layer between the
 * ViewModel and the Room database. It delegates report queries to
 * the {@link InvoicesDao} and returns the resulting invoice details
 * based on the specified report filters.</p>
 */
package sd.alena.alenapos.data.repository;

import android.content.Context;

import java.util.List;

import sd.alena.alenapos.data.local.db.AppDatabase;
import sd.alena.alenapos.data.local.deo.InvoicesDao;
import sd.alena.alenapos.data.model.report.InvoiceDetailsModel;

public class DetailedReportRepository {
    private final InvoicesDao invoicesDao;

    public DetailedReportRepository(Context context) {
        invoicesDao = AppDatabase.getInstance(context).InvoicesDao();
    }

    public List<InvoiceDetailsModel> getDetailedReport(
            String fromDate,
            String toDate,
            String paymentType,
            int bank,
            int user,
            String invoiceStatus) {

        return invoicesDao.getDetailedReport(fromDate, toDate,
                        paymentType,
                        bank,
                        user);
    }
}
/**
 * Repository responsible for managing invoice data stored in the local database.
 *
 * <p>This repository provides an abstraction layer between the application's
 * ViewModels and the Room database. It exposes methods for saving, updating,
 * retrieving invoices, and generating summary reports while ensuring that
 * write operations are executed on a background thread.</p>
 */
package sd.alena.alenapos.data.repository;

import android.content.Context;

import androidx.lifecycle.LiveData;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import sd.alena.alenapos.data.local.db.AppDatabase;
import sd.alena.alenapos.data.local.deo.InvoicesDao;
import sd.alena.alenapos.data.local.entity.InvoicesEntity;
import sd.alena.alenapos.data.model.report.SummaryReportModel;

public class InvoicesDBRepository {
    private final InvoicesDao dao;
    private final Executor executor = Executors.newSingleThreadExecutor();

    public InvoicesDBRepository(Context context) {
        dao = AppDatabase.getInstance(context).InvoicesDao();
    }

    public List<InvoicesEntity> getInvoices() {
        return dao.getInvoices();
    }

    public void saveInvoice(InvoicesEntity entity) {
        executor.execute(() -> dao.insert(entity));
    }

    public LiveData<InvoicesEntity> getByInvoiceNo(String invoiceNo) {
        return dao.getByInvoiceNo(invoiceNo);
    }
    public void updateInvoice(
            String invoiceNo,
            String voucherNo,
            int PublicInvoiceID,
            String bankID) {
        executor.execute(() -> dao.updateInvoice(invoiceNo, voucherNo, PublicInvoiceID, bankID));
    }

    public SummaryReportModel getSummaryReport(String fromDate, String toDate) {
        SummaryReportModel model = new SummaryReportModel();
        model.qrTotal = dao.getTotalAmountByPayType(1, fromDate, toDate);
        model.cardTotal = dao.getTotalAmountByPayType(2, fromDate, toDate);;
        model.cashTotal =  dao.getTotalAmountByPayType(3, fromDate, toDate);;
        model.manualTotal =  dao.getTotalAmountByPayType(4, fromDate, toDate);
        model.totalAmount = model.qrTotal
                        + model.cardTotal
                        + model.cashTotal
                        + model.manualTotal;
        return model;
    }

    public SummaryReportModel getSummaryReport(String fromDate, String toDate, String bank, String user, String invoiceStatus) {
        SummaryReportModel model = new SummaryReportModel();
        model.qrTotal = dao.getTotalAmountByPayType(1, fromDate, toDate);
        model.cardTotal = dao.getTotalAmountByPayType(2, fromDate, toDate);;
        model.cashTotal =  dao.getTotalAmountByPayType(3, fromDate, toDate);;
        model.manualTotal =  dao.getTotalAmountByPayType(4, fromDate, toDate);
        model.totalAmount = model.qrTotal
                + model.cardTotal
                + model.cashTotal
                + model.manualTotal;
        return model;
    }
}

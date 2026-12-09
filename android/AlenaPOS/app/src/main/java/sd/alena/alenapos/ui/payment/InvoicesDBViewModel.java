/**
 * Invoices Database ViewModel
 *
 * This ViewModel manages invoice-related operations between the UI layer
 * and the invoice repository.
 *
 * Responsibilities:
 * - Initialize and manage the invoice repository.
 * - Retrieve stored invoices from the local database.
 * - Save new invoice transactions.
 * - Retrieve invoice details using invoice number.
 * - Update invoice information after payment processing.
 *
 * Architecture Role:
 * - Acts as a communication layer between UI components and data sources.
 * - Supports MVVM architecture by separating UI logic from database operations.
 * - Provides invoice data and operations through a lifecycle-aware component.
 *
 * Used For:
 * - Cash payment transactions.
 * - Card payment transactions.
 * - Payment receipt generation.
 * - Invoice synchronization and updates.
 */
package sd.alena.alenapos.ui.payment;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

import sd.alena.alenapos.data.local.entity.InvoicesEntity;
import sd.alena.alenapos.data.repository.InvoicesDBRepository;

public class InvoicesDBViewModel extends AndroidViewModel {

    private final InvoicesDBRepository repository;

    public InvoicesDBViewModel(@NonNull Application app) {
        super(app);
        repository = new InvoicesDBRepository(app);
    }

    public List<InvoicesEntity> getInvoices() {
        return repository.getInvoices();
    }

    public void saveInvoice(InvoicesEntity entity) {
        repository.saveInvoice(entity);
    }

    public LiveData<InvoicesEntity> getInvoiceByInvoiceNo(String InvoiceNo) {
        return repository.getByInvoiceNo(InvoiceNo);
    }

    public void updateInvoice(
            String invoiceNo,
            String voucherNo,
            int PublicInvoiceID,
            String bankID
    ) {
        repository.updateInvoice(invoiceNo, voucherNo, PublicInvoiceID, bankID);
    }
}

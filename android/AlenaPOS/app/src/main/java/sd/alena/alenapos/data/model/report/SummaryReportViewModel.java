/**
 * ViewModel responsible for loading and providing summary report data.
 *
 * <p>This ViewModel communicates with the {@link InvoicesDBRepository}
 * to retrieve summary report information from the local database.
 * The report is loaded asynchronously on a background thread and
 * exposed to the UI through LiveData.</p>
 */
package sd.alena.alenapos.data.model.report;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import java.util.concurrent.Executors;

import sd.alena.alenapos.data.repository.InvoicesDBRepository;

public class SummaryReportViewModel extends AndroidViewModel {

    private final InvoicesDBRepository repository;
    public MutableLiveData<SummaryReportModel> reportLiveData = new MutableLiveData<>();
    public SummaryReportViewModel(@NonNull Application application) {
        super(application);
        repository = new InvoicesDBRepository(application);
    }
    public void loadReport(String fromDate, String toDate) {
        Executors.newSingleThreadExecutor().execute(() -> {

            SummaryReportModel report = repository.getSummaryReport(fromDate, toDate);
            reportLiveData.postValue(report);
        });
    }

    public void loadReport(String fromDate, String toDate, String bank, String user, String invoiceStatus) {
        Executors.newSingleThreadExecutor().execute(() -> {

            SummaryReportModel report = repository.getSummaryReport(fromDate, toDate, bank, user, invoiceStatus);
            reportLiveData.postValue(report);
        });
    }

}
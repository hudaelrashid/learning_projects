/**
 * ViewModel responsible for loading and providing detailed invoice reports.
 *
 * <p>This ViewModel acts as the bridge between the UI and the
 * {@link DetailedReportRepository}. It retrieves report data from the
 * local Room database on a background thread and exposes the results
 * through LiveData so that the UI can observe and display changes
 * automatically.</p>
 */
package sd.alena.alenapos.data.model.report;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import java.util.List;
import java.util.concurrent.Executors;

import sd.alena.alenapos.data.repository.DetailedReportRepository;

public class DetailedReportViewModel
        extends AndroidViewModel {
    public MutableLiveData<List<InvoiceDetailsModel>>
            reportLiveData = new MutableLiveData<>();

    private final DetailedReportRepository repository;

    public DetailedReportViewModel(@NonNull Application application) {
        super(application);
        repository = new DetailedReportRepository(application);
    }
    /**
     * Loads the detailed invoice report asynchronously.
     *
     * <p>The report is retrieved from the repository using the specified
     * filter criteria. Once the query completes, the resulting list is
     * posted to {@code reportLiveData} so that any observing UI components
     * are updated automatically.</p>
     *
     * @param fromDate      Start date of the report.
     * @param toDate        End date of the report.
     * @param paymentType   Payment type filter.
     * @param bank          Bank identifier filter.
     * @param user          User identifier filter.
     * @param invoiceStatus Invoice status filter.
     */
    public void loadReport(
            String fromDate,
            String toDate,
            String paymentType,
            int bank,
            int user,
            String invoiceStatus) {

        Executors.newSingleThreadExecutor().execute(() -> {

            List<InvoiceDetailsModel> result =
                    repository.getDetailedReport(
                            fromDate,
                            toDate,
                            paymentType,
                            bank,
                            user,
                            invoiceStatus
                    );
            reportLiveData.postValue(result);

        });
    }
}

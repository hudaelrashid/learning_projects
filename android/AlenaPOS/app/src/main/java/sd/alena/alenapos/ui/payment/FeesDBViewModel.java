/**
 * Fees Database ViewModel
 *
 * This ViewModel manages access to payment fees data stored in the local
 * database and provides fee information to the UI layer.
 *
 * Responsibilities:
 * - Initialize and manage the fees repository.
 * - Retrieve payment fees from the local database.
 * - Expose fees data to the UI using LiveData.
 * - Maintain data lifecycle awareness between the database and UI components.
 *
 * Architecture Role:
 * - Acts as a communication layer between the UI and data repository.
 * - Supports MVVM architecture by separating business logic from UI components.
 */

package sd.alena.alenapos.ui.payment;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;
import sd.alena.alenapos.data.local.entity.FeesEntity;
import sd.alena.alenapos.data.repository.LookupsRepository;

public class FeesDBViewModel extends AndroidViewModel {
    private final LookupsRepository repository;
    public FeesDBViewModel(@NonNull Application application) {
        super(application);
        repository = new LookupsRepository(application);
    }
    public LiveData<List<FeesEntity>> getFees() {
        return repository.getFees();
    }
}

/**
 * ViewModel responsible for providing report filter data.
 *
 * <p>This ViewModel supplies the data required to populate report
 * filter controls such as the bank and user selectors. It retrieves
 * the data from the corresponding repositories and exposes it as
 * LiveData so that the UI automatically reflects any database changes.</p>
 */
package sd.alena.alenapos.data.model.report;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

import sd.alena.alenapos.data.repository.BankRepository;
import sd.alena.alenapos.data.repository.UsersDBRepository;

public class ReportFilterDBModel extends AndroidViewModel {

    private final BankRepository repository;
    private final UsersDBRepository usersDBRepository;

    public ReportFilterDBModel(@NonNull Application app)  {
        super(app);
        this.repository = new BankRepository(app);
        this.usersDBRepository = new UsersDBRepository(app);
    }
    public LiveData<List<BankModel>> getBanksNameAndId(){

        return repository.getBanksNameAndId();
    }
    public LiveData<List<UserModel>> getUsersNameAndId(){
        return usersDBRepository.getUsersNameAndId();
    }

}

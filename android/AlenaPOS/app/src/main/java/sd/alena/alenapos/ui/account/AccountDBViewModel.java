package sd.alena.alenapos.ui.account;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

import sd.alena.alenapos.data.local.entity.AccountEntity;
import sd.alena.alenapos.data.repository.AccountDBRepository;

public class AccountDBViewModel extends AndroidViewModel {

    private final AccountDBRepository repository;

    public AccountDBViewModel(@NonNull Application app) {
        super(app);
        repository = new AccountDBRepository(app);
    }

    public List<AccountEntity> getAccounts() {
        return repository.getAccounts();
    }

    public void save(AccountEntity entity) {
        repository.saveAccount(entity);
    }

    public LiveData<AccountEntity> getAccountByTerminalId(String terminalId) {
        return repository.getByTerminalId(terminalId);
    }
}

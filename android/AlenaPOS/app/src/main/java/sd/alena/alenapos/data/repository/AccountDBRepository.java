/**
 * Repository responsible for managing account data stored in the local database.
 *
 * <p>This repository provides an abstraction layer between the Room database
 * and the ViewModel. It performs database operations through the
 * {@link AccountDao} and executes write operations on a background thread
 * to avoid blocking the main UI thread.</p>
 */

package sd.alena.alenapos.data.repository;

import android.content.Context;

import androidx.lifecycle.LiveData;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import sd.alena.alenapos.data.local.db.AppDatabase;
import sd.alena.alenapos.data.local.deo.AccountDao;
import sd.alena.alenapos.data.local.entity.AccountEntity;

public class AccountDBRepository {
    private final AccountDao dao;
    private final Executor executor = Executors.newSingleThreadExecutor();

    public AccountDBRepository(Context context) {
        dao = AppDatabase.getInstance(context).accountDao();
    }

    public List<AccountEntity> getAccounts() {
        return dao.getAll();
    }

    public void saveAccount(AccountEntity entity) {
        executor.execute(() -> dao.insert(entity));
    }

    public LiveData<AccountEntity> getByTerminalId(String terminalId) {
        return dao.getByTerminalId(terminalId);
    }
}

/**
 * Data Access Object (DAO) for the Account table.
 * This interface defines all database operations related to account
 * information, including inserting, updating, retrieving, and deleting
 * account records. Room automatically generates the implementation of
 * these methods at compile time.
 */

package sd.alena.alenapos.data.local.deo;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

import sd.alena.alenapos.data.local.entity.AccountEntity;

@Dao
public interface AccountDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(AccountEntity entity);

    @Query("SELECT * FROM tbl_account WHERE id = :id")
    AccountEntity getById(long id);

    @Query("SELECT * FROM tbl_account")
    List<AccountEntity> getAll();

    @Query("SELECT * FROM tbl_account WHERE terminalId = :terminalId LIMIT 1")
    LiveData<AccountEntity> getByTerminalId(String terminalId);
    @Query("DELETE FROM tbl_account")
    void deleteAll();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<AccountEntity> list);

}


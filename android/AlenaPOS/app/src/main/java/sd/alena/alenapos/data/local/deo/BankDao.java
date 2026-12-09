/**
 * Data Access Object (DAO) for the Bank table.
 *
 * This interface provides database operations for bank information,
 * including inserting bank records, retrieving all banks, and
 * retrieving a simplified list of bank IDs and names for use in
 * dropdown lists and report filters.
 */
package sd.alena.alenapos.data.local.deo;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

import sd.alena.alenapos.data.local.entity.BankEntity;
import sd.alena.alenapos.data.model.report.BankModel;

@Dao
public interface BankDao {
    /**
     * Inserts or updates a list of bank records.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<BankEntity> list);
    /**
     * Returns all bank records from the local database.
     * LiveData automatically notifies observers when the data changes.
     */
    @Query("SELECT * FROM tblBanks")
    LiveData<List<BankEntity>> getAll();

    /**
     * Returns only the bank ID and English bank name.
     * Used to populate bank selection dropdowns while preserving
     * the corresponding bank ID for filtering and database operations.
     */
    @Query("SELECT BankID , BankNameEn FROM tblBanks ORDER BY BankNameEn ASC")
    LiveData<List<BankModel>> getBanksNameAndId();
}

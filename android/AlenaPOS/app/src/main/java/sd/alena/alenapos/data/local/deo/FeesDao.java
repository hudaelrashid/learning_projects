/**
 * Data Access Object (DAO) for the Fees table.
 *
 * This interface provides database operations for fee information,
 * including inserting fee records and retrieving all fees stored
 * in the local database. The retrieved data is exposed as LiveData
 * to automatically notify observers of any changes.
 */
package sd.alena.alenapos.data.local.deo;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

import sd.alena.alenapos.data.local.entity.FeesEntity;

@Dao
public interface FeesDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<FeesEntity> list);

    @Query("SELECT * FROM tblFees")
    LiveData<List<FeesEntity>> getAll();
}

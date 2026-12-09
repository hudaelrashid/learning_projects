/**
 * Data Access Object (DAO) for the Organization Type table.
 *
 * This interface provides database operations for organization type
 * records, including inserting organization types and retrieving
 * all organization types stored in the local database.
 */
package sd.alena.alenapos.data.local.deo;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

import sd.alena.alenapos.data.local.entity.OrgTypeEntity;

@Dao
public interface OrgTypeDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<OrgTypeEntity> list);

    @Query("SELECT * FROM tblOrgTypes")
    LiveData<List<OrgTypeEntity>> getAll();
}

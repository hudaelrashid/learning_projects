/**
 * Data Access Object (DAO) for the Organization table.
 *
 * This interface provides database operations for organization records,
 * including inserting organization data, retrieving all organizations,
 * and retrieving organizations filtered by organization type.
 */
package sd.alena.alenapos.data.local.deo;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

import sd.alena.alenapos.data.local.entity.OrgEntity;
import sd.alena.alenapos.data.local.entity.OrgTypeEntity;

@Dao
public interface OrgDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<OrgEntity> list);

    @Query("SELECT * FROM tblOrgs WHERE OrgTypeID = :orgTypeId")
    LiveData<List<OrgEntity>> getByOrgType(int orgTypeId);
    @Query("SELECT * FROM tblOrgs")
    LiveData<List<OrgEntity>> getAll();
}

/**
 * DAO (Data Access Object) for the Service table.
 *
 * This interface provides methods to manage service records stored in
 * the local Room database. It supports inserting service data received
 * from the server and retrieving services either by organization or
 * as a complete list.
 */
package sd.alena.alenapos.data.local.deo;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

import sd.alena.alenapos.data.local.entity.ServiceEntity;

@Dao
public interface ServiceDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<ServiceEntity> list);

    @Query("SELECT * FROM tblServices WHERE OrgID = :orgId")
    LiveData<List<ServiceEntity>> getByOrg(int orgId);
    @Query("SELECT * FROM tblServices")
    LiveData<List<ServiceEntity>> getAll();

}

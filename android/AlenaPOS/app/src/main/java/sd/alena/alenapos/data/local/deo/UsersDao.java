/**
 * DAO (Data Access Object) for the Users table.
 *
 * This interface provides methods to manage user records stored in
 * the local Room database. It supports creating, updating, deleting,
 * and retrieving users, as well as retrieving user information for
 * dropdown lists and report filtering.
 */

package sd.alena.alenapos.data.local.deo;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;
import sd.alena.alenapos.data.local.entity.UsersEntity;
import sd.alena.alenapos.data.model.report.UserModel;

@Dao
public interface UsersDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(UsersEntity entity);

    @Update
    void updateUser(UsersEntity user);

    @Delete
    void deleteUser(UsersEntity user);

    @Query("SELECT * FROM tbl_users WHERE userName = :userName LIMIT 1")
    LiveData<UsersEntity> getByUserName(String userName);

    @Query("SELECT * FROM tbl_users WHERE userId = :userId")
    LiveData<UsersEntity> getByUserId(long userId);

    @Query("SELECT * FROM tbl_users ORDER BY userId ASC")
    LiveData<List<UsersEntity>> getUsers();

    @Query("DELETE FROM tbl_users")
    void deleteAll();

    @Query("SELECT userId , userName FROM tbl_users ORDER BY userName ASC")
    LiveData<List<UserModel>> getUsersNameAndId();
}


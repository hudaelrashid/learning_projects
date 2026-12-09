/**
 * Repository responsible for managing user data stored in the local database.
 *
 * <p>This repository provides an abstraction layer between the application's
 * ViewModels and the Room database. It performs Create, Read, Update, and
 * Delete (CRUD) operations on user records and exposes user data through
 * LiveData for automatic UI updates.</p>
 */

package sd.alena.alenapos.data.repository;
import android.content.Context;
import android.util.Log;

import androidx.lifecycle.LiveData;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import sd.alena.alenapos.data.local.db.AppDatabase;
import sd.alena.alenapos.data.local.deo.UsersDao;
import sd.alena.alenapos.data.local.entity.UsersEntity;
import sd.alena.alenapos.data.model.report.UserModel;

public class UsersDBRepository {
    private final UsersDao dao;
    private final Executor executor = Executors.newSingleThreadExecutor();
    public UsersDBRepository(Context context) {
        dao = AppDatabase.getInstance(context).UsersDao();
    }

    // ✅ UPDATE

    public void saveUser(UsersEntity entity) {
        AppDatabase.databaseWriteExecutor.execute(() -> dao.insert(entity));
    }

    public void updateUser(UsersEntity entity) {
        Log.d("DB_TEST", "Updating userId=" + entity.userId + " name=" + entity.userName);

        AppDatabase.databaseWriteExecutor.execute(() -> dao.updateUser(entity));
    }

    public void deleteUser(UsersEntity entity) {
        AppDatabase.databaseWriteExecutor.execute(() -> dao.deleteUser(entity));
    }
    // ✅ GET BY USERNAME
    public LiveData<UsersEntity> getByUserName(String userName) {
        return dao.getByUserName(userName);
    }

    // ✅ GET BY ID
    public LiveData<UsersEntity> getByUserId(long userId) {
        return dao.getByUserId(userId);
    }

    // ✅ GET ALL USERS
    public LiveData<List<UsersEntity>> getUsers() {
        return dao.getUsers();
    }

    public LiveData<List<UserModel>> getUsersNameAndId(){return dao.getUsersNameAndId();}
}

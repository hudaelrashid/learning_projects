package sd.alena.alenapos.ui.users;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.List;
import sd.alena.alenapos.data.local.entity.UsersEntity;
import sd.alena.alenapos.data.model.users.User;
import sd.alena.alenapos.data.repository.UsersDBRepository;

public class UsersDBViewModel extends AndroidViewModel {

    private final UsersDBRepository repository;
    private LiveData<List<UsersEntity>> users;
    public UsersDBViewModel(@NonNull Application app) {
        super(app);
        repository = new UsersDBRepository(app);
    }
    public void save(UsersEntity entity) {
        repository.saveUser(entity);
    }
    public LiveData<UsersEntity> getUserByUserName(String userName) {
        return repository.getByUserName(userName);
    }
    public LiveData<UsersEntity> getUserByUserID(long userID) {
        return repository.getByUserId(userID);
    }
    public void saveUser(UsersEntity entity) {
        repository.saveUser(entity);
    }
    public LiveData<List<UsersEntity>> getUsers() {
        return repository.getUsers();
    }
    public void updateUser(UsersEntity entity) {
        repository.updateUser(entity);
    }

    public void deleteUser(UsersEntity entity) {
        repository.deleteUser(entity);
    }
}

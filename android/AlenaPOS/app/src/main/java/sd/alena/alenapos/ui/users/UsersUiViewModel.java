package sd.alena.alenapos.ui.users;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import sd.alena.alenapos.data.model.users.User;

public class UsersUiViewModel extends ViewModel {

    private final MutableLiveData<User> editUserEvent = new MutableLiveData<>();

    public LiveData<User> getEditUserEvent() {
        return editUserEvent;
    }

    public void onEditUser(User user) {
        editUserEvent.setValue(user);
    }
}

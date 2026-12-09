package sd.alena.alenapos.ui.register;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import sd.alena.alenapos.data.repository.RegisterRepository;

public class RegisterDataViewModelFactory implements ViewModelProvider.Factory {

    private final Application application;
    private final RegisterRepository repository;

    public RegisterDataViewModelFactory(Application application,
                                    RegisterRepository repository) {
        this.application = application;
        this.repository = repository;
    }

    @NonNull
    @Override
    @SuppressWarnings("unchecked")
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {

        if (modelClass.isAssignableFrom(RegisterDataViewModel.class)) {
            return (T) new RegisterDataViewModel(application, repository);
        }

        throw new IllegalArgumentException(
                "Unknown ViewModel class: " + modelClass.getName()
        );
    }
}


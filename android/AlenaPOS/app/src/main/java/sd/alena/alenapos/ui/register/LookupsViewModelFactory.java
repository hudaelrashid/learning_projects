package sd.alena.alenapos.ui.register;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import sd.alena.alenapos.data.repository.LookupsRepository;
import sd.alena.alenapos.data.repository.RegisterRepository;

public class LookupsViewModelFactory
        implements ViewModelProvider.Factory {

    private final Application application;
    private final LookupsRepository repository;

    public LookupsViewModelFactory(
            Application application, LookupsRepository repository
    ) {

        this.application = application;
        this.repository = repository;
    }

    @NonNull
    @Override
    @SuppressWarnings("unchecked")
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {

        if (modelClass.isAssignableFrom(LookupsViewModel.class)) {
            return (T) new LookupsViewModel(application, repository);
        }

        throw new IllegalArgumentException(
                "Unknown ViewModel class: " + modelClass.getName()
        );
    }
}
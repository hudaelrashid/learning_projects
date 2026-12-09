package sd.alena.alenapos.ui.users;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.snackbar.Snackbar;

import sd.alena.alenapos.databinding.ActivityChangePasswordBinding;
import sd.alena.alenapos.utils.General;

public class ChangePasswordFragment extends Fragment {
    ActivityChangePasswordBinding binding;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        binding = ActivityChangePasswordBinding.inflate(inflater, container, false);
        binding.btnNavigator.setOnClickListener(v -> {
            General.openDrawer(requireActivity());
        });
        binding.btnChange.setOnClickListener(v -> {
            Snackbar.make(requireView(),
                    "Coming soon...",
                    Snackbar.LENGTH_SHORT).show();
        });
        return binding.getRoot();
    }

}
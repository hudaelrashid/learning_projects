package sd.alena.alenapos.ui.reports;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.snackbar.Snackbar;

import sd.alena.alenapos.databinding.ActivityChangePasswordBinding;
import sd.alena.alenapos.databinding.ActivityIsharak3alenaBinding;
import sd.alena.alenapos.utils.General;

public class Isharak3alenaFragment extends Fragment {
    private ActivityIsharak3alenaBinding binding;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }
    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        binding = ActivityIsharak3alenaBinding.inflate(inflater, container, false);
        binding.btnNavigator.setOnClickListener(v -> {
            General.openDrawer(requireActivity());
        });
        binding.btnScan.setOnClickListener(v -> {
            onScan();
        });
        binding.btnManual.setOnClickListener(v -> {
            onManual();
        });
        return binding.getRoot();
    }

    private void onManual() {
       Intent intent = new Intent(
                requireActivity(),
                ManualReceiptsActivity.class
        );
        startActivity(intent);
    }
    private void onScan() {
        Snackbar.make(requireView(),
                "Coming soon...",
                Snackbar.LENGTH_SHORT).show();
    }

}

/**
 * Language Fragment
 *
 * This fragment manages application language settings.
 *
 * Responsibilities:
 * - Display available language options.
 * - Allow users to select the application language.
 * - Open the navigation drawer.
 * - Reset QR scan activity state when opened.
 *
 * Note:
 * Arabic language support will be available in a future release.
 */
package sd.alena.alenapos.ui.main;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.google.android.material.snackbar.Snackbar;

import sd.alena.alenapos.R;
import sd.alena.alenapos.data.local.shared.PrefKeys;
import sd.alena.alenapos.data.local.shared.SharedPrefManager;
import sd.alena.alenapos.databinding.ActivityReportsFilterBinding;
import sd.alena.alenapos.databinding.FragmentLanguageBinding;
import sd.alena.alenapos.utils.General;

public class LanguageFragment extends Fragment {

    private FragmentLanguageBinding binding;
    public LanguageFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SharedPrefManager.getInstance().saveBoolean(PrefKeys.IS_SCAN_QR_ACTIVITY_OPENED, false);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = FragmentLanguageBinding.inflate(inflater, container, false);
        binding.btnNavigator.setOnClickListener(v -> {
            General.openDrawer(requireActivity());
        });
        binding.btnArabic.setOnClickListener(v -> {
            Snackbar.make(requireView(),
                    "Coming soon...",
                    Snackbar.LENGTH_SHORT).show();
        });
        binding.btnEnglish.setOnClickListener(v -> {
            Snackbar.make(requireView(),
                    "Language changed to English...",
                    Snackbar.LENGTH_SHORT).show();
        });
        return binding.getRoot();
    }
}
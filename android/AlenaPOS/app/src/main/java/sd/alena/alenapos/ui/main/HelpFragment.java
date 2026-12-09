/**
 * Help Fragment
 *
 * This fragment displays the Help screen and provides navigation
 * to the application drawer.
 *
 * Responsibilities:
 * - Initialize Help screen UI components.
 * - Handle navigation drawer opening.
 * - Reset QR scan activity state when opened.
 */
package sd.alena.alenapos.ui.main;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import sd.alena.alenapos.data.local.shared.PrefKeys;
import sd.alena.alenapos.data.local.shared.SharedPrefManager;
import sd.alena.alenapos.databinding.ActivityHelpBinding;
import sd.alena.alenapos.utils.General;

public class HelpFragment extends Fragment {
    private ActivityHelpBinding binding;
    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
       /* tvWebPlaceholder.setVisibility(View.GONE);
        webView.setVisibility(View.VISIBLE);
        webView.loadUrl("https://example.com");*/
        binding = ActivityHelpBinding.inflate(inflater, container, false);
        binding.btnNavigator.setOnClickListener(v -> {
            General.openDrawer(requireActivity());
        });
        return binding.getRoot();
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SharedPrefManager.getInstance().saveBoolean(PrefKeys.IS_SCAN_QR_ACTIVITY_OPENED, false);
    }
}
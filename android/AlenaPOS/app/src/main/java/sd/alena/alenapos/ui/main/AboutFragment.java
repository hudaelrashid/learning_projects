/**
 *  * ============================================================================
 *  *
 *  * This fragment displays information about the Alena POS application, including
 *  * general application details and a link to the privacy policy. It also
 *  * provides access to the application's navigation drawer.
 *  *
 *  * When the fragment is opened, it initializes the About screen, formats the
 *  * Privacy Policy text as an underlined hyperlink, and resets the QR scanning
 *  * activity status.
 *  *
 *  * Main responsibilities:
 *  * - Display application information.
 *  * - Display the Privacy Policy link.
 *  * - Open the application's navigation drawer.
 *  * - Reset the QR scanning activity state.
 *  *
 *  * Features:
 *  * - Underlines the Privacy Policy text for better visibility.
 *  * - Opens the navigation drawer using the menu button.
 *  * - Clears the QR scanning activity flag when the screen is displayed.
 *  * - SharedPreferences (Application state)
 *  *
 */

package sd.alena.alenapos.ui.main;

import androidx.fragment.app.Fragment;

import android.graphics.Paint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import sd.alena.alenapos.data.local.shared.PrefKeys;
import sd.alena.alenapos.data.local.shared.SharedPrefManager;
import sd.alena.alenapos.databinding.ActivityAboutBinding;
import sd.alena.alenapos.utils.General;

public class AboutFragment extends Fragment {
    private ActivityAboutBinding binding;
    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        binding = ActivityAboutBinding.inflate(inflater, container, false);

        binding.tvPrivacy.setPaintFlags(
                binding.tvPrivacy.getPaintFlags() | Paint.UNDERLINE_TEXT_FLAG
        );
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
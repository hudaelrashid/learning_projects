/**
 * ============================================================================
 * AccountInfoFragment
 * ============================================================================
 *
 * This fragment displays the registered merchant and terminal information for
 * the current POS device. The account information is retrieved from the local
 * Room database using the terminal identifier stored in SharedPreferences.
 *
 * When the fragment is created, it loads the account associated with the
 * registered terminal and populates the user interface with merchant and
 * terminal details.
 *
 * Main responsibilities:
 * - Display merchant account information.
 * - Display terminal information.
 * - Load account details from the local Room database.
 * - Read the registered Terminal ID from SharedPreferences.
 * - Open the application navigation drawer.
 * - Reset the QR scanning activity state.
 *
 * Data displayed:
 * - Merchant ID
 * - Merchant Name
 * - Terminal ID
 * - Terminal Name
 * - Service ID (reserved)
 * - Phone Number (reserved)
 * - Device Serial Number (reserved)
 * - Activation Date (reserved)
 * - Last Login (reserved)
 * - Last Synchronization Date (reserved)
 *
 * Data Source:
 * - SharedPreferences (Terminal ID)
 * - AccountDBViewModel
 * - Room Database (tbl_account)
 *
 * Architecture:
 * UI
 *   │
 *   ▼
 * AccountInfoFragment
 *   │
 *   ▼
 * AccountDBViewModel
 *   │
 *   ▼
 * AccountDBRepository
 *   │
 *   ▼
 * Room Database
 */

package sd.alena.alenapos.ui.account;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import sd.alena.alenapos.data.local.shared.PrefKeys;
import sd.alena.alenapos.data.local.shared.SharedPrefManager;
import sd.alena.alenapos.databinding.ActivityAccountInfoBinding;
import sd.alena.alenapos.ui.users.UsersDBViewModel;
import sd.alena.alenapos.utils.General;

public class AccountInfoFragment extends Fragment {
    private ActivityAccountInfoBinding binding;
    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        binding = ActivityAccountInfoBinding.inflate(inflater, container, false);
        binding.btnNavigator.setOnClickListener(v -> {
            General.openDrawer(requireActivity());
        });
        return binding.getRoot();
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AccountDBViewModel account_db_vm = new ViewModelProvider(this).get(AccountDBViewModel.class);
        String terminalId = SharedPrefManager.getInstance().getString(PrefKeys.TERMINAL_ID, "");
        SharedPrefManager.getInstance().saveBoolean(PrefKeys.IS_SCAN_QR_ACTIVITY_OPENED, false);
        if (!terminalId.isEmpty()) {
            account_db_vm.getAccountByTerminalId(terminalId)
                    .observe(this, account -> {
                        if (account != null) {
                            binding.txtTerminalId.setText(account.terminalId);
                            binding.txtTerminalName.setText(account.terminalName);
                            binding.txtMerchantId.setText(account.merchantId);
                            binding.txtMerchantName.setText(account.merchantName);
                            binding.txtServiceId.setText("");
                            binding.txtPhoneNo.setText("");
                            binding.txtDeviceSerial.setText("");
                            binding.txtActivateDate.setText("");
                            binding.txtLastLogin.setText("");
                            binding.txtLastSync.setText("");

                        }
                    });

        }
    }
}
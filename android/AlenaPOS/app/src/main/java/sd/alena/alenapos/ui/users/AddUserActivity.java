package sd.alena.alenapos.ui.users;

import android.app.Activity;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.snackbar.Snackbar;

import sd.alena.alenapos.R;

import sd.alena.alenapos.data.local.entity.UsersEntity;
import sd.alena.alenapos.databinding.ActivityAddUserBinding;
import sd.alena.alenapos.utils.DateUtils;
/**
 * Add User Activity
 *
 * This activity provides the user interface for creating a new system user.
 *
 * Responsibilities:
 * - Capture new user information.
 * - Validate username and password inputs.
 * - Validate password confirmation.
 * - Build user permission configuration.
 * - Save new user information into the local database.
 * - Return operation result to the SystemUsersFragment.
 *
 * User Information Managed:
 * - Username.
 * - Password.
 * - User permissions.
 * - User status.
 *
 * Permission Management:
 * The application uses a permission flag string where each character
 * represents a specific user privilege:
 *
 * Position:
 * 1 - Direct Selling
 * 2 - Bill Payment
 * 3 - Manual Receipts
 * 4 - Cash Out
 * 5 - Cancel Receipt
 * 6 - View Reports
 *
 * Example:
 * "111111" → User has all permissions.
 * "100001" → User can perform direct selling and view reports only.
 *
 * Data Flow:
 * 1. Administrator enters user details.
 * 2. Input data is validated.
 * 3. Permission flags are generated.
 * 4. UsersEntity object is created.
 * 5. User data is stored using UsersDBViewModel.
 * 6. Activity returns success result to the caller.
 *
 * Architecture:
 * - MVVM Pattern
 * - View: AddUserActivity
 * - ViewModel: UsersDBViewModel
 * - Model: UsersEntity
 */
public class AddUserActivity extends AppCompatActivity {
    private ActivityAddUserBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityAddUserBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        backPressedDispatcher();
        binding.btnBack.setOnClickListener(v ->
                onBack()
        );
        binding.btnSave.setOnClickListener(v -> {
            onSave();
        });
    }

    private boolean validateInput() {
        String username = binding.edtUserName.getText().toString().trim();
        if (username.isEmpty()) {
            binding.edtUserName.setError("User name is required");
            return false;
        }
        String password = binding.enterPassword.getText().toString();
        String repeat = binding.edtRepeatPassword.getText().toString();

        if (password.isEmpty()) {
            binding.enterPassword.setError("Password is required");
            return false;
        }
        if (!password.equals(repeat)) {
            binding.edtRepeatPassword.setError("Passwords do not match");
            return false;
        }
        String permissions = buildPermissions();
       /* if (permissions.equals("000000")) {
            showMessage("Please select at least one permission");
            return false;
        }*/

        return true;
    }
    private String buildPermissions() {
        StringBuilder permissions = new StringBuilder();

        permissions.append(binding.chkDirectSelling.isChecked() ? "1" : "0");
        permissions.append(binding.chkBillPayment.isChecked() ? "1" : "0");
        permissions.append(binding.chkManualReceipts.isChecked() ? "1" : "0");
        permissions.append(binding.chkCashOut.isChecked() ? "1" : "0");
        permissions.append(binding.chkCancelReceipt.isChecked() ? "1" : "0");
        permissions.append(binding.chkViewReports.isChecked() ? "1" : "0");

        return permissions.toString();
    }

    private void onBack() {
        setResult(Activity.RESULT_OK);
        finish();
    }
    private void onSave() {
        if (!validateInput()) return;
        UsersDBViewModel users_db_vm =
                new ViewModelProvider(this).get(UsersDBViewModel.class);
        UsersEntity e = new UsersEntity();
        e.userName =  binding.edtUserName.getText().toString().trim();
        e.userPass = binding.enterPassword.getText().toString();
        e.publicUserId = 0;
        e.Permissions=buildPermissions();
        e.LastLogin= "";
        e.Suspended=0;
        e.sync=0;
        users_db_vm.save(e);
        Toast.makeText(this, "User added successfully", Toast.LENGTH_SHORT).show();
        setResult(Activity.RESULT_OK);
        finish();
    }

    private void backPressedDispatcher() {
        getOnBackPressedDispatcher().addCallback(
                this,
                new OnBackPressedCallback(true) {
                    @Override
                    public void handleOnBackPressed() {
                        onBack();
                    }
                }
        );
    }
}
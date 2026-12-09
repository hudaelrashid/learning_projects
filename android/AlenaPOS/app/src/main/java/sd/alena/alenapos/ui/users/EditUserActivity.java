/**
 * Edit User Activity
 *
 * This activity provides user account management functionality by allowing
 * administrators to view and modify existing system users.
 *
 * Responsibilities:
 * - Receive selected user information from the System Users screen.
 * - Display existing user data including username, permissions, and status.
 * - Allow administrators to update user details.
 * - Allow password changes with validation.
 * - Manage user access permissions.
 * - Suspend or activate user accounts.
 * - Delete existing users after confirmation.
 *
 * User Management Features:
 * - Update username.
 * - Change user password.
 * - Configure user permissions:
 *      - Direct Selling.
 *      - Bill Payment.
 *      - Manual Receipts.
 *      - Cash Out.
 *      - Cancel Receipt.
 *      - View Reports.
 * - Suspend user access.
 * - Delete user account.
 *
 * Validation:
 * - Prevent empty usernames.
 * - Prevent modification of the default admin username.
 * - Validate password length.
 * - Confirm password matching before update.
 *
 * Data Flow:
 * - Receives User model through Intent.
 * - Converts updated data into UsersEntity.
 * - Sends update/delete operations through UsersDBViewModel.
 * - Returns result to the parent activity to refresh the user list.
 * */
 package sd.alena.alenapos.ui.users;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.snackbar.Snackbar;

import sd.alena.alenapos.data.local.entity.UsersEntity;
import sd.alena.alenapos.data.model.users.User;
import sd.alena.alenapos.databinding.ActivityEditUserBinding;

public class EditUserActivity extends AppCompatActivity {
    private ActivityEditUserBinding binding;
    private UsersDBViewModel viewModel;
    private User user;
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityEditUserBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        backPressedDispatcher();
        viewModel = new ViewModelProvider(this).get(UsersDBViewModel.class);
        binding.btnBack.setOnClickListener(v -> onBack());
        binding.chkConfigPassword.setOnCheckedChangeListener(
                (buttonView, isChecked) -> {
                    binding.layoutPassword.setVisibility(
                            isChecked ? View.VISIBLE : View.GONE);});
        binding.btnSave.setOnClickListener(v ->{ onSave();});
        binding.btnDelete.setOnClickListener(v ->{onDelete();});
        readIntent();
        setupUI();


    }
    private void onBack() {
        setResult(Activity.RESULT_OK);
        finish();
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
    private void applyPermissions(String permissions) {

        if (permissions == null || permissions.length() != 6) return;
Log.d("Permissions", permissions);

        binding.chkDirectSelling.setChecked(permissions.charAt(0) == '1');
        binding.chkBillPayment.setChecked(permissions.charAt(1) == '1');
        binding.chkManualReceipts.setChecked(permissions.charAt(2) == '1');
        binding.chkCashOut.setChecked(permissions.charAt(3) == '1');
        binding.chkCancelReceipt.setChecked(permissions.charAt(4) == '1');
        binding.chkViewReports.setChecked(permissions.charAt(5) == '1');
    }
    private void readIntent() {
        Intent intent = getIntent();
        if (intent == null) return;
        user = intent.getParcelableExtra("USER"); // ✅ HERE
    }
    private void setupUI() {fillUserData(user);}

    private void fillUserData(User user) {
        binding.edtUserName.setText(user.getUserName());
        if(user.getSuspended() == 1){
            binding.chkSuspendUser.setChecked(true);
        } else{
            binding.chkSuspendUser.setChecked(false);
        }
        applyPermissions(user.getPermissions());
        binding.chkConfigPassword.setChecked(false);
    }
    private void onSave() {
        if (!validateInput()) return;
        UsersEntity updatedUser = buildUpdatedEntity();
        viewModel.updateUser(updatedUser);
        Toast.makeText(this, "User updated successfully", Toast.LENGTH_SHORT).show();
        setResult(Activity.RESULT_OK);
        finish();
    }
    private void onDelete(){
        new MaterialAlertDialogBuilder(this)
                .setTitle("Delete User")
                .setMessage("Are you sure you want to delete this user?")
                .setPositiveButton("Delete", (d, w) -> {
                    UsersEntity entity = new UsersEntity();
                    entity.userId = user.getId();
                    viewModel.deleteUser(entity);
                    Toast.makeText(this, "User deleted successfully", Toast.LENGTH_SHORT).show();
                    setResult(RESULT_OK);
                    finish();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
    private boolean validateInput() {
        String username = binding.edtUserName.getText().toString().trim();
        if (username.isEmpty() || username.equalsIgnoreCase("admin")) {
            binding.edtUserName.setError("Username is required");
            return false;
        }
        if (binding.chkConfigPassword.isChecked()) {
            String pass = binding.editPassword.getText().toString();
            String repeat = binding.edtRepeatPassword.getText().toString();
            if (pass.isEmpty()) {
                binding.editPassword.setError("Password required");
                return false;
            }
            if (pass.length() < 4) {
                binding.editPassword.setError("Password too short");
                return false;
            }
            if (!pass.equals(repeat)) {
                binding.edtRepeatPassword.setError("Passwords do not match");
                return false;
            }
        }
        return true;
    }
    private UsersEntity buildUpdatedEntity() {
        UsersEntity entity = new UsersEntity();
        entity.userId = user.getId();
        entity.userName = binding.edtUserName.getText().toString().trim();
        entity.Permissions = buildPermissions();
        entity.Suspended = binding.chkSuspendUser.isChecked() ? 1 : 0;
        if (binding.chkConfigPassword.isChecked()) {
            entity.userPass = binding.editPassword.getText().toString().trim();
        } else {
            entity.userPass = user.getUserPass(); // keep old password
        }

        return entity;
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
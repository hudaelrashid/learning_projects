/**
 * ============================================================================
 * LoginActivity
 * ============================================================================
 *
 * This activity provides the user authentication interface for the Alena POS
 * application. It validates user credentials against the local Room database
 * and grants access to the main application after successful authentication.
 *
 * During initialization, the activity retrieves the Firebase Cloud Messaging
 * (FCM) device token, restores the last logged-in username, initializes the
 * user interface, and prepares the application for a new login session.
 *
 * Main responsibilities:
 * - Display the login screen.
 * - Validate username and password.
 * - Authenticate users using the local database.
 * - Save user session information in SharedPreferences.
 * - Retrieve the Firebase Cloud Messaging (FCM) token.
 * - Navigate authenticated users to the MainActivity.
 * - Display validation and authentication messages.
 * - Reset login fields after failed authentication attempts.
 *
 * Login Process:
 * 1. User enters username and password.
 * 2. Username is searched in the local Room database.
 * 3. Password is validated.
 * 4. User information is stored in SharedPreferences.
 * 5. Login status is marked as authenticated.
 * 6. MainActivity is launched.
 *
 * Shared Preferences Updated:
 * - USER_ID
 * - USER_NAME
 * - LAST_LOGEDIN_USER
 * - IS_LOGGED_IN
 * - IS_SCAN_QR_ACTIVITY_OPENED
 *
 * Technologies Used:
 * - Android View Binding
 * - Android ViewModel
 * - LiveData
 * - Room Database
 * - Firebase Cloud Messaging (FCM)
 * - SharedPreferences
 * - Material Snackbar
 *
 * Navigation:
 * LoginActivity
 *        │
 *        ▼
 *   MainActivity
 */

package sd.alena.alenapos.ui.login;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.messaging.FirebaseMessaging;
import com.sunmi.peripheral.printer.SunmiPrinterService;

import sd.alena.alenapos.data.local.shared.PrefKeys;
import sd.alena.alenapos.data.local.shared.SharedPrefManager;
import sd.alena.alenapos.databinding.ActivityLoginBinding;

import sd.alena.alenapos.ui.account.AccountDBViewModel;
import sd.alena.alenapos.ui.main.MainActivity;
import sd.alena.alenapos.ui.payment.CashierFragment;
import sd.alena.alenapos.ui.users.UsersDBViewModel;
import sd.alena.alenapos.utils.ProgressDialogUtil;

public class LoginActivity extends AppCompatActivity {

    private ActivityLoginBinding binding;
    private ProgressDialogUtil progressDialog;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setupUI();
        FirebaseMessaging.getInstance().getToken()
                .addOnCompleteListener(task -> {

                    if (!task.isSuccessful()) {
                        Log.e("FCM", "Token failed", task.getException());
                        return;
                    }

                    String token = task.getResult();
                    Log.d("FCM_TOKEN", token);
                });

    }

    private void setupUI() {
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        SharedPrefManager.getInstance().saveBoolean(PrefKeys.IS_SCAN_QR_ACTIVITY_OPENED, false);
        progressDialog = new ProgressDialogUtil(this);
        binding.etUsername.setText(SharedPrefManager.getInstance().getString(PrefKeys.LAST_LOGEDIN_USER, ""));
        SharedPrefManager.getInstance().saveString(PrefKeys.LAST_LOGEDIN_USER,"");
        binding.btnLogin.setOnClickListener(v -> {
            // Login
            String userName = binding.etUsername.getText().toString();
            String password = binding.etPassword.getText().toString();
            if (!userName.isEmpty() && !password.isEmpty()) {
                UsersDBViewModel users_db_vm =
                        new ViewModelProvider(this).get(UsersDBViewModel.class);
                users_db_vm.getUserByUserName(userName)
                        .observe(this, user -> {
                            if (user == null) {
                                Snackbar.make(findViewById(android.R.id.content),
                                                "User not found, please try again",
                                                Snackbar.LENGTH_SHORT)
                                        .show();
                                binding.etUsername.setText("");
                                binding.etPassword.setText("");
                                binding.etUsername.requestFocus();
                            }else {
                                if (user.userPass.equals(password)) {
                                    SharedPrefManager.getInstance().saveString(PrefKeys.USER_NAME,userName);
                                    SharedPrefManager.getInstance().saveLong(PrefKeys.USER_ID,user.userId);
                                    SharedPrefManager.getInstance().saveString(PrefKeys.LAST_LOGEDIN_USER,userName);
                                    SharedPrefManager.getInstance().saveBoolean(PrefKeys.IS_LOGGED_IN,true);
                                    Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                                    Snackbar.make(findViewById(android.R.id.content),
                                                    "Logged in successfully",
                                                    Snackbar.LENGTH_SHORT)
                                            .show();
                                    startActivity(intent);
                                    finish();
                                } else {
                                    Snackbar.make(findViewById(android.R.id.content),
                                                    "Please Re-enter password",
                                                    Snackbar.LENGTH_SHORT)
                                            .show();
                                    binding.etPassword.setText("");
                                    binding.etPassword.requestFocus();
                                }
                            }
                        });
            } else {
                Snackbar.make(findViewById(android.R.id.content),
                                "Please fill all fields correctly",
                                Snackbar.LENGTH_SHORT)
                        .show();
            }
        });
    }
}
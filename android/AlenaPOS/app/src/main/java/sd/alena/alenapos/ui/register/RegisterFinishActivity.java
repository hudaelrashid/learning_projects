/**
 * Register Finish Activity
 *
 * This activity completes the Alena POS registration process by creating
 * the initial system user and loading required lookup data.
 *
 * Responsibilities:
 * - Collect and validate the administrator password.
 * - Create the default system administrator user.
 * - Save initial user permissions and login information locally.
 * - Mark the device registration process as completed.
 * - Load required lookup/master data from the backend.
 * - Navigate the user to the login screen after successful registration.
 * - Display registration progress and error states.
 *
 * Registration Flow:
 * 1. Merchant and terminal registration is completed.
 * 2. Activation data is stored locally.
 * 3. Administrator password is created.
 * 4. Default admin user is saved in the local database.
 * 5. Lookup data is synchronized.
 * 6. User is redirected to LoginActivity.
 *
 * Architecture:
 * - MVVM pattern.
 * - Repository pattern for API communication.
 * - LiveData for observing registration status.
 *
 * Local Storage:
 * - Room database for user information.
 * - SharedPreferences for registration status.
 */
package sd.alena.alenapos.ui.register;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.snackbar.Snackbar;

import sd.alena.alenapos.data.local.entity.AccountEntity;
import sd.alena.alenapos.data.local.entity.UsersEntity;
import sd.alena.alenapos.data.local.shared.PrefKeys;
import sd.alena.alenapos.data.local.shared.SharedPrefManager;
import sd.alena.alenapos.data.repository.LookupsRepository;
import sd.alena.alenapos.data.repository.UsersDBRepository;
import sd.alena.alenapos.databinding.ActivityRegisterFinishBinding;
import sd.alena.alenapos.ui.account.AccountDBViewModel;
import sd.alena.alenapos.ui.login.LoginActivity;
import sd.alena.alenapos.data.remote.RetrofitClient;
import sd.alena.alenapos.data.repository.RegisterRepository;

import sd.alena.alenapos.ui.users.UsersDBViewModel;
import sd.alena.alenapos.utils.DateUtils;
import sd.alena.alenapos.utils.ProgressDialogUtil;
import sd.alena.alenapos.utils.UiState;

public class RegisterFinishActivity extends AppCompatActivity {
    private ActivityRegisterFinishBinding binding;

    private ProgressDialogUtil progressDialog;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegisterFinishBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        LookupsRepository repository =
                new LookupsRepository(this,RetrofitClient.getApiService());
        LookupsViewModelFactory factory =
                new LookupsViewModelFactory(getApplication(), repository);

       LookupsViewModel viewModel =
                new ViewModelProvider(this, factory).get(LookupsViewModel.class);

       progressDialog = new ProgressDialogUtil(this);
        // ✅ SINGLE OBSERVER
        viewModel.getUiState().observe(this, state -> {

            if (state.status == UiState.Status.LOADING) {
                binding.btnRegister.setEnabled(false);
            }
            else if (state.status == UiState.Status.ERROR) {
                progressDialog.dismiss();
                Snackbar.make(findViewById(android.R.id.content),
                                state.message,
                                Snackbar.LENGTH_SHORT)
                        .show();

            }
            else if (state.status == UiState.Status.SUCCESS) {
                Intent intent = new Intent(RegisterFinishActivity.this, LoginActivity.class);
                Snackbar.make(findViewById(android.R.id.content),
                                "Registration Completed Successfully.",
                                Snackbar.LENGTH_SHORT)
                        .show();
                startActivity(intent);
                finish();
                progressDialog.dismiss();

            }
        });


        binding.btnRegister.setOnClickListener(v -> {

            if (!binding.etpassword.toString().isEmpty()  && !binding.etRepeatPassword.toString().isEmpty()) {
                if(binding.etpassword.getText().toString().equals(binding.etRepeatPassword.getText().toString())){
                    progressDialog.show();
                    UsersDBViewModel users_db_vm =
                            new ViewModelProvider(this).get(UsersDBViewModel.class);
                    UsersEntity e = new UsersEntity();
                    e.userName = "admin";
                    e.userPass = binding.etpassword.getText().toString();
                    e.publicUserId = 0;
                    e.Permissions="111111";
                    e.LastLogin= DateUtils.getCurrentDateTime();
                    e.Suspended=0;
                    e.sync=0;
                    users_db_vm.save(e);
                    SharedPrefManager.getInstance().saveBoolean(PrefKeys.IS_REGISTERED, true);
                    String terminalId = SharedPrefManager.getInstance().getString(PrefKeys.TERMINAL_ID,"");
                    viewModel.lookups(terminalId);


                }else{
                    Snackbar.make(findViewById(android.R.id.content),
                                    "Passwords do not match",
                                    Snackbar.LENGTH_SHORT)
                            .show();
                      }

            }else{
                Snackbar.make(findViewById(android.R.id.content),
                                "Please fill all fields",
                                Snackbar.LENGTH_SHORT)
                        .show();
              //  Toast.makeText(this, "Please fill all fields", Toast.LENGTH_LONG).show();

            }
        });

    }
}
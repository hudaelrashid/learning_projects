/**
 * Register Continue Activity
 *
 * This activity handles the second step of the Alena POS device registration
 * process after the initial merchant and terminal validation.
 *
 * Responsibilities:
 * - Collect the activation code entered by the user.
 * - Complete device registration with the backend service.
 * - Receive merchant, terminal, and account information.
 * - Parse account details returned from the registration API.
 * - Save merchant account information into the local database.
 * - Store terminal and merchant configuration in shared preferences.
 * - Navigate to the registration completion screen.
 * - Display registration loading and error states.
 *
 * Registration Flow:
 * 1. RegisterActivity validates merchant and terminal information.
 * 2. Activation code is entered by the user.
 * 3. Registration data is submitted to the backend.
 * 4. Account information is retrieved.
 * 5. Merchant account details are stored locally.
 * 6. Registration process continues to RegisterFinishActivity.
 *
 * Architecture:
 * - MVVM pattern.
 * - Repository pattern for API communication.
 * - LiveData for observing registration status.
 *
 * Data Storage:
 * - Room database for merchant account information.
 * - SharedPreferences for terminal configuration.
 */
package sd.alena.alenapos.ui.register;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.snackbar.Snackbar;
import com.google.gson.Gson;

import java.util.List;

import sd.alena.alenapos.data.local.entity.AccountEntity;
import sd.alena.alenapos.data.local.shared.PrefKeys;
import sd.alena.alenapos.data.local.shared.SharedPrefManager;
import sd.alena.alenapos.data.model.register.AccountInfo;
import sd.alena.alenapos.data.remote.RetrofitClient;
import sd.alena.alenapos.data.repository.RegisterRepository;
import sd.alena.alenapos.databinding.ActivityRegisterContinueBinding;

import sd.alena.alenapos.ui.account.AccountDBViewModel;
import sd.alena.alenapos.ui.login.LoginActivity;
import sd.alena.alenapos.utils.DateUtils;
import sd.alena.alenapos.utils.ProgressDialogUtil;
import sd.alena.alenapos.utils.UiState;


public class RegisterContinueActivity extends AppCompatActivity {
    private ActivityRegisterContinueBinding binding;
    Intent intent;
    private RegisterDataViewModel viewModel;
    private ProgressDialogUtil progressDialog;
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        binding = ActivityRegisterContinueBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        super.onCreate(savedInstanceState);

        progressDialog = new ProgressDialogUtil(this);

        if (getIntent() != null) {

            String merchantId = getIntent().getStringExtra("MerchantID");
            String terminalId = getIntent().getStringExtra("TerminalID");
            String phoneNo = getIntent().getStringExtra("PhoneNo");
            String deviceSerial = getIntent().getStringExtra("DeviceSerial");
            String deviceToken = getIntent().getStringExtra("DeviceToken");
            String activationCode = binding.etActivationCode.getText().toString();

            RegisterRepository repository = new RegisterRepository(RetrofitClient.getApiService());

            viewModel = new ViewModelProvider(this, new RegisterDataViewModelFactory(getApplication(), repository)
            ).get(RegisterDataViewModel.class);


            // ✅ SINGLE OBSERVER
            viewModel.getUiState().observe(this, state -> {

                if (state.status == UiState.Status.LOADING) {
                    progressDialog.show();
                    binding.btnNext.setEnabled(false);

                } else if (state.status == UiState.Status.ERROR) {
                    progressDialog.dismiss();
                    binding.btnNext.setEnabled(true);
                    Snackbar.make(findViewById(android.R.id.content),
                                    state.message,
                                    Snackbar.LENGTH_SHORT)
                            .show();

                } else if (state.status == UiState.Status.SUCCESS) {
                    Gson gson = new Gson();
                    AccountInfo accountInfo = gson.fromJson(
                            state.data.getAccountInfo(),
                            AccountInfo.class
                    );
                    // SAVE DATA IN THE DATABASE
                    AccountDBViewModel account_db_vm =
                            new ViewModelProvider(this).get(AccountDBViewModel.class);
                    AccountEntity e = new AccountEntity();
                    e.merchantId = merchantId;
                    e.merchantName = state.data.getMerchantName();
                    e.terminalId = terminalId;
                    e.terminalName = state.data.getTerminalName();
                    e.merchantCity = state.data.getMerchantCity();
                    e.terminalNameAR = state.data.getTerminalNameAR();
                    e.merchantNameAR = state.data.getMerchantNameAR();
                    e.serviceId = state.data.getServiceID();
                    e.categoryCode = state.data.getCategoryCode();
                    e.bankId = state.data.getBankID();
                    e.activationId = state.data.getActivationID();
                    e.activationDate = DateUtils.getCurrentDateTime();
                    e.lastSync = System.currentTimeMillis();
                    e.accNo = accountInfo.getMainAccAccNo();
                    e.bankCode = accountInfo.getMainAccBankCode();
                    e.branchCode = accountInfo.getMainAccBranchCode();
                    e.bban = accountInfo.getMainAccBBAN();
                    // SAVE DATA IN THE DATABASE
                    account_db_vm.save(e);
                    SharedPrefManager.getInstance().saveString(PrefKeys.TERMINAL_ID,terminalId);
                    SharedPrefManager.getInstance().saveString(PrefKeys.MERCHANT_ID,merchantId);
                    SharedPrefManager.getInstance().saveString(PrefKeys.TERMINAL_NAME,state.data.getTerminalName());
                    SharedPrefManager.getInstance().saveString(PrefKeys.MERCHANT_NAME,state.data.getMerchantName());
                    Log.i("ALENA_POS", "Account saved in the database");
                    Intent intent = new Intent(
                            RegisterContinueActivity.this,
                            RegisterFinishActivity.class
                    );
                    startActivity(intent);
                    finish();
                    progressDialog.dismiss();
                }
            });

            binding.btnNext.setOnClickListener(v -> {

                if (!binding.etActivationCode.getText().toString().isEmpty()) {
                    viewModel.registerData(phoneNo,
                            merchantId,
                            terminalId,
                            deviceSerial,
                            deviceToken,activationCode);
                } else {
                    binding.etActivationCode.setError("Please enter activation code");
                }

            });

        }

    }
}
/**
 * Register Activity
 *
 * This activity handles the initial registration process for Alena POS devices.
 *
 * Responsibilities:
 * - Collect merchant and terminal registration information.
 * - Validate user acceptance of Terms and Conditions.
 * - Trigger device registration through the backend API.
 * - Observe registration status using MVVM architecture.
 * - Display loading, success, and error states.
 * - Retrieve Firebase Cloud Messaging (FCM) device token.
 * - Pass registration information to the registration completion screen.
 *
 * Registration Flow:
 * 1. User enters merchant information.
 * 2. User accepts Terms and Conditions.
 * 3. Registration request is sent to the backend.
 * 4. Registration status is observed through RegisterViewModel.
 * 5. On success, device setup continues in RegisterContinueActivity.
 *
 * Architecture:
 * - MVVM pattern.
 * - Repository pattern for API communication.
 * - LiveData for UI state observation.
 *
 * External Services:
 * - REST API through Retrofit.
 * - Firebase Cloud Messaging for device token generation.
 */

package sd.alena.alenapos.ui.register;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.messaging.FirebaseMessaging;

import sd.alena.alenapos.data.remote.RetrofitClient;
import sd.alena.alenapos.data.repository.RegisterRepository;
import sd.alena.alenapos.databinding.ActivityRegisterBinding;
import sd.alena.alenapos.utils.ProgressDialogUtil;
import sd.alena.alenapos.utils.UiState;

public class RegisterActivity extends AppCompatActivity {

    private ActivityRegisterBinding binding;
    private RegisterViewModel viewModel;
    private ProgressDialogUtil progressDialog;
    String token;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Enable fullscreen layout (behind system bars)
       // EdgeToEdge.enable(this);
      // WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        //getWindow().setStatusBarColor(Color.TRANSPARENT);
        binding = ActivityRegisterBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        progressDialog = new ProgressDialogUtil(this);

        RegisterRepository repository =
                new RegisterRepository(RetrofitClient.getApiService());

        viewModel = new ViewModelProvider(
                this,
                new RegisterViewModelFactory(getApplication(), repository)
        ).get(RegisterViewModel.class);

        // ✅ SINGLE OBSERVER
        viewModel.getUiState().observe(this, state -> {

            if (state.status == UiState.Status.LOADING) {
                progressDialog.show();
                binding.btnNext.setEnabled(false);

            }

            else if (state.status == UiState.Status.ERROR) {
                progressDialog.dismiss();
                binding.btnNext.setEnabled(true);
                Snackbar.make(findViewById(android.R.id.content),
                                state.message,
                                Snackbar.LENGTH_SHORT)
                        .show();
                //Toast.makeText(this, state.message, Toast.LENGTH_LONG).show();
            }

            else if (state.status == UiState.Status.SUCCESS) {

                Intent intent = new Intent(
                        RegisterActivity.this,
                        RegisterContinueActivity.class
                );
                intent.putExtra("MerchantID",
                        binding.etMerchantID.getText().toString());
                intent.putExtra("TerminalID",
                        binding.etTerminalID.getText().toString());
                intent.putExtra("PhoneNo",
                        binding.etPhone.getText().toString());
                intent.putExtra("DeviceSerial",
                       "12345678901234567890");
                intent.putExtra("DeviceToken", token);
                startActivity(intent);
                finish();
                progressDialog.dismiss();

            }
        });

        binding.btnNext.setOnClickListener(v -> {
                    if (binding.checkTerms.isChecked()) {
                        viewModel.register(
                                binding.etPhone.getText().toString(),
                                binding.etMerchantID.getText().toString(),
                                binding.etTerminalID.getText().toString(),
                                "12345678901234567890"
                        );
                    }else {
                        Snackbar.make(findViewById(android.R.id.content),
                                        "Please accept the Terms and Conditions",
                                        Snackbar.LENGTH_SHORT)
                                .show();

                    }
                }

        );

        FirebaseMessaging.getInstance().getToken()
                .addOnCompleteListener(task -> {

                    if (!task.isSuccessful()) {
                        Log.e("FCM", "Token failed", task.getException());
                        return;
                    }

                    token = task.getResult();
                    Log.d("FCM_TOKEN", token);
                });
    }
}

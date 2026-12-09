/**
 * Pay Types Activity
 *
 * This activity displays the available payment methods and manages
 * the transition to the selected payment processing flow.
 *
 * Responsibilities:
 * - Display supported payment options.
 * - Receive and pass transaction amount between payment screens.
 * - Navigate to cash payment processing.
 * - Navigate to card payment processing.
 * - Navigate to QR code payment processing.
 * - Initialize Sunmi Pay SDK connection when required.
 * - Handle back navigation to the cashier screen.
 * - Reset QR scan activity state when opened.
 *
 * Supported Payment Methods:
 * - Cash Payment
 * - Card Payment
 * - QR Code Payment
 *
 * Payment Flow:
 * Cashier Screen
 *        |
 *        v
 * Pay Types Screen
 *        |
 *        +--> Cash Payment
 *        |
 *        +--> Card Payment
 *        |
 *        +--> QR Payment
 */
package sd.alena.alenapos.ui.payment;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import sd.alena.alenapos.AlenaPosApplication;
import sd.alena.alenapos.R;
import sd.alena.alenapos.data.local.shared.PrefKeys;
import sd.alena.alenapos.data.local.shared.SharedPrefManager;
import sd.alena.alenapos.databinding.ActivityCashBinding;
import sd.alena.alenapos.databinding.ActivityPayTypesBinding;
import sd.alena.alenapos.ui.main.MainActivity;

public class PayTypesActivity extends AppCompatActivity {
    private ActivityPayTypesBinding binding;
    double amount;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityPayTypesBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        SharedPrefManager.getInstance().saveBoolean(PrefKeys.IS_SCAN_QR_ACTIVITY_OPENED, false);
        backPressedDispatcher();
        amount= getIntent().getDoubleExtra("amount",0);
        binding.btnCash.setOnClickListener(v ->
                onCash(amount));
        binding.btnCard.setOnClickListener(v ->
                onCard(amount));
        binding.btnScan.setOnClickListener(v ->
                onScan(amount));
        binding.btnBack.setOnClickListener(v ->
                onBack());
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (!AlenaPosApplication.app.isConnectPaySDK()) {
            AlenaPosApplication.app.bindPaySDKService();
        }
    }
    private void onBack() {
        Intent intent = new Intent(
                this,
                MainActivity.class
        );
        intent.putExtra("amount", amount);
        startActivity(intent);
        finish();
    }

    private void onScan(double amount) {
        Intent intent = new Intent(
                this,
                ScanQRActivity.class
        );
        intent.putExtra("amount", amount);
        startActivity(intent);
        finish();
    }

    private void onCard(double amount) {
        Intent intent = new Intent(
                this,
                CardActivity.class
        );
        intent.putExtra("amount", amount);
        startActivity(intent);
    }

    private void onCash(double amount) {
        Intent intent = new Intent(
                this,
                CashActivity.class
        );
        intent.putExtra("amount", amount);
        startActivity(intent);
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

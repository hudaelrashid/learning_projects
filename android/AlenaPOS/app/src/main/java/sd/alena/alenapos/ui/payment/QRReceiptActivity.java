/**
 * QR Receipt Activity
 *
 * This activity displays the receipt information generated after a successful
 * QR payment transaction.
 *
 * Responsibilities:
 * - Retrieve completed QR payment invoice details from the local database.
 * - Display invoice information to the user.
 * - Show merchant and terminal details.
 * - Display transaction amount and date/time.
 * - Handle navigation back to the previous screen.
 * - Reset QR scan activity state when opened.
 *
 * Payment Flow:
 * 1. QR payment transaction is completed.
 * 2. Invoice number is passed to this activity.
 * 3. Invoice details are loaded from the local database.
 * 4. Receipt information is displayed.
 *
 * Data Source:
 * - Local Room database through InvoicesDBViewModel.
 *
 * Supported Payment Method:
 * - QR Code Payment.
 */
package sd.alena.alenapos.ui.payment;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProvider;

import sd.alena.alenapos.R;
import sd.alena.alenapos.data.local.entity.InvoicesEntity;
import sd.alena.alenapos.data.local.shared.PrefKeys;
import sd.alena.alenapos.data.local.shared.SharedPrefManager;
import sd.alena.alenapos.databinding.ActivityCashReceiptBinding;
import sd.alena.alenapos.databinding.ActivityQrreceiptBinding;
import sd.alena.alenapos.ui.main.MainActivity;
import sd.alena.alenapos.utils.DateUtils;
import sd.alena.alenapos.utils.InvoiceGenerator;

public class QRReceiptActivity extends AppCompatActivity {
    private ActivityQrreceiptBinding binding;

    private String invoiceNo;
    private String currentDateTime;
    private double amount;
    private String terminalId;
    private String merchantId;
    private String merchantName;
    private String terminalName;
    private String fees;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityQrreceiptBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        SharedPrefManager.getInstance().saveBoolean(PrefKeys.IS_SCAN_QR_ACTIVITY_OPENED, false);
        backPressedDispatcher();
        terminalId = SharedPrefManager.getInstance().getString(PrefKeys.TERMINAL_ID, "");
        currentDateTime = DateUtils.getCurrentDateTime();
        merchantId = SharedPrefManager.getInstance().getString(PrefKeys.MERCHANT_ID, "");
        merchantName = SharedPrefManager.getInstance().getString(PrefKeys.MERCHANT_NAME, "");
        terminalName = SharedPrefManager.getInstance().getString(PrefKeys.TERMINAL_NAME, "");
        invoiceNo = getIntent().getStringExtra("invoiceNo");
        InvoicesDBViewModel invoicesDbVm =
                new ViewModelProvider(this)
                        .get(InvoicesDBViewModel.class);

        invoicesDbVm.getInvoiceByInvoiceNo(invoiceNo)
                .observe(this, invoice -> {

                    if (invoice != null) {

                        // USE DATA
                        binding.tvInvoiceNo.setText(invoice.InvoiceNo);
                        binding.tvMerchantId.setText(merchantId);
                        binding.tvTerminalId.setText(terminalId);
                        binding.tvMerchantName.setText(merchantName);
                        binding.tvBranch.setText(terminalName);
                        binding.tvAmount.setText(String.valueOf(invoice.Amount) + " SDG");
                        binding.tvDateTime.setText(currentDateTime);


                    }
                });
        binding.btnBack.setOnClickListener(v -> onBack());
    }

    private void ShowReceipt() {
        binding.tvInvoiceNo.setText(invoiceNo);
        binding.tvMerchantId.setText(SharedPrefManager.getInstance().getString(PrefKeys.MERCHANT_ID, ""));
        binding.tvTerminalId.setText(SharedPrefManager.getInstance().getString(PrefKeys.TERMINAL_ID, ""));
        binding.tvMerchantName.setText(SharedPrefManager.getInstance().getString(PrefKeys.MERCHANT_NAME, ""));
        binding.tvBranch.setText(SharedPrefManager.getInstance().getString(PrefKeys.TERMINAL_NAME, ""));
        binding.tvAmount.setText(String.valueOf(amount)+ " SDG");
        binding.tvDateTime.setText(DateUtils.getCurrentDateTime());
    }


    private void onBack() {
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
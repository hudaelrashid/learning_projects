/**
 * Scan QR Activity
 *
 * This activity generates a payment QR code for QR-based transactions.
 *
 * Responsibilities:
 * - Receive payment amount from the cashier flow.
 * - Generate a unique invoice number for the transaction.
 * - Retrieve merchant account information from the local database.
 * - Calculate applicable transaction fees.
 * - Build an EMV-compatible QR payload.
 * - Generate and display the QR code on the POS screen.
 * - Save the QR payment invoice locally.
 * - Handle navigation back to the main cashier screen.
 * - Update QR scanning activity state.
 *
 * Payment Flow:
 * 1. Cashier enters the transaction amount.
 * 2. Payment type QR is selected.
 * 3. Merchant account information is loaded.
 * 4. Transaction fees are calculated.
 * 5. QR payload is generated.
 * 6. QR code is displayed for customer scanning.
 * 7. Invoice information is stored locally.
 *
 * Data Sources:
 * - Room database for merchant account and fee configuration.
 * - Shared preferences for terminal and user information.
 *
 * Supported Features:
 * - EMV QR code generation.
 * - UTF-8 character support.
 * - Arabic merchant information support.
 * - Local invoice storage.
 */
package sd.alena.alenapos.ui.payment;

import android.content.Intent;
import android.graphics.Bitmap;
import android.icu.text.SimpleDateFormat;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.journeyapps.barcodescanner.BarcodeEncoder;

import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import sd.alena.alenapos.data.local.entity.InvoicesEntity;
import sd.alena.alenapos.data.local.shared.PrefKeys;
import sd.alena.alenapos.data.local.shared.SharedPrefManager;
import sd.alena.alenapos.databinding.ActivityScanQrBinding;
import sd.alena.alenapos.ui.account.AccountDBViewModel;
import sd.alena.alenapos.ui.main.MainActivity;
import sd.alena.alenapos.utils.DateUtils;
import sd.alena.alenapos.utils.FeeCalculator;
import sd.alena.alenapos.utils.InvoiceGenerator;
import sd.alena.alenapos.utils.QRTLVUtil;

public class ScanQRActivity extends AppCompatActivity {
    private ActivityScanQrBinding binding;
    String invoiceNo;
    String currentDateTime;

    String currentDate;
    double amount;
    String terminalId;
    double fee;
    private FeesDBViewModel feesViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityScanQrBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        SharedPrefManager.getInstance().saveBoolean(PrefKeys.IS_SCAN_QR_ACTIVITY_OPENED, true);
        feesViewModel = new ViewModelProvider(this).get(FeesDBViewModel.class);
        binding.btnBack.setOnClickListener(v -> onBack());
        // Receive values from Intent
        Intent i = getIntent();
        amount= getIntent().getDoubleExtra("amount",0);
        terminalId = SharedPrefManager.getInstance().getString(PrefKeys.TERMINAL_ID,"");
        String timestamp = new SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault()).format(new Date());
        AccountDBViewModel account_db_vm = new ViewModelProvider(this).get(AccountDBViewModel.class);
        invoiceNo = InvoiceGenerator.generateInvoiceNo(this, terminalId);
        currentDateTime = DateUtils.getCurrentDateTime();
        currentDate = DateUtils.getCurrentDate();
        Log.i("ALENA_POS", "Scan QR Invoice No: " + invoiceNo);
        feesViewModel.getFees().observe(this, feesList -> {
            Log.i("ALENA_POS", "amount to cal fee: " + amount);
            fee = FeeCalculator.calculateFee(amount, feesList);
            Log.i("ALENA_POS", "Fee: " + fee);
            Log.i("ALENA_POS", "Fee: " + fee);
        });
        // Get account from database
        account_db_vm.getAccountByTerminalId(terminalId).observe(this, account -> {
                    if (account == null) {
                        // No account saved yet
                        Log.i("ALENA_POS", "No account saved yet");
                        return;
                    }
                    // Build QR from your earlier QR builder method
                    String qrPayload = QRTLVUtil.buildAlenaQR(
                            account.accNo, account.bankCode, account.branchCode, account.bban,
                            "5451", QRTLVUtil.formatAmount(amount), String.valueOf(fee),
                            account.merchantName, account.merchantNameAR,
                            account.serviceId, invoiceNo,
                            account.merchantId, terminalId, account.terminalName, account.terminalNameAR, account.merchantCity,
                            timestamp);

                    generateQR(qrPayload);
                    binding.txtAmount.setText(QRTLVUtil.formatAmount(amount) +" SDG");
                    SaveQRInvoice(invoiceNo, amount, fee);
                    Log.i("ALENA_POS", "Scan QR Invoice saved in the database" + invoiceNo);

                });
    }

    private void SaveQRInvoice(String invoiceNo, double amount, double fee) {

        // SAVE DATA IN THE DATABASE
        InvoicesDBViewModel invoices_db_vm = new ViewModelProvider(this).get(InvoicesDBViewModel.class);
        InvoicesEntity e = new InvoicesEntity();
        e.InvoiceNo = invoiceNo;
        e.PublicInvoiceID = 0;
        e.InvoiceDate = currentDate;
        e.InvoiceType = 0;
        e.ValueOfFee =fee;
        e.Amount = amount;
        e.PayType = 1;
        e.Paid = 0;
        e.OrgID = "";
        e.ServiceIID = "";
        e.CustomerNo = "";
        e.CustomerName = "";
        e.AddedInfo = "";
        e.BankID = "";
        e.VoucherNo = "";
        e.Sequence = "1";
        e.UserID = SharedPrefManager.getInstance().getLong(PrefKeys.USER_ID, 0);
        e.Canceled = 0;
        e.sync = "0";
        invoices_db_vm.saveInvoice(e);
        Log.i("ALENA_POS", "Scan QR Invoice saved in the database");



    }

    private void generateQR(String data) {
        try {
            Map<EncodeHintType, Object> hints = new HashMap<>();
            hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");  // Important for Arabic
            BarcodeEncoder encoder = new BarcodeEncoder();
            BitMatrix bitMatrix = new com.google.zxing.qrcode.QRCodeWriter()
                    .encode(data, BarcodeFormat.QR_CODE, 800, 800, hints);
            Bitmap bitmap = encoder.createBitmap(bitMatrix);
            binding.qrImage.setImageBitmap(bitmap);
        } catch (WriterException e) {
            e.printStackTrace();
        }
    }

    private void onBack() {
       Intent intent = new Intent(
                this,
                MainActivity.class
        );
        startActivity(intent);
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
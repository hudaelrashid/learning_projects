/**
 * Purchase Confirm Activity
 *
 * This activity handles the confirmation step of card payment transactions
 * before completing the purchase process.
 *
 * Responsibilities:
 * - Display card payment details before transaction completion.
 * - Receive card information from the card reading process.
 * - Mask card number information for security.
 * - Display merchant and terminal information.
 * - Print purchase receipts using the Sunmi printer.
 * - Save completed card payment transactions into the local database.
 * - Handle navigation back to the main cashier screen.
 * - Reset QR scan activity state when opened.
 *
 * Payment Flow:
 * 1. Card is read from Sunmi card reader.
 * 2. Card details are displayed for confirmation.
 * 3. Cashier confirms the transaction.
 * 4. Receipt is printed.
 * 5. Invoice data is stored locally.
 *
 * Security:
 * - Card number is masked before displaying or printing.
 * - Sensitive card information should not be logged or stored.
 *
 * Supported Hardware:
 * - Sunmi POS card reader.
 * - Sunmi POS printer.
 */
package sd.alena.alenapos.ui.payment;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import sd.alena.alenapos.R;
import sd.alena.alenapos.data.local.entity.InvoicesEntity;
import sd.alena.alenapos.data.local.shared.PrefKeys;
import sd.alena.alenapos.data.local.shared.SharedPrefManager;
import sd.alena.alenapos.databinding.ActivityManualReceiptsBinding;
import sd.alena.alenapos.databinding.ActivityPurchaseConfirmBinding;
import sd.alena.alenapos.printer.PrintCashData;
import sd.alena.alenapos.printer.PrintPurchaseDate;
import sd.alena.alenapos.printer.ReceiptPrinter;
import sd.alena.alenapos.printer.SunmiPrinterManager;
import sd.alena.alenapos.ui.main.MainActivity;
import sd.alena.alenapos.utils.DateUtils;
import sd.alena.alenapos.utils.InvoiceGenerator;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;


public class PurchaseConfirmActivity extends AppCompatActivity {
    ActivityPurchaseConfirmBinding binding;
    private TextView tvCardHolder, tvCardNo, tvExpiry, tvAmount, tvDate, tvTerminalId, tvMerchantId, tvMerchantName, tvTerminalName;
    private Button btnConfirm;

    private String cardNo;
    private String holder;
    private String expiry;
    private String amount;
    private String date;

    private String currentDate;
    private String currentTime;
    private String  currentDateTime;
    private String terminalId;
    private String merchantId;
    private String merchantName;
    private String terminalName;
    private String invoiceNo;
    String masked;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityPurchaseConfirmBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        SharedPrefManager.getInstance().saveBoolean(PrefKeys.IS_SCAN_QR_ACTIVITY_OPENED, false);
        backPressedDispatcher();
        binding.btnBack.setOnClickListener(v -> {
            onBack();
        });
        currentDate = DateUtils.getCurrentDate();
        currentTime = DateUtils.getCurrentTime();
        currentDateTime = DateUtils.getCurrentDateTime();
        terminalId = SharedPrefManager.getInstance().getString(PrefKeys.TERMINAL_ID, "");
        merchantId = SharedPrefManager.getInstance().getString(PrefKeys.MERCHANT_ID, "");
        merchantName = SharedPrefManager.getInstance().getString(PrefKeys.MERCHANT_NAME, "");
        terminalName = SharedPrefManager.getInstance().getString(PrefKeys.TERMINAL_NAME, "");
        invoiceNo =InvoiceGenerator.generateInvoiceNo(this, terminalId);
        initViews();
        readIntentData();
        fillData();
        setupActions();

    }

    private void initViews() {
        tvDate = findViewById(R.id.tvDate);
        tvTerminalId = findViewById(R.id.tvTerminalId);
        tvMerchantId = findViewById(R.id.tvMerchantId);

        tvCardHolder = findViewById(R.id.tvCardHolder);
        tvCardNo = findViewById(R.id.tvCardNo);
        tvExpiry = findViewById(R.id.tvExpiry);
        tvAmount = findViewById(R.id.tvAmount);
        btnConfirm = findViewById(R.id.btnConfirm);
    }

    private void readIntentData() {
        Intent intent = getIntent();
        cardNo = intent.getStringExtra("cardNo");
        holder = intent.getStringExtra("holder");
        expiry = intent.getStringExtra("expiry");
        amount = intent.getStringExtra("amount");
        date = intent.getStringExtra("date");
    }

    private void fillData() {

        if (holder == null || holder.isEmpty()) {
            holder = "CARD HOLDER";
        }
        tvTerminalId.setText(terminalId);
        tvMerchantId.setText(merchantId);

        tvCardHolder.setText(holder);
        tvExpiry.setText(expiry);
        tvAmount.setText(amount);
        tvDate.setText(currentDate + " " + currentTime);


        // Mask PAN **** **** **** 1234
        if (cardNo != null && cardNo.length() >= 4) {
            masked =
                    cardNo.substring(0, 2) +"** **** **** " + cardNo.substring(cardNo.length() - 4);
            tvCardNo.setText(masked);
        } else {
            tvCardNo.setText("**** **** **** ****");
        }
    }

    private void setupActions() {

        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

               onPrintPurchaseReceipt( merchantName, terminalName,  merchantId,
                         terminalId, currentTime,
                        currentDate, masked,holder,
                        expiry, amount, "1","1", "1");

                SaveCardInvoice(invoiceNo, Double.parseDouble(amount), 0);
                finish(); // Continue forward only
            }
        });
    }

    public void onPrintPurchaseReceipt(String merchantName, String terminalName, String merchantId,
                                   String terminalId, String time,
                                   String date, String cardNo, String holder,
                                   String expiry, String amount, String ReceiptNo,String ReferenceNo, String authCode) {

        PrintPurchaseDate data = new PrintPurchaseDate(merchantName, terminalName, merchantId,
                terminalId, time,
                date, cardNo,  holder,
                expiry, amount, ReceiptNo,ReferenceNo,authCode);
        SunmiPrinterManager.connect(this, printer ->
                ReceiptPrinter.printPurchaseReceipt(this, printer, data)
        );
    }
    private void SaveCardInvoice(String invoiceNo, double amount, double fee) {

        // SAVE DATA IN THE DATABASE
        InvoicesDBViewModel invoices_db_vm = new ViewModelProvider(this).get(InvoicesDBViewModel.class);
        InvoicesEntity e = new InvoicesEntity();
        e.InvoiceNo = invoiceNo;
        e.PublicInvoiceID = 0;
        e.InvoiceDate = currentDate;
        e.InvoiceType = 0;
        e.ValueOfFee =fee;
        e.Amount = amount;
        e.PayType = 2;
        e.Paid = 1;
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
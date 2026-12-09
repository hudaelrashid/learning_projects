/**
 * Cash Receipt Activity
 *
 * This activity displays and manages the receipt generated after a successful
 * cash payment transaction.
 *
 * Responsibilities:
 * - Generate a unique invoice number.
 * - Save cash payment transaction details into the local database.
 * - Display receipt information to the cashier.
 * - Print cash receipts using the Sunmi POS printer.
 * - Handle navigation back to the main cashier screen.
 * - Reset QR scan activity state when opened.
 *
 * Payment Flow:
 * 1. Receive completed cash payment amount.
 * 2. Generate invoice information.
 * 3. Save transaction data locally.
 * 4. Display receipt details.
 * 5. Print receipt through Sunmi printer.
 *
 * Supported Hardware:
 * - Sunmi POS printer
 */
package sd.alena.alenapos.ui.payment;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.sunmi.peripheral.printer.SunmiPrinterService;

import sd.alena.alenapos.data.local.entity.InvoicesEntity;
import sd.alena.alenapos.data.local.shared.PrefKeys;
import sd.alena.alenapos.data.local.shared.SharedPrefManager;
import sd.alena.alenapos.databinding.ActivityCashReceiptBinding;
import sd.alena.alenapos.printer.PrintCashData;
import sd.alena.alenapos.printer.ReceiptPrinter;
import sd.alena.alenapos.printer.SunmiPrinterManager;
import sd.alena.alenapos.ui.main.MainActivity;
import sd.alena.alenapos.utils.DateUtils;
import sd.alena.alenapos.utils.InvoiceGenerator;

public class CashReceiptActivity extends AppCompatActivity {
    private ActivityCashReceiptBinding binding;
    private InvoicesDBViewModel invoices_db_vm;
    private String invoiceNo;
    private String currentDateTime;

    private String currentDate;
    private double amount;
    private String terminalId;
    private String merchantId;
    private String merchantName;
    private String terminalName;
    private String fees;
    public SunmiPrinterService sunmiPrinter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCashReceiptBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        SharedPrefManager.getInstance().saveBoolean(PrefKeys.IS_SCAN_QR_ACTIVITY_OPENED, false);
        backPressedDispatcher();
        terminalId = SharedPrefManager.getInstance().getString(PrefKeys.TERMINAL_ID, "");
        invoiceNo =InvoiceGenerator.generateInvoiceNo(this, terminalId);
        currentDateTime = DateUtils.getCurrentDateTime();
        currentDate = DateUtils.getCurrentDate();
        merchantId = SharedPrefManager.getInstance().getString(PrefKeys.MERCHANT_ID, "");
        merchantName = SharedPrefManager.getInstance().getString(PrefKeys.MERCHANT_NAME, "");
        terminalName = SharedPrefManager.getInstance().getString(PrefKeys.TERMINAL_NAME, "");
        fees = "0.0";
        amount= getIntent().getDoubleExtra("amount",0);
        binding.btnBack.setOnClickListener(v ->
                onBack());
        SaveCashInvoice();
        binding.btnPrint.setOnClickListener(v -> {
            onPrintCashReceipt(merchantName, terminalName,
                    currentDateTime, merchantId, terminalId,
                    invoiceNo, String.valueOf(amount));
        });

    }
    private void onBack() {
       Intent intent = new Intent(
                this,
                MainActivity.class
        );
        startActivity(intent);
        finish();
    }
    private void SaveCashInvoice() {

        // SAVE DATA IN THE DATABASE
        invoices_db_vm = new ViewModelProvider(this).get(InvoicesDBViewModel.class);
        InvoicesEntity e = new InvoicesEntity();
        e.InvoiceNo = invoiceNo;
        e.PublicInvoiceID = 0;
        e.ValueOfFee = 0;
        e.InvoiceDate = currentDate;
        e.InvoiceType = 0;
        e.Amount = amount;
        e.PayType = 3;
        e.Paid = 1;
        e.OrgID = "N/A";
        e.ServiceIID = "N/A";
        e.CustomerNo = "N/A";
        e.CustomerName = "N/A";
        e.AddedInfo = "N/A";
        e.BankID = "N/A";
        e.VoucherNo = e.InvoiceNo;
        e.Sequence = "1";
        e.UserID = SharedPrefManager.getInstance().getLong(PrefKeys.USER_ID, 0);
        e.Canceled = 0;
        e.sync = "0";
        invoices_db_vm.saveInvoice(e);
        Log.i("ALENA_POS", "CASH Invoice saved in the database");
        binding.tvInvoiceNo.setText(invoiceNo);
        binding.tvMerchantId.setText(SharedPrefManager.getInstance().getString(PrefKeys.MERCHANT_ID, ""));
        binding.tvTerminalId.setText(SharedPrefManager.getInstance().getString(PrefKeys.TERMINAL_ID, ""));
        binding.tvMerchantName.setText(SharedPrefManager.getInstance().getString(PrefKeys.MERCHANT_NAME, ""));
        binding.tvBranch.setText(SharedPrefManager.getInstance().getString(PrefKeys.TERMINAL_NAME, ""));
        String amountText = String.valueOf(amount) + " SDG";
        binding.tvAmount.setText(amountText);
        binding.tvDateTime.setText(DateUtils.getCurrentDateTime());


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

    public void onPrintCashReceipt(String merchantName, String terminalName,
                                 String date, String merchantId, String terminalId,
                                 String invoiceNo, String amount) {

        PrintCashData data = new PrintCashData(
                merchantName,
                terminalName,
                date,
                merchantId,
                terminalId,
                invoiceNo,
                amount);
        SunmiPrinterManager.connect(this, printer ->
                ReceiptPrinter.printCashReceipt(this, printer, data)
        );
    }

}
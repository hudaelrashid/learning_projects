/**
 * ManualReceiptsActivity
 *
 * This Activity is responsible for creating and saving manual payment receipts.
 *
 * Purpose:
 * - Allow the user to manually record a received payment.
 * - Capture receipt information including:
 *      - Receipt date
 *      - Bank
 *      - Voucher number
 *      - Amount
 *
 * - Validate entered receipt data before saving.
 * - Display a confirmation dialog before committing the transaction.
 * - Store the manual receipt as an invoice record in the local database.
 *
 * Payment Flow:
 *
 * User enters receipt details
 *              |
 *              v
 * Validate input data
 *              |
 *              v
 * Confirmation dialog
 *              |
 *              v
 * Save invoice in Room Database
 *              |
 *              v
 * Clear form for next receipt
 *
 *
 * Architecture:
 * This class follows the MVVM architecture pattern:
 *
 * View:
 *      ManualReceiptsActivity
 *
 * ViewModel:
 *      InvoicesDBViewModel
 *      ReportFilterDBModel
 *
 * Data Layer:
 *      Room Database / Repository
 *
 * Invoice Information Saved:
 * - Invoice Number
 * - Payment Type (Manual)
 * - Amount
 * - Bank ID
 * - Voucher Number
 * - Receipt Date
 * - User ID
 *
 */
package sd.alena.alenapos.ui.reports;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ArrayAdapter;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.snackbar.Snackbar;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import sd.alena.alenapos.data.local.entity.InvoicesEntity;
import sd.alena.alenapos.data.local.shared.PrefKeys;
import sd.alena.alenapos.data.local.shared.SharedPrefManager;
import sd.alena.alenapos.data.model.report.BankModel;
import sd.alena.alenapos.data.model.report.ReportFilterDBModel;
import sd.alena.alenapos.databinding.ActivityManualReceiptsBinding;
import sd.alena.alenapos.ui.payment.InvoicesDBViewModel;
import sd.alena.alenapos.utils.InvoiceGenerator;

public class ManualReceiptsActivity extends AppCompatActivity {

    private ActivityManualReceiptsBinding binding;

    private ReportFilterDBModel reportVM;
    private InvoicesDBViewModel invoiceVM;

    private String terminalId;
    private String invoiceNo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityManualReceiptsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        reportVM = new ViewModelProvider(this).get(ReportFilterDBModel.class);
        invoiceVM = new ViewModelProvider(this).get(InvoicesDBViewModel.class);
        terminalId = SharedPrefManager.getInstance().getString(PrefKeys.TERMINAL_ID, "");
        invoiceNo = InvoiceGenerator.generateInvoiceNo(this, terminalId);
        initializeViews();

        binding.btnBack.setOnClickListener(v -> finish());
        binding.btnDelete.setOnClickListener(v -> finish());
        binding.btnSave.setOnClickListener(v -> validateAndConfirm());

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                finish();
            }
        });
    }

    private void initializeViews() {
        binding.edtDate.setFocusable(false);
        binding.edtDate.setClickable(true);
        binding.edtDate.setOnClickListener(v -> showDatePicker());
        setupBankSpinner();
    }

    private void showDatePicker() {
        MaterialDatePicker<Long> picker = MaterialDatePicker.Builder.datePicker().setTitleText("Select Receipt Date").build();
        picker.addOnPositiveButtonClickListener(selection -> {
            String date = new SimpleDateFormat(
                            "dd/MM/yyyy",
                            Locale.getDefault())
                            .format(new Date(selection));
            binding.edtDate.setText(date);
        });
        picker.show(getSupportFragmentManager(), "DATE_PICKER");
    }

    private void setupBankSpinner() {
        reportVM.getBanksNameAndId().observe(this, banks -> {
            List<BankModel> bankList = new ArrayList<>();
            if (banks != null) bankList.addAll(banks);
            ArrayAdapter<BankModel> adapter = new ArrayAdapter<>(
                            this,
                            android.R.layout.simple_dropdown_item_1line,
                            bankList);
            binding.spnBank.setAdapter(adapter);
            binding.spnBank.setOnItemClickListener((parent, view, position, id) ->
                            binding.spnBank.setTag(bankList.get(position)));
        });
    }
    private void validateAndConfirm() {
        String receiptDate = binding.edtDate.getText().toString().trim();
        String voucherNo = binding.edtVoucher.getText().toString().trim();
        String amountText = binding.edtAmount.getText().toString().trim();
        BankModel bank = (BankModel) binding.spnBank.getTag();
        if (receiptDate.isEmpty()) {
            Snackbar.make(binding.getRoot(), "Select receipt date", Snackbar.LENGTH_LONG).show();
            return;
        }
        if (bank == null) {
            Snackbar.make(binding.getRoot(), "Select bank", Snackbar.LENGTH_LONG).show();
            return;
        }
        if (voucherNo.isEmpty()) {
            Snackbar.make(binding.getRoot(), "Voucher number required", Snackbar.LENGTH_LONG).show();
            return;
        }
        if (amountText.isEmpty()) {
            Snackbar.make(binding.getRoot(), "Amount required", Snackbar.LENGTH_LONG).show();
            return;
        }
        double amount;
        try {
            amount = Double.parseDouble(amountText);

        } catch (Exception ex) {
            Snackbar.make(binding.getRoot(), "Invalid amount", Snackbar.LENGTH_LONG).show();
            return;
        }
        if (amount <= 0) {
            Snackbar.make(binding.getRoot(), "Amount must be greater than zero", Snackbar.LENGTH_LONG).show();
            return;
        }

        showConfirmationDialog(receiptDate, bank, voucherNo, amount);
    }

    private void showConfirmationDialog(String receiptDate, BankModel bank, String voucherNo, double amount) {
        String message = "Receipt Date : " + receiptDate +
                        "\n\nBank : " + bank.getBankName() +
                        "\n\nVoucher No : " + voucherNo +
                        "\n\nAmount : " + amount;
        new AlertDialog.Builder(this)
                .setTitle("Confirm")
                .setMessage(message)
                .setCancelable(false)
                .setPositiveButton("Yes", (dialog, which) -> {
                    saveManualInvoice(receiptDate, bank, voucherNo, amount);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
    private void saveManualInvoice(String receiptDate, BankModel bank, String voucherNo, double amount) {
        InvoicesEntity invoice = new InvoicesEntity();
        invoice.InvoiceNo = invoiceNo;
        invoice.PublicInvoiceID = 0;
        invoice.InvoiceDate = receiptDate;
        invoice.InvoiceType = 0;
        invoice.ValueOfFee = 0;
        invoice.Amount = amount;
        invoice.PayType = 4; // Manual
        invoice.Paid = 1;
        invoice.OrgID = "";
        invoice.ServiceIID = "";
        invoice.CustomerNo = "";
        invoice.CustomerName = "";
        invoice.AddedInfo = "";
        invoice.BankID = String.valueOf(bank.getBankId());
        invoice.VoucherNo = voucherNo;
        invoice.Sequence = "1";
        invoice.UserID = SharedPrefManager.getInstance().getLong(PrefKeys.USER_ID, 0);
        invoice.Canceled = 0;
        invoice.sync = "0";

        invoiceVM.saveInvoice(invoice);

        Log.d("ManualReceipt", "Invoice saved");

        Snackbar.make(binding.getRoot(), "Manual invoice saved successfully.", Snackbar.LENGTH_LONG).show();

        clearControls();
        invoiceNo = InvoiceGenerator.generateInvoiceNo(this, terminalId);
    }

    private void clearControls() {
        binding.spnBank.setText("", false);
        binding.spnBank.setTag(null);
        binding.edtVoucher.setText("");
        binding.edtAmount.setText("");
        binding.edtDate.setText("");

            // Remove focus from all controls
            getCurrentFocus();
            if (getCurrentFocus() != null) {
                getCurrentFocus().clearFocus();
            }

    }
}
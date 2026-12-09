/**
 * Cash Activity
 *
 * This activity handles cash payment confirmation in the POS payment flow.
 *
 * Responsibilities:
 * - Display cash payment confirmation dialog.
 * - Confirm that the cashier received the entered cash amount.
 * - Navigate to the cash receipt screen after successful confirmation.
 * - Cancel the transaction and return to the previous screen if required.
 * - Reset QR scan activity state when opened.
 *
 * Payment Flow:
 * 1. Receive payment amount from the previous screen.
 * 2. Ask cashier to confirm cash collection.
 * 3. Generate cash receipt after confirmation.
 * 4. Return to the main payment flow.
 */
package sd.alena.alenapos.ui.payment;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.RemoteException;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import sd.alena.alenapos.R;

import sd.alena.alenapos.data.local.shared.PrefKeys;
import sd.alena.alenapos.data.local.shared.SharedPrefManager;
import sd.alena.alenapos.databinding.ActivityCashBinding;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.sunmi.peripheral.printer.InnerPrinterCallback;
import com.sunmi.peripheral.printer.InnerPrinterManager;
import com.sunmi.peripheral.printer.SunmiPrinterService;

public class CashActivity extends AppCompatActivity {
    private ActivityCashBinding binding;
    public SunmiPrinterService sunmiPrinter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCashBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        SharedPrefManager.getInstance().saveBoolean(PrefKeys.IS_SCAN_QR_ACTIVITY_OPENED, false);
        double amount= getIntent().getDoubleExtra("amount",0);

        MaterialAlertDialogBuilder builder =
                new MaterialAlertDialogBuilder(this);

        AlertDialog alertdialog =builder.setTitle("Cash Payment")
                .setMessage("Are you sure you received this amount " + amount + " in CASH?")
                .setPositiveButton("Yes,Complete", (dialog, which) -> {
                    // Complete process
                    Intent intent = new Intent(
                            this,
                            CashReceiptActivity.class
                    );
                    intent.putExtra("amount", amount);
                    startActivity(intent);
                    finish();

                })
                .setNegativeButton("Cancel", (dialog, which) -> {
                    dialog.dismiss();
                    finish();
                }).create();
        alertdialog.setCancelable(false);
        alertdialog.setCanceledOnTouchOutside(false);
        alertdialog.show();


    }

}
/**
 * Card Activity
 *
 * This activity handles card payment processing using Sunmi POS card
 * reader and PIN pad services.
 *
 * Responsibilities:
 * - Initialize and manage Sunmi Pay SDK services.
 * - Read magnetic stripe card information.
 * - Parse card number, expiry date, and card holder name.
 * - Request and validate customer PIN.
 * - Prepare payment confirmation data.
 * - Handle card reader and PIN pad errors.
 * - Manage payment activity navigation and back behavior.
 *
 * Payment Flow:
 * 1. Connect to Sunmi Pay SDK.
 * 2. Start magnetic card reading.
 * 3. Parse card track data.
 * 4. Request customer PIN.
 * 5. Open purchase confirmation screen.
 *
 * Supported Hardware:
 * - Sunmi POS devices
 * - Magnetic card reader
 * - Sunmi PIN pad
 */
package sd.alena.alenapos.ui.payment;

import static com.sunmi.pay.hardware.aidl.AidlConstants.PinBlockFormat.SEC_PIN_BLK_ISO_FMT0;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.sunmi.pay.hardware.aidlv2.AidlErrorCodeV2;
import com.sunmi.pay.hardware.aidlv2.bean.PinPadConfigV2;
import com.sunmi.pay.hardware.aidlv2.pinpad.PinPadListenerV2;

import com.sunmi.pay.hardware.aidl.AidlConstants.CardType;
import com.sunmi.pay.hardware.aidlv2.pinpad.PinPadOptV2;
import com.sunmi.pay.hardware.aidlv2.readcard.CheckCardCallbackV2;
import com.sunmi.pay.hardware.aidlv2.readcard.ReadCardOptV2;

import sd.alena.alenapos.AlenaPosApplication;
import sd.alena.alenapos.R;
import sd.alena.alenapos.data.local.entity.InvoicesEntity;
import sd.alena.alenapos.data.local.shared.PrefKeys;
import sd.alena.alenapos.data.local.shared.SharedPrefManager;
import sd.alena.alenapos.databinding.ActivityCardBinding;
import sd.alena.alenapos.databinding.ActivityPayTypesBinding;
import sd.alena.alenapos.ui.main.MainActivity;
import sd.alena.alenapos.utils.CardTrackParser;
import sd.alena.alenapos.utils.General;
import sd.alena.alenapos.utils.SunmiCardReader;

public class CardActivity extends AppCompatActivity {
    private ActivityCardBinding binding;
    double amount;
    private String mCardNo;
    private PinPadOptV2 mPinPadOptV2;
    private ReadCardOptV2 readCardOptV2;
    private String expiry;
    private String holder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        SharedPrefManager.getInstance().saveBoolean(PrefKeys.IS_SCAN_QR_ACTIVITY_OPENED, false);
        if (!AlenaPosApplication.app.isConnectPaySDK()) {
            AlenaPosApplication.app.bindPaySDKService();
        }
        backPressedDispatcher();
        amount= getIntent().getDoubleExtra("amount",0);
        binding.btnBack.setOnClickListener(v -> onBack());

    }
    @Override
    protected void onResume() {
        super.onResume();
        mPinPadOptV2 = AlenaPosApplication.app.pinPadOptV2;
        readCardOptV2 = AlenaPosApplication.app.readCardOptV2;
        startCardReading();
    }
    private void startCardReading() {
        try {
            if(readCardOptV2 != null)
                 readCardOptV2.checkCard(
                    CardType.MAGNETIC.getValue(),
                    checkCardCallback,
                    60);
                else
                    showStatus("Please use Alena POS");
            } catch (Exception e) {
                showStatus("Card reader error");
                throw new RuntimeException(e);
            }
    }

    private final CheckCardCallbackV2 checkCardCallback = new CheckCardCallbackV2Wrapper() {
         @Override
         public void findMagCard(Bundle bundle) {

             String track1 = bundle.getString("TRACK1");
             String track2 = bundle.getString("TRACK2");
             if (TextUtils.isEmpty(track1)) {
                 showStatus("Please re-swipe card");
                 startCardReading();
                 return;
             }
             if (TextUtils.isEmpty(track2) || !track2.contains("=")) {
                 showStatus("Please re-swipe card");
                 startCardReading();
                 return;
             }
             mCardNo = CardTrackParser.getCardNumber(track2);
             expiry = CardTrackParser.getExpiryDate(track2);
             holder = CardTrackParser.getCardHolderName(track1);
             Log.i("CARD", "Number: " + mCardNo);
             Log.i("CARD", "Expiry: " + expiry);
             Log.i("CARD", "Holder: " + holder);
             runOnUiThread(() -> {
                 binding.tvCard.setText("Enter PIN");
               // initPinPad();
                 showPinDialog();
             });
         }

         @Override
         public void onError(int code, String message) {
             showStatus("Please re-swipe card");
             startCardReading();
         }
    };
    private void initPinPad() {
        try {
            PinPadConfigV2 config = new PinPadConfigV2();
            config.setPinPadType(0);
            config.setPinType(0);
            config.setTimeout(60000);
            config.setPinKeyIndex(12);
            config.setMaxInput(12);
            config.setMinInput(4);
            config.setPinblockFormat(SEC_PIN_BLK_ISO_FMT0);
            byte[] pan =
                    mCardNo.substring(mCardNo.length() - 13, mCardNo.length() - 1)
                            .getBytes("US-ASCII");
            config.setPan(pan);

            mPinPadOptV2.initPinPad(config, pinListener);
        } catch (Exception e) {
            showStatus("PIN error");
            throw new RuntimeException(e);
        }
    }

    private final PinPadListenerV2 pinListener =
            new PinPadListenerV2Wrapper() {
        @Override
        public void onConfirm(int len, byte[] pinBlock) {

            if (pinBlock == null || len < 4) {
                showStatus("Invalid PIN");
                return;
            }

          //  openConfirmActivity();
        }

        @Override
        public void onCancel() {
            showStatus("PIN cancelled");
        }

        @Override
        public void onError(int code) {
            showStatus("PIN error");
        }
    };

   private void openPurchaseConfirmActivity(String pin) {
        Intent intent = new Intent(this, PurchaseConfirmActivity.class);
        intent.putExtra("cardNo", mCardNo);
       intent.putExtra("holder", holder);  // from your parsing
       intent.putExtra("expiry", expiry);      // from parsing
       intent.putExtra("amount", String.valueOf(amount));
       intent.putExtra("pin", pin);
        intent.putExtra("date", String.valueOf(System.currentTimeMillis()));
        startActivity(intent);
        finish(); // NO BACK
    }

    private void showPinDialog() {

        View view = getLayoutInflater().inflate(R.layout.dialog_enter_pin, null);

        EditText etPin = view.findViewById(R.id.etPin);
        Button btnOk = view.findViewById(R.id.btnOk);
        Button btnCancel = view.findViewById(R.id.btnCancel);

        android.app.AlertDialog dialog = new android.app.AlertDialog.Builder(this)
                .setView(view)
                .setCancelable(false)
                .create();

        dialog.show();
        etPin.post(() -> {
            etPin.requestFocus();
            InputMethodManager imm =
                    (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
            if (imm != null) {
                imm.showSoftInput(etPin, InputMethodManager.SHOW_IMPLICIT);
            }
        });
        btnCancel.setOnClickListener(v -> {
            dialog.dismiss();
            Intent intent = new Intent(this, MainActivity.class);
            finish();
            startActivity(intent);

        });

        btnOk.setOnClickListener(v -> {

            String pin = etPin.getText().toString().trim();

            // Validate PIN
            if (pin.length() < 4 || pin.length() > 6) {
                etPin.setError("PIN must be 4–6 digits");
                return;
            }

            dialog.dismiss();

            openPurchaseConfirmActivity(pin);
        });
    }

    private void showStatus(String msg) {
        runOnUiThread(() -> binding.tvCard.setText(msg));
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

    private void onBack() {
        finish();
    }

}
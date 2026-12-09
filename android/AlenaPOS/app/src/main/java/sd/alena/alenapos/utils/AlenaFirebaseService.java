/**
 * Detailed Report Activity
 *
 * This activity displays a detailed list of transaction invoices based on
 * selected filtering criteria.
 *
 * Responsibilities:
 * - Receive report filters from the previous screen.
 * - Load invoice transaction details using DetailedReportViewModel.
 * - Display transactions in a RecyclerView.
 * - Support filtering by:
 *      - Date range.
 *      - User.
 *      - Bank.
 *      - Invoice status.
 *      - Payment type.
 * - Allow users to capture and share the report screenshot.
 *
 * Data Flow:
 * - UI requests report data from ViewModel.
 * - ViewModel retrieves data from the database layer.
 * - LiveData updates the RecyclerView when data changes.
 */
package sd.alena.alenapos.utils;

import android.content.Intent;
import android.util.Log;

import androidx.lifecycle.ViewModelProvider;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.google.gson.Gson;

import sd.alena.alenapos.data.local.entity.InvoicesEntity;
import sd.alena.alenapos.data.local.shared.PrefKeys;
import sd.alena.alenapos.data.local.shared.SharedPrefManager;
import sd.alena.alenapos.data.model.payment.QRFirebaseResponse;
import sd.alena.alenapos.data.repository.InvoicesDBRepository;
import sd.alena.alenapos.ui.payment.InvoicesDBViewModel;
import sd.alena.alenapos.ui.payment.QRReceiptActivity;

public class AlenaFirebaseService extends FirebaseMessagingService {
    private InvoicesDBRepository invoicesRepository;

    private String invoiceNo;
    private String voucherNo;
    private int publicInvoiceID;
    private String bankID;

    @Override
    public void onCreate() {

        super.onCreate();

        invoicesRepository =
                new InvoicesDBRepository(this);
    }
    @Override
    public void onNewToken(String token) {
        super.onNewToken(token);
        Log.d("FCM_TOKEN", "token " + token);
    }
    @Override
    public void onMessageReceived(RemoteMessage remoteMessage) {
        super.onMessageReceived(remoteMessage);
        if (remoteMessage.getNotification() != null) {
            String title = remoteMessage.getNotification().getTitle();
            String body = remoteMessage.getNotification().getBody();
            QRFirebaseResponse response = new Gson().fromJson(body, QRFirebaseResponse.class);

            Log.d("FCM_MSG", "title " + title + " body " + body);
            if (response != null) {
                voucherNo = response.getVoucherNo();
                publicInvoiceID = response.getPublicInvoiceID();
                bankID = response.getBankID();
                invoiceNo = response.getInvoiceNo();
                Log.d("FCM_MSG", "Message received and notification not null");
                Intent intent = new Intent(this, QRReceiptActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                intent.putExtra("invoiceNo", response.getInvoiceNo());
                intent.putExtra("publicInvoiceID", response.getPublicInvoiceID());
                intent.putExtra("bankID", response.getBankID());
                intent.putExtra("voucherNo", response.getVoucherNo());
                UpdateQRInvoice(invoiceNo, voucherNo, publicInvoiceID, bankID);
                if(SharedPrefManager.getInstance().getBoolean(PrefKeys.IS_SCAN_QR_ACTIVITY_OPENED, false)){
                    startActivity(intent);
                }else {
                    NotificationHelper.showNotification(this, "Payment Success", "invoice No: "
                                    + response.getInvoiceNo(), intent);
                }
            }
        }
        Log.d("FCM_MSG", "Message received and notification null");
    }

    private void UpdateQRInvoice(String invoiceNo, String voucherNo, int publicInvoiceID, String bankID) {

        // SAVE DATA IN THE DATABASE
        invoicesRepository.updateInvoice(invoiceNo, voucherNo, publicInvoiceID, bankID);

        Log.i("ALENA_POS", "QR Invoice Updated");


    }


}
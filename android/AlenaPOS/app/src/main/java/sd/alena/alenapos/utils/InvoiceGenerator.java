package sd.alena.alenapos.utils;
import android.content.Context;
import android.content.SharedPreferences;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
public class InvoiceGenerator {

    private static final String PREF_NAME = "invoice_prefs";
    private static final String KEY_LAST_SEQ = "last_seq";
    private static final String KEY_LAST_YYMM = "last_yymm";

    public static synchronized String generateInvoiceNo(
            Context context,
            String terminalId
    ) {

        SharedPreferences prefs =
                context.getApplicationContext()
                        .getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);

        // Current date
        String yy = new SimpleDateFormat("yy", Locale.US).format(new Date());
        String mm = new SimpleDateFormat("MM", Locale.US).format(new Date());
        String currentYYMM = yy + mm;

        String savedYYMM = prefs.getString(KEY_LAST_YYMM, "");
        int lastSeq = prefs.getInt(KEY_LAST_SEQ, 0);

        // Reset sequence if new month
        if (!currentYYMM.equals(savedYYMM)) {
            lastSeq = 0;
        }

        int newSeq = lastSeq + 1;

        // Save new values
        prefs.edit()
                .putString(KEY_LAST_YYMM, currentYYMM)
                .putInt(KEY_LAST_SEQ, newSeq)
                .apply();

        // Format sequence to 4 digits
        String seqFormatted = String.format(Locale.US, "%04d", newSeq);

        // Build Invoice No
        return terminalId + currentYYMM + seqFormatted;
    }
}

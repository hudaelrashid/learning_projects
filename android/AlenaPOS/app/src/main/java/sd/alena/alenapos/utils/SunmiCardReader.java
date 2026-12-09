package sd.alena.alenapos.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;

import com.sunmi.aidl.MSCardService;
import com.sunmi.aidl.callback;

import java.nio.charset.StandardCharsets;

public class SunmiCardReader {

    private MSCardService cardService;
    private final Context context;
    private CardReadListener listener;

    public SunmiCardReader(Context context) {
        this.context = context.getApplicationContext();
    }

    // 1️⃣ Bind Sunmi MSCardService
    public void init() {
        Intent intent = new Intent();
        intent.setPackage("com.sunmi.mscardservice");
        intent.setAction("com.sunmi.mainservice.MainService");
        context.bindService(intent, connection, Context.BIND_AUTO_CREATE);
    }

    // 2️⃣ Check if reader is ready
    public boolean isReaderReady() {
        if (cardService == null) return false;
        try {
            int status = cardService.getMSReaderStatus();
            return status == 1;
        } catch (RemoteException e) {
            return false;
        }
    }

    // 3️⃣ Start reading a magnetic card
    public void readCard(CardReadListener listener) {
        this.listener = listener;

        if (cardService == null) {
            listener.onError("Card service not connected");
            return;
        }

        try {
            // 3a️⃣ Set track format (important to get track data)
            String[] decorate = {"%", ";", ""}; // start symbols for tracks
            int[] order = {1, 2, 3};            // track output order
            cardService.setTempFormat(decorate, order);

            // 3b️⃣ Start reading card with 20-second timeout
            cardService.readRawMSCard(20000, new callback.Stub() {
                @Override
                public void MSCardInfo(boolean isSuccess, byte[] track1, byte[] track2, byte[] track3) {
                    if (!isSuccess) {
                        listener.onError("Failed to read card or timeout");
                        return;
                    }

                    String t1 = parseTrack(track1);
                    String t2 = parseTrack(track2);
                    String t3 = parseTrack(track3);

                    Log.d("SunmiCard", "Track1: " + t1);
                    Log.d("SunmiCard", "Track2: " + t2);
                    Log.d("SunmiCard", "Track3: " + t3);

                    listener.onCardRead(t1, t2, t3);
                }
            });
        } catch (RemoteException e) {
            listener.onError(e.getMessage());
        }
    }

    // 4️⃣ Release service
    public void release() {
        try {
            context.unbindService(connection);
        } catch (Exception ignored) {}
    }

    // 🔗 Service connection
    private final ServiceConnection connection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName name, IBinder service) {
            cardService = MSCardService.Stub.asInterface(service);
        }

        @Override
        public void onServiceDisconnected(ComponentName name) {
            cardService = null;
        }
    };

    // 📥 Helper to parse byte[] track data
    private String parseTrack(byte[] data) {
        if (data == null) return "";
        return new String(data, StandardCharsets.US_ASCII).split("\0")[0];
    }

    // 📝 Listener interface
    public interface CardReadListener {
        void onCardRead(String track1, String track2, String track3);
        void onError(String message);
    }
}

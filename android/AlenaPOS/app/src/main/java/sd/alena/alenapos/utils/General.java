package sd.alena.alenapos.utils;

import static android.content.Context.TELEPHONY_SERVICE;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.widget.Toast;

import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import sd.alena.alenapos.R;

public class General {
    public static void openDrawer(Activity activity) {
        if (activity == null) return;

        DrawerLayout drawerLayout =
                activity.findViewById(R.id.drawerLayout);

        if (drawerLayout != null) {
            drawerLayout.openDrawer(GravityCompat.START);
        }
    }
    public static String getTimeDate(String timestamp){
        long dv = Long.valueOf(timestamp)*1000;// its need to be in milisecond
        Date df = new Date(dv);
        return new SimpleDateFormat("dd-MM-yyyy hh:mm a", Locale.ENGLISH).format(df);
    }
    public static String getDate(String timestamp){
        long dv = Long.valueOf(timestamp)*1000;// its need to be in milisecond
        Date df = new Date(dv);
        return new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(df);
    }
    public static String getSerialNum() {
        String serialNum ="";
        try {

                serialNum = Build.SERIAL;
        }
        catch (Exception e){
            e.printStackTrace();
        }
        Log.e("serialNum",serialNum);

        return serialNum;
    }

    public static String getImei(Context context) {
        String theImei ="";
        String simSerialNum ="";
        String simNumber = "";
        TelephonyManager mngr = (TelephonyManager) context.getSystemService(TELEPHONY_SERVICE);


        Log.e("IMEI",theImei);
        Log.e("simNumber",simNumber);

        return  theImei;
    }

    public static String bytes2HexStr(byte... bytes) {
        if (bytes == null || bytes.length == 0) {
            return "";
        }
        return bytes2HexStr(bytes, 0, bytes.length);
    }

    public static String bytes2HexStr(byte[] src, int offset, int len) {
        int end = offset + len;
        if (src == null || src.length == 0 || offset < 0 || len < 0 || end > src.length) {
            return "";
        }
        byte[] buffer = new byte[len * 2];
        int h = 0, l = 0;
        for (int i = offset, j = 0; i < end; i++) {
            h = src[i] >> 4 & 0x0f;
            l = src[i] & 0x0f;
            buffer[j++] = (byte) (h > 9 ? h - 10 + 'A' : h + '0');
            buffer[j++] = (byte) (l > 9 ? l - 10 + 'A' : l + '0');
        }
        return new String(buffer);
    }
    public static String null2String(String str) {
        return str == null ? "" : str;
    }

    public  static int getVersionCode(Activity context){
        try {
            PackageInfo pInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            return pInfo.versionCode  ;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return   0;
        }

    }

    public  static String getVersionName(Activity context){
        try {
            PackageInfo pInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            return pInfo.versionName  ;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return   "";
        }

    }

    public static String TransDate() {
        SimpleDateFormat df = new SimpleDateFormat("EEE MMM dd HH:mm:ss Z yyyy", Locale.ENGLISH);
        String date = df.format(new Date());
        Log.i("General", "Transaction Date" + date);
        return date;
    }

}

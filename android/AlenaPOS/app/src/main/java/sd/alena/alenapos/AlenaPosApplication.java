package sd.alena.alenapos;

import android.app.Application;
import android.content.Context;
import android.util.Log;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;

import com.sunmi.pay.hardware.aidlv2.emv.EMVOptV2;
import com.sunmi.pay.hardware.aidlv2.pinpad.PinPadOptV2;
import com.sunmi.pay.hardware.aidlv2.readcard.ReadCardOptV2;
import com.sunmi.pay.hardware.aidlv2.system.BasicOptV2;

import sd.alena.alenapos.utils.AppSessionManager;
import sd.alena.alenapos.utils.NotificationHelper;
import sunmi.paylib.SunmiPayKernel;

public class AlenaPosApplication extends Application {
    public static AlenaPosApplication app;

    public BasicOptV2 basicOptV2;                   // 获取基础操作模块
    public ReadCardOptV2 readCardOptV2;             // 获取读卡模块
    public PinPadOptV2 pinPadOptV2;                 // 获取PinPad操作模块

    public EMVOptV2 emvOptV2;

    private static AlenaPosApplication instance;
    private boolean connectPaySDK;

    @Override
    public void onCreate() {
        super.onCreate();
        instance = this;
        app = this;
        AppCompatDelegate.setApplicationLocales(
                LocaleListCompat.forLanguageTags("en")
        );
        new AppSessionManager(this); // initialize session manager


    }
    public boolean isConnectPaySDK() {
        return connectPaySDK;
    }

    public static AlenaPosApplication getInstance() {
        return instance;
    }

    public void bindPaySDKService() {
        final SunmiPayKernel payKernel = SunmiPayKernel.getInstance();
        payKernel.initPaySDK(this, new SunmiPayKernel.ConnectCallback() {
            @Override
            public void onConnectPaySDK() {
                Log.d("SunmiCard", "onConnectPaySDK");
                connectPaySDK = true;
                emvOptV2 = payKernel.mEMVOptV2;
                basicOptV2 = payKernel.mBasicOptV2;
                pinPadOptV2 = payKernel.mPinPadOptV2;
                readCardOptV2 = payKernel.mReadCardOptV2;

            }

            @Override
            public void onDisconnectPaySDK() {
                Log.d("SunmiCard", "onDisconnectPaySDK");
                connectPaySDK = false;
                emvOptV2 = null;
                basicOptV2 = null;
                pinPadOptV2 = null;
                readCardOptV2 = null;

            }
        });
    }
}

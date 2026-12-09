package sd.alena.alenapos.utils;

import android.content.Context;
import android.content.Intent;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;

import sd.alena.alenapos.data.local.shared.PrefKeys;
import sd.alena.alenapos.data.local.shared.SharedPrefManager;
import sd.alena.alenapos.ui.login.LoginActivity;

public class AppSessionManager implements LifecycleObserver {

    private static final long TIMEOUT = 60 * 1000; // 1 minute
    private long backgroundTime = 0;

    private Context context;

    public AppSessionManager(Context context) {
        this.context = context;
        // Observe app lifecycle
        ProcessLifecycleOwner.get().getLifecycle().addObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onAppBackgrounded() {
        // App goes to background
        backgroundTime = System.currentTimeMillis();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onAppForegrounded() {
        // App comes to foreground
        if (backgroundTime == 0) return;

        long currentTime = System.currentTimeMillis();
        if (currentTime - backgroundTime > TIMEOUT) {
            // Timeout exceeded, force login
            if(SharedPrefManager.getInstance().getBoolean(PrefKeys.IS_REGISTERED, false)) {
                Intent intent = new Intent(context, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                context.startActivity(intent);
            }
        }

        // Reset background time
        backgroundTime = 0;
    }
}
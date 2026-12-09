package sd.alena.alenapos.ui.main;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.WindowManager;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import sd.alena.alenapos.R;
import sd.alena.alenapos.data.local.shared.PrefKeys;
import sd.alena.alenapos.data.local.shared.SharedPrefManager;
import sd.alena.alenapos.ui.login.LoginActivity;
import sd.alena.alenapos.ui.register.RegisterActivity;
import sd.alena.alenapos.utils.NotificationPermissionHelper;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        super.onCreate(savedInstanceState);
        SharedPrefManager.getInstance().saveBoolean(PrefKeys.IS_SCAN_QR_ACTIVITY_OPENED, false);
        // Hide the Action Bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        // Make activity fullscreen (hides status bar too)
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_splash);
        new Handler().postDelayed(() -> {
            if(SharedPrefManager.getInstance().getBoolean(PrefKeys.IS_REGISTERED, false)){
                if(SharedPrefManager.getInstance().getBoolean(PrefKeys.IS_LOGGED_IN, false)){
                    startActivity(new Intent(SplashActivity.this, MainActivity.class));
                    finish();
                }else{
                    startActivity(new Intent(SplashActivity.this,   LoginActivity.class));
                    finish();
                }
            }else{
                startActivity(new Intent(SplashActivity.this, RegisterActivity.class));
                finish();
            }

        }, 1500); // optional delay


    }
}
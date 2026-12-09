package sd.alena.alenapos.ui.account;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import sd.alena.alenapos.R;
import sd.alena.alenapos.data.local.shared.PrefKeys;
import sd.alena.alenapos.data.local.shared.SharedPrefManager;

public class AccountSuspendedActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_account_suspended);
        SharedPrefManager.getInstance().saveBoolean(PrefKeys.IS_SCAN_QR_ACTIVITY_OPENED, false);
    }
}
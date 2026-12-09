/**
 * Main Activity
 *
 * This activity is the main entry point after user authentication.
 * It manages the application navigation drawer, fragment navigation,
 * logout functionality, notifications, and user session validation.
 *
 * Responsibilities:
 * - Initialize the main application UI.
 * - Manage NavigationView menu selections.
 * - Handle fragment transactions and back navigation.
 * - Display logout confirmation and clear user session.
 * - Initialize notification channels and permissions.
 * - Validate user registration and login status.
 *
 * Fragments managed:
 * - Cashier
 * - Bill Payment
 * - Reports
 * - Account Information
 * - Change Password
 * - System Users
 * - Help
 * - About
 * - Language Settings
 */

package sd.alena.alenapos.ui.main;

import android.app.ComponentCaller;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.navigation.NavigationView;

import sd.alena.alenapos.R;
import sd.alena.alenapos.data.local.shared.PrefKeys;
import sd.alena.alenapos.data.local.shared.SharedPrefManager;
import sd.alena.alenapos.ui.account.AccountInfoFragment;
import sd.alena.alenapos.ui.login.LoginActivity;
import sd.alena.alenapos.ui.payment.BillPaymentFragment;
import sd.alena.alenapos.ui.payment.CashierFragment;
import sd.alena.alenapos.ui.register.RegisterActivity;
import sd.alena.alenapos.ui.reports.Isharak3alenaFragment;
import sd.alena.alenapos.ui.reports.ManualReceiptsActivity;
import sd.alena.alenapos.ui.reports.ReportsFragment;
import sd.alena.alenapos.ui.users.ChangePasswordFragment;
import sd.alena.alenapos.ui.users.SystemUsersFragment;
import sd.alena.alenapos.utils.NotificationHelper;
import sd.alena.alenapos.utils.NotificationPermissionHelper;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    double amount;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        SharedPrefManager.getInstance().saveBoolean(PrefKeys.IS_SCAN_QR_ACTIVITY_OPENED, false);
        initNotifications();

        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigationView);
        View footerView = getLayoutInflater().inflate(R.layout.nav_footer, navigationView, false);
        navigationView.addView(footerView);
        ImageView imgLogout = footerView.findViewById(R.id.imgLogout);
        TextView tvLogout = footerView.findViewById(R.id.tvLogout);
        amount= getIntent().getDoubleExtra("amount",0);
        View.OnClickListener logoutClick = v -> showLogoutDialog();
        imgLogout.setOnClickListener(logoutClick);
        tvLogout.setOnClickListener(logoutClick);
        backPressedDispatcher();
        // Default fragment
        Bundle args = new Bundle();
        args.putDouble("amount", amount);
        Fragment fm = new CashierFragment();
        fm.setArguments(args);
        loadFragment(fm, false);
        navigationView.setNavigationItemSelectedListener(item -> {
            Fragment fragment = null;
            if (item.getItemId() == R.id.menu_cashier) {
                Bundle args1 = new Bundle();
                args1.putDouble("amount", 0);
                fragment = new CashierFragment();
                fragment.setArguments(args1);
            }else if (item.getItemId() == R.id.bill_payments) {
                fragment = new BillPaymentFragment();
            }else if (item.getItemId() == R.id.manual_receipts) {
                fragment = new Isharak3alenaFragment();
            }else if (item.getItemId() == R.id.reports) {
                fragment = new ReportsFragment();
            }else if (item.getItemId() == R.id.account_info) {
                fragment = new AccountInfoFragment();
            }else if (item.getItemId() == R.id.change_password) {
                fragment = new ChangePasswordFragment();
            }else if (item.getItemId() == R.id.system_settings) {
                fragment = new SystemUsersFragment();
            }else if (item.getItemId() == R.id.help) {
                fragment = new HelpFragment();
            }else if (item.getItemId() == R.id.about) {
                fragment = new AboutFragment();
            }else if (item.getItemId() == R.id.change_language) {
                fragment = new LanguageFragment();
            }
            // add more later
            if (fragment != null) {
                loadFragment(fragment, true);
                drawerLayout.closeDrawers();
                return true;
            }
            return false;
        });
        Toast.makeText(this, "Welcome TO alena", Toast.LENGTH_LONG).show();
    }

    private void loadFragment(Fragment fragment, boolean addToBackStack) {

        Fragment current =
                getSupportFragmentManager()
                        .findFragmentById(R.id.fragmentContainer);
        if (current != null &&
                current.getClass().equals(fragment.getClass())) {
            return; // already opened
        }
        FragmentTransaction transaction =
                getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragmentContainer, fragment);

        if (addToBackStack) {
            transaction.addToBackStack(null);
        }

        transaction.commit();
    }
   /* private void backPressedDispatcher() {
        getOnBackPressedDispatcher().addCallback(
                this,
                new OnBackPressedCallback(true) {
                    @Override
                    public void handleOnBackPressed() {

                        // 1️⃣ Close drawer first
                        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                            drawerLayout.closeDrawer(GravityCompat.START);
                            return;
                        }
                        // 2️⃣ Handle fragment back stack
                        FragmentManager fm = getSupportFragmentManager();
                        if (fm.getBackStackEntryCount() > 0) {
                            fm.popBackStack();
                        } else {
                            // 3️⃣ Exit app
                            finish();
                        }
                    }
                }
        );
    }*/

    private void showLogoutDialog() {
        new MaterialAlertDialogBuilder(this)
                .setTitle("Logout")
                .setCancelable(false)
                .setMessage("Are you sure you want to logout?")
                .setPositiveButton("Yes", (dialog, which) -> performLogout())
                .setNegativeButton("Cancel", null)
                .show();
        drawerLayout.closeDrawers();
    }

    private void performLogout() {
        // 1. Clear user session / shared preferences
        SharedPreferences prefs =
                getSharedPreferences("app_preferences", MODE_PRIVATE);
        prefs.edit().putBoolean("is_logged_in", false).apply();
        prefs.edit().putString("username", null).apply();
        prefs.edit().putString("password", null).apply();
        prefs.edit().putLong("user_id", 0).apply();
        // 2. Go to Login screen
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        finish();
        startActivity(intent);
    }
    private void backPressedDispatcher() {
        getOnBackPressedDispatcher().addCallback(
                this,
                new OnBackPressedCallback(true) {
                    @Override
                    public void handleOnBackPressed() {
                        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                            drawerLayout.closeDrawer(GravityCompat.START);
                            return;
                        }
                        // 2️⃣ Handle fragment back stack
                        FragmentManager fm = getSupportFragmentManager();
                        if (fm.getBackStackEntryCount() > 0) {
                            fm.popBackStack();
                        } else {
                            // 3️⃣ Exit app
                            finish();
                        }
                        Fragment currentFragment = fm.findFragmentById(R.id.fragmentContainer);
                        // If the current fragment is NOT CashierFragment, go back to CashierFragment
                        if (!(currentFragment instanceof CashierFragment)) {
                            fm.beginTransaction()
                                    .replace(R.id.fragmentContainer, new CashierFragment())
                                    .commit();
                        } else {
                            // Already in CashierFragment, exit app
                            finish();
                        }
                    }
                }
        );
    }

    private void initNotifications(){

        NotificationHelper.createChannel(this);

        if (android.os.Build.VERSION.SDK_INT >= 33){

            if (checkSelfPermission(
                    android.Manifest.permission.POST_NOTIFICATIONS)
                    != android.content.pm.PackageManager.PERMISSION_GRANTED){

                requestPermissions(
                        new String[]{
                                android.Manifest.permission.POST_NOTIFICATIONS
                        },
                        100
                );
            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if(SharedPrefManager.getInstance().getBoolean(PrefKeys.IS_REGISTERED, false)){
            if(SharedPrefManager.getInstance().getBoolean(PrefKeys.IS_LOGGED_IN, false)){

            }else{
                startActivity(new Intent(MainActivity.this,   LoginActivity.class));
                finish();
            }
        }else{
            startActivity(new Intent(MainActivity.this, RegisterActivity.class));
            finish();
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data, @NonNull ComponentCaller caller) {
        super.onActivityResult(requestCode, resultCode, data, caller);
        if(requestCode == NotificationPermissionHelper.REQUEST_CODE){
            if(resultCode == RESULT_OK){
                if(SharedPrefManager.getInstance().getBoolean(PrefKeys.IS_REGISTERED, false)){
                    if(SharedPrefManager.getInstance().getBoolean(PrefKeys.IS_LOGGED_IN, false)){
                        NotificationHelper.createChannel(this);
                    }else{
                        startActivity(new Intent(MainActivity.this,   LoginActivity.class));
                        finish();
                    }
                }else{
                    startActivity(new Intent(MainActivity.this, RegisterActivity.class));
                    finish();
                }
                //
            }
            else{
                finish();
            }
        }
    }
}

/**
 * Singleton manager for accessing SharedPreferences.
 *
 * <p>This class provides a centralized interface for storing,
 * retrieving, and removing application preferences. It is used
 * to persist small amounts of data such as user information,
 * merchant and terminal details, login status, registration status,
 * and application settings.</p>
 *
 * <p>The manager uses the application's SharedPreferences file
 * named <b>app_preferences</b> and follows the Singleton pattern
 * to ensure a single shared instance throughout the application's
 * lifecycle.</p>
 */
package sd.alena.alenapos.data.local.shared;

import android.content.Context;
import android.content.SharedPreferences;

import sd.alena.alenapos.AlenaPosApplication;


public class SharedPrefManager {

    private static final String PREF_NAME = "app_preferences";

    private static SharedPrefManager instance;
    private final SharedPreferences prefs;

    private SharedPrefManager() {
        Context context = AlenaPosApplication.getInstance().getApplicationContext();
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public static synchronized SharedPrefManager getInstance() {
        if (instance == null) {
            instance = new SharedPrefManager();
        }
        return instance;
    }

    // ================= SAVE =================

    public void saveString(String key, String value) {
        prefs.edit().putString(key, value).apply();
    }
    public void saveLong(String key, long value) {
        prefs.edit().putLong(key, value).apply();
    }
    public void saveInt(String key, int value) {
        prefs.edit().putInt(key, value).apply();
    }

    public void saveBoolean(String key, boolean value) {
        prefs.edit().putBoolean(key, value).apply();
    }

    // ================= READ =================

    public String getString(String key, String def) {
        return prefs.getString(key, def);
    }

    public int getInt(String key, int def) {
        return prefs.getInt(key, def);
    }
    public long getLong(String key, int def) {
        return prefs.getLong(key, def);
    }

    public boolean getBoolean(String key, boolean def) {
        return prefs.getBoolean(key, def);
    }

    // ================= CLEAR =================

    public void remove(String key) {
        prefs.edit().remove(key).apply();
    }

    public void clearAll() {
        prefs.edit().clear().apply();
    }
}

/**
 * Defines the keys used to store and retrieve application data
 * from SharedPreferences.
 *
 * <p>This class centralizes all preference keys to ensure consistency
 * across the application and to avoid hardcoded string literals.
 * The stored values include user information, merchant and terminal
 * details, registration status, login status, and application state.</p>
 */
package sd.alena.alenapos.data.local.shared;

public class PrefKeys {
    public static final String USER_ID = "user_id";
    public static final String TERMINAL_ID = "terminal_id";
    public static final String MERCHANT_ID = "merchant_id";

    public static final String TERMINAL_NAME = "terminal_name";
    public static final String MERCHANT_NAME = "merchant_name";
    public static final String USER_NAME = "user_name";
    public static final String LAST_LOGEDIN_USER = "last_logedin_user";
    public static final String IS_LOGGED_IN = "is_logged_in";
    public static final String IS_REGISTERED = "is_registered";

    public static final String IS_SCAN_QR_ACTIVITY_OPENED = "is_scan_qr_activity_opened";

}

/**
 * * This class manages the connection between the Alena POS application and the
 *  * built-in Sunmi thermal printer service.
 *  *
 *  * It is responsible for establishing communication with the printer using the
 *  * Sunmi SDK and providing access to the printer service once the connection is
 *  * successfully established.
 *  *
 *  * Main responsibilities:
 *  * - Bind to the Sunmi printer service.
 *  * - Monitor printer connection status.
 *  * - Provide the initialized SunmiPrinterService instance to the application.
 *  * - Notify callers when the printer is ready for use.
 *  * - Handle printer disconnection events.
 *  *
 *  * The class uses the callback mechanism provided by the Sunmi SDK to notify
 *  * the caller when the printer has been successfully connected.
 */
package sd.alena.alenapos.printer;

import android.content.Context;
import com.sunmi.peripheral.printer.InnerPrinterCallback;
import com.sunmi.peripheral.printer.InnerPrinterManager;
import com.sunmi.peripheral.printer.SunmiPrinterService;

public class SunmiPrinterManager {

    private static SunmiPrinterService printerService;

    public static void connect(Context context, OnPrinterReady callback) {
        try {
            InnerPrinterManager.getInstance().bindService(context,
                    new InnerPrinterCallback() {

                        @Override
                        protected void onConnected(SunmiPrinterService service) {
                            printerService = service;
                            callback.onReady(printerService);
                        }

                        @Override
                        protected void onDisconnected() {
                            printerService = null;
                        }
                    });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public interface OnPrinterReady {
        void onReady(SunmiPrinterService printer);
    }
}

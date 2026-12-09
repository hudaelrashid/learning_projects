/**
 * Check Card Callback Wrapper
 *
 * This class provides a default implementation of the Sunmi card reader
 * callback interface.
 *
 * It acts as an adapter for CheckCardCallbackV2 and allows the application
 * to override only the required card reading callbacks.
 *
 * Responsibilities:
 * - Receive magnetic card detection events.
 * - Receive IC card detection events.
 * - Receive RF/NFC card detection events.
 * - Handle card reader errors.
 * - Provide extension points for Sunmi POS card reading operations.
 *
 * Supported Card Types:
 * - Magnetic Stripe Card
 * - IC Chip Card
 * - Contactless RF/NFC Card
 */

package sd.alena.alenapos.ui.payment;

import android.os.Bundle;
import android.os.RemoteException;

import com.sunmi.pay.hardware.aidlv2.readcard.CheckCardCallbackV2;


public class CheckCardCallbackV2Wrapper extends CheckCardCallbackV2.Stub {
    @Override
    public void findMagCard(Bundle info) throws RemoteException {

    }

    @Override
    public void findICCard(String atr) throws RemoteException {

    }

    @Override
    public void findRFCard(String uuid) throws RemoteException {

    }

    @Override
    public void onError(int code, String message) throws RemoteException {

    }

    @Override
    public void findICCardEx(Bundle info) throws RemoteException {

    }

    @Override
    public void findRFCardEx(Bundle info) throws RemoteException {

    }

    @Override
    public void onErrorEx(Bundle info) throws RemoteException {

    }
}

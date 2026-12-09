/** This class is responsible for printing receipts using the Sunmi built-in
 * thermal printer.
 *
 * It provides utility methods to print different receipt types used by
 * the Alena POS application, including:
 *
 * • Cash payment receipts.
 * • Card purchase receipts.
 *
 * Main responsibilities:
 * - Print the company logo.
 * - Print merchant and terminal information.
 * - Print transaction details.
 * - Format receipt text with different font sizes and alignments.
 * - Print receipt totals and payment information.
 * - Convert colored images into black-and-white thermal printer images.
 * - Ensure images have a white background before printing.
 * - Reset printer settings after printing.
 *
 * The class communicates directly with SunmiPrinterService provided by
 * Sunmi POS devices.
 */
package sd.alena.alenapos.printer;

import static android.graphics.Typeface.BOLD;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.os.RemoteException;
import com.sunmi.peripheral.printer.SunmiPrinterService;
import sd.alena.alenapos.R;
import sd.alena.alenapos.utils.TextBitmapUtil;


public class ReceiptPrinter {

    public static void printCashReceipt(
            Context context,
            SunmiPrinterService printer,
            PrintCashData data
    ) {
        new Thread(() -> {
            try {
                printer.lineWrap(2, null);
                // ===== LOGO =====
                Bitmap logo = BitmapFactory.decodeResource(
                        context.getResources(),
                        R.mipmap.ic_launcher
                );

                if (logo != null) {
                    Bitmap white = forceWhiteBackground(logo);
                    Bitmap resized = Bitmap.createScaledBitmap(
                            white,
                            384,
                            white.getHeight() * 384 / white.getWidth(),
                            true
                    );
                    printer.printBitmap(toThermalBitmap(resized), null);
                }
                printer.lineWrap(1, null);
                printer.printText("------------------------------", null);

                // ===== CENTER TEXT =====
                printer.setAlignment(1, null); // CENTER

                Bitmap header = TextBitmapUtil.createHeader(
                        data.merchantName,
                        data.terminalName
                );

                printer.printBitmap(header, null);
                printer.lineWrap(1, null);
                printer.setFontSize(24, null);
                // ===== AMOUNT =====
                printer.setAlignment(0, null);
                printer.printText("\nDate/Time: " + data.date + "\n", null);
                printer.printText("Merchant ID: " + data.merchantId + "\n", null);
                printer.printText("Terminal ID: " + data.terminalId + "\n", null);
                printer.printText("Invoice No: " + data.invoiceNo + "\n", null);
                printer.printText("Fees: 0.0"+"\n\n", null);
                printer.printText("Amount: "+"\n", null);
                printer.setAlignment(1, null);
                printer.setFontSize(28, null);
                printer.setPrinterStyle(1, 1);     // 🔥 Bold ON

                printer.printText(
                        data.amount + " SDG\n",
                        null
                );  resetPrinter(printer);
               /* Bitmap amountBitmap = TextBitmapUtil.createText(
                        "Amount: " + data.amount + " SDG",
                        48,     // TEXT SIZE (increase/decrease as needed)
                        true    // BOLD
                );*/

               // printer.printBitmap(amountBitmap, null);

                printer.printText("--------------------------------\n", null);
                printer.printText("Power By:Alena ePayment Platform\n", null);
                printer.printText("--------------------------------\n", null);
                printer.lineWrap(5, null);
            } catch (RemoteException e) {
                throw new RuntimeException(e);
            }
        }).start();
    }

    public static void printPurchaseReceipt(
            Context context,
            SunmiPrinterService printer,
            PrintPurchaseDate data
    ) {
        new Thread(() -> {
            try {
                printer.lineWrap(2, null);
                // ===== LOGO =====
                Bitmap logo = BitmapFactory.decodeResource(
                        context.getResources(),
                        R.drawable.bok
                );

                if (logo != null) {
                    Bitmap white = forceWhiteBackground(logo);
                    Bitmap resized = Bitmap.createScaledBitmap(
                            white,
                            384,
                            white.getHeight() * 384 / white.getWidth(),
                            true
                    );
                    printer.printBitmap(toThermalBitmap(resized), null);
                }
                printer.lineWrap(1, null);
              //  printer.printText("------------------------------", null);

                // ===== CENTER TEXT =====
                printer.setAlignment(1, null); // CENTER

                Bitmap header = TextBitmapUtil.createHeader(
                        data.merchantName,
                        data.terminalName
                );

                printer.printBitmap(header, null);
                printer.lineWrap(1, null);
                printer.setFontSize(24, null);
                // ===== AMOUNT =====
                printer.setAlignment(0, null);
                printer.lineWrap(1, null);
                printer.printText("*************Purchase***********\n", null);
                printer.printText("\nDate:" + data.date + "    " + "Time:" +data.time + "\n", null);
                printer.printText("Merchant ID: " + data.merchantId + "\n", null);
                printer.printText("Terminal ID: " + data.terminalId + "\n", null);
                printer.printText("Card Number: " + data.cardNo + "\n", null);
                printer.printText("Card Holder Name: " + data.holder + "\n", null);
                printer.printText("Card Expiry: " + data.expiry + "\n\n", null);
                printer.printText("************APPROVED************\n\n", null);
                printer.printText("Transaction ID: " + "12" + "\n", null);
                printer.printText("Receipt No: " + data.ReceiptNo + "\n", null);
                printer.printText("Amount: " + data.amount + "\n", null);
                printer.printText("Reference No: " + data.ReferenceNo + "\n", null);
                printer.printText("Auth Code: " + data.authCode + "\n\n", null);
                printer.printText("**********Customer Copy*********\n", null);

                printer.lineWrap(5, null);
            } catch (RemoteException e) {
                throw new RuntimeException(e);
            }
        }).start();
    }


    private static void resetPrinter(SunmiPrinterService printer) throws RemoteException {
        printer.setPrinterStyle(BOLD, 0);
        printer.setFontSize(24, null);
        printer.setAlignment(0, null);
    }
    private static Bitmap toThermalBitmap(Bitmap src) {

        int width = src.getWidth();
        int height = src.getHeight();

        Bitmap bwBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {

                int pixel = src.getPixel(x, y);

                int r = (pixel >> 16) & 0xff;
                int g = (pixel >> 8) & 0xff;
                int b = pixel & 0xff;

                int gray = (r + g + b) / 3;

                // THRESHOLD
                if (gray < 150) {
                    bwBitmap.setPixel(x, y, Color.BLACK);
                } else {
                    bwBitmap.setPixel(x, y, Color.WHITE);
                }
            }
        }
        return bwBitmap;
    }
    private static Bitmap forceWhiteBackground(Bitmap src) {
        Bitmap result = Bitmap.createBitmap(
                src.getWidth(),
                src.getHeight(),
                Bitmap.Config.ARGB_8888
        );

        Canvas canvas = new Canvas(result);
        canvas.drawColor(Color.WHITE);
        canvas.drawBitmap(src, 0, 0, null);

        return result;
    }
}
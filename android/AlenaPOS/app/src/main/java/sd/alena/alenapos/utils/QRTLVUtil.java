package sd.alena.alenapos.utils;

import android.util.Log;

import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;

public class QRTLVUtil {

    public static String buildTLV(String tag, String value) {
        byte[] utf8Bytes = value.getBytes(StandardCharsets.UTF_8);
        int length = utf8Bytes.length;
        return tag + String.format("%02d", length) + value;
    }
    public static String build(String tag, String value) {
        int length = value.getBytes(StandardCharsets.UTF_8).length;
        return tag + String.format("%02d", length) + value;
    }

    public static String buildMerchantA(String accountNo, String bankCode, String branchCode, String bban) {
        return build("00", "Alena") +
                build("01", accountNo) +
                build("02", bankCode) +
                build("03", branchCode) +
                build("04", bban);
    }

    public static  String buildAdditionalDataField(
            String serviceId, String invoiceNo,
            String merchantId, String terminalId,
            String terminalName, String timestamp) {

        StringBuilder sb = new StringBuilder();
        sb.append(build("00", "114"));
        sb.append(build("01", serviceId));
        sb.append(build("02", invoiceNo));
        sb.append(build("03", merchantId));
        sb.append(build("04", terminalId));
        sb.append(build("05", terminalName));   // Arabic → UTF-8 length counted
        sb.append(build("06", timestamp));
        return sb.toString();
    }

    public static String buildLanguageData(
            String merchantNameAR,
            String terminalNameAR) {

        StringBuilder sb = new StringBuilder();

        sb.append(build("00", "AR"));                 // Language
        sb.append(buildTLV("01", merchantNameAR));      // Arabic name
        sb.append(buildTLV("02", terminalNameAR));      // Arabic city

        return sb.toString();
    }

    public static String calculateCRC(String payloadWithoutCRC) {
        int crc = 0xFFFF;

        byte[] bytes = payloadWithoutCRC.getBytes(StandardCharsets.UTF_8);

        for (byte b : bytes) {
            crc ^= (b & 0xFF) << 8;

            for (int i = 0; i < 8; i++) {
                if ((crc & 0x8000) != 0) {
                    crc = ((crc << 1) ^ 0x1021) & 0xFFFF;
                } else {
                    crc = (crc << 1) & 0xFFFF;
                }
            }
        }

        return String.format("%04X", crc);
    }
    public static  String buildAlenaQR(
            String accountNo, String bankCode, String branchCode, String bban,
            String businessType, String amount, String fee,
            String merchantName, String merchantNameAR,String serviceId, String invoiceNo,
            String merchantId, String terminalId, String terminalName, String terminalNameAR, String merchantCity,
            String timestamp
    ) {

        // ------- Sub-block A -------
        String subA = buildMerchantA(accountNo, bankCode, branchCode, bban);
        String tag33 = build("33", subA);

        // ------- Sub-block B -------
        String subB = buildAdditionalDataField(serviceId, invoiceNo,
                merchantId, terminalId, terminalName, timestamp);
        String tag62 = build("62", subB);
        String lang = buildLanguageData(merchantNameAR, terminalNameAR);
        String tag64 = build("64", lang);
        StringBuilder qr = new StringBuilder();

        qr.append(build("00", "01"));          // Version 1
        qr.append(build("01", "12"));          // Dynamic QR
        qr.append(tag33);                         // Merchant Info (Sub A)
        qr.append(build("52", businessType));  // Merchant category
        qr.append(build("53", "938"));         // Currency
        qr.append(build("54", amount));        // Amount
        qr.append(build("55", "02"));          // Fixed fee indicator
        qr.append(build("56", fee));           // Fee amount
        qr.append(build("58", "SD"));          // Country
        qr.append(build("59", merchantName));  // UTF-8
        qr.append(build("60", merchantCity));  // UTF-8));
        qr.append(tag62);// Additional Data (Sub B)
        qr.append(tag64);
        // Prepare for CRC: add tag 63 but omit the CRC value itself

        String payload = qr.toString() + "6304";
        String crc = calculateCRC(payload);
        String finalQR = payload + crc ;
        // Final QR payload
        return finalQR;
    }

    public static String formatAmount(double amount) {
        DecimalFormat df = new DecimalFormat("0.00");
        return df.format(amount);
    }

}

package sd.alena.alenapos.utils;


import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextPaint;

public class TextBitmapUtil {

    /**
     * Creates a centered text bitmap (Arabic + English safe)
     */
    public static Bitmap createText(
            String text,
            int textSize,
            boolean bold
    ) {
        TextPaint paint = new TextPaint(Paint.ANTI_ALIAS_FLAG);
        paint.setTextSize(textSize);
        paint.setColor(Color.BLACK);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTypeface(bold ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);

        float textWidth = paint.measureText(text);
        Paint.FontMetrics fm = paint.getFontMetrics();
        float textHeight = fm.bottom - fm.top;

        int bitmapWidth = Math.max((int) textWidth + 40, 384); // Sunmi width
        int bitmapHeight = (int) textHeight + 40;

        Bitmap bitmap = Bitmap.createBitmap(
                bitmapWidth,
                bitmapHeight,
                Bitmap.Config.ARGB_8888
        );

        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(Color.WHITE);

        float x = bitmapWidth / 2f;
        float y = bitmapHeight / 2f - (fm.ascent + fm.descent) / 2f;

        canvas.drawText(text, x, y, paint);

        return bitmap;
    }
    public static Bitmap createHeader(
            String merchantName,
            String terminalName) {
        if (merchantName == null) merchantName = "";
        if (terminalName == null) terminalName = "";

        int width = 384;
        int paddingTop = 8;
        int lineSpacing = 6;

        Paint merchantPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        merchantPaint.setColor(Color.BLACK);
        merchantPaint.setTextSize(36);
        merchantPaint.setFakeBoldText(true);
        merchantPaint.setTextAlign(Paint.Align.CENTER);

        Paint terminalPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        terminalPaint.setColor(Color.BLACK);
        merchantPaint.setFakeBoldText(true);
        terminalPaint.setTextSize(32);
        terminalPaint.setTextAlign(Paint.Align.CENTER);

        Paint.FontMetrics mFM = merchantPaint.getFontMetrics();
        Paint.FontMetrics tFM = terminalPaint.getFontMetrics();

        int merchantTextHeight = (int) (mFM.descent - mFM.ascent);
        int terminalTextHeight = (int) (tFM.descent - tFM.ascent);

        int totalHeight =
                paddingTop +
                        merchantTextHeight +
                        lineSpacing +
                        terminalTextHeight +
                        paddingTop;

        Bitmap bitmap = Bitmap.createBitmap(width, totalHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(Color.WHITE);

        float centerX = width / 2f;

        float merchantY = paddingTop - mFM.ascent;
        canvas.drawText(merchantName, centerX, merchantY, merchantPaint);

        float terminalY = merchantY + merchantTextHeight + lineSpacing;
        canvas.drawText(terminalName, centerX, terminalY, terminalPaint);

        return bitmap;
    }
}


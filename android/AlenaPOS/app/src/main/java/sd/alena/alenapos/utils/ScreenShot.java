package sd.alena.alenapos.utils;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.View;

import androidx.core.content.FileProvider;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;

public class ScreenShot {

    public static void share(Activity activity) {

        Bitmap bitmap = takeScreenshot(activity);

        Uri uri = saveScreenshot(activity, bitmap);

        if (uri == null)
            return;

        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("image/png");
        intent.putExtra(Intent.EXTRA_STREAM, uri);
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);

        activity.startActivity(
                Intent.createChooser(intent, "Share Report")
        );
    }

    private static Bitmap takeScreenshot(Activity activity) {

        View root = activity.getWindow()
                .getDecorView()
                .getRootView();

        Bitmap bitmap = Bitmap.createBitmap(
                root.getWidth(),
                root.getHeight(),
                Bitmap.Config.ARGB_8888
        );

        Canvas canvas = new Canvas(bitmap);
        root.draw(canvas);

        return bitmap;
    }

    private static Uri saveScreenshot(Activity activity, Bitmap bitmap) {

        try {

            File file = new File(
                    activity.getCacheDir(),
                    "DetailedReport.png"
            );

            FileOutputStream out = new FileOutputStream(file);

            bitmap.compress(
                    Bitmap.CompressFormat.PNG,
                    100,
                    out
            );

            out.flush();
            out.close();

            return FileProvider.getUriForFile(
                    activity,
                    activity.getPackageName() + ".provider",
                    file
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
    public static Uri saveScreenshot(
            Activity activity,
            Bitmap bitmap,
            String fileName) {

        try {

            ContentValues values = new ContentValues();

            values.put(
                    MediaStore.Images.Media.DISPLAY_NAME,
                    fileName + ".png");

            values.put(
                    MediaStore.Images.Media.MIME_TYPE,
                    "image/png");

            values.put(
                    MediaStore.Images.Media.RELATIVE_PATH,
                    Environment.DIRECTORY_PICTURES + "/Alena");

            ContentResolver resolver =
                    activity.getContentResolver();

            Uri uri = resolver.insert(
                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
                    values);

            if (uri == null)
                return null;

            OutputStream outputStream =
                    resolver.openOutputStream(uri);

            bitmap.compress(
                    Bitmap.CompressFormat.PNG,
                    100,
                    outputStream);

            outputStream.flush();
            outputStream.close();

            return uri;

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }

    public static Uri captureAndSave(
            Activity activity,
            String fileName) {

        Bitmap bitmap =
                takeScreenshot(activity);

        return saveScreenshot(
                activity,
                bitmap,
                fileName + "_" + System.currentTimeMillis());
    }
}
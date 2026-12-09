package sd.alena.alenapos.utils;

import android.Manifest;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.os.Build;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class NotificationPermissionHelper {
    public static final int REQUEST_CODE = 1001;
    public static void requestPermission(
            Activity activity,
            Runnable callback
    ){


        if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU){


            if(ContextCompat.checkSelfPermission(
                    activity,
                    Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED){


                ActivityCompat.requestPermissions(
                        activity,
                        new String[]{
                                Manifest.permission.POST_NOTIFICATIONS
                        },
                        100
                );


                activity
                        .getWindow()
                        .getDecorView()
                        .postDelayed(
                                callback,
                                1000
                        );


            }else{


                callback.run();

            }


        }else{


            callback.run();

        }

    }
}

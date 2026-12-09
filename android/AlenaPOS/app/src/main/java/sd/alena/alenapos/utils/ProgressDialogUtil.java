package sd.alena.alenapos.utils;

import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.widget.TextView;

import sd.alena.alenapos.R;

public class ProgressDialogUtil {

    private final Dialog dialog;
    private final TextView tvMessage;
    private final Handler handler = new Handler();
    private int dotCount = 1;

    private final Runnable textRunnable = new Runnable() {
        @Override
        public void run() {
            dotCount++;
            if (dotCount > 3) dotCount = 1;

            StringBuilder dots = new StringBuilder();
            for (int i = 0; i < dotCount; i++) {
                dots.append(".");
            }

            tvMessage.setText("Please wait" + dots);
            handler.postDelayed(this, 500);
        }
    };

    public ProgressDialogUtil(Context context) {
        dialog = new Dialog(context, R.style.TransparentDimDialog);
        dialog.setCancelable(false);
        dialog.setContentView(R.layout.dialog_progress);
        tvMessage = dialog.findViewById(R.id.tvMessage);
    }

    public void show() {
        if (!dialog.isShowing()) {
            dialog.show();
            handler.post(textRunnable);
        }
    }

    public void dismiss() {
        if (dialog.isShowing()) {
            handler.removeCallbacks(textRunnable);
            dialog.dismiss();
        }
    }
}

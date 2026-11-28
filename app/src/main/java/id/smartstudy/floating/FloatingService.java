
package id.smartstudy.floating;

import android.app.Service;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.os.IBinder;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.WindowManager;
import android.widget.TextView;
import android.graphics.Typeface;

public class FloatingService extends Service {

    private WindowManager windowManager;
    private TextView bubble;

    @Override
    public void onCreate() {
        super.onCreate();

        windowManager = (WindowManager)
            getSystemService(WINDOW_SERVICE);

        bubble = new TextView(this);
        bubble.setText("S");
        bubble.setTextSize(22);
        bubble.setTypeface(null, Typeface.BOLD);
        bubble.setTextColor(Color.WHITE);
        bubble.setGravity(Gravity.CENTER);
        bubble.setBackgroundColor(Color.rgb(90, 70, 230));

        WindowManager.LayoutParams params =
            new WindowManager.LayoutParams(
                130,
                130,
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
                PixelFormat.TRANSLUCENT
            );

        params.gravity = Gravity.TOP | Gravity.START;
        params.x = 30;
        params.y = 300;

        bubble.setOnTouchListener((view, event) -> {
            if (event.getAction() == MotionEvent.ACTION_UP) {
                Intent intent = new Intent(
                    Intent.ACTION_VIEW,
                    android.net.Uri.parse("https://chatgpt.com")
                );
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                return true;
            }
            return true;
        });

        windowManager.addView(bubble, params);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (bubble != null) {
            windowManager.removeView(bubble);
        }
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}

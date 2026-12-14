package com.gta.game.ui;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.gta.game.R;

public class LoadingScreen {

    private Activity activity;
    private ConstraintLayout mainLayout;
    private Handler handler;
    private Runnable loadingRunnable;

    public LoadingScreen(Activity activity) {
        this.activity = activity;

        mainLayout = (ConstraintLayout) activity.getLayoutInflater()
                .inflate(R.layout.loadingscreen, null);

        activity.addContentView(mainLayout,
                new ConstraintLayout.LayoutParams(
                        ConstraintLayout.LayoutParams.MATCH_PARENT,
                        ConstraintLayout.LayoutParams.MATCH_PARENT));

        handler = new Handler(Looper.getMainLooper());
        startLoadingTimer();
    }

    private void startLoadingTimer() {
        if (loadingRunnable != null) {
            handler.removeCallbacks(loadingRunnable);
        }

        loadingRunnable = this::onLoadingComplete;
        handler.postDelayed(loadingRunnable, 10000);
    }

    private void onLoadingComplete() {
        Animation fadeOut = AnimationUtils.loadAnimation(
                activity, R.anim.fade_out);

        mainLayout.startAnimation(fadeOut);

        fadeOut.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) { }

            @Override
            public void onAnimationEnd(Animation animation) {
                hide();
            }

            @Override
            public void onAnimationRepeat(Animation animation) { }
        });
    }

    public void hide() {
        if (handler != null && loadingRunnable != null) {
            handler.removeCallbacks(loadingRunnable);
        }

        if (mainLayout != null) {
            mainLayout.setVisibility(View.GONE);
        }
    }

    public void show() {
        if (mainLayout != null) {
            mainLayout.clearAnimation();
            mainLayout.setVisibility(View.VISIBLE);
            startLoadingTimer();
        }
    }

    public void destroy() {
        hide();
        handler = null;
        loadingRunnable = null;
    }
}

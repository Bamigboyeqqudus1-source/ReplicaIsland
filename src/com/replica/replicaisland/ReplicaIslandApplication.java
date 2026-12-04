package com.replica.replicaisland;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.View;

/**
 * Not part of the 2010 game. Hides the status and navigation bars on modern
 * Android so the original fullscreen presentation is preserved. No gameplay
 * code runs here.
 */
public class ReplicaIslandApplication extends Application {
    private static final int IMMERSIVE =
            View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                    | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                    | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                    | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                    | View.SYSTEM_UI_FLAG_FULLSCREEN
                    | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY;

    @Override
    public void onCreate() {
        super.onCreate();
        registerActivityLifecycleCallbacks(new ActivityLifecycleCallbacks() {
            @Override
            public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
                applyImmersive(activity);
            }

            @Override
            public void onActivityStarted(Activity activity) {
                applyImmersive(activity);
            }

            @Override
            public void onActivityResumed(Activity activity) {
                applyImmersive(activity);
            }

            @Override
            public void onActivityPaused(Activity activity) {
            }

            @Override
            public void onActivityStopped(Activity activity) {
            }

            @Override
            public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            }

            @Override
            public void onActivityDestroyed(Activity activity) {
            }
        });
    }

    private static void applyImmersive(Activity activity) {
        final View decor = activity.getWindow().getDecorView();
        decor.setSystemUiVisibility(IMMERSIVE);
        decor.setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() {
            @Override
            public void onSystemUiVisibilityChange(int visibility) {
                if ((visibility & View.SYSTEM_UI_FLAG_FULLSCREEN) == 0) {
                    decor.setSystemUiVisibility(IMMERSIVE);
                }
            }
        });
    }
}

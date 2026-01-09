package o4;

import android.app.Activity;
import android.content.Intent;
import com.cv.docscanner.Splash.ProductTourActivity;
/* compiled from: SplashScreenHelper.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static String f49388a = "FIRST_KEY1";

    public static boolean a(Activity activity) {
        if (activity.getIntent() != null && activity.getIntent().getBooleanExtra("TOUR_ACTIVITY_ENDED_KEY", false)) {
            return false;
        }
        if (!com.cv.lufick.common.helper.c.d().f().d(f49388a, true) && !com.cv.lufick.common.helper.c.d().f().d("ALWAYS_SHOW_INTRO_SCREEN_ON_START", false)) {
            return false;
        }
        activity.startActivity(new Intent(activity, ProductTourActivity.class));
        activity.finish();
        return true;
    }
}

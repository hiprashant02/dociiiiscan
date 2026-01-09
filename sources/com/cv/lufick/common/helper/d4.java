package com.cv.lufick.common.helper;

import android.app.Activity;
import android.widget.Toast;
/* compiled from: ScreenOrientation.java */
/* loaded from: classes2.dex */
public class d4 {
    public static void a(Activity activity) {
        try {
            if (activity.getResources().getConfiguration().orientation == 2) {
                activity.setRequestedOrientation(6);
            } else {
                activity.setRequestedOrientation(7);
            }
        } catch (Exception e10) {
            String h10 = o6.a.h(e10);
            w4.v("ScreenOrientation screen orientation error = " + h10);
            Toast.makeText(activity, h10, 0).show();
        }
    }

    public static void b(Activity activity) {
        try {
            activity.setRequestedOrientation(14);
        } catch (Exception e10) {
            String h10 = o6.a.h(e10);
            w4.v("ScreenOrientation screen orientation error = " + h10);
            Toast.makeText(activity, h10, 0).show();
        }
    }
}

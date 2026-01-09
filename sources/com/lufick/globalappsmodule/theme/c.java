package com.lufick.globalappsmodule.theme;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
/* compiled from: ThemeHelper.java */
/* loaded from: classes4.dex */
public class c {
    public static String a() {
        return vf.a.c().f(a.LAST_SELECTED_THEME_TEMPLATE, "AppDefaultTheme");
    }

    public static void b(Activity activity) {
        try {
            Intent intent = new Intent(activity, activity.getClass());
            Bundle extras = activity.getIntent().getExtras();
            if (extras != null) {
                intent.putExtras(extras);
            }
            androidx.core.content.b.startActivity(activity, intent, androidx.core.app.c.a(activity, 17432576, 17432577).b());
            activity.finish();
        } catch (Exception e10) {
            vf.b.a(e10);
            activity.recreate();
        }
    }
}

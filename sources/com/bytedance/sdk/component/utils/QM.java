package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.content.res.Configuration;
import java.util.Locale;
/* loaded from: classes.dex */
public class QM {
    private static Context Ry;

    public static void Ry(Context context, String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        try {
            Ry = context.createConfigurationContext(tU(context, str, str2));
        } catch (Throwable th2) {
            AC.tU(th2.getMessage());
        }
        vv.Ry(Ry);
    }

    private static Configuration tU(Context context, String str, String str2) {
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(new Locale(str, str2));
        return configuration;
    }
}

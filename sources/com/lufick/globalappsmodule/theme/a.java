package com.lufick.globalappsmodule.theme;

import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.d;
import com.lufick.globalappsmodule.R$style;
import java.util.Iterator;
/* compiled from: ApplyCustomTheme.java */
/* loaded from: classes4.dex */
public abstract class a extends d {
    public static String LAST_SELECTED_THEME_TEMPLATE = "LAST_SELECTED_THEME_TEMPLATE";
    public static final String PREMIUM_THEME_PAID_CHECK = "PREMIUM_THEME_PAID_CHECK";
    public static final String VIP_PAID_THEME_CHECK = "VIP_PAID_THEME_CHECK";
    public boolean isAutoThemeChangeAllowed = true;
    String themeKey;

    public static fg.b getCurrentThemeColorScheme() {
        String a10 = c.a();
        if (!TextUtils.isEmpty(a10)) {
            Iterator<Object> it2 = b.a(true).iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (next instanceof fg.b) {
                    fg.b bVar = (fg.b) next;
                    if (TextUtils.equals(bVar.f42603a, a10)) {
                        return bVar;
                    }
                }
            }
        }
        return new fg.b("AppDefaultTheme", R$style.AppDefaultTheme, "AppDefaultTheme");
    }

    public static int getThemeIntSafe() {
        try {
            int i10 = getCurrentThemeColorScheme().f42604b;
            if (i10 != 0) {
                return i10;
            }
        } catch (Throwable th2) {
            vf.b.a(th2);
        }
        return R$style.AppDefaultTheme;
    }

    public boolean isAutoThemeAllowed() {
        return this.isAutoThemeChangeAllowed;
    }

    @Override // androidx.appcompat.app.d, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setSystemDefaultTheme(configuration);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        setThemeStyles();
        super.onCreate(bundle);
        this.themeKey = c.a();
        b.i(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.j, android.app.Activity
    public void onResume() {
        super.onResume();
        if (!TextUtils.isEmpty(this.themeKey) && !TextUtils.equals(this.themeKey, c.a())) {
            recreate();
        }
    }

    public void resetTheme(String str) {
        vf.a.c().h(LAST_SELECTED_THEME_TEMPLATE, str);
        setThemeStyles();
        recreate();
    }

    public void setSystemDefaultTheme(Configuration configuration) {
        String replace;
        if (vf.a.c().d("system_theme_key", false) && isAutoThemeAllowed()) {
            String a10 = c.a();
            int i10 = configuration.uiMode & 48;
            if (i10 != 16) {
                if (i10 != 32) {
                    replace = null;
                } else if (a10.contains("_Light")) {
                    replace = a10.replace("_Light", "_Dark");
                } else if (a10.contains("_White")) {
                    replace = a10.replace("_White", "_Black");
                } else {
                    if (TextUtils.equals(a10, "AppDefaultTheme")) {
                        replace = "Theme_4389_Dark";
                    }
                    replace = a10;
                }
            } else if (a10.contains("_Dark")) {
                replace = a10.replace("_Dark", "_Light");
            } else {
                if (a10.contains("_Black")) {
                    replace = a10.replace("_Black", "_White");
                }
                replace = a10;
            }
            if (!TextUtils.equals(replace, a10)) {
                resetTheme(replace);
            }
        }
    }

    public void setThemeStyles() {
        int i10;
        boolean z10 = false;
        try {
            fg.b currentThemeColorScheme = getCurrentThemeColorScheme();
            if (currentThemeColorScheme != null && (i10 = currentThemeColorScheme.f42604b) != 0) {
                setTheme(i10);
                z10 = true;
            }
        } catch (Throwable th2) {
            vf.b.a(th2);
        }
        if (!z10) {
            super.setTheme(R$style.AppDefaultTheme);
        }
    }
}

package com.cv.lufick.common.helper;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import com.cv.docscanner.R;
import java.util.Locale;
import java.util.concurrent.Callable;
/* compiled from: LocaleHelper.java */
/* loaded from: classes2.dex */
public class p2 {

    /* compiled from: LocaleHelper.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f13560a;

        public a(String str) {
            this.f13560a = str;
        }
    }

    public static void b(final Context context, final Locale locale, u4 u4Var) {
        try {
            if (u4Var.d("IS_LANGUAGE_TRANSLATE_WARNING_SHOWN", false) || e(locale)) {
                return;
            }
            m2.e.d(new Callable() { // from class: com.cv.lufick.common.helper.o2
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Object f10;
                    f10 = p2.f(locale, context);
                    return f10;
                }
            });
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private static Locale c(String str) {
        if (str != null && str.equals("pt-rBR")) {
            return new Locale("pt", "BR");
        }
        if (str != null) {
            return new Locale(str);
        }
        return Locale.getDefault();
    }

    public static Locale d(Context context) {
        try {
            return androidx.core.os.f.a(context.getResources().getConfiguration()).c(0);
        } catch (Exception unused) {
            return Locale.getDefault();
        }
    }

    public static boolean e(Locale locale) {
        if (locale == null) {
            return false;
        }
        if (!locale.getLanguage().equals(new Locale("en").getLanguage()) && !locale.getLanguage().equals(new Locale("hi").getLanguage())) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object f(Locale locale, Context context) {
        String[] stringArray;
        try {
            Thread.sleep(2000L);
            if (locale != null && !locale.getLanguage().equals(new Locale("en").getLanguage())) {
                for (String str : context.getResources().getStringArray(R.array.language_code)) {
                    if (!TextUtils.isEmpty(str)) {
                        Locale locale2 = new Locale(str);
                        String language = locale2.getLanguage();
                        String displayName = locale2.getDisplayName();
                        if (TextUtils.equals(locale.getLanguage(), language)) {
                            to.c.d().p(new a(displayName));
                            return null;
                        }
                    }
                }
                return null;
            }
            return null;
        } catch (Exception e10) {
            o6.a.h(e10);
            return null;
        }
    }

    public static Context g(Context context, u4 u4Var) {
        try {
            String j10 = u4Var.j("SELECTED_LANGUAGE_KEY", null);
            if (TextUtils.isEmpty(j10)) {
                Locale locale = c.f13325b;
                if (locale != null) {
                    h(context, locale);
                }
                return context;
            }
            return h(context, c(j10));
        } catch (Exception unused) {
            return context;
        }
    }

    public static Context h(Context context, Locale locale) {
        if (locale == null) {
            return context;
        }
        return i(context, locale);
    }

    private static Context i(Context context, Locale locale) {
        Locale.setDefault(locale);
        Configuration configuration = context.getResources().getConfiguration();
        configuration.setLocale(locale);
        configuration.setLayoutDirection(locale);
        j(context, locale);
        return context.createConfigurationContext(configuration);
    }

    private static Context j(Context context, Locale locale) {
        Locale.setDefault(locale);
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        configuration.locale = locale;
        configuration.setLayoutDirection(locale);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        return context;
    }
}

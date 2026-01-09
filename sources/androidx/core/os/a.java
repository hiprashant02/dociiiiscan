package androidx.core.os;

import android.os.Build;
import java.util.Locale;
/* compiled from: BuildCompat.java */
/* loaded from: classes.dex */
public class a {
    protected static boolean a(String str, String str2) {
        if ("REL".equals(str2)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        if (str2.toUpperCase(locale).compareTo(str.toUpperCase(locale)) < 0) {
            return false;
        }
        return true;
    }

    @Deprecated
    public static boolean b() {
        if (Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        return false;
    }

    public static boolean c() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 33 && (i10 < 32 || !a("Tiramisu", Build.VERSION.CODENAME))) {
            return false;
        }
        return true;
    }

    public static boolean d() {
        if (Build.VERSION.SDK_INT >= 33 && a("UpsideDownCake", Build.VERSION.CODENAME)) {
            return true;
        }
        return false;
    }
}

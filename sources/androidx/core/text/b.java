package androidx.core.text;

import android.icu.util.ULocale;
import java.util.Locale;
/* compiled from: ICUCompat.java */
/* loaded from: classes.dex */
public final class b {

    /* compiled from: ICUCompat.java */
    /* loaded from: classes.dex */
    static class a {
        static ULocale a(Object obj) {
            return ULocale.addLikelySubtags((ULocale) obj);
        }

        static ULocale b(Locale locale) {
            return ULocale.forLocale(locale);
        }

        static String c(Object obj) {
            return ((ULocale) obj).getScript();
        }
    }

    public static String a(Locale locale) {
        return a.c(a.a(a.b(locale)));
    }
}

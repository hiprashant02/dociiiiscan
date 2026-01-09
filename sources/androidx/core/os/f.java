package androidx.core.os;

import android.content.res.Configuration;
import android.os.LocaleList;
/* compiled from: ConfigurationCompat.java */
/* loaded from: classes.dex */
public final class f {

    /* compiled from: ConfigurationCompat.java */
    /* loaded from: classes.dex */
    static class a {
        static LocaleList a(Configuration configuration) {
            return configuration.getLocales();
        }
    }

    public static k a(Configuration configuration) {
        return k.h(a.a(configuration));
    }
}

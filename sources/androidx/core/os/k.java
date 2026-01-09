package androidx.core.os;

import android.os.LocaleList;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.Locale;
/* compiled from: LocaleListCompat.java */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: b  reason: collision with root package name */
    private static final k f4686b = a(new Locale[0]);

    /* renamed from: a  reason: collision with root package name */
    private final l f4687a;

    /* compiled from: LocaleListCompat.java */
    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final Locale[] f4688a = {new Locale("en", "XA"), new Locale("ar", "XB")};

        static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }

        private static boolean b(Locale locale) {
            for (Locale locale2 : f4688a) {
                if (locale2.equals(locale)) {
                    return true;
                }
            }
            return false;
        }

        static boolean c(Locale locale, Locale locale2) {
            if (locale.equals(locale2)) {
                return true;
            }
            if (!locale.getLanguage().equals(locale2.getLanguage()) || b(locale) || b(locale2)) {
                return false;
            }
            String a10 = androidx.core.text.b.a(locale);
            if (a10.isEmpty()) {
                String country = locale.getCountry();
                if (country.isEmpty() || country.equals(locale2.getCountry())) {
                    return true;
                }
                return false;
            }
            return a10.equals(androidx.core.text.b.a(locale2));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LocaleListCompat.java */
    /* loaded from: classes.dex */
    public static class b {
        static LocaleList a(Locale... localeArr) {
            return new LocaleList(localeArr);
        }

        static LocaleList b() {
            return LocaleList.getAdjustedDefault();
        }

        static LocaleList c() {
            return LocaleList.getDefault();
        }
    }

    private k(l lVar) {
        this.f4687a = lVar;
    }

    public static k a(Locale... localeArr) {
        return h(b.a(localeArr));
    }

    public static k b(String str) {
        if (str != null && !str.isEmpty()) {
            String[] split = str.split(SchemaConstants.SEPARATOR_COMMA, -1);
            int length = split.length;
            Locale[] localeArr = new Locale[length];
            for (int i10 = 0; i10 < length; i10++) {
                localeArr[i10] = a.a(split[i10]);
            }
            return a(localeArr);
        }
        return d();
    }

    public static k d() {
        return f4686b;
    }

    public static k h(LocaleList localeList) {
        return new k(new m(localeList));
    }

    public Locale c(int i10) {
        return this.f4687a.get(i10);
    }

    public boolean e() {
        return this.f4687a.isEmpty();
    }

    public boolean equals(Object obj) {
        if ((obj instanceof k) && this.f4687a.equals(((k) obj).f4687a)) {
            return true;
        }
        return false;
    }

    public int f() {
        return this.f4687a.size();
    }

    public String g() {
        return this.f4687a.a();
    }

    public int hashCode() {
        return this.f4687a.hashCode();
    }

    public String toString() {
        return this.f4687a.toString();
    }
}

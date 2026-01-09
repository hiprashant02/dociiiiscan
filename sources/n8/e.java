package n8;

import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.util.Locale;
/* compiled from: DbxRequestConfig.java */
/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private final String f49163a;

    /* renamed from: b  reason: collision with root package name */
    private final String f49164b;

    /* renamed from: c  reason: collision with root package name */
    private final o8.a f49165c;

    /* renamed from: d  reason: collision with root package name */
    private final int f49166d;

    /* compiled from: DbxRequestConfig.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final String f49167a;

        /* renamed from: b  reason: collision with root package name */
        private String f49168b;

        /* renamed from: c  reason: collision with root package name */
        private o8.a f49169c;

        /* renamed from: d  reason: collision with root package name */
        private int f49170d;

        public e a() {
            return new e(this.f49167a, this.f49168b, this.f49169c, this.f49170d);
        }

        private b(String str) {
            this.f49167a = str;
            this.f49168b = null;
            this.f49169c = o8.b.f49442e;
            this.f49170d = 0;
        }
    }

    public static b e(String str) {
        if (str != null) {
            return new b(str);
        }
        throw new NullPointerException("clientIdentifier");
    }

    private static String f(String str) {
        String str2;
        if (str == null) {
            return null;
        }
        if (!str.contains("_")) {
            return str;
        }
        if (str.startsWith("_")) {
            return str;
        }
        String[] split = str.split("_", 3);
        String str3 = split[0];
        String str4 = split[1];
        if (split.length == 3) {
            str2 = split[2];
        } else {
            str2 = "";
        }
        return g(new Locale(str3, str4, str2));
    }

    private static String g(Locale locale) {
        if (locale == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(locale.getLanguage().toLowerCase());
        if (!locale.getCountry().isEmpty()) {
            sb2.append(CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR);
            sb2.append(locale.getCountry().toUpperCase());
        }
        return sb2.toString();
    }

    public String a() {
        return this.f49163a;
    }

    public o8.a b() {
        return this.f49165c;
    }

    public int c() {
        return this.f49166d;
    }

    public String d() {
        return this.f49164b;
    }

    private e(String str, String str2, o8.a aVar, int i10) {
        if (str == null) {
            throw new NullPointerException("clientIdentifier");
        }
        if (aVar == null) {
            throw new NullPointerException("httpRequestor");
        }
        if (i10 >= 0) {
            this.f49163a = str;
            this.f49164b = f(str2);
            this.f49165c = aVar;
            this.f49166d = i10;
            return;
        }
        throw new IllegalArgumentException("maxRetries");
    }
}

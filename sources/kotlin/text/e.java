package kotlin.text;

import java.nio.charset.Charset;
/* compiled from: Charsets.kt */
/* loaded from: classes5.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static final e f48075a = new e();

    /* renamed from: b  reason: collision with root package name */
    public static final Charset f48076b;

    /* renamed from: c  reason: collision with root package name */
    public static final Charset f48077c;

    /* renamed from: d  reason: collision with root package name */
    public static final Charset f48078d;

    /* renamed from: e  reason: collision with root package name */
    public static final Charset f48079e;

    /* renamed from: f  reason: collision with root package name */
    public static final Charset f48080f;

    /* renamed from: g  reason: collision with root package name */
    public static final Charset f48081g;

    /* renamed from: h  reason: collision with root package name */
    private static volatile Charset f48082h;

    /* renamed from: i  reason: collision with root package name */
    private static volatile Charset f48083i;

    static {
        Charset forName = Charset.forName("UTF-8");
        kotlin.jvm.internal.r.f(forName, "forName(...)");
        f48076b = forName;
        Charset forName2 = Charset.forName("UTF-16");
        kotlin.jvm.internal.r.f(forName2, "forName(...)");
        f48077c = forName2;
        Charset forName3 = Charset.forName("UTF-16BE");
        kotlin.jvm.internal.r.f(forName3, "forName(...)");
        f48078d = forName3;
        Charset forName4 = Charset.forName("UTF-16LE");
        kotlin.jvm.internal.r.f(forName4, "forName(...)");
        f48079e = forName4;
        Charset forName5 = Charset.forName("US-ASCII");
        kotlin.jvm.internal.r.f(forName5, "forName(...)");
        f48080f = forName5;
        Charset forName6 = Charset.forName("ISO-8859-1");
        kotlin.jvm.internal.r.f(forName6, "forName(...)");
        f48081g = forName6;
    }

    private e() {
    }

    public final Charset a() {
        Charset charset = f48083i;
        if (charset == null) {
            Charset forName = Charset.forName("UTF-32BE");
            kotlin.jvm.internal.r.f(forName, "forName(...)");
            f48083i = forName;
            return forName;
        }
        return charset;
    }

    public final Charset b() {
        Charset charset = f48082h;
        if (charset == null) {
            Charset forName = Charset.forName("UTF-32LE");
            kotlin.jvm.internal.r.f(forName, "forName(...)");
            f48082h = forName;
            return forName;
        }
        return charset;
    }
}

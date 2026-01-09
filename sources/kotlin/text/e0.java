package kotlin.text;

import kotlin.KotlinNothingValueException;
import okhttp3.internal.http2.Settings;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: UStrings.kt */
/* loaded from: classes5.dex */
public final class e0 {
    public static final byte a(String str) {
        kotlin.jvm.internal.r.g(str, "<this>");
        xj.v b10 = b(str);
        if (b10 != null) {
            return b10.f();
        }
        t.o(str);
        throw new KotlinNothingValueException();
    }

    public static final xj.v b(String str) {
        kotlin.jvm.internal.r.g(str, "<this>");
        return c(str, 10);
    }

    public static final xj.v c(String str, int i10) {
        int compare;
        kotlin.jvm.internal.r.g(str, "<this>");
        xj.x f10 = f(str, i10);
        if (f10 == null) {
            return null;
        }
        int f11 = f10.f();
        compare = Integer.compare(f11 ^ Integer.MIN_VALUE, xj.x.b(LoaderCallbackInterface.INIT_FAILED) ^ Integer.MIN_VALUE);
        if (compare > 0) {
            return null;
        }
        return xj.v.a(xj.v.b((byte) f11));
    }

    public static final int d(String str) {
        kotlin.jvm.internal.r.g(str, "<this>");
        xj.x e10 = e(str);
        if (e10 != null) {
            return e10.f();
        }
        t.o(str);
        throw new KotlinNothingValueException();
    }

    public static final xj.x e(String str) {
        kotlin.jvm.internal.r.g(str, "<this>");
        return f(str, 10);
    }

    public static final xj.x f(String str, int i10) {
        int i11;
        int compare;
        int compare2;
        int compare3;
        kotlin.jvm.internal.r.g(str, "<this>");
        c.a(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i12 = 0;
        char charAt = str.charAt(0);
        if (kotlin.jvm.internal.r.i(charAt, 48) < 0) {
            i11 = 1;
            if (length == 1 || charAt != '+') {
                return null;
            }
        } else {
            i11 = 0;
        }
        int b10 = xj.x.b(i10);
        int i13 = 119304647;
        while (i11 < length) {
            int b11 = c.b(str.charAt(i11), i10);
            if (b11 >= 0) {
                compare = Integer.compare(i12 ^ Integer.MIN_VALUE, i13 ^ Integer.MIN_VALUE);
                if (compare > 0) {
                    if (i13 == 119304647) {
                        i13 = d0.a(-1, b10);
                        compare3 = Integer.compare(i12 ^ Integer.MIN_VALUE, i13 ^ Integer.MIN_VALUE);
                        if (compare3 > 0) {
                        }
                    }
                    return null;
                }
                int b12 = xj.x.b(i12 * b10);
                int b13 = xj.x.b(xj.x.b(b11) + b12);
                compare2 = Integer.compare(b13 ^ Integer.MIN_VALUE, b12 ^ Integer.MIN_VALUE);
                if (compare2 < 0) {
                    return null;
                }
                i11++;
                i12 = b13;
            } else {
                return null;
            }
        }
        return xj.x.a(i12);
    }

    public static final long g(String str) {
        kotlin.jvm.internal.r.g(str, "<this>");
        xj.z h10 = h(str);
        if (h10 != null) {
            return h10.f();
        }
        t.o(str);
        throw new KotlinNothingValueException();
    }

    public static final xj.z h(String str) {
        kotlin.jvm.internal.r.g(str, "<this>");
        return i(str, 10);
    }

    public static final xj.z i(String str, int i10) {
        int b10;
        int compare;
        int compare2;
        int compare3;
        kotlin.jvm.internal.r.g(str, "<this>");
        c.a(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i11 = 0;
        char charAt = str.charAt(0);
        if (kotlin.jvm.internal.r.i(charAt, 48) < 0) {
            i11 = 1;
            if (length == 1 || charAt != '+') {
                return null;
            }
        }
        long b11 = xj.z.b(i10);
        long j10 = 0;
        long j11 = 512409557603043100L;
        while (i11 < length) {
            if (c.b(str.charAt(i11), i10) >= 0) {
                compare = Long.compare(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE);
                if (compare > 0) {
                    if (j11 == 512409557603043100L) {
                        j11 = c0.a(-1L, b11);
                        compare3 = Long.compare(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE);
                        if (compare3 > 0) {
                        }
                    }
                    return null;
                }
                long b12 = xj.z.b(j10 * b11);
                long b13 = xj.z.b(xj.z.b(xj.x.b(b10) & 4294967295L) + b12);
                compare2 = Long.compare(b13 ^ Long.MIN_VALUE, b12 ^ Long.MIN_VALUE);
                if (compare2 < 0) {
                    return null;
                }
                i11++;
                j10 = b13;
            } else {
                return null;
            }
        }
        return xj.z.a(j10);
    }

    public static final short j(String str) {
        kotlin.jvm.internal.r.g(str, "<this>");
        xj.c0 k10 = k(str);
        if (k10 != null) {
            return k10.f();
        }
        t.o(str);
        throw new KotlinNothingValueException();
    }

    public static final xj.c0 k(String str) {
        kotlin.jvm.internal.r.g(str, "<this>");
        return l(str, 10);
    }

    public static final xj.c0 l(String str, int i10) {
        int compare;
        kotlin.jvm.internal.r.g(str, "<this>");
        xj.x f10 = f(str, i10);
        if (f10 == null) {
            return null;
        }
        int f11 = f10.f();
        compare = Integer.compare(f11 ^ Integer.MIN_VALUE, xj.x.b(Settings.DEFAULT_INITIAL_WINDOW_SIZE) ^ Integer.MIN_VALUE);
        if (compare > 0) {
            return null;
        }
        return xj.c0.a(xj.c0.b((short) f11));
    }
}

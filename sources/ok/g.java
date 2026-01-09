package ok;

import kotlin.jvm.internal.r;
import ok.b;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: _Ranges.kt */
/* loaded from: classes5.dex */
public class g extends f {
    public static int b(int i10, int i11) {
        if (i10 < i11) {
            return i11;
        }
        return i10;
    }

    public static long c(long j10, long j11) {
        if (j10 < j11) {
            return j11;
        }
        return j10;
    }

    public static int d(int i10, int i11) {
        if (i10 > i11) {
            return i11;
        }
        return i10;
    }

    public static long e(long j10, long j11) {
        if (j10 > j11) {
            return j11;
        }
        return j10;
    }

    public static int f(int i10, int i11, int i12) {
        if (i11 <= i12) {
            if (i10 < i11) {
                return i11;
            }
            if (i10 > i12) {
                return i12;
            }
            return i10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i12 + " is less than minimum " + i11 + '.');
    }

    public static long g(long j10, long j11, long j12) {
        if (j11 <= j12) {
            if (j10 < j11) {
                return j11;
            }
            if (j10 > j12) {
                return j12;
            }
            return j10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j12 + " is less than minimum " + j11 + '.');
    }

    public static b h(int i10, int i11) {
        return b.f49577d.a(i10, i11, -1);
    }

    public static /* synthetic */ boolean i(a aVar, float f10) {
        r.g(aVar, "<this>");
        Integer k10 = k(f10);
        if (k10 != null) {
            return aVar.a(k10);
        }
        return false;
    }

    public static b j(b bVar, int i10) {
        boolean z10;
        r.g(bVar, "<this>");
        if (i10 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        f.a(z10, Integer.valueOf(i10));
        b.a aVar = b.f49577d;
        int b10 = bVar.b();
        int c10 = bVar.c();
        if (bVar.d() <= 0) {
            i10 = -i10;
        }
        return aVar.a(b10, c10, i10);
    }

    public static final Integer k(float f10) {
        boolean z10 = false;
        if (-2.14748365E9f <= f10 && f10 <= 2.14748365E9f) {
            z10 = true;
        }
        if (z10) {
            return Integer.valueOf((int) f10);
        }
        return null;
    }

    public static d l(int i10, int i11) {
        if (i11 <= Integer.MIN_VALUE) {
            return d.f49585e.a();
        }
        return new d(i10, i11 - 1);
    }
}

package xj;
/* compiled from: UnsignedJVM.kt */
/* loaded from: classes5.dex */
public final class g0 {
    public static final int a(int i10, int i11) {
        return kotlin.jvm.internal.r.i(i10 ^ Integer.MIN_VALUE, i11 ^ Integer.MIN_VALUE);
    }

    public static final int b(long j10, long j11) {
        return kotlin.jvm.internal.r.j(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE);
    }

    public static final String c(long j10, int i10) {
        int a10;
        int a11;
        int a12;
        if (j10 >= 0) {
            a12 = kotlin.text.c.a(i10);
            String l10 = Long.toString(j10, a12);
            kotlin.jvm.internal.r.f(l10, "toString(...)");
            return l10;
        }
        long j11 = i10;
        long j12 = ((j10 >>> 1) / j11) << 1;
        long j13 = j10 - (j12 * j11);
        if (j13 >= j11) {
            j13 -= j11;
            j12++;
        }
        StringBuilder sb2 = new StringBuilder();
        a10 = kotlin.text.c.a(i10);
        String l11 = Long.toString(j12, a10);
        kotlin.jvm.internal.r.f(l11, "toString(...)");
        sb2.append(l11);
        a11 = kotlin.text.c.a(i10);
        String l12 = Long.toString(j13, a11);
        kotlin.jvm.internal.r.f(l12, "toString(...)");
        sb2.append(l12);
        return sb2.toString();
    }
}

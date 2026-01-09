package rk;

import kotlin.jvm.internal.r;
import kotlin.time.DurationUnit;
import ok.g;
/* compiled from: Duration.kt */
/* loaded from: classes5.dex */
public final class c {
    public static final /* synthetic */ long a(long j10, int i10) {
        return i(j10, i10);
    }

    public static final /* synthetic */ long b(long j10) {
        return j(j10);
    }

    public static final /* synthetic */ long c(long j10) {
        return k(j10);
    }

    public static final /* synthetic */ long d(long j10) {
        return l(j10);
    }

    public static final /* synthetic */ long e(long j10) {
        return m(j10);
    }

    public static final /* synthetic */ long f(long j10) {
        return n(j10);
    }

    public static final /* synthetic */ long g(long j10) {
        return o(j10);
    }

    public static final /* synthetic */ long h(String str, boolean z10) {
        return p(str, z10);
    }

    public static final long i(long j10, int i10) {
        return a.h((j10 << 1) + i10);
    }

    public static final long j(long j10) {
        return a.h((j10 << 1) + 1);
    }

    public static final long k(long j10) {
        long g10;
        boolean z10 = false;
        if (-4611686018426L <= j10 && j10 < 4611686018427L) {
            z10 = true;
        }
        if (!z10) {
            g10 = g.g(j10, -4611686018427387903L, 4611686018427387903L);
            return j(g10);
        }
        return l(n(j10));
    }

    public static final long l(long j10) {
        return a.h(j10 << 1);
    }

    public static final long m(long j10) {
        boolean z10 = false;
        if (-4611686018426999999L <= j10 && j10 < 4611686018427000000L) {
            z10 = true;
        }
        if (z10) {
            return l(j10);
        }
        return j(o(j10));
    }

    public static final long n(long j10) {
        return j10 * 1000000;
    }

    public static final long o(long j10) {
        return j10 / 1000000;
    }

    /* JADX WARN: Removed duplicated region for block: B:217:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0091 A[LOOP:1: B:232:0x006b->B:247:0x0091, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:364:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x009b A[EDGE_INSN: B:379:0x009b->B:249:0x009b ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long p(java.lang.String r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: rk.c.p(java.lang.String, boolean):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final long q(java.lang.String r7) {
        /*
            int r0 = r7.length()
            r1 = 0
            r2 = 2
            r3 = 1
            r4 = 0
            if (r0 <= 0) goto L18
            java.lang.String r5 = "+-"
            char r6 = r7.charAt(r4)
            boolean r5 = kotlin.text.j.P(r5, r6, r4, r2, r1)
            if (r5 == 0) goto L18
            r5 = r3
            goto L19
        L18:
            r5 = r4
        L19:
            int r0 = r0 - r5
            r6 = 16
            if (r0 <= r6) goto L6c
            ok.d r0 = new ok.d
            int r6 = kotlin.text.j.U(r7)
            r0.<init>(r5, r6)
            boolean r5 = r0 instanceof java.util.Collection
            if (r5 == 0) goto L36
            r5 = r0
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L36
        L34:
            r0 = r3
            goto L59
        L36:
            java.util.Iterator r0 = r0.iterator()
        L3a:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L34
            r5 = r0
            yj.h0 r5 = (yj.h0) r5
            int r5 = r5.a()
            char r5 = r7.charAt(r5)
            r6 = 48
            if (r6 > r5) goto L55
            r6 = 58
            if (r5 >= r6) goto L55
            r5 = r3
            goto L56
        L55:
            r5 = r4
        L56:
            if (r5 != 0) goto L3a
            r0 = r4
        L59:
            if (r0 == 0) goto L6c
            char r7 = r7.charAt(r4)
            r0 = 45
            if (r7 != r0) goto L66
            r0 = -9223372036854775808
            goto L6b
        L66:
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L6b:
            return r0
        L6c:
            java.lang.String r0 = "+"
            boolean r0 = kotlin.text.j.K(r7, r0, r4, r2, r1)
            if (r0 == 0) goto L78
            java.lang.String r7 = kotlin.text.j.V0(r7, r3)
        L78:
            long r0 = java.lang.Long.parseLong(r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: rk.c.q(java.lang.String):long");
    }

    public static final long r(double d10, DurationUnit unit) {
        long c10;
        long c11;
        r.g(unit, "unit");
        double a10 = d.a(d10, unit, DurationUnit.NANOSECONDS);
        boolean z10 = true;
        if (!Double.isNaN(a10)) {
            c10 = lk.c.c(a10);
            if (-4611686018426999999L > c10 || c10 >= 4611686018427000000L) {
                z10 = false;
            }
            if (!z10) {
                c11 = lk.c.c(d.a(d10, unit, DurationUnit.MILLISECONDS));
                return k(c11);
            }
            return l(c10);
        }
        throw new IllegalArgumentException("Duration value cannot be NaN.".toString());
    }

    public static final long s(long j10, DurationUnit unit) {
        long g10;
        r.g(unit, "unit");
        DurationUnit durationUnit = DurationUnit.NANOSECONDS;
        long c10 = d.c(4611686018426999999L, durationUnit, unit);
        boolean z10 = false;
        if ((-c10) <= j10 && j10 <= c10) {
            z10 = true;
        }
        if (!z10) {
            g10 = g.g(d.b(j10, unit, DurationUnit.MILLISECONDS), -4611686018427387903L, 4611686018427387903L);
            return j(g10);
        }
        return l(d.c(j10, unit, durationUnit));
    }
}

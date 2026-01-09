package rk;

import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlin.text.x;
import kotlin.time.DurationUnit;
import ok.g;
import okhttp3.internal.http2.Http2Connection;
/* compiled from: Duration.kt */
/* loaded from: classes5.dex */
public final class a implements Comparable<a> {

    /* renamed from: b  reason: collision with root package name */
    public static final C0692a f51954b = new C0692a(null);

    /* renamed from: c  reason: collision with root package name */
    private static final long f51955c = h(0);

    /* renamed from: d  reason: collision with root package name */
    private static final long f51956d = c.b(4611686018427387903L);

    /* renamed from: e  reason: collision with root package name */
    private static final long f51957e = c.b(-4611686018427387903L);

    /* renamed from: a  reason: collision with root package name */
    private final long f51958a;

    /* compiled from: Duration.kt */
    /* renamed from: rk.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static final class C0692a {
        private C0692a() {
        }

        public /* synthetic */ C0692a(j jVar) {
            this();
        }

        public final long a() {
            return a.f51956d;
        }

        public final long b() {
            return a.f51955c;
        }

        public final long c(String value) {
            r.g(value, "value");
            try {
                return c.h(value, true);
            } catch (IllegalArgumentException e10) {
                throw new IllegalArgumentException("Invalid ISO duration string format: '" + value + "'.", e10);
            }
        }
    }

    private /* synthetic */ a(long j10) {
        this.f51958a = j10;
    }

    public static final boolean A(long j10) {
        if (j10 < 0) {
            return true;
        }
        return false;
    }

    public static final long B(long j10, long j11) {
        if (z(j10)) {
            if (!w(j11) && (j11 ^ j10) < 0) {
                throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
            }
            return j10;
        } else if (z(j11)) {
            return j11;
        } else {
            if ((((int) j10) & 1) == (((int) j11) & 1)) {
                long u10 = u(j10) + u(j11);
                if (y(j10)) {
                    return c.e(u10);
                }
                return c.c(u10);
            } else if (x(j10)) {
                return c(j10, u(j10), u(j11));
            } else {
                return c(j10, u(j11), u(j10));
            }
        }
    }

    public static final String C(long j10) {
        boolean z10;
        boolean z11;
        StringBuilder sb2 = new StringBuilder();
        if (A(j10)) {
            sb2.append('-');
        }
        sb2.append("PT");
        long j11 = j(j10);
        long m10 = m(j11);
        int q10 = q(j11);
        int s10 = s(j11);
        int r10 = r(j11);
        if (z(j10)) {
            m10 = 9999999999999L;
        }
        boolean z12 = true;
        if (m10 != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (s10 == 0 && r10 == 0) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (q10 == 0 && (!z11 || !z10)) {
            z12 = false;
        }
        if (z10) {
            sb2.append(m10);
            sb2.append('H');
        }
        if (z12) {
            sb2.append(q10);
            sb2.append('M');
        }
        if (z11 || (!z10 && !z12)) {
            d(j10, sb2, s10, r10, 9, "S", true);
        }
        return sb2.toString();
    }

    public static final long D(long j10, DurationUnit unit) {
        r.g(unit, "unit");
        if (j10 == f51956d) {
            return Long.MAX_VALUE;
        }
        if (j10 == f51957e) {
            return Long.MIN_VALUE;
        }
        return d.b(u(j10), t(j10), unit);
    }

    public static String E(long j10) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        if (j10 == 0) {
            return "0s";
        }
        if (j10 == f51956d) {
            return "Infinity";
        }
        if (j10 == f51957e) {
            return "-Infinity";
        }
        boolean A = A(j10);
        StringBuilder sb2 = new StringBuilder();
        if (A) {
            sb2.append('-');
        }
        long j11 = j(j10);
        long l10 = l(j11);
        int k10 = k(j11);
        int q10 = q(j11);
        int s10 = s(j11);
        int r10 = r(j11);
        int i10 = 0;
        if (l10 != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (k10 != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (q10 != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (s10 == 0 && r10 == 0) {
            z13 = false;
        } else {
            z13 = true;
        }
        if (z10) {
            sb2.append(l10);
            sb2.append('d');
            i10 = 1;
        }
        if (z11 || (z10 && (z12 || z13))) {
            int i11 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(k10);
            sb2.append('h');
            i10 = i11;
        }
        if (z12 || (z13 && (z11 || z10))) {
            int i12 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(q10);
            sb2.append('m');
            i10 = i12;
        }
        if (z13) {
            int i13 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            if (s10 == 0 && !z10 && !z11 && !z12) {
                if (r10 >= 1000000) {
                    d(j10, sb2, r10 / 1000000, r10 % 1000000, 6, "ms", false);
                } else if (r10 >= 1000) {
                    d(j10, sb2, r10 / 1000, r10 % 1000, 3, "us", false);
                } else {
                    sb2.append(r10);
                    sb2.append("ns");
                }
            } else {
                d(j10, sb2, s10, r10, 9, "s", false);
            }
            i10 = i13;
        }
        if (A && i10 > 1) {
            sb2.insert(1, '(').append(')');
        }
        return sb2.toString();
    }

    public static final long F(long j10) {
        return c.a(-u(j10), ((int) j10) & 1);
    }

    private static final long c(long j10, long j11, long j12) {
        long g10;
        long g11 = c.g(j12);
        long j13 = j11 + g11;
        boolean z10 = false;
        if (-4611686018426L <= j13 && j13 < 4611686018427L) {
            z10 = true;
        }
        if (!z10) {
            g10 = g.g(j13, -4611686018427387903L, 4611686018427387903L);
            return c.b(g10);
        }
        return c.d(c.f(j13) + (j12 - c.f(g11)));
    }

    private static final void d(long j10, StringBuilder sb2, int i10, int i11, int i12, String str, boolean z10) {
        String l02;
        boolean z11;
        sb2.append(i10);
        if (i11 != 0) {
            sb2.append('.');
            l02 = x.l0(String.valueOf(i11), i12, '0');
            int i13 = -1;
            int length = l02.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i14 = length - 1;
                    if (l02.charAt(length) != '0') {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        i13 = length;
                        break;
                    } else if (i14 < 0) {
                        break;
                    } else {
                        length = i14;
                    }
                }
            }
            int i15 = i13 + 1;
            if (!z10 && i15 < 3) {
                sb2.append((CharSequence) l02, 0, i15);
                r.f(sb2, "append(...)");
            } else {
                sb2.append((CharSequence) l02, 0, ((i15 + 2) / 3) * 3);
                r.f(sb2, "append(...)");
            }
        }
        sb2.append(str);
    }

    public static final /* synthetic */ a e(long j10) {
        return new a(j10);
    }

    public static int g(long j10, long j11) {
        long j12 = j10 ^ j11;
        if (j12 >= 0 && (((int) j12) & 1) != 0) {
            int i10 = (((int) j10) & 1) - (((int) j11) & 1);
            if (A(j10)) {
                return -i10;
            }
            return i10;
        }
        return r.j(j10, j11);
    }

    public static long h(long j10) {
        boolean z10;
        if (b.a()) {
            boolean z11 = true;
            if (y(j10)) {
                long u10 = u(j10);
                if (-4611686018426999999L > u10 || u10 >= 4611686018427000000L) {
                    z11 = false;
                }
                if (!z11) {
                    throw new AssertionError(u(j10) + " ns is out of nanoseconds range");
                }
            } else {
                long u11 = u(j10);
                if (-4611686018427387903L <= u11 && u11 < 4611686018427387904L) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    long u12 = u(j10);
                    if (-4611686018426L > u12 || u12 >= 4611686018427L) {
                        z11 = false;
                    }
                    if (z11) {
                        throw new AssertionError(u(j10) + " ms is denormalized");
                    }
                } else {
                    throw new AssertionError(u(j10) + " ms is out of milliseconds range");
                }
            }
        }
        return j10;
    }

    public static boolean i(long j10, Object obj) {
        if (!(obj instanceof a) || j10 != ((a) obj).G()) {
            return false;
        }
        return true;
    }

    public static final long j(long j10) {
        if (A(j10)) {
            return F(j10);
        }
        return j10;
    }

    public static final int k(long j10) {
        if (z(j10)) {
            return 0;
        }
        return (int) (m(j10) % 24);
    }

    public static final long l(long j10) {
        return D(j10, DurationUnit.DAYS);
    }

    public static final long m(long j10) {
        return D(j10, DurationUnit.HOURS);
    }

    public static final long n(long j10) {
        if (x(j10) && w(j10)) {
            return u(j10);
        }
        return D(j10, DurationUnit.MILLISECONDS);
    }

    public static final long o(long j10) {
        return D(j10, DurationUnit.MINUTES);
    }

    public static final long p(long j10) {
        return D(j10, DurationUnit.SECONDS);
    }

    public static final int q(long j10) {
        if (z(j10)) {
            return 0;
        }
        return (int) (o(j10) % 60);
    }

    public static final int r(long j10) {
        long u10;
        if (z(j10)) {
            return 0;
        }
        if (x(j10)) {
            u10 = c.f(u(j10) % 1000);
        } else {
            u10 = u(j10) % ((long) Http2Connection.DEGRADED_PONG_TIMEOUT_NS);
        }
        return (int) u10;
    }

    public static final int s(long j10) {
        if (z(j10)) {
            return 0;
        }
        return (int) (p(j10) % 60);
    }

    private static final DurationUnit t(long j10) {
        if (y(j10)) {
            return DurationUnit.NANOSECONDS;
        }
        return DurationUnit.MILLISECONDS;
    }

    private static final long u(long j10) {
        return j10 >> 1;
    }

    public static int v(long j10) {
        return Long.hashCode(j10);
    }

    public static final boolean w(long j10) {
        return !z(j10);
    }

    private static final boolean x(long j10) {
        if ((((int) j10) & 1) == 1) {
            return true;
        }
        return false;
    }

    private static final boolean y(long j10) {
        if ((((int) j10) & 1) == 0) {
            return true;
        }
        return false;
    }

    public static final boolean z(long j10) {
        if (j10 != f51956d && j10 != f51957e) {
            return false;
        }
        return true;
    }

    public final /* synthetic */ long G() {
        return this.f51958a;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(a aVar) {
        return f(aVar.G());
    }

    public boolean equals(Object obj) {
        return i(this.f51958a, obj);
    }

    public int f(long j10) {
        return g(this.f51958a, j10);
    }

    public int hashCode() {
        return v(this.f51958a);
    }

    public String toString() {
        return E(this.f51958a);
    }
}

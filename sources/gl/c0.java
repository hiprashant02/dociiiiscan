package gl;
/* compiled from: ElementMarker.kt */
/* loaded from: classes5.dex */
public final class c0 {

    /* renamed from: e  reason: collision with root package name */
    private static final a f43832e = new a(null);
    @Deprecated

    /* renamed from: f  reason: collision with root package name */
    private static final long[] f43833f = new long[0];

    /* renamed from: a  reason: collision with root package name */
    private final el.f f43834a;

    /* renamed from: b  reason: collision with root package name */
    private final jk.p<el.f, Integer, Boolean> f43835b;

    /* renamed from: c  reason: collision with root package name */
    private long f43836c;

    /* renamed from: d  reason: collision with root package name */
    private final long[] f43837d;

    /* compiled from: ElementMarker.kt */
    /* loaded from: classes5.dex */
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c0(el.f descriptor, jk.p<? super el.f, ? super Integer, Boolean> readIfAbsent) {
        kotlin.jvm.internal.r.g(descriptor, "descriptor");
        kotlin.jvm.internal.r.g(readIfAbsent, "readIfAbsent");
        this.f43834a = descriptor;
        this.f43835b = readIfAbsent;
        int e10 = descriptor.e();
        if (e10 <= 64) {
            this.f43836c = e10 != 64 ? (-1) << e10 : 0L;
            this.f43837d = f43833f;
            return;
        }
        this.f43836c = 0L;
        this.f43837d = e(e10);
    }

    private final void b(int i10) {
        int i11 = (i10 >>> 6) - 1;
        long[] jArr = this.f43837d;
        jArr[i11] = jArr[i11] | (1 << (i10 & 63));
    }

    private final int c() {
        int length = this.f43837d.length;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            int i12 = i11 * 64;
            long j10 = this.f43837d[i10];
            while (j10 != -1) {
                int numberOfTrailingZeros = Long.numberOfTrailingZeros(~j10);
                j10 |= 1 << numberOfTrailingZeros;
                int i13 = numberOfTrailingZeros + i12;
                if (this.f43835b.invoke(this.f43834a, Integer.valueOf(i13)).booleanValue()) {
                    this.f43837d[i10] = j10;
                    return i13;
                }
            }
            this.f43837d[i10] = j10;
            i10 = i11;
        }
        return -1;
    }

    private final long[] e(int i10) {
        int x10;
        long[] jArr = new long[(i10 - 1) >>> 6];
        if ((i10 & 63) != 0) {
            x10 = yj.n.x(jArr);
            jArr[x10] = (-1) << i10;
        }
        return jArr;
    }

    public final void a(int i10) {
        if (i10 < 64) {
            this.f43836c |= 1 << i10;
        } else {
            b(i10);
        }
    }

    public final int d() {
        int numberOfTrailingZeros;
        int e10 = this.f43834a.e();
        do {
            long j10 = this.f43836c;
            if (j10 != -1) {
                numberOfTrailingZeros = Long.numberOfTrailingZeros(~j10);
                this.f43836c |= 1 << numberOfTrailingZeros;
            } else if (e10 > 64) {
                return c();
            } else {
                return -1;
            }
        } while (!this.f43835b.invoke(this.f43834a, Integer.valueOf(numberOfTrailingZeros)).booleanValue());
        return numberOfTrailingZeros;
    }
}

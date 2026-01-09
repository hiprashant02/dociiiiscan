package gl;

import java.util.Arrays;
/* compiled from: PrimitiveArraysSerializers.kt */
/* loaded from: classes5.dex */
public final class q2 extends t1<xj.a0> {

    /* renamed from: a  reason: collision with root package name */
    private long[] f43950a;

    /* renamed from: b  reason: collision with root package name */
    private int f43951b;

    public /* synthetic */ q2(long[] jArr, kotlin.jvm.internal.j jVar) {
        this(jArr);
    }

    @Override // gl.t1
    public /* bridge */ /* synthetic */ xj.a0 a() {
        return xj.a0.a(f());
    }

    @Override // gl.t1
    public void b(int i10) {
        int b10;
        if (xj.a0.k(this.f43950a) < i10) {
            long[] jArr = this.f43950a;
            b10 = ok.g.b(i10, xj.a0.k(jArr) * 2);
            long[] copyOf = Arrays.copyOf(jArr, b10);
            kotlin.jvm.internal.r.f(copyOf, "copyOf(this, newSize)");
            this.f43950a = xj.a0.c(copyOf);
        }
    }

    @Override // gl.t1
    public int d() {
        return this.f43951b;
    }

    public final void e(long j10) {
        t1.c(this, 0, 1, null);
        long[] jArr = this.f43950a;
        int d10 = d();
        this.f43951b = d10 + 1;
        xj.a0.o(jArr, d10, j10);
    }

    public long[] f() {
        long[] copyOf = Arrays.copyOf(this.f43950a, d());
        kotlin.jvm.internal.r.f(copyOf, "copyOf(this, newSize)");
        return xj.a0.c(copyOf);
    }

    private q2(long[] jArr) {
        this.f43950a = jArr;
        this.f43951b = xj.a0.k(jArr);
        b(10);
    }
}

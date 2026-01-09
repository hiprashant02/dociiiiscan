package gl;

import java.util.Arrays;
/* compiled from: PrimitiveArraysSerializers.kt */
/* loaded from: classes5.dex */
public final class t2 extends t1<xj.d0> {

    /* renamed from: a  reason: collision with root package name */
    private short[] f43967a;

    /* renamed from: b  reason: collision with root package name */
    private int f43968b;

    public /* synthetic */ t2(short[] sArr, kotlin.jvm.internal.j jVar) {
        this(sArr);
    }

    @Override // gl.t1
    public /* bridge */ /* synthetic */ xj.d0 a() {
        return xj.d0.a(f());
    }

    @Override // gl.t1
    public void b(int i10) {
        int b10;
        if (xj.d0.k(this.f43967a) < i10) {
            short[] sArr = this.f43967a;
            b10 = ok.g.b(i10, xj.d0.k(sArr) * 2);
            short[] copyOf = Arrays.copyOf(sArr, b10);
            kotlin.jvm.internal.r.f(copyOf, "copyOf(this, newSize)");
            this.f43967a = xj.d0.c(copyOf);
        }
    }

    @Override // gl.t1
    public int d() {
        return this.f43968b;
    }

    public final void e(short s10) {
        t1.c(this, 0, 1, null);
        short[] sArr = this.f43967a;
        int d10 = d();
        this.f43968b = d10 + 1;
        xj.d0.o(sArr, d10, s10);
    }

    public short[] f() {
        short[] copyOf = Arrays.copyOf(this.f43967a, d());
        kotlin.jvm.internal.r.f(copyOf, "copyOf(this, newSize)");
        return xj.d0.c(copyOf);
    }

    private t2(short[] sArr) {
        this.f43967a = sArr;
        this.f43968b = xj.d0.k(sArr);
        b(10);
    }
}

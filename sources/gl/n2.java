package gl;

import java.util.Arrays;
/* compiled from: PrimitiveArraysSerializers.kt */
/* loaded from: classes5.dex */
public final class n2 extends t1<xj.y> {

    /* renamed from: a  reason: collision with root package name */
    private int[] f43920a;

    /* renamed from: b  reason: collision with root package name */
    private int f43921b;

    public /* synthetic */ n2(int[] iArr, kotlin.jvm.internal.j jVar) {
        this(iArr);
    }

    @Override // gl.t1
    public /* bridge */ /* synthetic */ xj.y a() {
        return xj.y.a(f());
    }

    @Override // gl.t1
    public void b(int i10) {
        int b10;
        if (xj.y.k(this.f43920a) < i10) {
            int[] iArr = this.f43920a;
            b10 = ok.g.b(i10, xj.y.k(iArr) * 2);
            int[] copyOf = Arrays.copyOf(iArr, b10);
            kotlin.jvm.internal.r.f(copyOf, "copyOf(this, newSize)");
            this.f43920a = xj.y.c(copyOf);
        }
    }

    @Override // gl.t1
    public int d() {
        return this.f43921b;
    }

    public final void e(int i10) {
        t1.c(this, 0, 1, null);
        int[] iArr = this.f43920a;
        int d10 = d();
        this.f43921b = d10 + 1;
        xj.y.o(iArr, d10, i10);
    }

    public int[] f() {
        int[] copyOf = Arrays.copyOf(this.f43920a, d());
        kotlin.jvm.internal.r.f(copyOf, "copyOf(this, newSize)");
        return xj.y.c(copyOf);
    }

    private n2(int[] iArr) {
        this.f43920a = iArr;
        this.f43921b = xj.y.k(iArr);
        b(10);
    }
}

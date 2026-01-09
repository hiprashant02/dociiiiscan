package gl;

import java.util.Arrays;
/* compiled from: PrimitiveArraysSerializers.kt */
/* loaded from: classes5.dex */
public final class k2 extends t1<xj.w> {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f43909a;

    /* renamed from: b  reason: collision with root package name */
    private int f43910b;

    public /* synthetic */ k2(byte[] bArr, kotlin.jvm.internal.j jVar) {
        this(bArr);
    }

    @Override // gl.t1
    public /* bridge */ /* synthetic */ xj.w a() {
        return xj.w.a(f());
    }

    @Override // gl.t1
    public void b(int i10) {
        int b10;
        if (xj.w.k(this.f43909a) < i10) {
            byte[] bArr = this.f43909a;
            b10 = ok.g.b(i10, xj.w.k(bArr) * 2);
            byte[] copyOf = Arrays.copyOf(bArr, b10);
            kotlin.jvm.internal.r.f(copyOf, "copyOf(this, newSize)");
            this.f43909a = xj.w.c(copyOf);
        }
    }

    @Override // gl.t1
    public int d() {
        return this.f43910b;
    }

    public final void e(byte b10) {
        t1.c(this, 0, 1, null);
        byte[] bArr = this.f43909a;
        int d10 = d();
        this.f43910b = d10 + 1;
        xj.w.o(bArr, d10, b10);
    }

    public byte[] f() {
        byte[] copyOf = Arrays.copyOf(this.f43909a, d());
        kotlin.jvm.internal.r.f(copyOf, "copyOf(this, newSize)");
        return xj.w.c(copyOf);
    }

    private k2(byte[] bArr) {
        this.f43909a = bArr;
        this.f43910b = xj.w.k(bArr);
        b(10);
    }
}

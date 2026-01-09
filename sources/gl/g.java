package gl;

import java.util.Arrays;
/* compiled from: PrimitiveArraysSerializers.kt */
/* loaded from: classes5.dex */
public final class g extends t1<boolean[]> {

    /* renamed from: a  reason: collision with root package name */
    private boolean[] f43869a;

    /* renamed from: b  reason: collision with root package name */
    private int f43870b;

    public g(boolean[] bufferWithData) {
        kotlin.jvm.internal.r.g(bufferWithData, "bufferWithData");
        this.f43869a = bufferWithData;
        this.f43870b = bufferWithData.length;
        b(10);
    }

    @Override // gl.t1
    public void b(int i10) {
        int b10;
        boolean[] zArr = this.f43869a;
        if (zArr.length < i10) {
            b10 = ok.g.b(i10, zArr.length * 2);
            boolean[] copyOf = Arrays.copyOf(zArr, b10);
            kotlin.jvm.internal.r.f(copyOf, "copyOf(this, newSize)");
            this.f43869a = copyOf;
        }
    }

    @Override // gl.t1
    public int d() {
        return this.f43870b;
    }

    public final void e(boolean z10) {
        t1.c(this, 0, 1, null);
        boolean[] zArr = this.f43869a;
        int d10 = d();
        this.f43870b = d10 + 1;
        zArr[d10] = z10;
    }

    @Override // gl.t1
    /* renamed from: f */
    public boolean[] a() {
        boolean[] copyOf = Arrays.copyOf(this.f43869a, d());
        kotlin.jvm.internal.r.f(copyOf, "copyOf(this, newSize)");
        return copyOf;
    }
}

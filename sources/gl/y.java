package gl;

import java.util.Arrays;
/* compiled from: PrimitiveArraysSerializers.kt */
/* loaded from: classes5.dex */
public final class y extends t1<double[]> {

    /* renamed from: a  reason: collision with root package name */
    private double[] f43986a;

    /* renamed from: b  reason: collision with root package name */
    private int f43987b;

    public y(double[] bufferWithData) {
        kotlin.jvm.internal.r.g(bufferWithData, "bufferWithData");
        this.f43986a = bufferWithData;
        this.f43987b = bufferWithData.length;
        b(10);
    }

    @Override // gl.t1
    public void b(int i10) {
        int b10;
        double[] dArr = this.f43986a;
        if (dArr.length < i10) {
            b10 = ok.g.b(i10, dArr.length * 2);
            double[] copyOf = Arrays.copyOf(dArr, b10);
            kotlin.jvm.internal.r.f(copyOf, "copyOf(this, newSize)");
            this.f43986a = copyOf;
        }
    }

    @Override // gl.t1
    public int d() {
        return this.f43987b;
    }

    public final void e(double d10) {
        t1.c(this, 0, 1, null);
        double[] dArr = this.f43986a;
        int d11 = d();
        this.f43987b = d11 + 1;
        dArr[d11] = d10;
    }

    @Override // gl.t1
    /* renamed from: f */
    public double[] a() {
        double[] copyOf = Arrays.copyOf(this.f43986a, d());
        kotlin.jvm.internal.r.f(copyOf, "copyOf(this, newSize)");
        return copyOf;
    }
}

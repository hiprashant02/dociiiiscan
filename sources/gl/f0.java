package gl;

import java.util.Arrays;
/* compiled from: PrimitiveArraysSerializers.kt */
/* loaded from: classes5.dex */
public final class f0 extends t1<float[]> {

    /* renamed from: a  reason: collision with root package name */
    private float[] f43865a;

    /* renamed from: b  reason: collision with root package name */
    private int f43866b;

    public f0(float[] bufferWithData) {
        kotlin.jvm.internal.r.g(bufferWithData, "bufferWithData");
        this.f43865a = bufferWithData;
        this.f43866b = bufferWithData.length;
        b(10);
    }

    @Override // gl.t1
    public void b(int i10) {
        int b10;
        float[] fArr = this.f43865a;
        if (fArr.length < i10) {
            b10 = ok.g.b(i10, fArr.length * 2);
            float[] copyOf = Arrays.copyOf(fArr, b10);
            kotlin.jvm.internal.r.f(copyOf, "copyOf(this, newSize)");
            this.f43865a = copyOf;
        }
    }

    @Override // gl.t1
    public int d() {
        return this.f43866b;
    }

    public final void e(float f10) {
        t1.c(this, 0, 1, null);
        float[] fArr = this.f43865a;
        int d10 = d();
        this.f43866b = d10 + 1;
        fArr[d10] = f10;
    }

    @Override // gl.t1
    /* renamed from: f */
    public float[] a() {
        float[] copyOf = Arrays.copyOf(this.f43865a, d());
        kotlin.jvm.internal.r.f(copyOf, "copyOf(this, newSize)");
        return copyOf;
    }
}

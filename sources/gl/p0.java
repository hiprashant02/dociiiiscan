package gl;

import java.util.Arrays;
/* compiled from: PrimitiveArraysSerializers.kt */
/* loaded from: classes5.dex */
public final class p0 extends t1<int[]> {

    /* renamed from: a  reason: collision with root package name */
    private int[] f43928a;

    /* renamed from: b  reason: collision with root package name */
    private int f43929b;

    public p0(int[] bufferWithData) {
        kotlin.jvm.internal.r.g(bufferWithData, "bufferWithData");
        this.f43928a = bufferWithData;
        this.f43929b = bufferWithData.length;
        b(10);
    }

    @Override // gl.t1
    public void b(int i10) {
        int b10;
        int[] iArr = this.f43928a;
        if (iArr.length < i10) {
            b10 = ok.g.b(i10, iArr.length * 2);
            int[] copyOf = Arrays.copyOf(iArr, b10);
            kotlin.jvm.internal.r.f(copyOf, "copyOf(this, newSize)");
            this.f43928a = copyOf;
        }
    }

    @Override // gl.t1
    public int d() {
        return this.f43929b;
    }

    public final void e(int i10) {
        t1.c(this, 0, 1, null);
        int[] iArr = this.f43928a;
        int d10 = d();
        this.f43929b = d10 + 1;
        iArr[d10] = i10;
    }

    @Override // gl.t1
    /* renamed from: f */
    public int[] a() {
        int[] copyOf = Arrays.copyOf(this.f43928a, d());
        kotlin.jvm.internal.r.f(copyOf, "copyOf(this, newSize)");
        return copyOf;
    }
}

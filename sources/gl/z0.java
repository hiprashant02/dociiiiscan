package gl;

import java.util.Arrays;
/* compiled from: PrimitiveArraysSerializers.kt */
/* loaded from: classes5.dex */
public final class z0 extends t1<long[]> {

    /* renamed from: a  reason: collision with root package name */
    private long[] f43993a;

    /* renamed from: b  reason: collision with root package name */
    private int f43994b;

    public z0(long[] bufferWithData) {
        kotlin.jvm.internal.r.g(bufferWithData, "bufferWithData");
        this.f43993a = bufferWithData;
        this.f43994b = bufferWithData.length;
        b(10);
    }

    @Override // gl.t1
    public void b(int i10) {
        int b10;
        long[] jArr = this.f43993a;
        if (jArr.length < i10) {
            b10 = ok.g.b(i10, jArr.length * 2);
            long[] copyOf = Arrays.copyOf(jArr, b10);
            kotlin.jvm.internal.r.f(copyOf, "copyOf(this, newSize)");
            this.f43993a = copyOf;
        }
    }

    @Override // gl.t1
    public int d() {
        return this.f43994b;
    }

    public final void e(long j10) {
        t1.c(this, 0, 1, null);
        long[] jArr = this.f43993a;
        int d10 = d();
        this.f43994b = d10 + 1;
        jArr[d10] = j10;
    }

    @Override // gl.t1
    /* renamed from: f */
    public long[] a() {
        long[] copyOf = Arrays.copyOf(this.f43993a, d());
        kotlin.jvm.internal.r.f(copyOf, "copyOf(this, newSize)");
        return copyOf;
    }
}

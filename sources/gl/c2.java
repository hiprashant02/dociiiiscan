package gl;

import java.util.Arrays;
/* compiled from: PrimitiveArraysSerializers.kt */
/* loaded from: classes5.dex */
public final class c2 extends t1<short[]> {

    /* renamed from: a  reason: collision with root package name */
    private short[] f43843a;

    /* renamed from: b  reason: collision with root package name */
    private int f43844b;

    public c2(short[] bufferWithData) {
        kotlin.jvm.internal.r.g(bufferWithData, "bufferWithData");
        this.f43843a = bufferWithData;
        this.f43844b = bufferWithData.length;
        b(10);
    }

    @Override // gl.t1
    public void b(int i10) {
        int b10;
        short[] sArr = this.f43843a;
        if (sArr.length < i10) {
            b10 = ok.g.b(i10, sArr.length * 2);
            short[] copyOf = Arrays.copyOf(sArr, b10);
            kotlin.jvm.internal.r.f(copyOf, "copyOf(this, newSize)");
            this.f43843a = copyOf;
        }
    }

    @Override // gl.t1
    public int d() {
        return this.f43844b;
    }

    public final void e(short s10) {
        t1.c(this, 0, 1, null);
        short[] sArr = this.f43843a;
        int d10 = d();
        this.f43844b = d10 + 1;
        sArr[d10] = s10;
    }

    @Override // gl.t1
    /* renamed from: f */
    public short[] a() {
        short[] copyOf = Arrays.copyOf(this.f43843a, d());
        kotlin.jvm.internal.r.f(copyOf, "copyOf(this, newSize)");
        return copyOf;
    }
}

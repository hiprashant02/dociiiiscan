package gl;

import java.util.Arrays;
/* compiled from: PrimitiveArraysSerializers.kt */
/* loaded from: classes5.dex */
public final class j extends t1<byte[]> {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f43895a;

    /* renamed from: b  reason: collision with root package name */
    private int f43896b;

    public j(byte[] bufferWithData) {
        kotlin.jvm.internal.r.g(bufferWithData, "bufferWithData");
        this.f43895a = bufferWithData;
        this.f43896b = bufferWithData.length;
        b(10);
    }

    @Override // gl.t1
    public void b(int i10) {
        int b10;
        byte[] bArr = this.f43895a;
        if (bArr.length < i10) {
            b10 = ok.g.b(i10, bArr.length * 2);
            byte[] copyOf = Arrays.copyOf(bArr, b10);
            kotlin.jvm.internal.r.f(copyOf, "copyOf(this, newSize)");
            this.f43895a = copyOf;
        }
    }

    @Override // gl.t1
    public int d() {
        return this.f43896b;
    }

    public final void e(byte b10) {
        t1.c(this, 0, 1, null);
        byte[] bArr = this.f43895a;
        int d10 = d();
        this.f43896b = d10 + 1;
        bArr[d10] = b10;
    }

    @Override // gl.t1
    /* renamed from: f */
    public byte[] a() {
        byte[] copyOf = Arrays.copyOf(this.f43895a, d());
        kotlin.jvm.internal.r.f(copyOf, "copyOf(this, newSize)");
        return copyOf;
    }
}

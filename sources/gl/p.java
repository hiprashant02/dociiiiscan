package gl;

import java.util.Arrays;
/* compiled from: PrimitiveArraysSerializers.kt */
/* loaded from: classes5.dex */
public final class p extends t1<char[]> {

    /* renamed from: a  reason: collision with root package name */
    private char[] f43926a;

    /* renamed from: b  reason: collision with root package name */
    private int f43927b;

    public p(char[] bufferWithData) {
        kotlin.jvm.internal.r.g(bufferWithData, "bufferWithData");
        this.f43926a = bufferWithData;
        this.f43927b = bufferWithData.length;
        b(10);
    }

    @Override // gl.t1
    public void b(int i10) {
        int b10;
        char[] cArr = this.f43926a;
        if (cArr.length < i10) {
            b10 = ok.g.b(i10, cArr.length * 2);
            char[] copyOf = Arrays.copyOf(cArr, b10);
            kotlin.jvm.internal.r.f(copyOf, "copyOf(this, newSize)");
            this.f43926a = copyOf;
        }
    }

    @Override // gl.t1
    public int d() {
        return this.f43927b;
    }

    public final void e(char c10) {
        t1.c(this, 0, 1, null);
        char[] cArr = this.f43926a;
        int d10 = d();
        this.f43927b = d10 + 1;
        cArr[d10] = c10;
    }

    @Override // gl.t1
    /* renamed from: f */
    public char[] a() {
        char[] copyOf = Arrays.copyOf(this.f43926a, d());
        kotlin.jvm.internal.r.f(copyOf, "copyOf(this, newSize)");
        return copyOf;
    }
}

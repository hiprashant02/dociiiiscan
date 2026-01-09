package okio;

import java.security.MessageDigest;
/* compiled from: SegmentedByteString.kt */
/* loaded from: classes5.dex */
public final class a0 extends h {

    /* renamed from: f  reason: collision with root package name */
    private final transient byte[][] f49590f;

    /* renamed from: g  reason: collision with root package name */
    private final transient int[] f49591g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(byte[][] segments, int[] directory) {
        super(h.f49611e.f());
        kotlin.jvm.internal.r.g(segments, "segments");
        kotlin.jvm.internal.r.g(directory, "directory");
        this.f49590f = segments;
        this.f49591g = directory;
    }

    private final h C() {
        return new h(x());
    }

    public final int[] A() {
        return this.f49591g;
    }

    public final byte[][] B() {
        return this.f49590f;
    }

    @Override // okio.h
    public String a() {
        return C().a();
    }

    @Override // okio.h
    public h c(String algorithm) {
        kotlin.jvm.internal.r.g(algorithm, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(algorithm);
        int length = B().length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = A()[length + i10];
            int i13 = A()[i10];
            messageDigest.update(B()[i10], i12, i13 - i11);
            i10++;
            i11 = i13;
        }
        byte[] digest = messageDigest.digest();
        kotlin.jvm.internal.r.d(digest);
        return new h(digest);
    }

    @Override // okio.h
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (hVar.u() == u() && o(0, hVar, 0, u())) {
                return true;
            }
        }
        return false;
    }

    @Override // okio.h
    public int h() {
        return A()[B().length - 1];
    }

    @Override // okio.h
    public int hashCode() {
        int g10 = g();
        if (g10 == 0) {
            int length = B().length;
            int i10 = 0;
            int i11 = 1;
            int i12 = 0;
            while (i10 < length) {
                int i13 = A()[length + i10];
                int i14 = A()[i10];
                byte[] bArr = B()[i10];
                int i15 = (i14 - i12) + i13;
                while (i13 < i15) {
                    i11 = (i11 * 31) + bArr[i13];
                    i13++;
                }
                i10++;
                i12 = i14;
            }
            q(i11);
            return i11;
        }
        return g10;
    }

    @Override // okio.h
    public String j() {
        return C().j();
    }

    @Override // okio.h
    public byte[] k() {
        return x();
    }

    @Override // okio.h
    public byte l(int i10) {
        int i11;
        b.b(A()[B().length - 1], i10, 1L);
        int b10 = ll.c.b(this, i10);
        if (b10 == 0) {
            i11 = 0;
        } else {
            i11 = A()[b10 - 1];
        }
        return B()[b10][(i10 - i11) + A()[B().length + b10]];
    }

    @Override // okio.h
    public boolean o(int i10, h other, int i11, int i12) {
        int i13;
        kotlin.jvm.internal.r.g(other, "other");
        if (i10 < 0 || i10 > u() - i12) {
            return false;
        }
        int i14 = i12 + i10;
        int b10 = ll.c.b(this, i10);
        while (i10 < i14) {
            if (b10 == 0) {
                i13 = 0;
            } else {
                i13 = A()[b10 - 1];
            }
            int i15 = A()[B().length + b10];
            int min = Math.min(i14, (A()[b10] - i13) + i13) - i10;
            if (!other.p(i11, B()[b10], i15 + (i10 - i13), min)) {
                return false;
            }
            i11 += min;
            i10 += min;
            b10++;
        }
        return true;
    }

    @Override // okio.h
    public boolean p(int i10, byte[] other, int i11, int i12) {
        int i13;
        kotlin.jvm.internal.r.g(other, "other");
        if (i10 < 0 || i10 > u() - i12 || i11 < 0 || i11 > other.length - i12) {
            return false;
        }
        int i14 = i12 + i10;
        int b10 = ll.c.b(this, i10);
        while (i10 < i14) {
            if (b10 == 0) {
                i13 = 0;
            } else {
                i13 = A()[b10 - 1];
            }
            int i15 = A()[B().length + b10];
            int min = Math.min(i14, (A()[b10] - i13) + i13) - i10;
            if (!b.a(B()[b10], i15 + (i10 - i13), other, i11, min)) {
                return false;
            }
            i11 += min;
            i10 += min;
            b10++;
        }
        return true;
    }

    @Override // okio.h
    public String toString() {
        return C().toString();
    }

    @Override // okio.h
    public h w() {
        return C().w();
    }

    @Override // okio.h
    public byte[] x() {
        byte[] bArr = new byte[u()];
        int length = B().length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            int i13 = A()[length + i10];
            int i14 = A()[i10];
            int i15 = i14 - i11;
            yj.l.d(B()[i10], bArr, i12, i13, i13 + i15);
            i12 += i15;
            i10++;
            i11 = i14;
        }
        return bArr;
    }

    @Override // okio.h
    public void z(e buffer, int i10, int i11) {
        int i12;
        kotlin.jvm.internal.r.g(buffer, "buffer");
        int i13 = i10 + i11;
        int b10 = ll.c.b(this, i10);
        while (i10 < i13) {
            if (b10 == 0) {
                i12 = 0;
            } else {
                i12 = A()[b10 - 1];
            }
            int i14 = A()[B().length + b10];
            int min = Math.min(i13, (A()[b10] - i12) + i12) - i10;
            int i15 = i14 + (i10 - i12);
            y yVar = new y(B()[b10], i15, i15 + min, true, false);
            y yVar2 = buffer.f49599a;
            if (yVar2 == null) {
                yVar.f49662g = yVar;
                yVar.f49661f = yVar;
                buffer.f49599a = yVar;
            } else {
                kotlin.jvm.internal.r.d(yVar2);
                y yVar3 = yVar2.f49662g;
                kotlin.jvm.internal.r.d(yVar3);
                yVar3.c(yVar);
            }
            i10 += min;
            b10++;
        }
        buffer.B0(buffer.C0() + i11);
    }
}

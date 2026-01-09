package org.bouncycastle.asn1;
/* loaded from: classes5.dex */
public abstract class f0 extends t implements ol.f {

    /* renamed from: b  reason: collision with root package name */
    static final g0 f49746b = new a(f0.class, 28);

    /* renamed from: c  reason: collision with root package name */
    private static final char[] f49747c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a  reason: collision with root package name */
    final byte[] f49748a;

    /* loaded from: classes5.dex */
    static class a extends g0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.bouncycastle.asn1.g0
        public t d(k1 k1Var) {
            return f0.r(k1Var.u());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f0(byte[] bArr, boolean z10) {
        this.f49748a = z10 ? oo.a.e(bArr) : bArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static f0 r(byte[] bArr) {
        return new t1(bArr, false);
    }

    private static void s(StringBuffer stringBuffer, int i10) {
        char[] cArr = f49747c;
        stringBuffer.append(cArr[(i10 >>> 4) & 15]);
        stringBuffer.append(cArr[i10 & 15]);
    }

    private static void t(StringBuffer stringBuffer, int i10) {
        if (i10 < 128) {
            s(stringBuffer, i10);
            return;
        }
        byte[] bArr = new byte[5];
        int i11 = 5;
        do {
            i11--;
            bArr[i11] = (byte) i10;
            i10 >>>= 8;
        } while (i10 != 0);
        int i12 = 5 - i11;
        int i13 = i11 - 1;
        bArr[i13] = (byte) (i12 | 128);
        while (true) {
            int i14 = i13 + 1;
            s(stringBuffer, bArr[i13]);
            if (i14 >= 5) {
                return;
            }
            i13 = i14;
        }
    }

    @Override // ol.f
    public final String e() {
        int length = this.f49748a.length;
        StringBuffer stringBuffer = new StringBuffer(((s.f(length) + length) * 2) + 3);
        stringBuffer.append("#1C");
        t(stringBuffer, length);
        for (int i10 = 0; i10 < length; i10++) {
            s(stringBuffer, this.f49748a[i10]);
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final boolean h(t tVar) {
        if (!(tVar instanceof f0)) {
            return false;
        }
        return oo.a.a(this.f49748a, ((f0) tVar).f49748a);
    }

    @Override // org.bouncycastle.asn1.t, ol.d
    public final int hashCode() {
        return oo.a.p(this.f49748a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final void i(s sVar, boolean z10) {
        sVar.o(z10, 28, this.f49748a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final boolean j() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final int m(boolean z10) {
        return s.g(z10, this.f49748a.length);
    }

    public String toString() {
        return e();
    }
}

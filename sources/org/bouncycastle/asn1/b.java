package org.bouncycastle.asn1;

import com.inmobi.commons.core.configs.AdConfig;
/* loaded from: classes5.dex */
public abstract class b extends t implements ol.f {

    /* renamed from: b  reason: collision with root package name */
    static final g0 f49716b = new a(b.class, 30);

    /* renamed from: a  reason: collision with root package name */
    final char[] f49717a;

    /* loaded from: classes5.dex */
    static class a extends g0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.bouncycastle.asn1.g0
        public t d(k1 k1Var) {
            return b.r(k1Var.u());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        int length = bArr.length;
        if ((length & 1) != 0) {
            throw new IllegalArgumentException("malformed BMPString encoding encountered");
        }
        int i10 = length / 2;
        char[] cArr = new char[i10];
        for (int i11 = 0; i11 != i10; i11++) {
            int i12 = i11 * 2;
            cArr[i11] = (char) ((bArr[i12 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (bArr[i12] << 8));
        }
        this.f49717a = cArr;
    }

    static b r(byte[] bArr) {
        return new a1(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static b s(char[] cArr) {
        return new a1(cArr);
    }

    @Override // ol.f
    public final String e() {
        return new String(this.f49717a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final boolean h(t tVar) {
        if (!(tVar instanceof b)) {
            return false;
        }
        return oo.a.b(this.f49717a, ((b) tVar).f49717a);
    }

    @Override // org.bouncycastle.asn1.t, ol.d
    public final int hashCode() {
        return oo.a.r(this.f49717a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final void i(s sVar, boolean z10) {
        int length = this.f49717a.length;
        sVar.s(z10, 30);
        sVar.k(length * 2);
        byte[] bArr = new byte[8];
        int i10 = length & (-4);
        int i11 = 0;
        while (i11 < i10) {
            char[] cArr = this.f49717a;
            char c10 = cArr[i11];
            char c11 = cArr[i11 + 1];
            char c12 = cArr[i11 + 2];
            char c13 = cArr[i11 + 3];
            i11 += 4;
            bArr[0] = (byte) (c10 >> '\b');
            bArr[1] = (byte) c10;
            bArr[2] = (byte) (c11 >> '\b');
            bArr[3] = (byte) c11;
            bArr[4] = (byte) (c12 >> '\b');
            bArr[5] = (byte) c12;
            bArr[6] = (byte) (c13 >> '\b');
            bArr[7] = (byte) c13;
            sVar.j(bArr, 0, 8);
        }
        if (i11 < length) {
            int i12 = 0;
            do {
                char c14 = this.f49717a[i11];
                i11++;
                int i13 = i12 + 1;
                bArr[i12] = (byte) (c14 >> '\b');
                i12 = i13 + 1;
                bArr[i13] = (byte) c14;
            } while (i11 < length);
            sVar.j(bArr, 0, i12);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final boolean j() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public final int m(boolean z10) {
        return s.g(z10, this.f49717a.length * 2);
    }

    public String toString() {
        return e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(char[] cArr) {
        if (cArr == null) {
            throw new NullPointerException("'string' cannot be null");
        }
        this.f49717a = cArr;
    }
}

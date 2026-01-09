package org.bouncycastle.asn1;

import com.inmobi.commons.core.configs.AdConfig;
import java.math.BigInteger;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes5.dex */
public class m extends t {

    /* renamed from: c  reason: collision with root package name */
    static final g0 f49786c = new a(m.class, 2);

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f49787a;

    /* renamed from: b  reason: collision with root package name */
    private final int f49788b;

    /* loaded from: classes5.dex */
    static class a extends g0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.bouncycastle.asn1.g0
        public t d(k1 k1Var) {
            return m.r(k1Var.u());
        }
    }

    public m(long j10) {
        this.f49787a = BigInteger.valueOf(j10).toByteArray();
        this.f49788b = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean A(byte[] bArr) {
        int length = bArr.length;
        if (length == 0) {
            return true;
        }
        if (length == 1) {
            return false;
        }
        if (bArr[0] == (bArr[1] >> 7) && !oo.h.c("org.bouncycastle.asn1.allow_unsafe_integer")) {
            return true;
        }
        return false;
    }

    static long B(byte[] bArr, int i10, int i11) {
        int length = bArr.length;
        int max = Math.max(i10, length - 8);
        long j10 = i11 & bArr[max];
        while (true) {
            max++;
            if (max < length) {
                j10 = (j10 << 8) | (bArr[max] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            } else {
                return j10;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int D(byte[] bArr) {
        int length = bArr.length - 1;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            if (bArr[i10] != (bArr[i11] >> 7)) {
                break;
            }
            i10 = i11;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static m r(byte[] bArr) {
        return new m(bArr, false);
    }

    public static m s(Object obj) {
        if (obj != null && !(obj instanceof m)) {
            if (obj instanceof byte[]) {
                try {
                    return (m) f49786c.b((byte[]) obj);
                } catch (Exception e10) {
                    throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
                }
            }
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        return (m) obj;
    }

    public static m t(b0 b0Var, boolean z10) {
        return (m) f49786c.e(b0Var, z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int y(byte[] bArr, int i10, int i11) {
        int length = bArr.length;
        int max = Math.max(i10, length - 4);
        int i12 = i11 & bArr[max];
        while (true) {
            max++;
            if (max < length) {
                i12 = (i12 << 8) | (bArr[max] & LoaderCallbackInterface.INIT_FAILED);
            } else {
                return i12;
            }
        }
    }

    public long C() {
        byte[] bArr = this.f49787a;
        int length = bArr.length;
        int i10 = this.f49788b;
        if (length - i10 <= 8) {
            return B(bArr, i10, -1);
        }
        throw new ArithmeticException("ASN.1 Integer out of long range");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean h(t tVar) {
        if (!(tVar instanceof m)) {
            return false;
        }
        return oo.a.a(this.f49787a, ((m) tVar).f49787a);
    }

    @Override // org.bouncycastle.asn1.t, ol.d
    public int hashCode() {
        return oo.a.p(this.f49787a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public void i(s sVar, boolean z10) {
        sVar.o(z10, 2, this.f49787a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean j() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public int m(boolean z10) {
        return s.g(z10, this.f49787a.length);
    }

    public String toString() {
        return v().toString();
    }

    public BigInteger u() {
        return new BigInteger(1, this.f49787a);
    }

    public BigInteger v() {
        return new BigInteger(this.f49787a);
    }

    public boolean w(int i10) {
        byte[] bArr = this.f49787a;
        int length = bArr.length;
        int i11 = this.f49788b;
        if (length - i11 <= 4 && y(bArr, i11, -1) == i10) {
            return true;
        }
        return false;
    }

    public boolean x(BigInteger bigInteger) {
        if (bigInteger != null && y(this.f49787a, this.f49788b, -1) == bigInteger.intValue() && v().equals(bigInteger)) {
            return true;
        }
        return false;
    }

    public int z() {
        byte[] bArr = this.f49787a;
        int length = bArr.length;
        int i10 = this.f49788b;
        if (length - i10 <= 4) {
            return y(bArr, i10, -1);
        }
        throw new ArithmeticException("ASN.1 Integer out of int range");
    }

    public m(BigInteger bigInteger) {
        this.f49787a = bigInteger.toByteArray();
        this.f49788b = 0;
    }

    m(byte[] bArr, boolean z10) {
        if (A(bArr)) {
            throw new IllegalArgumentException("malformed integer");
        }
        this.f49787a = z10 ? oo.a.e(bArr) : bArr;
        this.f49788b = D(bArr);
    }
}

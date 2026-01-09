package org.bouncycastle.asn1;

import com.inmobi.commons.core.configs.AdConfig;
import java.math.BigInteger;
/* loaded from: classes5.dex */
public class f extends t {

    /* renamed from: c  reason: collision with root package name */
    static final g0 f49742c = new a(f.class, 10);

    /* renamed from: d  reason: collision with root package name */
    private static final f[] f49743d = new f[12];

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f49744a;

    /* renamed from: b  reason: collision with root package name */
    private final int f49745b;

    /* loaded from: classes5.dex */
    static class a extends g0 {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // org.bouncycastle.asn1.g0
        public t d(k1 k1Var) {
            return f.r(k1Var.u(), false);
        }
    }

    public f(BigInteger bigInteger) {
        if (bigInteger.signum() < 0) {
            throw new IllegalArgumentException("enumerated must be non-negative");
        }
        this.f49744a = bigInteger.toByteArray();
        this.f49745b = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static f r(byte[] bArr, boolean z10) {
        if (bArr.length > 1) {
            return new f(bArr, z10);
        }
        if (bArr.length != 0) {
            int i10 = bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            f[] fVarArr = f49743d;
            if (i10 >= fVarArr.length) {
                return new f(bArr, z10);
            }
            f fVar = fVarArr[i10];
            if (fVar == null) {
                f fVar2 = new f(bArr, z10);
                fVarArr[i10] = fVar2;
                return fVar2;
            }
            return fVar;
        }
        throw new IllegalArgumentException("ENUMERATED has zero length");
    }

    public static f s(Object obj) {
        if (obj != null && !(obj instanceof f)) {
            if (obj instanceof byte[]) {
                try {
                    return (f) f49742c.b((byte[]) obj);
                } catch (Exception e10) {
                    throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
                }
            }
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        return (f) obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean h(t tVar) {
        if (!(tVar instanceof f)) {
            return false;
        }
        return oo.a.a(this.f49744a, ((f) tVar).f49744a);
    }

    @Override // org.bouncycastle.asn1.t, ol.d
    public int hashCode() {
        return oo.a.p(this.f49744a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public void i(s sVar, boolean z10) {
        sVar.o(z10, 10, this.f49744a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public boolean j() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.bouncycastle.asn1.t
    public int m(boolean z10) {
        return s.g(z10, this.f49744a.length);
    }

    public BigInteger t() {
        return new BigInteger(this.f49744a);
    }

    public int u() {
        byte[] bArr = this.f49744a;
        int length = bArr.length;
        int i10 = this.f49745b;
        if (length - i10 <= 4) {
            return m.y(bArr, i10, -1);
        }
        throw new ArithmeticException("ASN.1 Enumerated out of int range");
    }

    f(byte[] bArr, boolean z10) {
        if (m.A(bArr)) {
            throw new IllegalArgumentException("malformed enumerated");
        }
        if ((bArr[0] & 128) != 0) {
            throw new IllegalArgumentException("enumerated must be non-negative");
        }
        this.f49744a = z10 ? oo.a.e(bArr) : bArr;
        this.f49745b = m.D(bArr);
    }
}

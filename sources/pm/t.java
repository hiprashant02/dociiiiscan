package pm;

import java.math.BigInteger;
/* loaded from: classes5.dex */
class t implements oo.i {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f50486a;

    /* renamed from: b  reason: collision with root package name */
    private im.c f50487b;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f50488c;

    public t(im.c cVar, BigInteger bigInteger) {
        b(cVar, bigInteger);
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != null) {
            return obj.equals(obj2);
        }
        if (obj2 == null) {
            return true;
        }
        return false;
    }

    private void b(im.c cVar, BigInteger bigInteger) {
        this.f50487b = cVar;
        this.f50488c = bigInteger;
    }

    private void c(byte[] bArr) {
        this.f50486a = bArr;
    }

    public Object clone() {
        return new t(this.f50487b, this.f50488c, this.f50486a);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (!oo.a.a(this.f50486a, tVar.f50486a) || !a(this.f50488c, tVar.f50488c) || !a(this.f50487b, tVar.f50487b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int p10 = oo.a.p(this.f50486a);
        BigInteger bigInteger = this.f50488c;
        if (bigInteger != null) {
            p10 ^= bigInteger.hashCode();
        }
        im.c cVar = this.f50487b;
        if (cVar != null) {
            return p10 ^ cVar.hashCode();
        }
        return p10;
    }

    public t(im.c cVar, BigInteger bigInteger, byte[] bArr) {
        b(cVar, bigInteger);
        c(bArr);
    }

    public t(byte[] bArr) {
        c(bArr);
    }
}

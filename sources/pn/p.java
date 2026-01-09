package pn;

import org.bouncycastle.asn1.k1;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class p extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f50596a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f50597b;

    private p(w wVar) {
        if (!org.bouncycastle.asn1.m.s(wVar.v(0)).w(0)) {
            throw new IllegalArgumentException("unknown version of sequence");
        }
        this.f50596a = oo.a.e(r.s(wVar.v(1)).u());
        this.f50597b = oo.a.e(r.s(wVar.v(2)).u());
    }

    public static p h(Object obj) {
        if (obj instanceof p) {
            return (p) obj;
        }
        if (obj != null) {
            return new p(w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(new org.bouncycastle.asn1.m(0L));
        eVar.a(new k1(this.f50596a));
        eVar.a(new k1(this.f50597b));
        return new o1(eVar);
    }

    public byte[] i() {
        return oo.a.e(this.f50596a);
    }

    public byte[] j() {
        return oo.a.e(this.f50597b);
    }

    public p(byte[] bArr, byte[] bArr2) {
        this.f50596a = oo.a.e(bArr);
        this.f50597b = oo.a.e(bArr2);
    }
}

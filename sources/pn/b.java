package pn;

import org.bouncycastle.asn1.k1;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class b extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f50508a;

    public b(w wVar) {
        this.f50508a = oo.a.e(r.s(wVar.v(0)).u());
    }

    public static b h(Object obj) {
        if (obj instanceof a) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(new k1(this.f50508a));
        return new o1(eVar);
    }

    public byte[] i() {
        return oo.a.e(this.f50508a);
    }

    public b(byte[] bArr) {
        this.f50508a = bArr;
    }
}

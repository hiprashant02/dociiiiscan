package km;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.b1;
import org.bouncycastle.asn1.o1;
/* loaded from: classes5.dex */
public class p extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    n f47935a;

    /* renamed from: b  reason: collision with root package name */
    org.bouncycastle.asn1.m f47936b;

    /* renamed from: c  reason: collision with root package name */
    org.bouncycastle.asn1.c f47937c;

    private p(org.bouncycastle.asn1.w wVar) {
        if (wVar.size() != 2 && wVar.size() != 3) {
            throw new IllegalArgumentException("Bad sequence size: " + wVar.size());
        }
        this.f47935a = n.h(wVar.v(0));
        this.f47936b = org.bouncycastle.asn1.m.s(wVar.v(1));
        if (wVar.size() == 3) {
            this.f47937c = b1.y(wVar.v(2));
        }
    }

    public static p h(Object obj) {
        if (obj instanceof p) {
            return (p) obj;
        }
        if (obj != null) {
            return new p(org.bouncycastle.asn1.w.t(obj));
        }
        return null;
    }

    public static p i(b0 b0Var, boolean z10) {
        return h(org.bouncycastle.asn1.w.u(b0Var, z10));
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(3);
        eVar.a(this.f47935a);
        eVar.a(this.f47936b);
        org.bouncycastle.asn1.c cVar = this.f47937c;
        if (cVar != null) {
            eVar.a(cVar);
        }
        return new o1(eVar);
    }
}

package km;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.b1;
import org.bouncycastle.asn1.o1;
/* loaded from: classes5.dex */
public class r extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    org.bouncycastle.asn1.f f47945a;

    /* renamed from: b  reason: collision with root package name */
    org.bouncycastle.asn1.q f47946b;

    /* renamed from: c  reason: collision with root package name */
    a f47947c;

    /* renamed from: d  reason: collision with root package name */
    org.bouncycastle.asn1.c f47948d;

    private r(org.bouncycastle.asn1.w wVar) {
        if (wVar.size() <= 4 && wVar.size() >= 3) {
            int i10 = 0;
            this.f47945a = org.bouncycastle.asn1.f.s(wVar.v(0));
            if (wVar.size() == 4) {
                i10 = 1;
                this.f47946b = org.bouncycastle.asn1.q.x(wVar.v(1));
            }
            this.f47947c = a.i(wVar.v(i10 + 1));
            this.f47948d = b1.y(wVar.v(i10 + 2));
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + wVar.size());
    }

    public static r h(Object obj) {
        if (obj instanceof r) {
            return (r) obj;
        }
        if (obj != null) {
            return new r(org.bouncycastle.asn1.w.t(obj));
        }
        return null;
    }

    public static r i(b0 b0Var, boolean z10) {
        return h(org.bouncycastle.asn1.w.u(b0Var, z10));
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(4);
        eVar.a(this.f47945a);
        org.bouncycastle.asn1.q qVar = this.f47946b;
        if (qVar != null) {
            eVar.a(qVar);
        }
        eVar.a(this.f47947c);
        eVar.a(this.f47948d);
        return new o1(eVar);
    }
}

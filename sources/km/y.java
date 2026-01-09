package km;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.r1;
/* loaded from: classes5.dex */
public class y extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    n f47972a;

    /* renamed from: b  reason: collision with root package name */
    p f47973b;

    /* renamed from: c  reason: collision with root package name */
    r f47974c;

    private y(org.bouncycastle.asn1.w wVar) {
        int i10;
        if (wVar.size() <= 3) {
            if (!(wVar.v(0) instanceof b0)) {
                this.f47972a = n.h(wVar.v(0));
                i10 = 1;
            } else {
                i10 = 0;
            }
            while (i10 != wVar.size()) {
                b0 z10 = b0.z(wVar.v(i10));
                if (z10.D() == 0) {
                    this.f47973b = p.i(z10, false);
                } else if (z10.D() == 1) {
                    this.f47974c = r.i(z10, false);
                } else {
                    throw new IllegalArgumentException("Bad tag number: " + z10.D());
                }
                i10++;
            }
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + wVar.size());
    }

    public static y h(Object obj) {
        if (obj instanceof y) {
            return (y) obj;
        }
        if (obj != null) {
            return new y(org.bouncycastle.asn1.w.t(obj));
        }
        return null;
    }

    public static y i(b0 b0Var, boolean z10) {
        return h(org.bouncycastle.asn1.w.u(b0Var, z10));
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(3);
        n nVar = this.f47972a;
        if (nVar != null) {
            eVar.a(nVar);
        }
        p pVar = this.f47973b;
        if (pVar != null) {
            eVar.a(new r1(false, 0, pVar));
        }
        r rVar = this.f47974c;
        if (rVar != null) {
            eVar.a(new r1(false, 1, rVar));
        }
        return new o1(eVar);
    }
}

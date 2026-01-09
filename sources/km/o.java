package km;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.r1;
/* loaded from: classes5.dex */
public class o extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    p f47931a;

    /* renamed from: b  reason: collision with root package name */
    n f47932b;

    /* renamed from: c  reason: collision with root package name */
    r f47933c;

    /* renamed from: d  reason: collision with root package name */
    private int f47934d;

    private o(org.bouncycastle.asn1.w wVar) {
        this.f47934d = 1;
        if (wVar.size() > 3) {
            throw new IllegalArgumentException("Bad sequence size: " + wVar.size());
        }
        for (int i10 = 0; i10 != wVar.size(); i10++) {
            b0 z10 = b0.z(wVar.v(i10));
            int D = z10.D();
            if (D == 0) {
                this.f47931a = p.i(z10, false);
            } else if (D == 1) {
                this.f47932b = n.i(z10, false);
            } else if (D != 2) {
                throw new IllegalArgumentException("unknown tag in Holder");
            } else {
                this.f47933c = r.i(z10, false);
            }
        }
        this.f47934d = 1;
    }

    public static o h(Object obj) {
        if (obj instanceof o) {
            return (o) obj;
        }
        if (obj instanceof b0) {
            return new o(b0.z(obj));
        }
        if (obj != null) {
            return new o(org.bouncycastle.asn1.w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        if (this.f47934d == 1) {
            org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(3);
            p pVar = this.f47931a;
            if (pVar != null) {
                eVar.a(new r1(false, 0, pVar));
            }
            n nVar = this.f47932b;
            if (nVar != null) {
                eVar.a(new r1(false, 1, nVar));
            }
            r rVar = this.f47933c;
            if (rVar != null) {
                eVar.a(new r1(false, 2, rVar));
            }
            return new o1(eVar);
        }
        n nVar2 = this.f47932b;
        if (nVar2 != null) {
            return new r1(true, 1, nVar2);
        }
        return new r1(true, 0, this.f47931a);
    }

    private o(b0 b0Var) {
        this.f47934d = 1;
        int D = b0Var.D();
        if (D == 0) {
            this.f47931a = p.i(b0Var, true);
        } else if (D != 1) {
            throw new IllegalArgumentException("unknown tag in Holder");
        } else {
            this.f47932b = n.i(b0Var, true);
        }
        this.f47934d = 0;
    }
}

package bo;

import co.a0;
import co.s;
import co.x;
import co.y;
import em.f;
import java.io.IOException;
import oo.g;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.r;
import pn.j;
import pn.k;
import pn.l;
import pn.m;
import pn.o;
import sn.h;
/* loaded from: classes5.dex */
public class a {
    private static short[] a(byte[] bArr) {
        int length = bArr.length / 2;
        short[] sArr = new short[length];
        for (int i10 = 0; i10 != length; i10++) {
            sArr[i10] = g.i(bArr, i10 * 2);
        }
        return sArr;
    }

    public static wm.b b(f fVar) {
        q h10 = fVar.j().h();
        if (h10.B(pl.a.W)) {
            return new vn.a(e.i(fVar.j()), r.s(fVar.m()).u());
        } else if (h10.n(pl.a.f50383s)) {
            return new zn.b(r.s(fVar.m()).u(), e.m(j.h(fVar.j().k())));
        } else {
            if (h10.n(pl.a.f50366j0)) {
                return new un.a(a(r.s(fVar.m()).u()));
            }
            if (h10.n(em.e.J0)) {
                byte[] u10 = r.s(fVar.m()).u();
                org.bouncycastle.asn1.c k10 = fVar.k();
                if (g.a(u10, 0) == 1) {
                    if (k10 != null) {
                        byte[] v10 = k10.v();
                        return h.f(oo.a.m(u10, 4, u10.length), oo.a.m(v10, 4, v10.length));
                    }
                    return h.e(oo.a.m(u10, 4, u10.length));
                } else if (k10 != null) {
                    return sn.c.b(oo.a.m(u10, 4, u10.length), k10.v());
                } else {
                    return sn.c.a(oo.a.m(u10, 4, u10.length));
                }
            } else if (h10.B(pl.a.f50356e0)) {
                byte[] u11 = r.s(fVar.m()).u();
                return new ao.f(ao.e.c(oo.d.c(g.a(u11, 0))), oo.a.m(u11, 4, u11.length));
            } else if (h10.B(pl.a.f50376o0)) {
                pn.a l10 = pn.a.l(fVar.m());
                return new qn.g(e.g(fVar.j().h()), l10.j(), l10.i(), l10.k(), l10.h(), l10.m());
            } else if (h10.B(pl.a.f50398z0)) {
                return new rn.e(e.b(fVar.j().h()), r.s(fVar.m()).u());
            } else if (h10.B(pl.a.G0)) {
                return new yn.e(e.k(fVar.j().h()), r.s(fVar.m()).u());
            } else if (h10.n(pl.a.f50391w)) {
                k i10 = k.i(fVar.j().k());
                q h11 = i10.j().h();
                o j10 = o.j(fVar.m());
                try {
                    y.b o10 = new y.b(new x(i10.h(), e.d(h11))).l(j10.i()).q(j10.o()).p(j10.n()).n(j10.l()).o(j10.m());
                    if (j10.p() != 0) {
                        o10.m(j10.k());
                    }
                    if (j10.h() != null) {
                        o10.k(((co.a) a0.f(j10.h(), co.a.class)).h(h11));
                    }
                    return o10.j();
                } catch (ClassNotFoundException e10) {
                    throw new IOException("ClassNotFoundException processing BDS state: " + e10.getMessage());
                }
            } else if (h10.n(pn.g.F)) {
                l i11 = l.i(fVar.j().k());
                q h12 = i11.k().h();
                try {
                    m j11 = m.j(fVar.m());
                    s.b p10 = new s.b(new co.r(i11.h(), i11.j(), e.d(h12))).m(j11.i()).r(j11.o()).q(j11.n()).o(j11.l()).p(j11.m());
                    if (j11.p() != 0) {
                        p10.n(j11.k());
                    }
                    if (j11.h() != null) {
                        p10.l(((co.b) a0.f(j11.h(), co.b.class)).f(h12));
                    }
                    return p10.k();
                } catch (ClassNotFoundException e11) {
                    throw new IOException("ClassNotFoundException processing BDS state: " + e11.getMessage());
                }
            } else if (h10.n(pn.g.f50542n)) {
                pn.c k11 = pn.c.k(fVar.m());
                return new tn.b(k11.m(), k11.l(), k11.i(), k11.j(), k11.n(), e.e(k11.h().h()));
            } else {
                throw new RuntimeException("algorithm identifier in private key not recognised");
            }
        }
    }
}

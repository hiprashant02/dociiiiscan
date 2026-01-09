package bo;

import co.t;
import co.x;
import co.z;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import km.u;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.w;
import pn.p;
/* loaded from: classes5.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static Map f7768a;

    /* loaded from: classes5.dex */
    private static class b extends k {
        private b() {
            super();
        }

        @Override // bo.c.k
        wm.b a(u uVar, Object obj) {
            return new qn.h(bo.e.g(uVar.h().h()), pn.b.h(uVar.l()).i());
        }
    }

    /* renamed from: bo.c$c  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    private static class C0119c extends k {
        private C0119c() {
            super();
        }

        @Override // bo.c.k
        wm.b a(u uVar, Object obj) {
            return new rn.f(bo.e.b(uVar.h().h()), r.s(uVar.l()).u());
        }
    }

    /* loaded from: classes5.dex */
    private static class d extends k {
        private d() {
            super();
        }

        @Override // bo.c.k
        wm.b a(u uVar, Object obj) {
            byte[] u10 = r.s(uVar.l()).u();
            if (oo.g.a(u10, 0) == 1) {
                return sn.i.a(oo.a.m(u10, 4, u10.length));
            }
            if (u10.length == 64) {
                u10 = oo.a.m(u10, 4, u10.length);
            }
            return sn.d.a(u10);
        }
    }

    /* loaded from: classes5.dex */
    private static class e extends k {
        private e() {
            super();
        }

        @Override // bo.c.k
        wm.b a(u uVar, Object obj) {
            pn.d j10 = pn.d.j(uVar.l());
            return new tn.c(j10.k(), j10.l(), j10.i(), bo.e.e(j10.h().h()));
        }
    }

    /* loaded from: classes5.dex */
    private static class f extends k {
        private f() {
            super();
        }

        @Override // bo.c.k
        wm.b a(u uVar, Object obj) {
            return new un.b(uVar.k().s());
        }
    }

    /* loaded from: classes5.dex */
    private static class g extends k {
        private g() {
            super();
        }

        @Override // bo.c.k
        wm.b a(u uVar, Object obj) {
            return new vn.b(bo.e.i(uVar.h()), uVar.k().v());
        }
    }

    /* loaded from: classes5.dex */
    private static class h extends k {
        private h() {
            super();
        }

        @Override // bo.c.k
        wm.b a(u uVar, Object obj) {
            return new yn.f(bo.e.k(uVar.h().h()), r.s(w.t(uVar.l()).v(0)).u());
        }
    }

    /* loaded from: classes5.dex */
    private static class i extends k {
        private i() {
            super();
        }

        @Override // bo.c.k
        wm.b a(u uVar, Object obj) {
            return new zn.c(uVar.k().s(), bo.e.m(pn.j.h(uVar.h().k())));
        }
    }

    /* loaded from: classes5.dex */
    private static class j extends k {
        private j() {
            super();
        }

        @Override // bo.c.k
        wm.b a(u uVar, Object obj) {
            byte[] u10 = r.s(uVar.l()).u();
            return new ao.g(ao.e.c(oo.d.c(oo.g.a(u10, 0))), oo.a.m(u10, 4, u10.length));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static abstract class k {
        private k() {
        }

        abstract wm.b a(u uVar, Object obj);
    }

    /* loaded from: classes5.dex */
    private static class l extends k {
        private l() {
            super();
        }

        @Override // bo.c.k
        wm.b a(u uVar, Object obj) {
            z.b f10;
            pn.k i10 = pn.k.i(uVar.h().k());
            if (i10 != null) {
                q h10 = i10.j().h();
                p h11 = p.h(uVar.l());
                f10 = new z.b(new x(i10.h(), bo.e.d(h10))).g(h11.i()).h(h11.j());
            } else {
                byte[] u10 = r.s(uVar.l()).u();
                f10 = new z.b(x.k(oo.g.a(u10, 0))).f(u10);
            }
            return f10.e();
        }
    }

    /* loaded from: classes5.dex */
    private static class m extends k {
        private m() {
            super();
        }

        @Override // bo.c.k
        wm.b a(u uVar, Object obj) {
            t.b f10;
            pn.l i10 = pn.l.i(uVar.h().k());
            if (i10 != null) {
                q h10 = i10.k().h();
                p h11 = p.h(uVar.l());
                f10 = new t.b(new co.r(i10.h(), i10.j(), bo.e.d(h10))).g(h11.i()).h(h11.j());
            } else {
                byte[] u10 = r.s(uVar.l()).u();
                f10 = new t.b(co.r.i(oo.g.a(u10, 0))).f(u10);
            }
            return f10.e();
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f7768a = hashMap;
        hashMap.put(pn.g.X, new g());
        f7768a.put(pn.g.Y, new g());
        f7768a.put(pn.g.f50546r, new i());
        f7768a.put(pn.g.f50550v, new f());
        f7768a.put(pn.g.f50551w, new l());
        f7768a.put(pn.g.F, new m());
        f7768a.put(xl.a.f54954a, new l());
        f7768a.put(xl.a.f54955b, new m());
        f7768a.put(em.e.J0, new d());
        f7768a.put(pn.g.f50542n, new e());
        f7768a.put(pl.a.f50356e0, new j());
        f7768a.put(pl.a.f50358f0, new j());
        f7768a.put(pl.a.f50360g0, new j());
        f7768a.put(pl.a.f50362h0, new j());
        f7768a.put(pl.a.f50378p0, new b());
        f7768a.put(pl.a.f50380q0, new b());
        f7768a.put(pl.a.f50382r0, new b());
        f7768a.put(pl.a.f50384s0, new b());
        f7768a.put(pl.a.f50386t0, new b());
        f7768a.put(pl.a.f50388u0, new b());
        f7768a.put(pl.a.f50390v0, new b());
        f7768a.put(pl.a.f50392w0, new b());
        f7768a.put(pl.a.f50394x0, new b());
        f7768a.put(pl.a.f50396y0, new b());
        f7768a.put(pl.a.A0, new C0119c());
        f7768a.put(pl.a.B0, new C0119c());
        f7768a.put(pl.a.C0, new C0119c());
        f7768a.put(pl.a.D0, new C0119c());
        f7768a.put(pl.a.E0, new C0119c());
        f7768a.put(pl.a.F0, new C0119c());
        f7768a.put(pl.a.H0, new h());
        f7768a.put(pl.a.I0, new h());
        f7768a.put(pl.a.J0, new h());
        f7768a.put(pl.a.K0, new h());
        f7768a.put(pl.a.L0, new h());
        f7768a.put(pl.a.M0, new h());
        f7768a.put(pl.a.N0, new h());
        f7768a.put(pl.a.O0, new h());
        f7768a.put(pl.a.P0, new h());
    }

    public static wm.b a(u uVar) {
        return b(uVar, null);
    }

    public static wm.b b(u uVar, Object obj) {
        km.a h10 = uVar.h();
        k kVar = (k) f7768a.get(h10.h());
        if (kVar != null) {
            return kVar.a(uVar, obj);
        }
        throw new IOException("algorithm identifier in public key not recognised: " + h10.h());
    }
}

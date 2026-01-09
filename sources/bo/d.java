package bo;

import co.t;
import co.z;
import java.io.IOException;
import km.u;
import org.bouncycastle.asn1.k1;
import org.bouncycastle.asn1.o1;
import pn.g;
import pn.j;
import pn.k;
import pn.l;
import pn.n;
import pn.p;
import qn.h;
import rn.f;
import sn.i;
/* loaded from: classes5.dex */
public class d {
    public static u a(wm.b bVar) {
        if (bVar instanceof vn.b) {
            vn.b bVar2 = (vn.b) bVar;
            return new u(e.h(bVar2.b()), bVar2.a());
        } else if (bVar instanceof zn.c) {
            zn.c cVar = (zn.c) bVar;
            return new u(new km.a(g.f50546r, new j(e.l(cVar.a()))), cVar.b());
        } else if (bVar instanceof un.b) {
            return new u(new km.a(g.f50550v), ((un.b) bVar).a());
        } else {
            if (bVar instanceof i) {
                return new u(new km.a(em.e.J0), new k1(sn.a.f().i(1).c((i) bVar).b()));
            } else if (bVar instanceof sn.d) {
                sn.d dVar = (sn.d) bVar;
                return new u(new km.a(em.e.J0), new k1(sn.a.f().i(dVar.b()).c(dVar.c()).b()));
            } else if (bVar instanceof ao.g) {
                ao.g gVar = (ao.g) bVar;
                return new u(new km.a(e.n(gVar.a())), new k1(gVar.getEncoded()));
            } else if (bVar instanceof h) {
                h hVar = (h) bVar;
                return new u(new km.a(e.f(hVar.a())), new pn.b(hVar.getEncoded()));
            } else if (bVar instanceof z) {
                z zVar = (z) bVar;
                byte[] c10 = zVar.c();
                byte[] d10 = zVar.d();
                byte[] encoded = zVar.getEncoded();
                if (encoded.length > c10.length + d10.length) {
                    return new u(new km.a(xl.a.f54954a), new k1(encoded));
                }
                return new u(new km.a(g.f50551w, new k(zVar.b().b(), e.o(zVar.a()))), new p(c10, d10));
            } else if (bVar instanceof t) {
                t tVar = (t) bVar;
                byte[] c11 = tVar.c();
                byte[] d11 = tVar.d();
                byte[] encoded2 = tVar.getEncoded();
                if (encoded2.length > c11.length + d11.length) {
                    return new u(new km.a(xl.a.f54955b), new k1(encoded2));
                }
                return new u(new km.a(g.F, new l(tVar.b().a(), tVar.b().b(), e.o(tVar.a()))), new n(tVar.c(), tVar.d()));
            } else if (bVar instanceof tn.c) {
                tn.c cVar2 = (tn.c) bVar;
                return new u(new km.a(g.f50542n), new pn.d(cVar2.c(), cVar2.d(), cVar2.b(), e.c(cVar2.a())));
            } else if (bVar instanceof f) {
                f fVar = (f) bVar;
                return new u(new km.a(e.a(fVar.a())), new k1(fVar.getEncoded()));
            } else if (bVar instanceof yn.f) {
                yn.f fVar2 = (yn.f) bVar;
                return new u(new km.a(e.j(fVar2.a())), new o1(new k1(fVar2.getEncoded())));
            } else {
                throw new IOException("key parameters not recognized");
            }
        }
    }
}

package bo;

import co.a0;
import co.s;
import co.y;
import em.f;
import java.io.IOException;
import org.bouncycastle.asn1.k1;
import org.bouncycastle.asn1.x;
import pn.g;
import pn.j;
import pn.k;
import pn.l;
import pn.m;
import pn.o;
import sn.h;
/* loaded from: classes5.dex */
public class b {
    public static f a(wm.b bVar, x xVar) {
        if (bVar instanceof vn.a) {
            vn.a aVar = (vn.a) bVar;
            return new f(e.h(aVar.b()), new k1(aVar.a()), xVar);
        } else if (bVar instanceof zn.b) {
            zn.b bVar2 = (zn.b) bVar;
            return new f(new km.a(g.f50546r, new j(e.l(bVar2.a()))), new k1(bVar2.b()));
        } else if (bVar instanceof un.a) {
            km.a aVar2 = new km.a(g.f50550v);
            short[] a10 = ((un.a) bVar).a();
            byte[] bArr = new byte[a10.length * 2];
            for (int i10 = 0; i10 != a10.length; i10++) {
                oo.g.o(a10[i10], bArr, i10 * 2);
            }
            return new f(aVar2, new k1(bArr));
        } else if (bVar instanceof h) {
            h hVar = (h) bVar;
            byte[] b10 = sn.a.f().i(1).c(hVar).b();
            return new f(new km.a(em.e.J0), new k1(b10), xVar, sn.a.f().i(1).c(hVar.i()).b());
        } else if (bVar instanceof sn.c) {
            sn.c cVar = (sn.c) bVar;
            byte[] b11 = sn.a.f().i(cVar.c()).c(cVar).b();
            return new f(new km.a(em.e.J0), new k1(b11), xVar, sn.a.f().i(cVar.c()).c(cVar.d().c()).b());
        } else if (bVar instanceof ao.f) {
            ao.f fVar = (ao.f) bVar;
            byte[] encoded = fVar.getEncoded();
            return new f(new km.a(e.n(fVar.a())), new k1(encoded), xVar, fVar.b());
        } else if (bVar instanceof qn.g) {
            qn.g gVar = (qn.g) bVar;
            gVar.getEncoded();
            return new f(new km.a(e.f(gVar.a())), new pn.a(0, gVar.d(), gVar.c(), gVar.e(), gVar.b(), gVar.f(), new pn.b(gVar.g())), xVar);
        } else if (bVar instanceof y) {
            y yVar = (y) bVar;
            return new f(new km.a(g.f50551w, new k(yVar.b().b(), e.o(yVar.a()))), b(yVar), xVar);
        } else if (bVar instanceof s) {
            s sVar = (s) bVar;
            return new f(new km.a(g.F, new l(sVar.b().a(), sVar.b().b(), e.o(sVar.a()))), c(sVar), xVar);
        } else if (bVar instanceof tn.b) {
            tn.b bVar3 = (tn.b) bVar;
            return new f(new km.a(g.f50542n), new pn.c(bVar3.f(), bVar3.e(), bVar3.b(), bVar3.c(), bVar3.g(), e.c(bVar3.a())));
        } else if (bVar instanceof rn.e) {
            rn.e eVar = (rn.e) bVar;
            return new f(new km.a(e.a(eVar.a())), new k1(eVar.getEncoded()), xVar);
        } else if (bVar instanceof yn.e) {
            yn.e eVar2 = (yn.e) bVar;
            return new f(new km.a(e.j(eVar2.a())), new k1(eVar2.getEncoded()), xVar);
        } else {
            throw new IOException("key parameters not recognized");
        }
    }

    private static o b(y yVar) {
        byte[] encoded = yVar.getEncoded();
        int h10 = yVar.b().h();
        int b10 = yVar.b().b();
        int a10 = (int) a0.a(encoded, 0, 4);
        if (a0.l(b10, a10)) {
            byte[] g10 = a0.g(encoded, 4, h10);
            int i10 = 4 + h10;
            byte[] g11 = a0.g(encoded, i10, h10);
            int i11 = i10 + h10;
            byte[] g12 = a0.g(encoded, i11, h10);
            int i12 = i11 + h10;
            byte[] g13 = a0.g(encoded, i12, h10);
            int i13 = i12 + h10;
            byte[] g14 = a0.g(encoded, i13, encoded.length - i13);
            try {
                co.a aVar = (co.a) a0.f(g14, co.a.class);
                if (aVar.c() != (1 << b10) - 1) {
                    return new o(a10, g10, g11, g12, g13, g14, aVar.c());
                }
                return new o(a10, g10, g11, g12, g13, g14);
            } catch (ClassNotFoundException e10) {
                throw new IOException("cannot parse BDS: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("index out of bounds");
    }

    private static m c(s sVar) {
        byte[] encoded = sVar.getEncoded();
        int f10 = sVar.b().f();
        int a10 = sVar.b().a();
        int i10 = (a10 + 7) / 8;
        long a11 = (int) a0.a(encoded, 0, i10);
        if (a0.l(a10, a11)) {
            int i11 = i10 + 0;
            byte[] g10 = a0.g(encoded, i11, f10);
            int i12 = i11 + f10;
            byte[] g11 = a0.g(encoded, i12, f10);
            int i13 = i12 + f10;
            byte[] g12 = a0.g(encoded, i13, f10);
            int i14 = i13 + f10;
            byte[] g13 = a0.g(encoded, i14, f10);
            int i15 = i14 + f10;
            byte[] g14 = a0.g(encoded, i15, encoded.length - i15);
            try {
                co.b bVar = (co.b) a0.f(g14, co.b.class);
                if (bVar.b() != (1 << a10) - 1) {
                    return new m(a11, g10, g11, g12, g13, g14, bVar.b());
                }
                return new m(a11, g10, g11, g12, g13, g14);
            } catch (ClassNotFoundException e10) {
                throw new IOException("cannot parse BDSStateMap: " + e10.getMessage());
            }
        }
        throw new IllegalArgumentException("index out of bounds");
    }
}

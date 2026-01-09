package pm;

import java.util.List;
import org.bouncycastle.cms.CMSException;
/* loaded from: classes5.dex */
public class p extends a0 {

    /* renamed from: f  reason: collision with root package name */
    private rl.i f50482f;

    /* renamed from: g  reason: collision with root package name */
    private org.bouncycastle.asn1.r f50483g;

    p(rl.i iVar, z zVar, org.bouncycastle.asn1.r rVar, km.a aVar, h hVar, a aVar2) {
        super(iVar.j(), aVar, hVar, aVar2);
        this.f50482f = iVar;
        this.f50399a = zVar;
        this.f50483g = rVar;
    }

    private km.u e(t tVar) {
        throw new CMSException("No support for 'originator' as IssuerAndSerialNumber or SubjectKeyIdentifier");
    }

    private km.u f(km.a aVar, rl.m mVar) {
        return new km.u(aVar, mVar.j().s());
    }

    private km.u g(km.a aVar, rl.k kVar) {
        t tVar;
        rl.m k10 = kVar.k();
        if (k10 != null) {
            return f(aVar, k10);
        }
        rl.e j10 = kVar.j();
        if (j10 != null) {
            tVar = new t(j10.i(), j10.j().v());
        } else {
            tVar = new t(kVar.l().j());
        }
        return e(tVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void h(List list, rl.i iVar, km.a aVar, h hVar, a aVar2) {
        o oVar;
        org.bouncycastle.asn1.w l10 = iVar.l();
        for (int i10 = 0; i10 < l10.size(); i10++) {
            rl.q j10 = rl.q.j(l10.v(i10));
            rl.h i11 = j10.i();
            rl.e i12 = i11.i();
            if (i12 != null) {
                oVar = new o(i12.i(), i12.j().v());
            } else {
                oVar = new o(i11.j().j().u());
            }
            list.add(new p(iVar, oVar, j10.h(), aVar, hVar, aVar2));
        }
    }

    @Override // pm.a0
    protected c0 d(y yVar) {
        n nVar = (n) yVar;
        return nVar.c(this.f50400b, this.f50401c, g(nVar.e(), this.f50482f.k()), this.f50482f.m(), this.f50483g.u());
    }
}

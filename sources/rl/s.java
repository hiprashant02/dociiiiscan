package rl;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class s extends ol.d implements ol.b {

    /* renamed from: a  reason: collision with root package name */
    ol.c f52021a;

    public s(org.bouncycastle.asn1.t tVar) {
        this.f52021a = tVar;
    }

    public static s i(Object obj) {
        if (obj != null && !(obj instanceof s)) {
            if (obj instanceof w) {
                return new s((w) obj);
            }
            if (obj instanceof b0) {
                return new s((b0) obj);
            }
            throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
        }
        return (s) obj;
    }

    private g j(b0 b0Var) {
        boolean z10;
        if (b0Var.F()) {
            z10 = true;
        } else {
            z10 = false;
        }
        return g.j(b0Var, z10);
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        return this.f52021a.d();
    }

    public ol.c h() {
        ol.c cVar = this.f52021a;
        if (cVar instanceof b0) {
            b0 b0Var = (b0) cVar;
            int D = b0Var.D();
            if (D != 1) {
                if (D != 2) {
                    if (D != 3) {
                        if (D == 4) {
                            return o.i(b0Var, false);
                        }
                        throw new IllegalStateException("unknown tag");
                    }
                    return p.j(b0Var, false);
                }
                return j(b0Var);
            }
            return i.i(b0Var, false);
        }
        return j.i(cVar);
    }

    public org.bouncycastle.asn1.m k() {
        ol.c cVar = this.f52021a;
        if (cVar instanceof b0) {
            b0 b0Var = (b0) cVar;
            int D = b0Var.D();
            if (D != 1) {
                if (D != 2) {
                    if (D != 3) {
                        if (D == 4) {
                            return new org.bouncycastle.asn1.m(0L);
                        }
                        throw new IllegalStateException("unknown tag");
                    }
                    return p.j(b0Var, false).m();
                }
                return j(b0Var).m();
            }
            return i.i(b0Var, false).n();
        }
        return j.i(cVar).l();
    }

    public s(j jVar) {
        this.f52021a = jVar;
    }
}

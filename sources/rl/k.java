package rl;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.r1;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class k extends ol.d implements ol.b {

    /* renamed from: a  reason: collision with root package name */
    private ol.c f52005a;

    public k(km.t tVar) {
        this.f52005a = new r1(false, 0, tVar);
    }

    public static k h(Object obj) {
        if (obj != null && !(obj instanceof k)) {
            if (!(obj instanceof e) && !(obj instanceof w)) {
                if (obj instanceof b0) {
                    b0 b0Var = (b0) obj;
                    if (b0Var.D() == 0) {
                        return new k(km.t.i(b0Var, false));
                    }
                    if (b0Var.D() == 1) {
                        return new k(m.i(b0Var, false));
                    }
                }
                throw new IllegalArgumentException("Invalid OriginatorIdentifierOrKey: " + obj.getClass().getName());
            }
            return new k(e.h(obj));
        }
        return (k) obj;
    }

    public static k i(b0 b0Var, boolean z10) {
        if (z10) {
            return h(b0Var.B());
        }
        throw new IllegalArgumentException("Can't implicitly tag OriginatorIdentifierOrKey");
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        return this.f52005a.d();
    }

    public e j() {
        ol.c cVar = this.f52005a;
        if (cVar instanceof e) {
            return (e) cVar;
        }
        return null;
    }

    public m k() {
        ol.c cVar = this.f52005a;
        if ((cVar instanceof b0) && ((b0) cVar).D() == 1) {
            return m.i((b0) this.f52005a, false);
        }
        return null;
    }

    public km.t l() {
        ol.c cVar = this.f52005a;
        if ((cVar instanceof b0) && ((b0) cVar).D() == 0) {
            return km.t.i((b0) this.f52005a, false);
        }
        return null;
    }

    public k(e eVar) {
        this.f52005a = eVar;
    }

    public k(m mVar) {
        this.f52005a = new r1(false, 1, mVar);
    }
}

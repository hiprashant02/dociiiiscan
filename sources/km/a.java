package km;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.o1;
/* loaded from: classes5.dex */
public class a extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.asn1.q f47868a;

    /* renamed from: b  reason: collision with root package name */
    private ol.c f47869b;

    public a(org.bouncycastle.asn1.q qVar) {
        this.f47868a = qVar;
    }

    public static a i(Object obj) {
        if (obj instanceof a) {
            return (a) obj;
        }
        if (obj != null) {
            return new a(org.bouncycastle.asn1.w.t(obj));
        }
        return null;
    }

    public static a j(b0 b0Var, boolean z10) {
        return i(org.bouncycastle.asn1.w.u(b0Var, z10));
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(2);
        eVar.a(this.f47868a);
        ol.c cVar = this.f47869b;
        if (cVar != null) {
            eVar.a(cVar);
        }
        return new o1(eVar);
    }

    public org.bouncycastle.asn1.q h() {
        return this.f47868a;
    }

    public ol.c k() {
        return this.f47869b;
    }

    public a(org.bouncycastle.asn1.q qVar, ol.c cVar) {
        this.f47868a = qVar;
        this.f47869b = cVar;
    }

    private a(org.bouncycastle.asn1.w wVar) {
        if (wVar.size() >= 1 && wVar.size() <= 2) {
            this.f47868a = org.bouncycastle.asn1.q.x(wVar.v(0));
            this.f47869b = wVar.size() == 2 ? wVar.v(1) : null;
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + wVar.size());
    }
}

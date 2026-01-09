package rl;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class o extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.asn1.q f52012a;

    /* renamed from: b  reason: collision with root package name */
    private ol.c f52013b;

    private o(w wVar) {
        this.f52012a = org.bouncycastle.asn1.q.x(wVar.v(0));
        this.f52013b = wVar.v(1);
    }

    public static o h(Object obj) {
        if (obj instanceof o) {
            return (o) obj;
        }
        if (obj != null) {
            return new o(w.t(obj));
        }
        return null;
    }

    public static o i(b0 b0Var, boolean z10) {
        return h(w.u(b0Var, z10));
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(2);
        eVar.a(this.f52012a);
        eVar.a(this.f52013b);
        return new o1(eVar);
    }
}

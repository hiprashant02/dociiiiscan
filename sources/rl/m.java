package rl;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.b1;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class m extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private km.a f52008a;

    /* renamed from: b  reason: collision with root package name */
    private b1 f52009b;

    private m(w wVar) {
        this.f52008a = km.a.i(wVar.v(0));
        this.f52009b = (b1) wVar.v(1);
    }

    public static m h(Object obj) {
        if (obj instanceof m) {
            return (m) obj;
        }
        if (obj != null) {
            return new m(w.t(obj));
        }
        return null;
    }

    public static m i(b0 b0Var, boolean z10) {
        return h(w.u(b0Var, z10));
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(2);
        eVar.a(this.f52008a);
        eVar.a(this.f52009b);
        return new o1(eVar);
    }

    public b1 j() {
        return this.f52009b;
    }
}

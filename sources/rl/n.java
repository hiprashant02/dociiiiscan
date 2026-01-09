package rl;

import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class n extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.asn1.q f52010a;

    /* renamed from: b  reason: collision with root package name */
    private ol.c f52011b;

    private n(w wVar) {
        this.f52010a = (org.bouncycastle.asn1.q) wVar.v(0);
        this.f52011b = wVar.v(1);
    }

    public static n h(Object obj) {
        if (obj instanceof n) {
            return (n) obj;
        }
        if (obj != null) {
            return new n(w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(2);
        eVar.a(this.f52010a);
        eVar.a(this.f52011b);
        return new o1(eVar);
    }
}

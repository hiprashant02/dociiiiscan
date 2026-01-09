package km;

import org.bouncycastle.asn1.o1;
/* loaded from: classes5.dex */
public class c extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    org.bouncycastle.asn1.i f47872a;

    /* renamed from: b  reason: collision with root package name */
    org.bouncycastle.asn1.i f47873b;

    private c(org.bouncycastle.asn1.w wVar) {
        if (wVar.size() == 2) {
            this.f47872a = org.bouncycastle.asn1.i.v(wVar.v(0));
            this.f47873b = org.bouncycastle.asn1.i.v(wVar.v(1));
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + wVar.size());
    }

    public static c h(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(org.bouncycastle.asn1.w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(2);
        eVar.a(this.f47872a);
        eVar.a(this.f47873b);
        return new o1(eVar);
    }
}

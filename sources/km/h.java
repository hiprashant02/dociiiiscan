package km;

import org.bouncycastle.asn1.b1;
import org.bouncycastle.asn1.o1;
/* loaded from: classes5.dex */
public class h extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    v f47890a;

    /* renamed from: b  reason: collision with root package name */
    a f47891b;

    /* renamed from: c  reason: collision with root package name */
    org.bouncycastle.asn1.c f47892c;

    /* renamed from: d  reason: collision with root package name */
    boolean f47893d = false;

    /* renamed from: e  reason: collision with root package name */
    int f47894e;

    private h(org.bouncycastle.asn1.w wVar) {
        if (wVar.size() == 3) {
            this.f47890a = v.i(wVar.v(0));
            this.f47891b = a.i(wVar.v(1));
            this.f47892c = b1.y(wVar.v(2));
            return;
        }
        throw new IllegalArgumentException("sequence wrong size for CertificateList");
    }

    public static h h(Object obj) {
        if (obj instanceof h) {
            return (h) obj;
        }
        if (obj != null) {
            return new h(org.bouncycastle.asn1.w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(3);
        eVar.a(this.f47890a);
        eVar.a(this.f47891b);
        eVar.a(this.f47892c);
        return new o1(eVar);
    }

    @Override // ol.d
    public int hashCode() {
        if (!this.f47893d) {
            this.f47894e = super.hashCode();
            this.f47893d = true;
        }
        return this.f47894e;
    }

    public im.c i() {
        return this.f47890a.j();
    }

    public v j() {
        return this.f47890a;
    }
}

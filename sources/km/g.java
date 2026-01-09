package km;
/* loaded from: classes5.dex */
public class g extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    org.bouncycastle.asn1.w f47886a;

    /* renamed from: b  reason: collision with root package name */
    w f47887b;

    /* renamed from: c  reason: collision with root package name */
    a f47888c;

    /* renamed from: d  reason: collision with root package name */
    org.bouncycastle.asn1.c f47889d;

    private g(org.bouncycastle.asn1.w wVar) {
        this.f47886a = wVar;
        if (wVar.size() == 3) {
            this.f47887b = w.i(wVar.v(0));
            this.f47888c = a.i(wVar.v(1));
            this.f47889d = org.bouncycastle.asn1.c.t(wVar.v(2));
            return;
        }
        throw new IllegalArgumentException("sequence wrong size for a certificate");
    }

    public static g h(Object obj) {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj != null) {
            return new g(org.bouncycastle.asn1.w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        return this.f47886a;
    }

    public im.c i() {
        return this.f47887b.j();
    }

    public org.bouncycastle.asn1.m j() {
        return this.f47887b.k();
    }

    public u k() {
        return this.f47887b.l();
    }

    public w l() {
        return this.f47887b;
    }
}

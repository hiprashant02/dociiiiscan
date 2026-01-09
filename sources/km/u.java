package km;

import java.util.Enumeration;
import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.b1;
import org.bouncycastle.asn1.o1;
/* loaded from: classes5.dex */
public class u extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private a f47950a;

    /* renamed from: b  reason: collision with root package name */
    private org.bouncycastle.asn1.c f47951b;

    public u(a aVar, ol.c cVar) {
        this.f47951b = new b1(cVar);
        this.f47950a = aVar;
    }

    public static u i(Object obj) {
        if (obj instanceof u) {
            return (u) obj;
        }
        if (obj != null) {
            return new u(org.bouncycastle.asn1.w.t(obj));
        }
        return null;
    }

    public static u j(b0 b0Var, boolean z10) {
        return i(org.bouncycastle.asn1.w.u(b0Var, z10));
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(2);
        eVar.a(this.f47950a);
        eVar.a(this.f47951b);
        return new o1(eVar);
    }

    public a h() {
        return this.f47950a;
    }

    public org.bouncycastle.asn1.c k() {
        return this.f47951b;
    }

    public org.bouncycastle.asn1.t l() {
        return org.bouncycastle.asn1.t.o(this.f47951b.v());
    }

    public u(a aVar, byte[] bArr) {
        this.f47951b = new b1(bArr);
        this.f47950a = aVar;
    }

    public u(org.bouncycastle.asn1.w wVar) {
        if (wVar.size() == 2) {
            Enumeration w10 = wVar.w();
            this.f47950a = a.i(w10.nextElement());
            this.f47951b = b1.y(w10.nextElement());
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + wVar.size());
    }
}

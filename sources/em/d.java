package em;

import java.util.Enumeration;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class d extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private km.a f42191a;

    /* renamed from: b  reason: collision with root package name */
    private r f42192b;

    private d(w wVar) {
        Enumeration w10 = wVar.w();
        this.f42191a = km.a.i(w10.nextElement());
        this.f42192b = r.s(w10.nextElement());
    }

    public static d h(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(2);
        eVar.a(this.f42191a);
        eVar.a(this.f42192b);
        return new o1(eVar);
    }
}

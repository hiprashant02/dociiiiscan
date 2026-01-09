package km;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.o1;
/* loaded from: classes5.dex */
public class l extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private Hashtable f47926a = new Hashtable();

    /* renamed from: b  reason: collision with root package name */
    private Vector f47927b = new Vector();

    private l(org.bouncycastle.asn1.w wVar) {
        Enumeration w10 = wVar.w();
        while (w10.hasMoreElements()) {
            k k10 = k.k(w10.nextElement());
            if (!this.f47926a.containsKey(k10.i())) {
                this.f47926a.put(k10.i(), k10);
                this.f47927b.addElement(k10.i());
            } else {
                throw new IllegalArgumentException("repeated extension found: " + k10.i());
            }
        }
    }

    public static l i(Object obj) {
        if (obj instanceof l) {
            return (l) obj;
        }
        if (obj != null) {
            return new l(org.bouncycastle.asn1.w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(this.f47927b.size());
        Enumeration elements = this.f47927b.elements();
        while (elements.hasMoreElements()) {
            eVar.a((k) this.f47926a.get((org.bouncycastle.asn1.q) elements.nextElement()));
        }
        return new o1(eVar);
    }

    public k h(org.bouncycastle.asn1.q qVar) {
        return (k) this.f47926a.get(qVar);
    }
}

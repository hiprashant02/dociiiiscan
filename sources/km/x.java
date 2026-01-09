package km;

import org.bouncycastle.asn1.d0;
/* loaded from: classes5.dex */
public class x extends ol.d implements ol.b {

    /* renamed from: a  reason: collision with root package name */
    org.bouncycastle.asn1.t f47971a;

    public x(org.bouncycastle.asn1.t tVar) {
        if (!(tVar instanceof d0) && !(tVar instanceof org.bouncycastle.asn1.i)) {
            throw new IllegalArgumentException("unknown object passed to Time");
        }
        this.f47971a = tVar;
    }

    public static x h(Object obj) {
        if (obj != null && !(obj instanceof x)) {
            if (obj instanceof d0) {
                return new x((d0) obj);
            }
            if (obj instanceof org.bouncycastle.asn1.i) {
                return new x((org.bouncycastle.asn1.i) obj);
            }
            throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
        }
        return (x) obj;
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        return this.f47971a;
    }

    public String i() {
        org.bouncycastle.asn1.t tVar = this.f47971a;
        if (tVar instanceof d0) {
            return ((d0) tVar).s();
        }
        return ((org.bouncycastle.asn1.i) tVar).w();
    }

    public String toString() {
        return i();
    }
}

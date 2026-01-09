package km;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.r1;
/* loaded from: classes5.dex */
public class b extends ol.d implements ol.b {

    /* renamed from: a  reason: collision with root package name */
    ol.c f47870a;

    /* renamed from: b  reason: collision with root package name */
    org.bouncycastle.asn1.t f47871b;

    public b(n nVar) {
        this.f47870a = nVar;
        this.f47871b = nVar.d();
    }

    public static b h(Object obj) {
        if (obj != null && !(obj instanceof b)) {
            if (obj instanceof y) {
                return new b(y.h(obj));
            }
            if (obj instanceof n) {
                return new b((n) obj);
            }
            if (obj instanceof b0) {
                return new b(y.i((b0) obj, false));
            }
            if (obj instanceof org.bouncycastle.asn1.w) {
                return new b(n.h(obj));
            }
            throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
        }
        return (b) obj;
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        return this.f47871b;
    }

    public b(y yVar) {
        this.f47870a = yVar;
        this.f47871b = new r1(false, 0, yVar);
    }
}

package em;

import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x;
/* loaded from: classes5.dex */
public class a extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private q f42182a;

    /* renamed from: b  reason: collision with root package name */
    private x f42183b;

    public a(w wVar) {
        this.f42182a = (q) wVar.v(0);
        this.f42183b = (x) wVar.v(1);
    }

    public static a j(Object obj) {
        if (obj != null && !(obj instanceof a)) {
            if (obj instanceof w) {
                return new a((w) obj);
            }
            throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
        }
        return (a) obj;
    }

    @Override // ol.d, ol.c
    public t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(2);
        eVar.a(this.f42182a);
        eVar.a(this.f42183b);
        return new o1(eVar);
    }

    public q h() {
        return this.f42182a;
    }

    public x i() {
        return this.f42183b;
    }
}

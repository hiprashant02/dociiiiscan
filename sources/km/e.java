package km;

import org.bouncycastle.asn1.b1;
import org.bouncycastle.asn1.o1;
/* loaded from: classes5.dex */
public class e extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    f f47874a;

    /* renamed from: b  reason: collision with root package name */
    a f47875b;

    /* renamed from: c  reason: collision with root package name */
    org.bouncycastle.asn1.c f47876c;

    private e(org.bouncycastle.asn1.w wVar) {
        if (wVar.size() == 3) {
            this.f47874a = f.i(wVar.v(0));
            this.f47875b = a.i(wVar.v(1));
            this.f47876c = b1.y(wVar.v(2));
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + wVar.size());
    }

    public static e i(Object obj) {
        if (obj instanceof e) {
            return (e) obj;
        }
        if (obj != null) {
            return new e(org.bouncycastle.asn1.w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(3);
        eVar.a(this.f47874a);
        eVar.a(this.f47875b);
        eVar.a(this.f47876c);
        return new o1(eVar);
    }

    public f h() {
        return this.f47874a;
    }
}

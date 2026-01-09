package pn;

import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class l extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private final org.bouncycastle.asn1.m f50574a;

    /* renamed from: b  reason: collision with root package name */
    private final int f50575b;

    /* renamed from: c  reason: collision with root package name */
    private final int f50576c;

    /* renamed from: d  reason: collision with root package name */
    private final km.a f50577d;

    public l(int i10, int i11, km.a aVar) {
        this.f50574a = new org.bouncycastle.asn1.m(0L);
        this.f50575b = i10;
        this.f50576c = i11;
        this.f50577d = aVar;
    }

    public static l i(Object obj) {
        if (obj instanceof l) {
            return (l) obj;
        }
        if (obj != null) {
            return new l(w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f50574a);
        eVar.a(new org.bouncycastle.asn1.m(this.f50575b));
        eVar.a(new org.bouncycastle.asn1.m(this.f50576c));
        eVar.a(this.f50577d);
        return new o1(eVar);
    }

    public int h() {
        return this.f50575b;
    }

    public int j() {
        return this.f50576c;
    }

    public km.a k() {
        return this.f50577d;
    }

    private l(w wVar) {
        this.f50574a = org.bouncycastle.asn1.m.s(wVar.v(0));
        this.f50575b = org.bouncycastle.asn1.m.s(wVar.v(1)).z();
        this.f50576c = org.bouncycastle.asn1.m.s(wVar.v(2)).z();
        this.f50577d = km.a.i(wVar.v(3));
    }
}

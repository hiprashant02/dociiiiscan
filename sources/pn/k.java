package pn;

import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class k extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private final org.bouncycastle.asn1.m f50571a;

    /* renamed from: b  reason: collision with root package name */
    private final int f50572b;

    /* renamed from: c  reason: collision with root package name */
    private final km.a f50573c;

    public k(int i10, km.a aVar) {
        this.f50571a = new org.bouncycastle.asn1.m(0L);
        this.f50572b = i10;
        this.f50573c = aVar;
    }

    public static k i(Object obj) {
        if (obj instanceof k) {
            return (k) obj;
        }
        if (obj != null) {
            return new k(w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
        eVar.a(this.f50571a);
        eVar.a(new org.bouncycastle.asn1.m(this.f50572b));
        eVar.a(this.f50573c);
        return new o1(eVar);
    }

    public int h() {
        return this.f50572b;
    }

    public km.a j() {
        return this.f50573c;
    }

    private k(w wVar) {
        this.f50571a = org.bouncycastle.asn1.m.s(wVar.v(0));
        this.f50572b = org.bouncycastle.asn1.m.s(wVar.v(1)).z();
        this.f50573c = km.a.i(wVar.v(2));
    }
}

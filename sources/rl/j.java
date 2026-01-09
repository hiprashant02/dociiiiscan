package rl;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class j extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.asn1.m f52001a;

    /* renamed from: b  reason: collision with root package name */
    private r f52002b;

    /* renamed from: c  reason: collision with root package name */
    private km.a f52003c;

    /* renamed from: d  reason: collision with root package name */
    private org.bouncycastle.asn1.r f52004d;

    private j(w wVar) {
        this.f52001a = (org.bouncycastle.asn1.m) wVar.v(0);
        this.f52002b = r.i(wVar.v(1));
        this.f52003c = km.a.i(wVar.v(2));
        this.f52004d = (org.bouncycastle.asn1.r) wVar.v(3);
    }

    public static j i(Object obj) {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj != null) {
            return new j(w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(4);
        eVar.a(this.f52001a);
        eVar.a(this.f52002b);
        eVar.a(this.f52003c);
        eVar.a(this.f52004d);
        return new o1(eVar);
    }

    public org.bouncycastle.asn1.r h() {
        return this.f52004d;
    }

    public km.a j() {
        return this.f52003c;
    }

    public r k() {
        return this.f52002b;
    }

    public org.bouncycastle.asn1.m l() {
        return this.f52001a;
    }

    public j(r rVar, km.a aVar, org.bouncycastle.asn1.r rVar2) {
        this.f52001a = rVar.d() instanceof b0 ? new org.bouncycastle.asn1.m(2L) : new org.bouncycastle.asn1.m(0L);
        this.f52002b = rVar;
        this.f52003c = aVar;
        this.f52004d = rVar2;
    }
}

package km;

import org.bouncycastle.asn1.o1;
/* loaded from: classes5.dex */
public class f extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.asn1.m f47877a;

    /* renamed from: b  reason: collision with root package name */
    private o f47878b;

    /* renamed from: c  reason: collision with root package name */
    private b f47879c;

    /* renamed from: d  reason: collision with root package name */
    private a f47880d;

    /* renamed from: e  reason: collision with root package name */
    private org.bouncycastle.asn1.m f47881e;

    /* renamed from: f  reason: collision with root package name */
    private c f47882f;

    /* renamed from: g  reason: collision with root package name */
    private org.bouncycastle.asn1.w f47883g;

    /* renamed from: h  reason: collision with root package name */
    private org.bouncycastle.asn1.c f47884h;

    /* renamed from: i  reason: collision with root package name */
    private l f47885i;

    private f(org.bouncycastle.asn1.w wVar) {
        if (wVar.size() >= 6 && wVar.size() <= 9) {
            int i10 = 0;
            if (wVar.v(0) instanceof org.bouncycastle.asn1.m) {
                this.f47877a = org.bouncycastle.asn1.m.s(wVar.v(0));
                i10 = 1;
            } else {
                this.f47877a = new org.bouncycastle.asn1.m(0L);
            }
            this.f47878b = o.h(wVar.v(i10));
            this.f47879c = b.h(wVar.v(i10 + 1));
            this.f47880d = a.i(wVar.v(i10 + 2));
            this.f47881e = org.bouncycastle.asn1.m.s(wVar.v(i10 + 3));
            this.f47882f = c.h(wVar.v(i10 + 4));
            this.f47883g = org.bouncycastle.asn1.w.t(wVar.v(i10 + 5));
            for (int i11 = i10 + 6; i11 < wVar.size(); i11++) {
                ol.c v10 = wVar.v(i11);
                if (v10 instanceof org.bouncycastle.asn1.c) {
                    this.f47884h = org.bouncycastle.asn1.c.t(wVar.v(i11));
                } else if ((v10 instanceof org.bouncycastle.asn1.w) || (v10 instanceof l)) {
                    this.f47885i = l.i(wVar.v(i11));
                }
            }
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + wVar.size());
    }

    public static f i(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj != null) {
            return new f(org.bouncycastle.asn1.w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(9);
        if (!this.f47877a.w(0)) {
            eVar.a(this.f47877a);
        }
        eVar.a(this.f47878b);
        eVar.a(this.f47879c);
        eVar.a(this.f47880d);
        eVar.a(this.f47881e);
        eVar.a(this.f47882f);
        eVar.a(this.f47883g);
        org.bouncycastle.asn1.c cVar = this.f47884h;
        if (cVar != null) {
            eVar.a(cVar);
        }
        l lVar = this.f47885i;
        if (lVar != null) {
            eVar.a(lVar);
        }
        return new o1(eVar);
    }

    public l h() {
        return this.f47885i;
    }
}

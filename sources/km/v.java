package km;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.d0;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.r1;
/* loaded from: classes5.dex */
public class v extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    org.bouncycastle.asn1.m f47952a;

    /* renamed from: b  reason: collision with root package name */
    a f47953b;

    /* renamed from: c  reason: collision with root package name */
    im.c f47954c;

    /* renamed from: d  reason: collision with root package name */
    x f47955d;

    /* renamed from: e  reason: collision with root package name */
    x f47956e;

    /* renamed from: f  reason: collision with root package name */
    org.bouncycastle.asn1.w f47957f;

    /* renamed from: g  reason: collision with root package name */
    l f47958g;

    public v(org.bouncycastle.asn1.w wVar) {
        if (wVar.size() >= 3 && wVar.size() <= 7) {
            int i10 = 0;
            if (wVar.v(0) instanceof org.bouncycastle.asn1.m) {
                this.f47952a = org.bouncycastle.asn1.m.s(wVar.v(0));
                i10 = 1;
            } else {
                this.f47952a = null;
            }
            int i11 = i10 + 1;
            this.f47953b = a.i(wVar.v(i10));
            int i12 = i11 + 1;
            this.f47954c = im.c.h(wVar.v(i11));
            int i13 = i12 + 1;
            this.f47955d = x.h(wVar.v(i12));
            if (i13 < wVar.size() && ((wVar.v(i13) instanceof d0) || (wVar.v(i13) instanceof org.bouncycastle.asn1.i) || (wVar.v(i13) instanceof x))) {
                this.f47956e = x.h(wVar.v(i13));
                i13++;
            }
            if (i13 < wVar.size() && !(wVar.v(i13) instanceof b0)) {
                this.f47957f = org.bouncycastle.asn1.w.t(wVar.v(i13));
                i13++;
            }
            if (i13 < wVar.size() && (wVar.v(i13) instanceof b0)) {
                this.f47958g = l.i(org.bouncycastle.asn1.w.u((b0) wVar.v(i13), true));
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + wVar.size());
    }

    public static v i(Object obj) {
        if (obj instanceof v) {
            return (v) obj;
        }
        if (obj != null) {
            return new v(org.bouncycastle.asn1.w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(7);
        org.bouncycastle.asn1.m mVar = this.f47952a;
        if (mVar != null) {
            eVar.a(mVar);
        }
        eVar.a(this.f47953b);
        eVar.a(this.f47954c);
        eVar.a(this.f47955d);
        x xVar = this.f47956e;
        if (xVar != null) {
            eVar.a(xVar);
        }
        org.bouncycastle.asn1.w wVar = this.f47957f;
        if (wVar != null) {
            eVar.a(wVar);
        }
        l lVar = this.f47958g;
        if (lVar != null) {
            eVar.a(new r1(0, lVar));
        }
        return new o1(eVar);
    }

    public l h() {
        return this.f47958g;
    }

    public im.c j() {
        return this.f47954c;
    }
}

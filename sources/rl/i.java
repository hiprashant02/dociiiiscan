package rl;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.r1;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class i extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.asn1.m f51996a;

    /* renamed from: b  reason: collision with root package name */
    private k f51997b;

    /* renamed from: c  reason: collision with root package name */
    private org.bouncycastle.asn1.r f51998c;

    /* renamed from: d  reason: collision with root package name */
    private km.a f51999d;

    /* renamed from: e  reason: collision with root package name */
    private w f52000e;

    private i(w wVar) {
        this.f51996a = (org.bouncycastle.asn1.m) wVar.v(0);
        this.f51997b = k.i((b0) wVar.v(1), true);
        int i10 = 2;
        if (wVar.v(2) instanceof b0) {
            this.f51998c = org.bouncycastle.asn1.r.t((b0) wVar.v(2), true);
            i10 = 3;
        }
        this.f51999d = km.a.i(wVar.v(i10));
        this.f52000e = (w) wVar.v(i10 + 1);
    }

    public static i h(Object obj) {
        if (obj instanceof i) {
            return (i) obj;
        }
        if (obj != null) {
            return new i(w.t(obj));
        }
        return null;
    }

    public static i i(b0 b0Var, boolean z10) {
        return h(w.u(b0Var, z10));
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(5);
        eVar.a(this.f51996a);
        eVar.a(new r1(true, 0, this.f51997b));
        org.bouncycastle.asn1.r rVar = this.f51998c;
        if (rVar != null) {
            eVar.a(new r1(true, 1, rVar));
        }
        eVar.a(this.f51999d);
        eVar.a(this.f52000e);
        return new o1(eVar);
    }

    public km.a j() {
        return this.f51999d;
    }

    public k k() {
        return this.f51997b;
    }

    public w l() {
        return this.f52000e;
    }

    public org.bouncycastle.asn1.r m() {
        return this.f51998c;
    }

    public org.bouncycastle.asn1.m n() {
        return this.f51996a;
    }
}

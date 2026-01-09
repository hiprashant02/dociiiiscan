package rl;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class g extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.asn1.m f51990a;

    /* renamed from: b  reason: collision with root package name */
    private f f51991b;

    /* renamed from: c  reason: collision with root package name */
    private km.a f51992c;

    /* renamed from: d  reason: collision with root package name */
    private org.bouncycastle.asn1.r f51993d;

    public g(w wVar) {
        this.f51990a = (org.bouncycastle.asn1.m) wVar.v(0);
        this.f51991b = f.h(wVar.v(1));
        this.f51992c = km.a.i(wVar.v(2));
        this.f51993d = (org.bouncycastle.asn1.r) wVar.v(3);
    }

    public static g i(Object obj) {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj != null) {
            return new g(w.t(obj));
        }
        return null;
    }

    public static g j(b0 b0Var, boolean z10) {
        return i(w.u(b0Var, z10));
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(4);
        eVar.a(this.f51990a);
        eVar.a(this.f51991b);
        eVar.a(this.f51992c);
        eVar.a(this.f51993d);
        return new o1(eVar);
    }

    public org.bouncycastle.asn1.r h() {
        return this.f51993d;
    }

    public f k() {
        return this.f51991b;
    }

    public km.a l() {
        return this.f51992c;
    }

    public org.bouncycastle.asn1.m m() {
        return this.f51990a;
    }
}

package rl;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.r1;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class p extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.asn1.m f52014a;

    /* renamed from: b  reason: collision with root package name */
    private km.a f52015b;

    /* renamed from: c  reason: collision with root package name */
    private km.a f52016c;

    /* renamed from: d  reason: collision with root package name */
    private org.bouncycastle.asn1.r f52017d;

    private p(w wVar) {
        ol.c v10;
        this.f52014a = (org.bouncycastle.asn1.m) wVar.v(0);
        if (wVar.v(1) instanceof b0) {
            this.f52015b = km.a.j((b0) wVar.v(1), false);
            this.f52016c = km.a.i(wVar.v(2));
            v10 = wVar.v(3);
        } else {
            this.f52016c = km.a.i(wVar.v(1));
            v10 = wVar.v(2);
        }
        this.f52017d = (org.bouncycastle.asn1.r) v10;
    }

    public static p i(Object obj) {
        if (obj instanceof p) {
            return (p) obj;
        }
        if (obj != null) {
            return new p(w.t(obj));
        }
        return null;
    }

    public static p j(b0 b0Var, boolean z10) {
        return i(w.u(b0Var, z10));
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(4);
        eVar.a(this.f52014a);
        km.a aVar = this.f52015b;
        if (aVar != null) {
            eVar.a(new r1(false, 0, aVar));
        }
        eVar.a(this.f52016c);
        eVar.a(this.f52017d);
        return new o1(eVar);
    }

    public org.bouncycastle.asn1.r h() {
        return this.f52017d;
    }

    public km.a k() {
        return this.f52015b;
    }

    public km.a l() {
        return this.f52016c;
    }

    public org.bouncycastle.asn1.m m() {
        return this.f52014a;
    }
}

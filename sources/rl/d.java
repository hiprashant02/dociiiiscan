package rl;

import java.util.Enumeration;
import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.r0;
import org.bouncycastle.asn1.r1;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x;
/* loaded from: classes5.dex */
public class d extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.asn1.m f51980a;

    /* renamed from: b  reason: collision with root package name */
    private l f51981b;

    /* renamed from: c  reason: collision with root package name */
    private x f51982c;

    /* renamed from: d  reason: collision with root package name */
    private c f51983d;

    /* renamed from: e  reason: collision with root package name */
    private x f51984e;

    private d(w wVar) {
        this.f51980a = (org.bouncycastle.asn1.m) wVar.v(0);
        ol.c v10 = wVar.v(1);
        int i10 = 2;
        if (v10 instanceof b0) {
            this.f51981b = l.i((b0) v10, false);
            v10 = wVar.v(2);
            i10 = 3;
        }
        this.f51982c = x.s(v10);
        int i11 = i10 + 1;
        this.f51983d = c.k(wVar.v(i10));
        if (wVar.size() > i11) {
            this.f51984e = x.t((b0) wVar.v(i11), false);
        }
    }

    public static int h(l lVar, x xVar, x xVar2) {
        if (lVar != null || xVar2 != null) {
            return 2;
        }
        Enumeration v10 = xVar.v();
        while (v10.hasMoreElements()) {
            if (!s.i(v10.nextElement()).k().w(0)) {
                return 2;
            }
        }
        return 0;
    }

    public static d j(Object obj) {
        if (obj instanceof d) {
            return (d) obj;
        }
        if (obj != null) {
            return new d(w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(5);
        eVar.a(this.f51980a);
        l lVar = this.f51981b;
        if (lVar != null) {
            eVar.a(new r1(false, 0, lVar));
        }
        eVar.a(this.f51982c);
        eVar.a(this.f51983d);
        x xVar = this.f51984e;
        if (xVar != null) {
            eVar.a(new r1(false, 1, xVar));
        }
        return new r0(eVar);
    }

    public c i() {
        return this.f51983d;
    }

    public l k() {
        return this.f51981b;
    }

    public x l() {
        return this.f51982c;
    }

    public x m() {
        return this.f51984e;
    }

    public d(l lVar, x xVar, c cVar, x xVar2) {
        this.f51980a = new org.bouncycastle.asn1.m(h(lVar, xVar, xVar2));
        this.f51981b = lVar;
        this.f51982c = xVar;
        this.f51983d = cVar;
        this.f51984e = xVar2;
    }
}

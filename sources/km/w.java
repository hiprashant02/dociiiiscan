package km;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.b1;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.r1;
/* loaded from: classes5.dex */
public class w extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    org.bouncycastle.asn1.w f47959a;

    /* renamed from: b  reason: collision with root package name */
    org.bouncycastle.asn1.m f47960b;

    /* renamed from: c  reason: collision with root package name */
    org.bouncycastle.asn1.m f47961c;

    /* renamed from: d  reason: collision with root package name */
    a f47962d;

    /* renamed from: e  reason: collision with root package name */
    im.c f47963e;

    /* renamed from: f  reason: collision with root package name */
    x f47964f;

    /* renamed from: g  reason: collision with root package name */
    x f47965g;

    /* renamed from: h  reason: collision with root package name */
    im.c f47966h;

    /* renamed from: i  reason: collision with root package name */
    u f47967i;

    /* renamed from: j  reason: collision with root package name */
    org.bouncycastle.asn1.c f47968j;

    /* renamed from: k  reason: collision with root package name */
    org.bouncycastle.asn1.c f47969k;

    /* renamed from: l  reason: collision with root package name */
    l f47970l;

    private w(org.bouncycastle.asn1.w wVar) {
        int i10;
        boolean z10;
        boolean z11;
        this.f47959a = wVar;
        if (wVar.v(0) instanceof b0) {
            this.f47960b = org.bouncycastle.asn1.m.t((b0) wVar.v(0), true);
            i10 = 0;
        } else {
            this.f47960b = new org.bouncycastle.asn1.m(0L);
            i10 = -1;
        }
        if (this.f47960b.w(0)) {
            z11 = false;
            z10 = true;
        } else if (this.f47960b.w(1)) {
            z10 = false;
            z11 = true;
        } else if (this.f47960b.w(2)) {
            z10 = false;
            z11 = false;
        } else {
            throw new IllegalArgumentException("version number not recognised");
        }
        this.f47961c = org.bouncycastle.asn1.m.s(wVar.v(i10 + 1));
        this.f47962d = a.i(wVar.v(i10 + 2));
        this.f47963e = im.c.h(wVar.v(i10 + 3));
        org.bouncycastle.asn1.w wVar2 = (org.bouncycastle.asn1.w) wVar.v(i10 + 4);
        this.f47964f = x.h(wVar2.v(0));
        this.f47965g = x.h(wVar2.v(1));
        this.f47966h = im.c.h(wVar.v(i10 + 5));
        int i11 = i10 + 6;
        this.f47967i = u.i(wVar.v(i11));
        int size = (wVar.size() - i11) - 1;
        if (size != 0 && z10) {
            throw new IllegalArgumentException("version 1 certificate contains extra data");
        }
        while (size > 0) {
            b0 b0Var = (b0) wVar.v(i11 + size);
            int D = b0Var.D();
            if (D != 1) {
                if (D != 2) {
                    if (D == 3) {
                        if (!z11) {
                            this.f47970l = l.i(org.bouncycastle.asn1.w.u(b0Var, true));
                        } else {
                            throw new IllegalArgumentException("version 2 certificate cannot contain extensions");
                        }
                    } else {
                        throw new IllegalArgumentException("Unknown tag encountered in structure: " + b0Var.D());
                    }
                } else {
                    this.f47969k = b1.z(b0Var, false);
                }
            } else {
                this.f47968j = b1.z(b0Var, false);
            }
            size--;
        }
    }

    public static w i(Object obj) {
        if (obj instanceof w) {
            return (w) obj;
        }
        if (obj != null) {
            return new w(org.bouncycastle.asn1.w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        if (oo.h.b("org.bouncycastle.x509.allow_non-der_tbscert") != null) {
            if (oo.h.c("org.bouncycastle.x509.allow_non-der_tbscert")) {
                return this.f47959a;
            }
            org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e();
            if (!this.f47960b.w(0)) {
                eVar.a(new r1(true, 0, this.f47960b));
            }
            eVar.a(this.f47961c);
            eVar.a(this.f47962d);
            eVar.a(this.f47963e);
            org.bouncycastle.asn1.e eVar2 = new org.bouncycastle.asn1.e(2);
            eVar2.a(this.f47964f);
            eVar2.a(this.f47965g);
            eVar.a(new o1(eVar2));
            ol.c cVar = this.f47966h;
            if (cVar == null) {
                cVar = new o1();
            }
            eVar.a(cVar);
            eVar.a(this.f47967i);
            org.bouncycastle.asn1.c cVar2 = this.f47968j;
            if (cVar2 != null) {
                eVar.a(new r1(false, 1, cVar2));
            }
            org.bouncycastle.asn1.c cVar3 = this.f47969k;
            if (cVar3 != null) {
                eVar.a(new r1(false, 2, cVar3));
            }
            l lVar = this.f47970l;
            if (lVar != null) {
                eVar.a(new r1(true, 3, lVar));
            }
            return new o1(eVar);
        }
        return this.f47959a;
    }

    public l h() {
        return this.f47970l;
    }

    public im.c j() {
        return this.f47963e;
    }

    public org.bouncycastle.asn1.m k() {
        return this.f47961c;
    }

    public u l() {
        return this.f47967i;
    }
}

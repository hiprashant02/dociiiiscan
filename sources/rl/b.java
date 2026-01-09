package rl;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.c2;
import org.bouncycastle.asn1.g2;
import org.bouncycastle.asn1.k1;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.r0;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class b extends ol.d implements a {

    /* renamed from: a  reason: collision with root package name */
    private final org.bouncycastle.asn1.q f51974a;

    /* renamed from: b  reason: collision with root package name */
    private final ol.c f51975b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f51976c;

    public b(org.bouncycastle.asn1.q qVar, ol.c cVar) {
        this.f51974a = qVar;
        this.f51975b = cVar;
        boolean z10 = true;
        if (cVar != null) {
            org.bouncycastle.asn1.t d10 = cVar.d();
            if (!(d10 instanceof k1) && !(d10 instanceof c2) && !(d10 instanceof o1)) {
                z10 = false;
            }
        }
        this.f51976c = z10;
    }

    public static b i(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        ol.c v0Var;
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(2);
        eVar.a(this.f51974a);
        ol.c cVar = this.f51975b;
        if (cVar != null) {
            if (this.f51976c) {
                v0Var = new g2(0, cVar);
            } else {
                v0Var = new v0(0, cVar);
            }
            eVar.a(v0Var);
        }
        if (this.f51976c) {
            return new c2(eVar);
        }
        return new r0(eVar);
    }

    public ol.c h() {
        return this.f51975b;
    }

    private b(w wVar) {
        org.bouncycastle.asn1.t tVar;
        if (wVar.size() < 1 || wVar.size() > 2) {
            throw new IllegalArgumentException("Bad sequence size: " + wVar.size());
        }
        this.f51974a = (org.bouncycastle.asn1.q) wVar.v(0);
        if (wVar.size() > 1) {
            b0 b0Var = (b0) wVar.v(1);
            if (!b0Var.F() || b0Var.D() != 0) {
                throw new IllegalArgumentException("Bad tag for 'content'");
            }
            tVar = b0Var.B();
        } else {
            tVar = null;
        }
        this.f51975b = tVar;
        this.f51976c = !(wVar instanceof r0);
    }
}

package rl;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class t extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.asn1.r f52022a;

    /* renamed from: b  reason: collision with root package name */
    private org.bouncycastle.asn1.i f52023b;

    /* renamed from: c  reason: collision with root package name */
    private n f52024c;

    private t(w wVar) {
        this.f52022a = org.bouncycastle.asn1.r.s(wVar.v(0));
        int size = wVar.size();
        if (size != 1) {
            if (size != 2) {
                if (size == 3) {
                    this.f52023b = org.bouncycastle.asn1.i.v(wVar.v(1));
                } else {
                    throw new IllegalArgumentException("Invalid RecipientKeyIdentifier");
                }
            } else if (wVar.v(1) instanceof org.bouncycastle.asn1.i) {
                this.f52023b = org.bouncycastle.asn1.i.v(wVar.v(1));
                return;
            }
            this.f52024c = n.h(wVar.v(2));
        }
    }

    public static t h(Object obj) {
        if (obj instanceof t) {
            return (t) obj;
        }
        if (obj != null) {
            return new t(w.t(obj));
        }
        return null;
    }

    public static t i(b0 b0Var, boolean z10) {
        return h(w.u(b0Var, z10));
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(3);
        eVar.a(this.f52022a);
        org.bouncycastle.asn1.i iVar = this.f52023b;
        if (iVar != null) {
            eVar.a(iVar);
        }
        n nVar = this.f52024c;
        if (nVar != null) {
            eVar.a(nVar);
        }
        return new o1(eVar);
    }

    public org.bouncycastle.asn1.r j() {
        return this.f52022a;
    }
}

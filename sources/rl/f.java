package rl;

import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class f extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.asn1.r f51987a;

    /* renamed from: b  reason: collision with root package name */
    private org.bouncycastle.asn1.i f51988b;

    /* renamed from: c  reason: collision with root package name */
    private n f51989c;

    private f(w wVar) {
        ol.c v10;
        this.f51987a = (org.bouncycastle.asn1.r) wVar.v(0);
        int size = wVar.size();
        if (size != 1) {
            if (size != 2) {
                if (size == 3) {
                    this.f51988b = (org.bouncycastle.asn1.i) wVar.v(1);
                    v10 = wVar.v(2);
                } else {
                    throw new IllegalArgumentException("Invalid KEKIdentifier");
                }
            } else {
                boolean z10 = wVar.v(1) instanceof org.bouncycastle.asn1.i;
                v10 = wVar.v(1);
                if (z10) {
                    this.f51988b = (org.bouncycastle.asn1.i) v10;
                    return;
                }
            }
            this.f51989c = n.h(v10);
        }
    }

    public static f h(Object obj) {
        if (obj != null && !(obj instanceof f)) {
            if (obj instanceof w) {
                return new f((w) obj);
            }
            throw new IllegalArgumentException("Invalid KEKIdentifier: " + obj.getClass().getName());
        }
        return (f) obj;
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(3);
        eVar.a(this.f51987a);
        org.bouncycastle.asn1.i iVar = this.f51988b;
        if (iVar != null) {
            eVar.a(iVar);
        }
        n nVar = this.f51989c;
        if (nVar != null) {
            eVar.a(nVar);
        }
        return new o1(eVar);
    }

    public org.bouncycastle.asn1.r i() {
        return this.f51987a;
    }
}

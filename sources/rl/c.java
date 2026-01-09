package rl;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.r0;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class c extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private org.bouncycastle.asn1.q f51977a;

    /* renamed from: b  reason: collision with root package name */
    private km.a f51978b;

    /* renamed from: c  reason: collision with root package name */
    private org.bouncycastle.asn1.r f51979c;

    public c(org.bouncycastle.asn1.q qVar, km.a aVar, org.bouncycastle.asn1.r rVar) {
        this.f51977a = qVar;
        this.f51978b = aVar;
        this.f51979c = rVar;
    }

    public static c k(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(3);
        eVar.a(this.f51977a);
        eVar.a(this.f51978b);
        org.bouncycastle.asn1.r rVar = this.f51979c;
        if (rVar != null) {
            eVar.a(new v0(false, 0, rVar));
        }
        return new r0(eVar);
    }

    public km.a h() {
        return this.f51978b;
    }

    public org.bouncycastle.asn1.q i() {
        return this.f51977a;
    }

    public org.bouncycastle.asn1.r j() {
        return this.f51979c;
    }

    private c(w wVar) {
        if (wVar.size() < 2) {
            throw new IllegalArgumentException("Truncated Sequence Found");
        }
        this.f51977a = (org.bouncycastle.asn1.q) wVar.v(0);
        this.f51978b = km.a.i(wVar.v(1));
        if (wVar.size() > 2) {
            this.f51979c = org.bouncycastle.asn1.r.t((b0) wVar.v(2), false);
        }
    }
}

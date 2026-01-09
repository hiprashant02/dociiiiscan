package rl;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.r1;
/* loaded from: classes5.dex */
public class r extends ol.d implements ol.b {

    /* renamed from: a  reason: collision with root package name */
    private ol.c f52020a;

    public r(org.bouncycastle.asn1.r rVar) {
        this.f52020a = new r1(false, 0, rVar);
    }

    public static r i(Object obj) {
        if (obj != null && !(obj instanceof r)) {
            if (obj instanceof e) {
                return new r((e) obj);
            }
            if (obj instanceof org.bouncycastle.asn1.r) {
                return new r((org.bouncycastle.asn1.r) obj);
            }
            if (obj instanceof org.bouncycastle.asn1.t) {
                return new r((org.bouncycastle.asn1.t) obj);
            }
            throw new IllegalArgumentException("Illegal object in RecipientIdentifier: " + obj.getClass().getName());
        }
        return (r) obj;
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        return this.f52020a.d();
    }

    public ol.c h() {
        ol.c cVar = this.f52020a;
        if (cVar instanceof b0) {
            return org.bouncycastle.asn1.r.t((b0) cVar, false);
        }
        return e.h(cVar);
    }

    public boolean j() {
        return this.f52020a instanceof b0;
    }

    public r(org.bouncycastle.asn1.t tVar) {
        this.f52020a = tVar;
    }

    public r(e eVar) {
        this.f52020a = eVar;
    }
}

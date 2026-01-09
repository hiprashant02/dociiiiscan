package rl;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.r1;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class h extends ol.d implements ol.b {

    /* renamed from: a  reason: collision with root package name */
    private e f51994a;

    /* renamed from: b  reason: collision with root package name */
    private t f51995b;

    public h(e eVar) {
        this.f51994a = eVar;
        this.f51995b = null;
    }

    public static h h(Object obj) {
        if (obj != null && !(obj instanceof h)) {
            if (obj instanceof w) {
                return new h(e.h(obj));
            }
            if (obj instanceof b0) {
                b0 b0Var = (b0) obj;
                if (b0Var.D() == 0) {
                    return new h(t.i(b0Var, false));
                }
            }
            throw new IllegalArgumentException("Invalid KeyAgreeRecipientIdentifier: " + obj.getClass().getName());
        }
        return (h) obj;
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        e eVar = this.f51994a;
        if (eVar != null) {
            return eVar.d();
        }
        return new r1(false, 0, this.f51995b);
    }

    public e i() {
        return this.f51994a;
    }

    public t j() {
        return this.f51995b;
    }

    public h(t tVar) {
        this.f51994a = null;
        this.f51995b = tVar;
    }
}

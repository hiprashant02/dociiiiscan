package km;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.k1;
/* loaded from: classes5.dex */
public class t extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f47949a;

    protected t(org.bouncycastle.asn1.r rVar) {
        this(rVar.u());
    }

    public static t h(Object obj) {
        if (obj instanceof t) {
            return (t) obj;
        }
        if (obj != null) {
            return new t(org.bouncycastle.asn1.r.s(obj));
        }
        return null;
    }

    public static t i(b0 b0Var, boolean z10) {
        return h(org.bouncycastle.asn1.r.t(b0Var, z10));
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        return new k1(j());
    }

    public byte[] j() {
        return oo.a.e(this.f47949a);
    }

    public t(byte[] bArr) {
        this.f47949a = oo.a.e(bArr);
    }
}

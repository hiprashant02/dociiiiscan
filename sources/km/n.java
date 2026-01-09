package km;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.o1;
/* loaded from: classes5.dex */
public class n extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private final m[] f47930a;

    public n(m mVar) {
        this.f47930a = new m[]{mVar};
    }

    public static n h(Object obj) {
        if (obj instanceof n) {
            return (n) obj;
        }
        if (obj != null) {
            return new n(org.bouncycastle.asn1.w.t(obj));
        }
        return null;
    }

    public static n i(b0 b0Var, boolean z10) {
        return new n(org.bouncycastle.asn1.w.u(b0Var, z10));
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        return new o1(this.f47930a);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String d10 = oo.j.d();
        stringBuffer.append("GeneralNames:");
        stringBuffer.append(d10);
        for (int i10 = 0; i10 != this.f47930a.length; i10++) {
            stringBuffer.append("    ");
            stringBuffer.append(this.f47930a[i10]);
            stringBuffer.append(d10);
        }
        return stringBuffer.toString();
    }

    private n(org.bouncycastle.asn1.w wVar) {
        this.f47930a = new m[wVar.size()];
        for (int i10 = 0; i10 != wVar.size(); i10++) {
            this.f47930a[i10] = m.h(wVar.v(i10));
        }
    }
}

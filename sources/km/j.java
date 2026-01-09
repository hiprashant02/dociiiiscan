package km;

import com.ironsource.b9;
import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.r1;
/* loaded from: classes5.dex */
public class j extends ol.d implements ol.b {

    /* renamed from: a  reason: collision with root package name */
    ol.c f47898a;

    /* renamed from: b  reason: collision with root package name */
    int f47899b;

    public j(b0 b0Var) {
        ol.c t10;
        int D = b0Var.D();
        this.f47899b = D;
        if (D == 0) {
            t10 = n.i(b0Var, false);
        } else {
            t10 = org.bouncycastle.asn1.x.t(b0Var, false);
        }
        this.f47898a = t10;
    }

    private void h(StringBuffer stringBuffer, String str, String str2, String str3) {
        stringBuffer.append("    ");
        stringBuffer.append(str2);
        stringBuffer.append(":");
        stringBuffer.append(str);
        stringBuffer.append("    ");
        stringBuffer.append("    ");
        stringBuffer.append(str3);
        stringBuffer.append(str);
    }

    public static j i(Object obj) {
        if (obj != null && !(obj instanceof j)) {
            if (obj instanceof b0) {
                return new j((b0) obj);
            }
            throw new IllegalArgumentException("unknown object in factory: " + obj.getClass().getName());
        }
        return (j) obj;
    }

    public static j j(b0 b0Var, boolean z10) {
        return i(b0.A(b0Var, true));
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        return new r1(false, this.f47899b, this.f47898a);
    }

    public String toString() {
        String obj;
        String str;
        String d10 = oo.j.d();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("DistributionPointName: [");
        stringBuffer.append(d10);
        if (this.f47899b == 0) {
            obj = this.f47898a.toString();
            str = "fullName";
        } else {
            obj = this.f47898a.toString();
            str = "nameRelativeToCRLIssuer";
        }
        h(stringBuffer, d10, str, obj);
        stringBuffer.append(b9.i.f23668e);
        stringBuffer.append(d10);
        return stringBuffer.toString();
    }
}

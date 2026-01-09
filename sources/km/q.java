package km;

import com.ironsource.b9;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import org.bouncycastle.asn1.b0;
/* loaded from: classes5.dex */
public class q extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private j f47938a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f47939b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f47940c;

    /* renamed from: d  reason: collision with root package name */
    private s f47941d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f47942e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f47943f;

    /* renamed from: g  reason: collision with root package name */
    private org.bouncycastle.asn1.w f47944g;

    private q(org.bouncycastle.asn1.w wVar) {
        this.f47944g = wVar;
        for (int i10 = 0; i10 != wVar.size(); i10++) {
            b0 z10 = b0.z(wVar.v(i10));
            int D = z10.D();
            if (D != 0) {
                if (D != 1) {
                    if (D != 2) {
                        if (D != 3) {
                            if (D != 4) {
                                if (D == 5) {
                                    this.f47943f = org.bouncycastle.asn1.d.t(z10, false).v();
                                } else {
                                    throw new IllegalArgumentException("unknown tag in IssuingDistributionPoint");
                                }
                            } else {
                                this.f47942e = org.bouncycastle.asn1.d.t(z10, false).v();
                            }
                        } else {
                            this.f47941d = new s(org.bouncycastle.asn1.c.u(z10, false));
                        }
                    } else {
                        this.f47940c = org.bouncycastle.asn1.d.t(z10, false).v();
                    }
                } else {
                    this.f47939b = org.bouncycastle.asn1.d.t(z10, false).v();
                }
            } else {
                this.f47938a = j.j(z10, true);
            }
        }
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

    private String i(boolean z10) {
        if (z10) {
            return "true";
        }
        return TelemetryEventStrings.Value.FALSE;
    }

    public static q j(Object obj) {
        if (obj instanceof q) {
            return (q) obj;
        }
        if (obj != null) {
            return new q(org.bouncycastle.asn1.w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        return this.f47944g;
    }

    public boolean k() {
        return this.f47942e;
    }

    public String toString() {
        String d10 = oo.j.d();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("IssuingDistributionPoint: [");
        stringBuffer.append(d10);
        j jVar = this.f47938a;
        if (jVar != null) {
            h(stringBuffer, d10, "distributionPoint", jVar.toString());
        }
        boolean z10 = this.f47939b;
        if (z10) {
            h(stringBuffer, d10, "onlyContainsUserCerts", i(z10));
        }
        boolean z11 = this.f47940c;
        if (z11) {
            h(stringBuffer, d10, "onlyContainsCACerts", i(z11));
        }
        s sVar = this.f47941d;
        if (sVar != null) {
            h(stringBuffer, d10, "onlySomeReasons", sVar.toString());
        }
        boolean z12 = this.f47943f;
        if (z12) {
            h(stringBuffer, d10, "onlyContainsAttributeCerts", i(z12));
        }
        boolean z13 = this.f47942e;
        if (z13) {
            h(stringBuffer, d10, "indirectCRL", i(z13));
        }
        stringBuffer.append(b9.i.f23668e);
        stringBuffer.append(d10);
        return stringBuffer.toString();
    }
}

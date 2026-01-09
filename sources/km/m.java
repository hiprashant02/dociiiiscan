package km;

import java.io.IOException;
import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.r1;
/* loaded from: classes5.dex */
public class m extends ol.d implements ol.b {

    /* renamed from: a  reason: collision with root package name */
    private ol.c f47928a;

    /* renamed from: b  reason: collision with root package name */
    private int f47929b;

    public m(int i10, ol.c cVar) {
        this.f47928a = cVar;
        this.f47929b = i10;
    }

    public static m h(Object obj) {
        if (obj != null && !(obj instanceof m)) {
            if (obj instanceof b0) {
                b0 b0Var = (b0) obj;
                int D = b0Var.D();
                switch (D) {
                    case 0:
                    case 3:
                    case 5:
                        return new m(D, org.bouncycastle.asn1.w.u(b0Var, false));
                    case 1:
                    case 2:
                    case 6:
                        return new m(D, org.bouncycastle.asn1.k.t(b0Var, false));
                    case 4:
                        return new m(D, im.c.i(b0Var, true));
                    case 7:
                        return new m(D, org.bouncycastle.asn1.r.t(b0Var, false));
                    case 8:
                        return new m(D, org.bouncycastle.asn1.q.y(b0Var, false));
                    default:
                        throw new IllegalArgumentException("unknown tag: " + D);
                }
            } else if (obj instanceof byte[]) {
                try {
                    return h(org.bouncycastle.asn1.t.o((byte[]) obj));
                } catch (IOException unused) {
                    throw new IllegalArgumentException("unable to parse encoded general name");
                }
            } else {
                throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
            }
        }
        return (m) obj;
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        boolean z10;
        int i10 = this.f47929b;
        if (i10 == 4) {
            z10 = true;
        } else {
            z10 = false;
        }
        return new r1(z10, i10, this.f47928a);
    }

    public String toString() {
        String e10;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f47929b);
        stringBuffer.append(": ");
        int i10 = this.f47929b;
        if (i10 != 1 && i10 != 2) {
            if (i10 != 4) {
                if (i10 != 6) {
                    e10 = this.f47928a.toString();
                }
            } else {
                e10 = im.c.h(this.f47928a).toString();
            }
            stringBuffer.append(e10);
            return stringBuffer.toString();
        }
        e10 = org.bouncycastle.asn1.k.s(this.f47928a).e();
        stringBuffer.append(e10);
        return stringBuffer.toString();
    }

    public m(im.c cVar) {
        this.f47928a = cVar;
        this.f47929b = 4;
    }
}

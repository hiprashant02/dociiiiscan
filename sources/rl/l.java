package rl;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.r1;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x;
/* loaded from: classes5.dex */
public class l extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private x f52006a;

    /* renamed from: b  reason: collision with root package name */
    private x f52007b;

    private l(w wVar) {
        b0 b0Var;
        int size = wVar.size();
        if (size != 0) {
            if (size != 1) {
                if (size == 2) {
                    this.f52006a = x.t((b0) wVar.v(0), false);
                    b0Var = (b0) wVar.v(1);
                } else {
                    throw new IllegalArgumentException("OriginatorInfo too big");
                }
            } else {
                b0Var = (b0) wVar.v(0);
                int D = b0Var.D();
                if (D != 0) {
                    if (D != 1) {
                        throw new IllegalArgumentException("Bad tag in OriginatorInfo: " + b0Var.D());
                    }
                } else {
                    this.f52006a = x.t(b0Var, false);
                    return;
                }
            }
            this.f52007b = x.t(b0Var, false);
        }
    }

    public static l h(Object obj) {
        if (obj instanceof l) {
            return (l) obj;
        }
        if (obj != null) {
            return new l(w.t(obj));
        }
        return null;
    }

    public static l i(b0 b0Var, boolean z10) {
        return h(w.u(b0Var, z10));
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(2);
        x xVar = this.f52006a;
        if (xVar != null) {
            eVar.a(new r1(false, 0, xVar));
        }
        x xVar2 = this.f52007b;
        if (xVar2 != null) {
            eVar.a(new r1(false, 1, xVar2));
        }
        return new o1(eVar);
    }
}

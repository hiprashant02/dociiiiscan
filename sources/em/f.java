package em;

import java.util.Enumeration;
import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.b1;
import org.bouncycastle.asn1.k1;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.r1;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x;
/* loaded from: classes5.dex */
public class f extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private m f42271a;

    /* renamed from: b  reason: collision with root package name */
    private km.a f42272b;

    /* renamed from: c  reason: collision with root package name */
    private r f42273c;

    /* renamed from: d  reason: collision with root package name */
    private x f42274d;

    /* renamed from: e  reason: collision with root package name */
    private org.bouncycastle.asn1.c f42275e;

    public f(km.a aVar, ol.c cVar) {
        this(aVar, cVar, null, null);
    }

    public static f i(Object obj) {
        if (obj instanceof f) {
            return (f) obj;
        }
        if (obj != null) {
            return new f(w.t(obj));
        }
        return null;
    }

    private static int l(m mVar) {
        int z10 = mVar.z();
        if (z10 >= 0 && z10 <= 1) {
            return z10;
        }
        throw new IllegalArgumentException("invalid version for private key info");
    }

    @Override // ol.d, ol.c
    public t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(5);
        eVar.a(this.f42271a);
        eVar.a(this.f42272b);
        eVar.a(this.f42273c);
        x xVar = this.f42274d;
        if (xVar != null) {
            eVar.a(new r1(false, 0, xVar));
        }
        org.bouncycastle.asn1.c cVar = this.f42275e;
        if (cVar != null) {
            eVar.a(new r1(false, 1, cVar));
        }
        return new o1(eVar);
    }

    public x h() {
        return this.f42274d;
    }

    public km.a j() {
        return this.f42272b;
    }

    public org.bouncycastle.asn1.c k() {
        return this.f42275e;
    }

    public ol.c m() {
        return t.o(this.f42273c.u());
    }

    public f(km.a aVar, ol.c cVar, x xVar) {
        this(aVar, cVar, xVar, null);
    }

    public f(km.a aVar, ol.c cVar, x xVar, byte[] bArr) {
        this.f42271a = new m(bArr != null ? oo.b.f49689b : oo.b.f49688a);
        this.f42272b = aVar;
        this.f42273c = new k1(cVar);
        this.f42274d = xVar;
        this.f42275e = bArr == null ? null : new b1(bArr);
    }

    private f(w wVar) {
        Enumeration w10 = wVar.w();
        m s10 = m.s(w10.nextElement());
        this.f42271a = s10;
        int l10 = l(s10);
        this.f42272b = km.a.i(w10.nextElement());
        this.f42273c = r.s(w10.nextElement());
        int i10 = -1;
        while (w10.hasMoreElements()) {
            b0 b0Var = (b0) w10.nextElement();
            int D = b0Var.D();
            if (D <= i10) {
                throw new IllegalArgumentException("invalid optional field in private key info");
            }
            if (D == 0) {
                this.f42274d = x.t(b0Var, false);
            } else if (D != 1) {
                throw new IllegalArgumentException("unknown optional field in private key info");
            } else {
                if (l10 < 1) {
                    throw new IllegalArgumentException("'publicKey' requires version v2(1) or later");
                }
                this.f42275e = b1.z(b0Var, false);
            }
            i10 = D;
        }
    }
}

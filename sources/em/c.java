package em;

import java.util.Enumeration;
import km.u;
import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.r1;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.x;
/* loaded from: classes5.dex */
public class c extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    m f42187a;

    /* renamed from: b  reason: collision with root package name */
    im.c f42188b;

    /* renamed from: c  reason: collision with root package name */
    u f42189c;

    /* renamed from: d  reason: collision with root package name */
    x f42190d;

    private c(w wVar) {
        this.f42187a = new m(0L);
        this.f42190d = null;
        this.f42187a = (m) wVar.v(0);
        this.f42188b = im.c.h(wVar.v(1));
        this.f42189c = u.i(wVar.v(2));
        if (wVar.size() > 3) {
            this.f42190d = x.t((b0) wVar.v(3), false);
        }
        i(this.f42190d);
        if (this.f42188b != null && this.f42187a != null && this.f42189c != null) {
            return;
        }
        throw new IllegalArgumentException("Not all mandatory fields set in CertificationRequestInfo generator.");
    }

    public static c h(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(w.t(obj));
        }
        return null;
    }

    private static void i(x xVar) {
        if (xVar == null) {
            return;
        }
        Enumeration v10 = xVar.v();
        while (v10.hasMoreElements()) {
            a j10 = a.j(v10.nextElement());
            if (j10.h().n(e.f42212g0) && j10.i().size() != 1) {
                throw new IllegalArgumentException("challengePassword attribute must have one value");
            }
        }
    }

    @Override // ol.d, ol.c
    public t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(4);
        eVar.a(this.f42187a);
        eVar.a(this.f42188b);
        eVar.a(this.f42189c);
        x xVar = this.f42190d;
        if (xVar != null) {
            eVar.a(new r1(false, 0, xVar));
        }
        return new o1(eVar);
    }
}

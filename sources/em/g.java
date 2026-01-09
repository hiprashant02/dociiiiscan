package em;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class g extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f42276a;

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f42277b;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f42278c;

    /* renamed from: d  reason: collision with root package name */
    private BigInteger f42279d;

    /* renamed from: e  reason: collision with root package name */
    private BigInteger f42280e;

    /* renamed from: f  reason: collision with root package name */
    private BigInteger f42281f;

    /* renamed from: g  reason: collision with root package name */
    private BigInteger f42282g;

    /* renamed from: h  reason: collision with root package name */
    private BigInteger f42283h;

    /* renamed from: i  reason: collision with root package name */
    private BigInteger f42284i;

    /* renamed from: j  reason: collision with root package name */
    private w f42285j;

    private g(w wVar) {
        this.f42285j = null;
        Enumeration w10 = wVar.w();
        m mVar = (m) w10.nextElement();
        int z10 = mVar.z();
        if (z10 >= 0 && z10 <= 1) {
            this.f42276a = mVar.v();
            this.f42277b = ((m) w10.nextElement()).v();
            this.f42278c = ((m) w10.nextElement()).v();
            this.f42279d = ((m) w10.nextElement()).v();
            this.f42280e = ((m) w10.nextElement()).v();
            this.f42281f = ((m) w10.nextElement()).v();
            this.f42282g = ((m) w10.nextElement()).v();
            this.f42283h = ((m) w10.nextElement()).v();
            this.f42284i = ((m) w10.nextElement()).v();
            if (w10.hasMoreElements()) {
                this.f42285j = (w) w10.nextElement();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("wrong version for RSA private key");
    }

    public static g k(Object obj) {
        if (obj instanceof g) {
            return (g) obj;
        }
        if (obj != null) {
            return new g(w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(10);
        eVar.a(new m(this.f42276a));
        eVar.a(new m(l()));
        eVar.a(new m(p()));
        eVar.a(new m(o()));
        eVar.a(new m(m()));
        eVar.a(new m(n()));
        eVar.a(new m(i()));
        eVar.a(new m(j()));
        eVar.a(new m(h()));
        w wVar = this.f42285j;
        if (wVar != null) {
            eVar.a(wVar);
        }
        return new o1(eVar);
    }

    public BigInteger h() {
        return this.f42284i;
    }

    public BigInteger i() {
        return this.f42282g;
    }

    public BigInteger j() {
        return this.f42283h;
    }

    public BigInteger l() {
        return this.f42277b;
    }

    public BigInteger m() {
        return this.f42280e;
    }

    public BigInteger n() {
        return this.f42281f;
    }

    public BigInteger o() {
        return this.f42279d;
    }

    public BigInteger p() {
        return this.f42278c;
    }
}

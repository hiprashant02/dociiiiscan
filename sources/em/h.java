package em;

import java.math.BigInteger;
import java.util.Enumeration;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class h extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private BigInteger f42286a;

    /* renamed from: b  reason: collision with root package name */
    private BigInteger f42287b;

    public h(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f42286a = bigInteger;
        this.f42287b = bigInteger2;
    }

    public static h h(Object obj) {
        if (obj instanceof h) {
            return (h) obj;
        }
        if (obj != null) {
            return new h(w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(2);
        eVar.a(new m(i()));
        eVar.a(new m(j()));
        return new o1(eVar);
    }

    public BigInteger i() {
        return this.f42286a;
    }

    public BigInteger j() {
        return this.f42287b;
    }

    private h(w wVar) {
        if (wVar.size() == 2) {
            Enumeration w10 = wVar.w();
            this.f42286a = m.s(w10.nextElement()).u();
            this.f42287b = m.s(w10.nextElement()).u();
            return;
        }
        throw new IllegalArgumentException("Bad sequence size: " + wVar.size());
    }
}

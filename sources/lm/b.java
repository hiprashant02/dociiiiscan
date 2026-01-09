package lm;

import java.math.BigInteger;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class b extends ol.d implements g {

    /* renamed from: g  reason: collision with root package name */
    private static final BigInteger f48575g = BigInteger.valueOf(1);

    /* renamed from: a  reason: collision with root package name */
    private e f48576a;

    /* renamed from: b  reason: collision with root package name */
    private gn.c f48577b;

    /* renamed from: c  reason: collision with root package name */
    private c f48578c;

    /* renamed from: d  reason: collision with root package name */
    private BigInteger f48579d;

    /* renamed from: e  reason: collision with root package name */
    private BigInteger f48580e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f48581f;

    private b(w wVar) {
        if ((wVar.v(0) instanceof m) && ((m) wVar.v(0)).w(1)) {
            this.f48579d = ((m) wVar.v(4)).v();
            if (wVar.size() == 6) {
                this.f48580e = ((m) wVar.v(5)).v();
            }
            a aVar = new a(e.i(wVar.v(1)), this.f48579d, this.f48580e, w.t(wVar.v(2)));
            this.f48577b = aVar.h();
            ol.c v10 = wVar.v(3);
            if (v10 instanceof c) {
                this.f48578c = (c) v10;
            } else {
                this.f48578c = new c(this.f48577b, (r) v10);
            }
            this.f48581f = aVar.i();
            return;
        }
        throw new IllegalArgumentException("bad version in X9ECParameters");
    }

    public static b h(Object obj) {
        if (obj instanceof b) {
            return (b) obj;
        }
        if (obj != null) {
            return new b(w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(6);
        eVar.a(new m(f48575g));
        eVar.a(this.f48576a);
        eVar.a(new a(this.f48577b, this.f48581f));
        eVar.a(this.f48578c);
        eVar.a(new m(this.f48579d));
        if (this.f48580e != null) {
            eVar.a(new m(this.f48580e));
        }
        return new o1(eVar);
    }
}

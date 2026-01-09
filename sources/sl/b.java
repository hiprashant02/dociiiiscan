package sl;

import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.e;
import org.bouncycastle.asn1.k1;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.r1;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class b extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f52647a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f52648b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f52649c;

    private b(w wVar) {
        if (wVar.size() == 2) {
            this.f52647a = oo.a.e(r.s(wVar.v(0)).u());
            this.f52649c = oo.a.e(r.s(wVar.v(1)).u());
            this.f52648b = null;
        } else if (wVar.size() == 3) {
            this.f52647a = oo.a.e(r.s(wVar.v(0)).u());
            this.f52648b = oo.a.e(r.t(b0.z(wVar.v(1)), false).u());
            this.f52649c = oo.a.e(r.s(wVar.v(2)).u());
        } else {
            throw new IllegalArgumentException("unknown sequence length: " + wVar.size());
        }
    }

    public static b i(Object obj) {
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
        e eVar = new e(3);
        eVar.a(new k1(this.f52647a));
        if (this.f52648b != null) {
            eVar.a(new r1(false, 0, new k1(this.f52647a)));
        }
        eVar.a(new k1(this.f52649c));
        return new o1(eVar);
    }

    public byte[] h() {
        return oo.a.e(this.f52647a);
    }

    public byte[] j() {
        return oo.a.e(this.f52649c);
    }
}

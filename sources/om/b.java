package om;

import im.c;
import java.math.BigInteger;
import km.k;
import mm.d;
import oo.i;
import org.bouncycastle.asn1.r;
import rl.e;
/* loaded from: classes5.dex */
public class b implements i {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f49680a;

    /* renamed from: b  reason: collision with root package name */
    private c f49681b;

    /* renamed from: c  reason: collision with root package name */
    private BigInteger f49682c;

    public b(c cVar, BigInteger bigInteger, byte[] bArr) {
        this.f49681b = cVar;
        this.f49682c = bigInteger;
        this.f49680a = bArr;
    }

    private boolean a(Object obj, Object obj2) {
        if (obj != null) {
            return obj.equals(obj2);
        }
        if (obj2 == null) {
            return true;
        }
        return false;
    }

    public BigInteger b() {
        return this.f49682c;
    }

    public Object clone() {
        return new b(this.f49681b, this.f49682c, this.f49680a);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (!oo.a.a(this.f49680a, bVar.f49680a) || !a(this.f49682c, bVar.f49682c) || !a(this.f49681b, bVar.f49681b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int p10 = oo.a.p(this.f49680a);
        BigInteger bigInteger = this.f49682c;
        if (bigInteger != null) {
            p10 ^= bigInteger.hashCode();
        }
        c cVar = this.f49681b;
        if (cVar != null) {
            return p10 ^ cVar.hashCode();
        }
        return p10;
    }

    @Override // oo.i
    public boolean n(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (b() != null) {
                e eVar = new e(dVar.e());
                if (!eVar.i().equals(this.f49681b) || !eVar.j().x(this.f49682c)) {
                    return false;
                }
                return true;
            } else if (this.f49680a != null) {
                k a10 = dVar.a(k.f47901e);
                if (a10 == null) {
                    return oo.a.a(this.f49680a, a.a(dVar.b()));
                }
                return oo.a.a(this.f49680a, r.s(a10.l()).u());
            }
        } else if (obj instanceof byte[]) {
            return oo.a.a(this.f49680a, (byte[]) obj);
        }
        return false;
    }
}

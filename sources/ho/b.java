package ho;

import java.security.PublicKey;
import org.bouncycastle.asn1.i1;
import pn.g;
import pn.i;
/* loaded from: classes5.dex */
public class b implements PublicKey {

    /* renamed from: a  reason: collision with root package name */
    private short[][] f44684a;

    /* renamed from: b  reason: collision with root package name */
    private short[][] f44685b;

    /* renamed from: c  reason: collision with root package name */
    private short[] f44686c;

    /* renamed from: d  reason: collision with root package name */
    private int f44687d;

    public b(int i10, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.f44687d = i10;
        this.f44684a = sArr;
        this.f44685b = sArr2;
        this.f44686c = sArr3;
    }

    public short[][] a() {
        return this.f44684a;
    }

    public short[] b() {
        return oo.a.h(this.f44686c);
    }

    public short[][] c() {
        short[][] sArr = new short[this.f44685b.length];
        int i10 = 0;
        while (true) {
            short[][] sArr2 = this.f44685b;
            if (i10 != sArr2.length) {
                sArr[i10] = oo.a.h(sArr2[i10]);
                i10++;
            } else {
                return sArr;
            }
        }
    }

    public int d() {
        return this.f44687d;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f44687d != bVar.d() || !xn.a.j(this.f44684a, bVar.a()) || !xn.a.j(this.f44685b, bVar.c()) || !xn.a.i(this.f44686c, bVar.b())) {
            return false;
        }
        return true;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "Rainbow";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        return ko.a.a(new km.a(g.f50529a, i1.f49764b), new i(this.f44687d, this.f44684a, this.f44685b, this.f44686c));
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return (((((this.f44687d * 37) + oo.a.u(this.f44684a)) * 37) + oo.a.u(this.f44685b)) * 37) + oo.a.t(this.f44686c);
    }

    public b(mo.b bVar) {
        this(bVar.d(), bVar.a(), bVar.c(), bVar.b());
    }
}

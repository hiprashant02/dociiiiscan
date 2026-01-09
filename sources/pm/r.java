package pm;

import java.math.BigInteger;
/* loaded from: classes5.dex */
public class r extends z {

    /* renamed from: b  reason: collision with root package name */
    private om.b f50484b;

    public r(im.c cVar, BigInteger bigInteger) {
        this(cVar, bigInteger, null);
    }

    public Object clone() {
        return new r(this.f50484b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof r)) {
            return false;
        }
        return this.f50484b.equals(((r) obj).f50484b);
    }

    public int hashCode() {
        return this.f50484b.hashCode();
    }

    @Override // oo.i
    public boolean n(Object obj) {
        if (obj instanceof s) {
            return ((s) obj).c().equals(this);
        }
        return this.f50484b.n(obj);
    }

    public r(im.c cVar, BigInteger bigInteger, byte[] bArr) {
        this(new om.b(cVar, bigInteger, bArr));
    }

    private r(om.b bVar) {
        super(0);
        this.f50484b = bVar;
    }

    public r(byte[] bArr) {
        this(null, null, bArr);
    }
}

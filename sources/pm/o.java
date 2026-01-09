package pm;

import java.math.BigInteger;
/* loaded from: classes5.dex */
public class o extends z {

    /* renamed from: b  reason: collision with root package name */
    private om.b f50481b;

    public o(im.c cVar, BigInteger bigInteger) {
        this(cVar, bigInteger, null);
    }

    public Object clone() {
        return new o(this.f50481b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof o)) {
            return false;
        }
        return this.f50481b.equals(((o) obj).f50481b);
    }

    public int hashCode() {
        return this.f50481b.hashCode();
    }

    @Override // oo.i
    public boolean n(Object obj) {
        if (obj instanceof p) {
            return ((p) obj).c().equals(this);
        }
        return this.f50481b.n(obj);
    }

    public o(im.c cVar, BigInteger bigInteger, byte[] bArr) {
        this(new om.b(cVar, bigInteger, bArr));
    }

    private o(om.b bVar) {
        super(2);
        this.f50481b = bVar;
    }

    public o(byte[] bArr) {
        this(null, null, bArr);
    }
}

package on;

import org.bouncycastle.asn1.t;
import org.bouncycastle.pkcs.PKCSIOException;
/* loaded from: classes5.dex */
public class a {

    /* renamed from: b  reason: collision with root package name */
    private static em.a[] f49683b = new em.a[0];

    /* renamed from: a  reason: collision with root package name */
    private em.b f49684a;

    public a(em.b bVar) {
        if (bVar == null) {
            throw new NullPointerException("certificationRequest cannot be null");
        }
        this.f49684a = bVar;
    }

    private static em.b a(byte[] bArr) {
        try {
            em.b h10 = em.b.h(t.o(bArr));
            if (h10 != null) {
                return h10;
            }
            throw new PKCSIOException("empty data passed to constructor");
        } catch (ClassCastException e10) {
            throw new PKCSIOException("malformed data: " + e10.getMessage(), e10);
        } catch (IllegalArgumentException e11) {
            throw new PKCSIOException("malformed data: " + e11.getMessage(), e11);
        }
    }

    public em.b b() {
        return this.f49684a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        return b().equals(((a) obj).b());
    }

    public int hashCode() {
        return b().hashCode();
    }

    public a(byte[] bArr) {
        this(a(bArr));
    }
}

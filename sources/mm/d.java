package mm;

import java.io.Serializable;
import km.g;
import km.k;
import km.l;
import km.u;
import org.bouncycastle.asn1.q;
import org.bouncycastle.cert.CertIOException;
/* loaded from: classes5.dex */
public class d implements oo.c, Serializable {

    /* renamed from: a  reason: collision with root package name */
    private transient g f48959a;

    /* renamed from: b  reason: collision with root package name */
    private transient l f48960b;

    public d(g gVar) {
        c(gVar);
    }

    private void c(g gVar) {
        this.f48959a = gVar;
        this.f48960b = gVar.l().h();
    }

    private static g d(byte[] bArr) {
        try {
            return g.h(a.a(bArr));
        } catch (ClassCastException e10) {
            throw new CertIOException("malformed data: " + e10.getMessage(), e10);
        } catch (IllegalArgumentException e11) {
            throw new CertIOException("malformed data: " + e11.getMessage(), e11);
        }
    }

    public k a(q qVar) {
        l lVar = this.f48960b;
        if (lVar != null) {
            return lVar.h(qVar);
        }
        return null;
    }

    public u b() {
        return this.f48959a.k();
    }

    public g e() {
        return this.f48959a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        return this.f48959a.equals(((d) obj).f48959a);
    }

    @Override // oo.c
    public byte[] getEncoded() {
        return this.f48959a.getEncoded();
    }

    public int hashCode() {
        return this.f48959a.hashCode();
    }

    public d(byte[] bArr) {
        this(d(bArr));
    }
}

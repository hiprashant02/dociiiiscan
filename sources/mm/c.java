package mm;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import km.h;
import km.k;
import km.l;
import km.m;
import km.n;
import km.q;
import org.bouncycastle.asn1.t;
import org.bouncycastle.cert.CertIOException;
/* loaded from: classes5.dex */
public class c implements oo.c, Serializable {

    /* renamed from: a  reason: collision with root package name */
    private transient h f48955a;

    /* renamed from: b  reason: collision with root package name */
    private transient boolean f48956b;

    /* renamed from: c  reason: collision with root package name */
    private transient l f48957c;

    /* renamed from: d  reason: collision with root package name */
    private transient n f48958d;

    public c(h hVar) {
        a(hVar);
    }

    private void a(h hVar) {
        this.f48955a = hVar;
        l h10 = hVar.j().h();
        this.f48957c = h10;
        this.f48956b = b(h10);
        this.f48958d = new n(new m(hVar.i()));
    }

    private static boolean b(l lVar) {
        k h10;
        if (lVar == null || (h10 = lVar.h(k.f47912p)) == null || !q.j(h10.l()).k()) {
            return false;
        }
        return true;
    }

    private static h c(InputStream inputStream) {
        try {
            t t10 = new org.bouncycastle.asn1.l(inputStream, true).t();
            if (t10 != null) {
                return h.h(t10);
            }
            throw new IOException("no content found");
        } catch (ClassCastException e10) {
            throw new CertIOException("malformed data: " + e10.getMessage(), e10);
        } catch (IllegalArgumentException e11) {
            throw new CertIOException("malformed data: " + e11.getMessage(), e11);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        return this.f48955a.equals(((c) obj).f48955a);
    }

    @Override // oo.c
    public byte[] getEncoded() {
        return this.f48955a.getEncoded();
    }

    public int hashCode() {
        return this.f48955a.hashCode();
    }

    public c(byte[] bArr) {
        this(c(new ByteArrayInputStream(bArr)));
    }
}

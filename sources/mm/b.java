package mm;

import java.io.Serializable;
import km.e;
import km.l;
import org.bouncycastle.cert.CertIOException;
/* loaded from: classes5.dex */
public class b implements oo.c, Serializable {

    /* renamed from: c  reason: collision with root package name */
    private static km.d[] f48952c = new km.d[0];

    /* renamed from: a  reason: collision with root package name */
    private transient e f48953a;

    /* renamed from: b  reason: collision with root package name */
    private transient l f48954b;

    public b(e eVar) {
        a(eVar);
    }

    private void a(e eVar) {
        this.f48953a = eVar;
        this.f48954b = eVar.h().h();
    }

    private static e b(byte[] bArr) {
        try {
            return e.i(a.a(bArr));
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
        if (!(obj instanceof b)) {
            return false;
        }
        return this.f48953a.equals(((b) obj).f48953a);
    }

    @Override // oo.c
    public byte[] getEncoded() {
        return this.f48953a.getEncoded();
    }

    public int hashCode() {
        return this.f48953a.hashCode();
    }

    public b(byte[] bArr) {
        this(b(bArr));
    }
}

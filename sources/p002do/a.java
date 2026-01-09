package p002do;

import bo.b;
import em.f;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import org.bouncycastle.asn1.x;
import sn.g;
/* renamed from: do.a  reason: invalid package */
/* loaded from: classes5.dex */
public class a implements PrivateKey, Key {

    /* renamed from: a  reason: collision with root package name */
    private transient g f41539a;

    /* renamed from: b  reason: collision with root package name */
    private transient x f41540b;

    public a(f fVar) {
        a(fVar);
    }

    private void a(f fVar) {
        this.f41540b = fVar.h();
        this.f41539a = (g) bo.a.b(fVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            try {
                return oo.a.a(this.f41539a.getEncoded(), ((a) obj).f41539a.getEncoded());
            } catch (IOException unused) {
                throw new IllegalStateException("unable to perform equals");
            }
        }
        return false;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "LMS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return b.a(this.f41539a, this.f41540b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        try {
            return oo.a.p(this.f41539a.getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("unable to calculate hashCode");
        }
    }
}

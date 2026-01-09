package jo;

import ao.f;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import org.bouncycastle.asn1.x;
/* loaded from: classes5.dex */
public class a implements PrivateKey, Key {

    /* renamed from: a  reason: collision with root package name */
    private transient f f47301a;

    /* renamed from: b  reason: collision with root package name */
    private transient x f47302b;

    public a(em.f fVar) {
        a(fVar);
    }

    private void a(em.f fVar) {
        this.f47302b = fVar.h();
        this.f47301a = (f) bo.a.b(fVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            return oo.a.a(this.f47301a.getEncoded(), ((a) obj).f47301a.getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "SPHINCS+";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return bo.b.a(this.f47301a, this.f47302b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return oo.a.p(this.f47301a.getEncoded());
    }
}

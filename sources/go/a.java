package go;

import em.f;
import java.io.IOException;
import java.security.PrivateKey;
import org.bouncycastle.asn1.x;
/* loaded from: classes5.dex */
public class a implements PrivateKey {

    /* renamed from: a  reason: collision with root package name */
    private transient vn.a f44068a;

    /* renamed from: b  reason: collision with root package name */
    private transient x f44069b;

    public a(f fVar) {
        a(fVar);
    }

    private void a(f fVar) {
        this.f44069b = fVar.h();
        this.f44068a = (vn.a) bo.a.b(fVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f44068a.b() == aVar.f44068a.b() && oo.a.a(this.f44068a.a(), aVar.f44068a.a())) {
            return true;
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return vn.c.a(this.f44068a.b());
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return bo.b.a(this.f44068a, this.f44069b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return this.f44068a.b() + (oo.a.p(this.f44068a.a()) * 37);
    }
}

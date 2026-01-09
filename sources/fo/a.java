package fo;

import em.f;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import org.bouncycastle.asn1.x;
/* loaded from: classes5.dex */
public class a implements Key, PrivateKey {

    /* renamed from: a  reason: collision with root package name */
    private transient un.a f42662a;

    /* renamed from: b  reason: collision with root package name */
    private transient x f42663b;

    public a(f fVar) {
        a(fVar);
    }

    private void a(f fVar) {
        this.f42663b = fVar.h();
        this.f42662a = (un.a) bo.a.b(fVar);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        return oo.a.d(this.f42662a.a(), ((a) obj).f42662a.a());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "NH";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return bo.b.a(this.f42662a, this.f42663b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return oo.a.t(this.f42662a.a());
    }
}

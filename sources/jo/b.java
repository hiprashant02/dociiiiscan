package jo;

import ao.g;
import bo.d;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import km.u;
/* loaded from: classes5.dex */
public class b implements PublicKey, Key {

    /* renamed from: a  reason: collision with root package name */
    private transient g f47303a;

    public b(u uVar) {
        a(uVar);
    }

    private void a(u uVar) {
        this.f47303a = (g) bo.c.a(uVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            return oo.a.a(this.f47303a.getEncoded(), ((b) obj).f47303a.getEncoded());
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
            return d.a(this.f47303a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return oo.a.p(this.f47303a.getEncoded());
    }
}

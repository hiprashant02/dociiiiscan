package go;

import bo.d;
import java.io.IOException;
import java.security.PublicKey;
import km.u;
/* loaded from: classes5.dex */
public class b implements PublicKey {

    /* renamed from: a  reason: collision with root package name */
    private transient vn.b f44070a;

    public b(u uVar) {
        a(uVar);
    }

    private void a(u uVar) {
        this.f44070a = (vn.b) bo.c.a(uVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f44070a.b() == bVar.f44070a.b() && oo.a.a(this.f44070a.a(), bVar.f44070a.a())) {
            return true;
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return vn.c.a(this.f44070a.b());
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return d.a(this.f44070a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return this.f44070a.b() + (oo.a.p(this.f44070a.a()) * 37);
    }
}

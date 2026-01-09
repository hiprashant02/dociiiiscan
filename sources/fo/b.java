package fo;

import bo.d;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import km.u;
/* loaded from: classes5.dex */
public class b implements Key, PublicKey {

    /* renamed from: a  reason: collision with root package name */
    private transient un.b f42664a;

    public b(u uVar) {
        a(uVar);
    }

    private void a(u uVar) {
        this.f42664a = (un.b) bo.c.a(uVar);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof b)) {
            return oo.a.a(this.f42664a.a(), ((b) obj).f42664a.a());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "NH";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return d.a(this.f42664a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return oo.a.p(this.f42664a.a());
    }
}

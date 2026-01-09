package lo;

import co.t;
import java.io.IOException;
import java.security.PublicKey;
import km.u;
import org.bouncycastle.asn1.q;
/* loaded from: classes5.dex */
public class b implements PublicKey {

    /* renamed from: a  reason: collision with root package name */
    private transient q f48632a;

    /* renamed from: b  reason: collision with root package name */
    private transient t f48633b;

    public b(u uVar) {
        a(uVar);
    }

    private void a(u uVar) {
        t tVar = (t) bo.c.a(uVar);
        this.f48633b = tVar;
        this.f48632a = e.a(tVar.a());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f48632a.n(bVar.f48632a) && oo.a.a(this.f48633b.e(), bVar.f48633b.e())) {
            return true;
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSSMT";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return bo.d.a(this.f48633b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return this.f48632a.hashCode() + (oo.a.p(this.f48633b.e()) * 37);
    }
}

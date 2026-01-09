package lo;

import co.s;
import java.io.IOException;
import java.security.PrivateKey;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.x;
import pn.l;
/* loaded from: classes5.dex */
public class a implements PrivateKey {

    /* renamed from: a  reason: collision with root package name */
    private transient q f48629a;

    /* renamed from: b  reason: collision with root package name */
    private transient s f48630b;

    /* renamed from: c  reason: collision with root package name */
    private transient x f48631c;

    public a(em.f fVar) {
        a(fVar);
    }

    private void a(em.f fVar) {
        this.f48631c = fVar.h();
        this.f48629a = l.i(fVar.j().k()).k().h();
        this.f48630b = (s) bo.a.b(fVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f48629a.n(aVar.f48629a) && oo.a.a(this.f48630b.c(), aVar.f48630b.c())) {
            return true;
        }
        return false;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "XMSSMT";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return bo.b.a(this.f48630b, this.f48631c).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return this.f48629a.hashCode() + (oo.a.p(this.f48630b.c()) * 37);
    }
}

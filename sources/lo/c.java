package lo;

import co.y;
import java.io.IOException;
import java.security.PrivateKey;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.x;
import pn.k;
/* loaded from: classes5.dex */
public class c implements PrivateKey {

    /* renamed from: a  reason: collision with root package name */
    private transient y f48634a;

    /* renamed from: b  reason: collision with root package name */
    private transient q f48635b;

    /* renamed from: c  reason: collision with root package name */
    private transient x f48636c;

    public c(em.f fVar) {
        a(fVar);
    }

    private void a(em.f fVar) {
        this.f48636c = fVar.h();
        this.f48635b = k.i(fVar.j().k()).j().h();
        this.f48634a = (y) bo.a.b(fVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f48635b.n(cVar.f48635b) && oo.a.a(this.f48634a.c(), cVar.f48634a.c())) {
            return true;
        }
        return false;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "XMSS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return bo.b.a(this.f48634a, this.f48636c).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return this.f48635b.hashCode() + (oo.a.p(this.f48634a.c()) * 37);
    }
}

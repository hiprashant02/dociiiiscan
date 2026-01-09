package lo;

import co.z;
import java.io.IOException;
import java.security.PublicKey;
import km.u;
import org.bouncycastle.asn1.q;
/* loaded from: classes5.dex */
public class d implements PublicKey {

    /* renamed from: a  reason: collision with root package name */
    private transient z f48637a;

    /* renamed from: b  reason: collision with root package name */
    private transient q f48638b;

    public d(u uVar) {
        a(uVar);
    }

    private void a(u uVar) {
        z zVar = (z) bo.c.a(uVar);
        this.f48637a = zVar;
        this.f48638b = e.a(zVar.a());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            try {
                if (this.f48638b.n(dVar.f48638b)) {
                    if (oo.a.a(this.f48637a.getEncoded(), dVar.f48637a.getEncoded())) {
                        return true;
                    }
                }
                return false;
            } catch (IOException unused) {
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return bo.d.a(this.f48637a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        try {
            return this.f48638b.hashCode() + (oo.a.p(this.f48637a.getEncoded()) * 37);
        } catch (IOException unused) {
            return this.f48638b.hashCode();
        }
    }
}

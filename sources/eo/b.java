package eo;

import java.io.IOException;
import java.security.PublicKey;
import km.u;
/* loaded from: classes5.dex */
public class b implements org.bouncycastle.crypto.c, PublicKey {

    /* renamed from: a  reason: collision with root package name */
    private transient tn.c f42312a;

    public b(tn.c cVar) {
        this.f42312a = cVar;
    }

    public no.a a() {
        return this.f42312a.b();
    }

    public int b() {
        return this.f42312a.c();
    }

    public int c() {
        return this.f42312a.d();
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f42312a.c() != bVar.b() || this.f42312a.d() != bVar.c() || !this.f42312a.b().equals(bVar.a())) {
            return false;
        }
        return true;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "McEliece-CCA2";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new u(new km.a(pn.g.f50542n), new pn.d(this.f42312a.c(), this.f42312a.d(), this.f42312a.b(), dn.e.a(this.f42312a.a()))).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return ((this.f42312a.c() + (this.f42312a.d() * 37)) * 37) + this.f42312a.b().hashCode();
    }

    public String toString() {
        return (("McEliecePublicKey:\n length of the code         : " + this.f42312a.c() + "\n") + " error correction capability: " + this.f42312a.d() + "\n") + " generator matrix           : " + this.f42312a.b().toString();
    }
}

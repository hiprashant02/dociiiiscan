package eo;

import java.io.IOException;
import java.security.PublicKey;
import km.u;
/* loaded from: classes5.dex */
public class d implements PublicKey {

    /* renamed from: a  reason: collision with root package name */
    private tn.g f42314a;

    public d(tn.g gVar) {
        this.f42314a = gVar;
    }

    public no.a a() {
        return this.f42314a.a();
    }

    public int b() {
        return this.f42314a.b();
    }

    public int c() {
        return this.f42314a.c();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f42314a.b() != dVar.b() || this.f42314a.c() != dVar.c() || !this.f42314a.a().equals(dVar.a())) {
            return false;
        }
        return true;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "McEliece";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new u(new km.a(pn.g.f50541m), new pn.f(this.f42314a.b(), this.f42314a.c(), this.f42314a.a())).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return ((this.f42314a.b() + (this.f42314a.c() * 37)) * 37) + this.f42314a.a().hashCode();
    }

    public String toString() {
        return (("McEliecePublicKey:\n length of the code         : " + this.f42314a.b() + "\n") + " error correction capability: " + this.f42314a.c() + "\n") + " generator matrix           : " + this.f42314a.a();
    }
}

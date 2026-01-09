package eo;

import java.io.IOException;
import java.security.PrivateKey;
import no.h;
import no.i;
/* loaded from: classes5.dex */
public class a implements PrivateKey {

    /* renamed from: a  reason: collision with root package name */
    private transient tn.b f42311a;

    public a(tn.b bVar) {
        this.f42311a = bVar;
    }

    public no.b a() {
        return this.f42311a.b();
    }

    public i b() {
        return this.f42311a.c();
    }

    public no.a c() {
        return this.f42311a.d();
    }

    public int d() {
        return this.f42311a.e();
    }

    public int e() {
        return this.f42311a.f();
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (e() != aVar.e() || d() != aVar.d() || !a().equals(aVar.a()) || !b().equals(aVar.b()) || !f().equals(aVar.f()) || !c().equals(aVar.c())) {
            return false;
        }
        return true;
    }

    public h f() {
        return this.f42311a.g();
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "McEliece-CCA2";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new em.f(new km.a(pn.g.f50542n), new pn.c(e(), d(), a(), b(), f(), dn.e.a(this.f42311a.a()))).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return (((((((((this.f42311a.e() * 37) + this.f42311a.f()) * 37) + this.f42311a.b().hashCode()) * 37) + this.f42311a.c().hashCode()) * 37) + this.f42311a.g().hashCode()) * 37) + this.f42311a.d().hashCode();
    }
}

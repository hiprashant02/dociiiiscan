package eo;

import java.io.IOException;
import java.security.PrivateKey;
import no.h;
import no.i;
/* loaded from: classes5.dex */
public class c implements org.bouncycastle.crypto.c, PrivateKey {

    /* renamed from: a  reason: collision with root package name */
    private tn.f f42313a;

    public c(tn.f fVar) {
        this.f42313a = fVar;
    }

    public no.b a() {
        return this.f42313a.a();
    }

    public i b() {
        return this.f42313a.b();
    }

    public int c() {
        return this.f42313a.c();
    }

    public int d() {
        return this.f42313a.d();
    }

    public h e() {
        return this.f42313a.e();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (d() != cVar.d() || c() != cVar.c() || !a().equals(cVar.a()) || !b().equals(cVar.b()) || !g().equals(cVar.g()) || !e().equals(cVar.e()) || !f().equals(cVar.f())) {
            return false;
        }
        return true;
    }

    public h f() {
        return this.f42313a.f();
    }

    public no.a g() {
        return this.f42313a.g();
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "McEliece";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new em.f(new km.a(pn.g.f50541m), new pn.e(this.f42313a.d(), this.f42313a.c(), this.f42313a.a(), this.f42313a.b(), this.f42313a.e(), this.f42313a.f(), this.f42313a.g())).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return (((((((((((this.f42313a.c() * 37) + this.f42313a.d()) * 37) + this.f42313a.a().hashCode()) * 37) + this.f42313a.b().hashCode()) * 37) + this.f42313a.e().hashCode()) * 37) + this.f42313a.f().hashCode()) * 37) + this.f42313a.g().hashCode();
    }
}

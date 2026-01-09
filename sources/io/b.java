package io;

import bo.d;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import km.u;
import org.bouncycastle.asn1.q;
import pn.g;
import pn.j;
/* loaded from: classes5.dex */
public class b implements PublicKey, Key {

    /* renamed from: a  reason: collision with root package name */
    private transient q f45198a;

    /* renamed from: b  reason: collision with root package name */
    private transient zn.c f45199b;

    public b(u uVar) {
        a(uVar);
    }

    private void a(u uVar) {
        this.f45198a = j.h(uVar.h().k()).i().h();
        this.f45199b = (zn.c) bo.c.a(uVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f45198a.n(bVar.f45198a) && oo.a.a(this.f45199b.b(), bVar.f45199b.b())) {
            return true;
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "SPHINCS-256";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        u uVar;
        try {
            if (this.f45199b.a() != null) {
                uVar = d.a(this.f45199b);
            } else {
                uVar = new u(new km.a(g.f50546r, new j(new km.a(this.f45198a))), this.f45199b.b());
            }
            return uVar.getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return this.f45198a.hashCode() + (oo.a.p(this.f45199b.b()) * 37);
    }
}

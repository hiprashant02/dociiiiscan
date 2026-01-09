package io;

import em.f;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import org.bouncycastle.asn1.k1;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.x;
import pn.g;
import pn.j;
/* loaded from: classes5.dex */
public class a implements PrivateKey, Key {

    /* renamed from: a  reason: collision with root package name */
    private transient q f45195a;

    /* renamed from: b  reason: collision with root package name */
    private transient zn.b f45196b;

    /* renamed from: c  reason: collision with root package name */
    private transient x f45197c;

    public a(f fVar) {
        a(fVar);
    }

    private void a(f fVar) {
        this.f45197c = fVar.h();
        this.f45195a = j.h(fVar.j().k()).i().h();
        this.f45196b = (zn.b) bo.a.b(fVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f45195a.n(aVar.f45195a) && oo.a.a(this.f45196b.b(), aVar.f45196b.b())) {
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
        f fVar;
        try {
            if (this.f45196b.a() != null) {
                fVar = bo.b.a(this.f45196b, this.f45197c);
            } else {
                fVar = new f(new km.a(g.f50546r, new j(new km.a(this.f45195a))), new k1(this.f45196b.b()), this.f45197c);
            }
            return fVar.getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return this.f45195a.hashCode() + (oo.a.p(this.f45196b.b()) * 37);
    }
}

package p002do;

import bo.c;
import bo.d;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import km.u;
import oo.a;
import sn.g;
/* renamed from: do.b  reason: invalid package */
/* loaded from: classes5.dex */
public class b implements PublicKey, Key {

    /* renamed from: a  reason: collision with root package name */
    private transient g f41541a;

    public b(u uVar) {
        a(uVar);
    }

    private void a(u uVar) {
        this.f41541a = (g) c.a(uVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            try {
                return a.a(this.f41541a.getEncoded(), ((b) obj).f41541a.getEncoded());
            } catch (IOException unused) {
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "LMS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return d.a(this.f41541a).getEncoded();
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
            return a.p(this.f41541a.getEncoded());
        } catch (IOException unused) {
            return -1;
        }
    }
}

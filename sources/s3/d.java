package s3;

import java.security.MessageDigest;
import t3.k;
/* compiled from: ObjectKey.java */
/* loaded from: classes.dex */
public final class d implements b3.b {

    /* renamed from: b  reason: collision with root package name */
    private final Object f52201b;

    public d(Object obj) {
        this.f52201b = k.d(obj);
    }

    @Override // b3.b
    public void b(MessageDigest messageDigest) {
        messageDigest.update(this.f52201b.toString().getBytes(b3.b.f7545a));
    }

    @Override // b3.b
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f52201b.equals(((d) obj).f52201b);
        }
        return false;
    }

    @Override // b3.b
    public int hashCode() {
        return this.f52201b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f52201b + '}';
    }
}

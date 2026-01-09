package b3;

import java.security.MessageDigest;
/* compiled from: Options.java */
/* loaded from: classes.dex */
public final class d implements b {

    /* renamed from: b  reason: collision with root package name */
    private final androidx.collection.a<c<?>, Object> f7551b = new t3.b();

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void g(c<T> cVar, Object obj, MessageDigest messageDigest) {
        cVar.g(obj, messageDigest);
    }

    @Override // b3.b
    public void b(MessageDigest messageDigest) {
        for (int i10 = 0; i10 < this.f7551b.size(); i10++) {
            g(this.f7551b.j(i10), this.f7551b.n(i10), messageDigest);
        }
    }

    public <T> T c(c<T> cVar) {
        if (this.f7551b.containsKey(cVar)) {
            return (T) this.f7551b.get(cVar);
        }
        return cVar.c();
    }

    public void d(d dVar) {
        this.f7551b.k(dVar.f7551b);
    }

    public d e(c<?> cVar) {
        this.f7551b.remove(cVar);
        return this;
    }

    @Override // b3.b
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f7551b.equals(((d) obj).f7551b);
        }
        return false;
    }

    public <T> d f(c<T> cVar, T t10) {
        this.f7551b.put(cVar, t10);
        return this;
    }

    @Override // b3.b
    public int hashCode() {
        return this.f7551b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f7551b + '}';
    }
}

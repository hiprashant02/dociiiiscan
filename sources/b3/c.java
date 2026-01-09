package b3;

import java.security.MessageDigest;
import t3.k;
/* compiled from: Option.java */
/* loaded from: classes.dex */
public final class c<T> {

    /* renamed from: e  reason: collision with root package name */
    private static final b<Object> f7546e = new a();

    /* renamed from: a  reason: collision with root package name */
    private final T f7547a;

    /* renamed from: b  reason: collision with root package name */
    private final b<T> f7548b;

    /* renamed from: c  reason: collision with root package name */
    private final String f7549c;

    /* renamed from: d  reason: collision with root package name */
    private volatile byte[] f7550d;

    /* compiled from: Option.java */
    /* loaded from: classes.dex */
    public interface b<T> {
        void a(byte[] bArr, T t10, MessageDigest messageDigest);
    }

    private c(String str, T t10, b<T> bVar) {
        this.f7549c = k.b(str);
        this.f7547a = t10;
        this.f7548b = (b) k.d(bVar);
    }

    public static <T> c<T> a(String str, T t10, b<T> bVar) {
        return new c<>(str, t10, bVar);
    }

    private static <T> b<T> b() {
        return (b<T>) f7546e;
    }

    private byte[] d() {
        if (this.f7550d == null) {
            this.f7550d = this.f7549c.getBytes(b3.b.f7545a);
        }
        return this.f7550d;
    }

    public static <T> c<T> e(String str) {
        return new c<>(str, null, b());
    }

    public static <T> c<T> f(String str, T t10) {
        return new c<>(str, t10, b());
    }

    public T c() {
        return this.f7547a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            return this.f7549c.equals(((c) obj).f7549c);
        }
        return false;
    }

    public void g(T t10, MessageDigest messageDigest) {
        this.f7548b.a(d(), t10, messageDigest);
    }

    public int hashCode() {
        return this.f7549c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f7549c + "'}";
    }

    /* compiled from: Option.java */
    /* loaded from: classes.dex */
    class a implements b<Object> {
        a() {
        }

        @Override // b3.c.b
        public void a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }
}

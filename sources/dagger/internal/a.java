package dagger.internal;
/* compiled from: DoubleCheck.java */
/* loaded from: classes5.dex */
public final class a<T> implements vj.a<T> {

    /* renamed from: c  reason: collision with root package name */
    private static final Object f41422c = new Object();

    /* renamed from: a  reason: collision with root package name */
    private volatile vj.a<T> f41423a;

    /* renamed from: b  reason: collision with root package name */
    private volatile Object f41424b = f41422c;

    private a(vj.a<T> aVar) {
        this.f41423a = aVar;
    }

    public static <P extends vj.a<T>, T> vj.a<T> a(P p10) {
        d.b(p10);
        if (p10 instanceof a) {
            return p10;
        }
        return new a(p10);
    }

    private static Object b(Object obj, Object obj2) {
        boolean z10;
        if (obj != f41422c) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && obj != obj2) {
            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
        }
        return obj2;
    }

    @Override // vj.a
    public T get() {
        T t10 = (T) this.f41424b;
        Object obj = f41422c;
        if (t10 == obj) {
            synchronized (this) {
                t10 = this.f41424b;
                if (t10 == obj) {
                    t10 = this.f41423a.get();
                    this.f41424b = b(this.f41424b, t10);
                    this.f41423a = null;
                }
            }
        }
        return t10;
    }
}

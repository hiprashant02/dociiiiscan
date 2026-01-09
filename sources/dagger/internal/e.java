package dagger.internal;
/* compiled from: SingleCheck.java */
/* loaded from: classes5.dex */
public final class e<T> implements vj.a<T> {

    /* renamed from: c  reason: collision with root package name */
    private static final Object f41427c = new Object();

    /* renamed from: a  reason: collision with root package name */
    private volatile vj.a<T> f41428a;

    /* renamed from: b  reason: collision with root package name */
    private volatile Object f41429b = f41427c;

    private e(vj.a<T> aVar) {
        this.f41428a = aVar;
    }

    public static <P extends vj.a<T>, T> vj.a<T> a(P p10) {
        if (!(p10 instanceof e) && !(p10 instanceof a)) {
            return new e((vj.a) d.b(p10));
        }
        return p10;
    }

    @Override // vj.a
    public T get() {
        T t10 = (T) this.f41429b;
        if (t10 == f41427c) {
            vj.a<T> aVar = this.f41428a;
            if (aVar == null) {
                return (T) this.f41429b;
            }
            T t11 = aVar.get();
            this.f41429b = t11;
            this.f41428a = null;
            return t11;
        }
        return t10;
    }
}

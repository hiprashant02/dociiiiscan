package aj;

import dp.x;
/* compiled from: RetrofitZendeskCallbackAdapter.java */
/* loaded from: classes5.dex */
public class d<E, F> implements dp.d<E> {

    /* renamed from: c  reason: collision with root package name */
    protected static final b f522c = new a();

    /* renamed from: a  reason: collision with root package name */
    private final f<F> f523a;

    /* renamed from: b  reason: collision with root package name */
    private final b<E, F> f524b;

    /* compiled from: RetrofitZendeskCallbackAdapter.java */
    /* loaded from: classes5.dex */
    public interface b<E, F> {
        F extract(E e10);
    }

    public d(f<F> fVar, b<E, F> bVar) {
        this.f523a = fVar;
        this.f524b = bVar;
    }

    @Override // dp.d
    public void a(dp.b<E> bVar, x<E> xVar) {
        if (this.f523a != null) {
            if (xVar.e()) {
                this.f523a.onSuccess(this.f524b.extract(xVar.a()));
            } else {
                this.f523a.onError(c.e(xVar));
            }
        }
    }

    @Override // dp.d
    public void b(dp.b<E> bVar, Throwable th2) {
        f<F> fVar = this.f523a;
        if (fVar != null) {
            fVar.onError(c.f(th2));
        }
    }

    public d(f<F> fVar) {
        this(fVar, f522c);
    }

    /* compiled from: RetrofitZendeskCallbackAdapter.java */
    /* loaded from: classes5.dex */
    static final class a<E> implements b<E, E> {
        a() {
        }

        @Override // aj.d.b
        public E extract(E e10) {
            return e10;
        }
    }
}

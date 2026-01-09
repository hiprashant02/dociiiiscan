package hc;
/* compiled from: Lazy.java */
/* loaded from: classes2.dex */
public class t<T> implements ad.b<T> {

    /* renamed from: c  reason: collision with root package name */
    private static final Object f44461c = new Object();

    /* renamed from: a  reason: collision with root package name */
    private volatile Object f44462a = f44461c;

    /* renamed from: b  reason: collision with root package name */
    private volatile ad.b<T> f44463b;

    public t(ad.b<T> bVar) {
        this.f44463b = bVar;
    }

    @Override // ad.b
    public T get() {
        T t10 = (T) this.f44462a;
        Object obj = f44461c;
        if (t10 == obj) {
            synchronized (this) {
                t10 = this.f44462a;
                if (t10 == obj) {
                    t10 = this.f44463b.get();
                    this.f44462a = t10;
                    this.f44463b = null;
                }
            }
        }
        return t10;
    }
}

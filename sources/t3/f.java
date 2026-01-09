package t3;
/* compiled from: GlideSuppliers.java */
/* loaded from: classes.dex */
public final class f {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: GlideSuppliers.java */
    /* loaded from: classes.dex */
    class a<T> implements b<T> {

        /* renamed from: a  reason: collision with root package name */
        private volatile T f52813a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b f52814b;

        a(b bVar) {
            this.f52814b = bVar;
        }

        @Override // t3.f.b
        public T get() {
            if (this.f52813a == null) {
                synchronized (this) {
                    if (this.f52813a == null) {
                        this.f52813a = (T) k.d(this.f52814b.get());
                    }
                }
            }
            return this.f52813a;
        }
    }

    /* compiled from: GlideSuppliers.java */
    /* loaded from: classes.dex */
    public interface b<T> {
        T get();
    }

    public static <T> b<T> a(b<T> bVar) {
        return new a(bVar);
    }
}

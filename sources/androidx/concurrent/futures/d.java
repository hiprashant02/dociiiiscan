package androidx.concurrent.futures;
/* compiled from: ResolvableFuture.java */
/* loaded from: classes.dex */
public final class d<V> extends a<V> {
    private d() {
    }

    public static <V> d<V> s() {
        return new d<>();
    }

    @Override // androidx.concurrent.futures.a
    public boolean o(V v10) {
        return super.o(v10);
    }

    @Override // androidx.concurrent.futures.a
    public boolean p(Throwable th2) {
        return super.p(th2);
    }
}

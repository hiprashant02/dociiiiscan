package yj;

import java.util.Iterator;
/* compiled from: Iterables.kt */
/* loaded from: classes5.dex */
public final class f0<T> implements Iterable<e0<? extends T>>, kk.a {

    /* renamed from: a  reason: collision with root package name */
    private final jk.a<Iterator<T>> f55366a;

    /* JADX WARN: Multi-variable type inference failed */
    public f0(jk.a<? extends Iterator<? extends T>> iteratorFactory) {
        kotlin.jvm.internal.r.g(iteratorFactory, "iteratorFactory");
        this.f55366a = iteratorFactory;
    }

    @Override // java.lang.Iterable
    public Iterator<e0<T>> iterator() {
        return new g0(this.f55366a.invoke());
    }
}

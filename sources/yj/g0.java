package yj;

import java.util.Iterator;
/* compiled from: Iterators.kt */
/* loaded from: classes5.dex */
public final class g0<T> implements Iterator<e0<? extends T>>, kk.a {

    /* renamed from: a  reason: collision with root package name */
    private final Iterator<T> f55369a;

    /* renamed from: b  reason: collision with root package name */
    private int f55370b;

    /* JADX WARN: Multi-variable type inference failed */
    public g0(Iterator<? extends T> iterator) {
        kotlin.jvm.internal.r.g(iterator, "iterator");
        this.f55369a = iterator;
    }

    @Override // java.util.Iterator
    /* renamed from: a */
    public final e0<T> next() {
        int i10 = this.f55370b;
        this.f55370b = i10 + 1;
        if (i10 < 0) {
            r.s();
        }
        return new e0<>(i10, this.f55369a.next());
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f55369a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

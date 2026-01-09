package zj;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.r;
/* compiled from: MapBuilder.kt */
/* loaded from: classes5.dex */
public final class g<V> extends yj.d<V> {

    /* renamed from: a  reason: collision with root package name */
    private final d<?, V> f56802a;

    public g(d<?, V> backing) {
        r.g(backing, "backing");
        this.f56802a = backing;
    }

    @Override // yj.d
    public int a() {
        return this.f56802a.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean add(V v10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection<? extends V> elements) {
        r.g(elements, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.f56802a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f56802a.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.f56802a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<V> iterator() {
        return this.f56802a.P();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        return this.f56802a.N(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection<? extends Object> elements) {
        r.g(elements, "elements");
        this.f56802a.m();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection<? extends Object> elements) {
        r.g(elements, "elements");
        this.f56802a.m();
        return super.retainAll(elements);
    }
}

package zj;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.r;
/* compiled from: MapBuilder.kt */
/* loaded from: classes5.dex */
public final class e<K, V> extends a<Map.Entry<K, V>, K, V> {

    /* renamed from: a  reason: collision with root package name */
    private final d<K, V> f56800a;

    public e(d<K, V> backing) {
        r.g(backing, "backing");
        this.f56800a = backing;
    }

    @Override // yj.f
    public int a() {
        return this.f56800a.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends Map.Entry<K, V>> elements) {
        r.g(elements, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // zj.a
    public boolean c(Map.Entry<? extends K, ? extends V> element) {
        r.g(element, "element");
        return this.f56800a.p(element);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f56800a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<? extends Object> elements) {
        r.g(elements, "elements");
        return this.f56800a.o(elements);
    }

    @Override // zj.a
    public boolean d(Map.Entry element) {
        r.g(element, "element");
        return this.f56800a.J(element);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /* renamed from: f */
    public boolean add(Map.Entry<K, V> element) {
        r.g(element, "element");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f56800a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<Map.Entry<K, V>> iterator() {
        return this.f56800a.t();
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection<? extends Object> elements) {
        r.g(elements, "elements");
        this.f56800a.m();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection<? extends Object> elements) {
        r.g(elements, "elements");
        this.f56800a.m();
        return super.retainAll(elements);
    }
}

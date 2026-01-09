package t3;
/* compiled from: CachedHashCodeArrayMap.java */
/* loaded from: classes.dex */
public final class b<K, V> extends androidx.collection.a<K, V> {

    /* renamed from: i  reason: collision with root package name */
    private int f52805i;

    @Override // androidx.collection.h, java.util.Map
    public void clear() {
        this.f52805i = 0;
        super.clear();
    }

    @Override // androidx.collection.h, java.util.Map
    public int hashCode() {
        if (this.f52805i == 0) {
            this.f52805i = super.hashCode();
        }
        return this.f52805i;
    }

    @Override // androidx.collection.h
    public void k(androidx.collection.h<? extends K, ? extends V> hVar) {
        this.f52805i = 0;
        super.k(hVar);
    }

    @Override // androidx.collection.h
    public V l(int i10) {
        this.f52805i = 0;
        return (V) super.l(i10);
    }

    @Override // androidx.collection.h
    public V m(int i10, V v10) {
        this.f52805i = 0;
        return (V) super.m(i10, v10);
    }

    @Override // androidx.collection.h, java.util.Map
    public V put(K k10, V v10) {
        this.f52805i = 0;
        return (V) super.put(k10, v10);
    }
}

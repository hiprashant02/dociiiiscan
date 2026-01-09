package com.bytedance.adsdk.tU;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
/* loaded from: classes.dex */
abstract class kj<K, V> {
    kj<K, V>.tU tU;

    /* loaded from: classes.dex */
    final class Ry<T> implements Iterator<T> {
        boolean LbE = false;
        final int Ry;
        int tU;
        int zJ;

        Ry(int i10) {
            this.Ry = i10;
            this.tU = kj.this.Ry();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.zJ < this.tU) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                T t10 = (T) kj.this.Ry(this.zJ, this.Ry);
                this.zJ++;
                this.LbE = true;
                return t10;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.LbE) {
                int i10 = this.zJ - 1;
                this.zJ = i10;
                this.tU--;
                this.LbE = false;
                kj.this.Ry(i10);
                return;
            }
            throw new IllegalStateException();
        }
    }

    /* loaded from: classes.dex */
    final class tU implements Set<K> {
        tU() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(K k10) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            kj.this.zJ();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            if (kj.this.Ry(obj) >= 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return kj.Ry(kj.this.tU(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return kj.Ry(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int hashCode;
            int i10 = 0;
            for (int Ry = kj.this.Ry() - 1; Ry >= 0; Ry--) {
                Object Ry2 = kj.this.Ry(Ry, 0);
                if (Ry2 == null) {
                    hashCode = 0;
                } else {
                    hashCode = Ry2.hashCode();
                }
                i10 += hashCode;
            }
            return i10;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            if (kj.this.Ry() == 0) {
                return true;
            }
            return false;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new Ry(0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int Ry = kj.this.Ry(obj);
            if (Ry >= 0) {
                kj.this.Ry(Ry);
                return true;
            }
            return false;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            return kj.tU(kj.this.tU(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return kj.zJ(kj.this.tU(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return kj.this.Ry();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            return kj.this.tU(0);
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) kj.this.Ry(tArr, 0);
        }
    }

    public static <K, V> boolean Ry(Map<K, V> map, Collection<?> collection) {
        Iterator<?> it2 = collection.iterator();
        while (it2.hasNext()) {
            if (!map.containsKey(it2.next())) {
                return false;
            }
        }
        return true;
    }

    public static <K, V> boolean tU(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<?> it2 = collection.iterator();
        while (it2.hasNext()) {
            map.remove(it2.next());
        }
        return size != map.size();
    }

    public static <K, V> boolean zJ(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<K> it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            if (!collection.contains(it2.next())) {
                it2.remove();
            }
        }
        return size != map.size();
    }

    public Set<K> LbE() {
        if (this.tU == null) {
            this.tU = new tU();
        }
        return this.tU;
    }

    protected abstract int Ry();

    protected abstract int Ry(Object obj);

    protected abstract Object Ry(int i10, int i11);

    protected abstract void Ry(int i10);

    protected abstract Map<K, V> tU();

    protected abstract void zJ();

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T[] Ry(T[] tArr, int i10) {
        int Ry2 = Ry();
        if (tArr.length < Ry2) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), Ry2));
        }
        for (int i11 = 0; i11 < Ry2; i11++) {
            tArr[i11] = Ry(i11, i10);
        }
        if (tArr.length > Ry2) {
            tArr[Ry2] = null;
        }
        return tArr;
    }

    public Object[] tU(int i10) {
        int Ry2 = Ry();
        Object[] objArr = new Object[Ry2];
        for (int i11 = 0; i11 < Ry2; i11++) {
            objArr[i11] = Ry(i11, i10);
        }
        return objArr;
    }

    public static <T> boolean Ry(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }
}

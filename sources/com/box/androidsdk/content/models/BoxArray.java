package com.box.androidsdk.content.models;

import com.box.androidsdk.content.models.BoxJsonObject;
import com.eclipsesource.json.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public class BoxArray<E extends BoxJsonObject> implements Collection<E> {
    protected final Collection<E> collection = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return add((BoxArray<E>) ((BoxJsonObject) obj));
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        return this.collection.addAll(collection);
    }

    @Override // java.util.Collection
    public void clear() {
        this.collection.clear();
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return this.collection.contains(obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<?> collection) {
        return this.collection.containsAll(collection);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return this.collection.equals(obj);
    }

    public E get(int i10) {
        Collection<E> collection = this.collection;
        if (collection instanceof List) {
            return (E) ((List) collection).get(i10);
        }
        if (i10 >= 0) {
            Iterator<E> it2 = iterator();
            while (it2.hasNext()) {
                if (i10 == 0) {
                    return it2.next();
                }
                it2.next();
            }
            throw new IndexOutOfBoundsException();
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // java.util.Collection
    public int hashCode() {
        return this.collection.hashCode();
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.collection.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return this.collection.iterator();
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        return this.collection.remove(obj);
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        return this.collection.removeAll(collection);
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        return this.collection.retainAll(collection);
    }

    @Override // java.util.Collection
    public int size() {
        return this.collection.size();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return this.collection.toArray();
    }

    public String toJson() {
        a aVar = new a();
        for (int i10 = 0; i10 < size(); i10++) {
            aVar.x(get(i10).toJsonObject());
        }
        return aVar.toString();
    }

    public boolean add(E e10) {
        return this.collection.add(e10);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) this.collection.toArray(tArr);
    }
}

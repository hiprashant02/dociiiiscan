package com.google.common.collect;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SingletonImmutableSet.java */
/* loaded from: classes3.dex */
public final class a0<E> extends l<E> {

    /* renamed from: c  reason: collision with root package name */
    final transient E f18325c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a0(E e10) {
        this.f18325c = (E) com.google.common.base.o.n(e10);
    }

    @Override // com.google.common.collect.i
    int a(Object[] objArr, int i10) {
        objArr[i10] = this.f18325c;
        return i10 + 1;
    }

    @Override // com.google.common.collect.i, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f18325c.equals(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.i
    public boolean e() {
        return false;
    }

    @Override // com.google.common.collect.l, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: f */
    public f0<E> iterator() {
        return Iterators.c(this.f18325c);
    }

    @Override // com.google.common.collect.l, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f18325c.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return '[' + this.f18325c.toString() + ']';
    }
}

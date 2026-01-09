package com.google.common.collect;

import java.util.Objects;
/* compiled from: RegularImmutableList.java */
/* loaded from: classes3.dex */
class u<E> extends j<E> {

    /* renamed from: e  reason: collision with root package name */
    static final j<Object> f18355e = new u(new Object[0], 0);

    /* renamed from: c  reason: collision with root package name */
    final transient Object[] f18356c;

    /* renamed from: d  reason: collision with root package name */
    private final transient int f18357d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(Object[] objArr, int i10) {
        this.f18356c = objArr;
        this.f18357d = i10;
    }

    @Override // com.google.common.collect.j, com.google.common.collect.i
    int a(Object[] objArr, int i10) {
        System.arraycopy(this.f18356c, 0, objArr, i10, this.f18357d);
        return i10 + this.f18357d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.i
    public Object[] b() {
        return this.f18356c;
    }

    @Override // com.google.common.collect.i
    int c() {
        return this.f18357d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.common.collect.i
    public int d() {
        return 0;
    }

    @Override // java.util.List
    public E get(int i10) {
        com.google.common.base.o.l(i10, this.f18357d);
        E e10 = (E) this.f18356c[i10];
        Objects.requireNonNull(e10);
        return e10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f18357d;
    }
}

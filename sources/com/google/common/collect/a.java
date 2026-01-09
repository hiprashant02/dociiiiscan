package com.google.common.collect;

import java.util.NoSuchElementException;
/* compiled from: AbstractIndexedListIterator.java */
/* loaded from: classes3.dex */
abstract class a<E> extends g0<E> {

    /* renamed from: a  reason: collision with root package name */
    private final int f18323a;

    /* renamed from: b  reason: collision with root package name */
    private int f18324b;

    /* JADX INFO: Access modifiers changed from: protected */
    public a(int i10, int i11) {
        com.google.common.base.o.q(i11, i10);
        this.f18323a = i10;
        this.f18324b = i11;
    }

    protected abstract E a(int i10);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        if (this.f18324b < this.f18323a) {
            return true;
        }
        return false;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        if (this.f18324b > 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (hasNext()) {
            int i10 = this.f18324b;
            this.f18324b = i10 + 1;
            return a(i10);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f18324b;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (hasPrevious()) {
            int i10 = this.f18324b - 1;
            this.f18324b = i10;
            return a(i10);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f18324b - 1;
    }
}

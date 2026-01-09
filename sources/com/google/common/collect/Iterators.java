package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
/* loaded from: classes3.dex */
public final class Iterators {

    /* loaded from: classes3.dex */
    private enum EmptyModifiableIterator implements Iterator<Object> {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            d.c(false);
        }
    }

    /* loaded from: classes3.dex */
    private static final class a<T> extends f0<T> {

        /* renamed from: b  reason: collision with root package name */
        private static final Object f18265b = new Object();

        /* renamed from: a  reason: collision with root package name */
        private Object f18266a;

        a(T t10) {
            this.f18266a = t10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f18266a != f18265b) {
                return true;
            }
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            T t10 = (T) this.f18266a;
            Object obj = f18265b;
            if (t10 != obj) {
                this.f18266a = obj;
                return t10;
            }
            throw new NoSuchElementException();
        }
    }

    public static <T> boolean a(Collection<T> collection, Iterator<? extends T> it2) {
        com.google.common.base.o.n(collection);
        com.google.common.base.o.n(it2);
        boolean z10 = false;
        while (it2.hasNext()) {
            z10 |= collection.add(it2.next());
        }
        return z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0006  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean b(java.util.Iterator<?> r3, java.util.Iterator<?> r4) {
        /*
        L0:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L1d
            boolean r0 = r4.hasNext()
            r1 = 0
            if (r0 != 0) goto Le
            return r1
        Le:
            java.lang.Object r0 = r3.next()
            java.lang.Object r2 = r4.next()
            boolean r0 = com.google.common.base.k.a(r0, r2)
            if (r0 != 0) goto L0
            return r1
        L1d:
            boolean r3 = r4.hasNext()
            r3 = r3 ^ 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.collect.Iterators.b(java.util.Iterator, java.util.Iterator):boolean");
    }

    public static <T> f0<T> c(T t10) {
        return new a(t10);
    }
}

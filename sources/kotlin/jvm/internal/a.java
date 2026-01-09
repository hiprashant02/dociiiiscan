package kotlin.jvm.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ArrayIterator.kt */
/* loaded from: classes5.dex */
public final class a<T> implements Iterator<T>, kk.a {

    /* renamed from: a  reason: collision with root package name */
    private final T[] f48039a;

    /* renamed from: b  reason: collision with root package name */
    private int f48040b;

    public a(T[] array) {
        r.g(array, "array");
        this.f48039a = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.f48040b < this.f48039a.length) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public T next() {
        try {
            T[] tArr = this.f48039a;
            int i10 = this.f48040b;
            this.f48040b = i10 + 1;
            return tArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f48040b--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

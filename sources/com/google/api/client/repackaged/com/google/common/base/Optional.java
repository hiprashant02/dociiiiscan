package com.google.api.client.repackaged.com.google.common.base;

import com.google.api.client.repackaged.com.google.common.annotations.Beta;
import com.google.api.client.repackaged.com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Set;
@GwtCompatible(serializable = true)
/* loaded from: classes3.dex */
public abstract class Optional<T> implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: com.google.api.client.repackaged.com.google.common.base.Optional$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    static class AnonymousClass1 implements Iterable<T> {
        final /* synthetic */ Iterable val$optionals;

        /* renamed from: com.google.api.client.repackaged.com.google.common.base.Optional$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes3.dex */
        class C03411 extends AbstractIterator<T> {
            private final Iterator<? extends Optional<? extends T>> iterator;

            C03411() {
                this.iterator = (Iterator) Preconditions.checkNotNull(AnonymousClass1.this.val$optionals.iterator());
            }

            @Override // com.google.api.client.repackaged.com.google.common.base.AbstractIterator
            protected T computeNext() {
                while (this.iterator.hasNext()) {
                    Optional<? extends T> next = this.iterator.next();
                    if (next.isPresent()) {
                        return next.get();
                    }
                }
                return endOfData();
            }
        }

        AnonymousClass1(Iterable iterable) {
            this.val$optionals = iterable;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return new C03411();
        }
    }

    public static <T> Optional<T> absent() {
        return Absent.withType();
    }

    public static <T> Optional<T> fromNullable(T t10) {
        if (t10 == null) {
            return absent();
        }
        return new Present(t10);
    }

    public static <T> Optional<T> of(T t10) {
        return new Present(Preconditions.checkNotNull(t10));
    }

    @Beta
    public static <T> Iterable<T> presentInstances(Iterable<? extends Optional<? extends T>> iterable) {
        Preconditions.checkNotNull(iterable);
        return new AnonymousClass1(iterable);
    }

    public abstract Set<T> asSet();

    public abstract boolean equals(Object obj);

    public abstract T get();

    public abstract int hashCode();

    public abstract boolean isPresent();

    public abstract Optional<T> or(Optional<? extends T> optional);

    @Beta
    public abstract T or(Supplier<? extends T> supplier);

    public abstract T or(T t10);

    public abstract T orNull();

    public abstract String toString();

    public abstract <V> Optional<V> transform(Function<? super T, V> function);
}

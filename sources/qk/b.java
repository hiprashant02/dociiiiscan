package qk;

import java.util.Iterator;
import kotlin.jvm.internal.r;
/* compiled from: Sequences.kt */
/* loaded from: classes5.dex */
public final class b<T> implements d<T>, c<T> {

    /* renamed from: a  reason: collision with root package name */
    private final d<T> f51131a;

    /* renamed from: b  reason: collision with root package name */
    private final int f51132b;

    /* compiled from: Sequences.kt */
    /* loaded from: classes5.dex */
    public static final class a implements Iterator<T>, kk.a {

        /* renamed from: a  reason: collision with root package name */
        private final Iterator<T> f51133a;

        /* renamed from: b  reason: collision with root package name */
        private int f51134b;

        a(b<T> bVar) {
            this.f51133a = ((b) bVar).f51131a.iterator();
            this.f51134b = ((b) bVar).f51132b;
        }

        private final void a() {
            while (this.f51134b > 0 && this.f51133a.hasNext()) {
                this.f51133a.next();
                this.f51134b--;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.f51133a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            a();
            return this.f51133a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(d<? extends T> sequence, int i10) {
        boolean z10;
        r.g(sequence, "sequence");
        this.f51131a = sequence;
        this.f51132b = i10;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i10 + '.').toString());
    }

    @Override // qk.c
    public d<T> a(int i10) {
        int i11 = this.f51132b + i10;
        if (i11 < 0) {
            return new b(this, i10);
        }
        return new b(this.f51131a, i11);
    }

    @Override // qk.d
    public Iterator<T> iterator() {
        return new a(this);
    }
}

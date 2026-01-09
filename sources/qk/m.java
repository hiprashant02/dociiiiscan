package qk;

import java.util.Iterator;
import kotlin.jvm.internal.r;
/* compiled from: Sequences.kt */
/* loaded from: classes5.dex */
public final class m<T, R> implements d<R> {

    /* renamed from: a  reason: collision with root package name */
    private final d<T> f51142a;

    /* renamed from: b  reason: collision with root package name */
    private final jk.l<T, R> f51143b;

    /* compiled from: Sequences.kt */
    /* loaded from: classes5.dex */
    public static final class a implements Iterator<R>, kk.a {

        /* renamed from: a  reason: collision with root package name */
        private final Iterator<T> f51144a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ m<T, R> f51145b;

        a(m<T, R> mVar) {
            this.f51145b = mVar;
            this.f51144a = ((m) mVar).f51142a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f51144a.hasNext();
        }

        @Override // java.util.Iterator
        public R next() {
            return (R) ((m) this.f51145b).f51143b.invoke(this.f51144a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m(d<? extends T> sequence, jk.l<? super T, ? extends R> transformer) {
        r.g(sequence, "sequence");
        r.g(transformer, "transformer");
        this.f51142a = sequence;
        this.f51143b = transformer;
    }

    @Override // qk.d
    public Iterator<R> iterator() {
        return new a(this);
    }
}

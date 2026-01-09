package qk;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.r;
/* compiled from: SequencesJVM.kt */
/* loaded from: classes5.dex */
public final class a<T> implements d<T> {

    /* renamed from: a  reason: collision with root package name */
    private final AtomicReference<d<T>> f51130a;

    public a(d<? extends T> sequence) {
        r.g(sequence, "sequence");
        this.f51130a = new AtomicReference<>(sequence);
    }

    @Override // qk.d
    public Iterator<T> iterator() {
        d<T> andSet = this.f51130a.getAndSet(null);
        if (andSet != null) {
            return andSet.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}

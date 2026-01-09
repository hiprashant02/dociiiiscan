package qk;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.r;
import xj.e0;
import xj.p;
import xj.q;
/* compiled from: SequenceBuilder.kt */
/* loaded from: classes5.dex */
final class e<T> extends f<T> implements Iterator<T>, bk.e<e0>, kk.a {

    /* renamed from: a  reason: collision with root package name */
    private int f51135a;

    /* renamed from: b  reason: collision with root package name */
    private T f51136b;

    /* renamed from: c  reason: collision with root package name */
    private Iterator<? extends T> f51137c;

    /* renamed from: d  reason: collision with root package name */
    private bk.e<? super e0> f51138d;

    private final Throwable d() {
        int i10 = this.f51135a;
        if (i10 != 4) {
            if (i10 != 5) {
                return new IllegalStateException("Unexpected state of the iterator: " + this.f51135a);
            }
            return new IllegalStateException("Iterator has failed.");
        }
        return new NoSuchElementException();
    }

    private final T f() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    @Override // qk.f
    public Object a(T t10, bk.e<? super e0> eVar) {
        Object f10;
        Object f11;
        Object f12;
        this.f51136b = t10;
        this.f51135a = 3;
        this.f51138d = eVar;
        f10 = ck.c.f();
        f11 = ck.c.f();
        if (f10 == f11) {
            kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        f12 = ck.c.f();
        if (f10 == f12) {
            return f10;
        }
        return e0.f54843a;
    }

    @Override // qk.f
    public Object b(Iterator<? extends T> it2, bk.e<? super e0> eVar) {
        Object f10;
        Object f11;
        Object f12;
        if (!it2.hasNext()) {
            return e0.f54843a;
        }
        this.f51137c = it2;
        this.f51135a = 2;
        this.f51138d = eVar;
        f10 = ck.c.f();
        f11 = ck.c.f();
        if (f10 == f11) {
            kotlin.coroutines.jvm.internal.h.c(eVar);
        }
        f12 = ck.c.f();
        if (f10 == f12) {
            return f10;
        }
        return e0.f54843a;
    }

    public final void g(bk.e<? super e0> eVar) {
        this.f51138d = eVar;
    }

    @Override // bk.e
    public bk.i getContext() {
        return bk.j.f7725a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        while (true) {
            int i10 = this.f51135a;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2 || i10 == 3) {
                        return true;
                    }
                    if (i10 == 4) {
                        return false;
                    }
                    throw d();
                }
                Iterator<? extends T> it2 = this.f51137c;
                r.d(it2);
                if (it2.hasNext()) {
                    this.f51135a = 2;
                    return true;
                }
                this.f51137c = null;
            }
            this.f51135a = 5;
            bk.e<? super e0> eVar = this.f51138d;
            r.d(eVar);
            this.f51138d = null;
            p.a aVar = p.f54856b;
            eVar.resumeWith(p.b(e0.f54843a));
        }
    }

    @Override // java.util.Iterator
    public T next() {
        int i10 = this.f51135a;
        if (i10 != 0 && i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    this.f51135a = 0;
                    T t10 = this.f51136b;
                    this.f51136b = null;
                    return t10;
                }
                throw d();
            }
            this.f51135a = 1;
            Iterator<? extends T> it2 = this.f51137c;
            r.d(it2);
            return it2.next();
        }
        return f();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // bk.e
    public void resumeWith(Object obj) {
        q.b(obj);
        this.f51135a = 4;
    }
}

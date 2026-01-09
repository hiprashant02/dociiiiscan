package hc;

import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LazySet.java */
/* loaded from: classes2.dex */
public class u<T> implements ad.b<Set<T>> {

    /* renamed from: b  reason: collision with root package name */
    private volatile Set<T> f44465b = null;

    /* renamed from: a  reason: collision with root package name */
    private volatile Set<ad.b<T>> f44464a = Collections.newSetFromMap(new ConcurrentHashMap());

    u(Collection<ad.b<T>> collection) {
        this.f44464a.addAll(collection);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static u<?> b(Collection<ad.b<?>> collection) {
        return new u<>((Set) collection);
    }

    private synchronized void d() {
        for (ad.b<T> bVar : this.f44464a) {
            this.f44465b.add(bVar.get());
        }
        this.f44464a = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a(ad.b<T> bVar) {
        if (this.f44465b == null) {
            this.f44464a.add(bVar);
        } else {
            this.f44465b.add(bVar.get());
        }
    }

    @Override // ad.b
    /* renamed from: c */
    public Set<T> get() {
        if (this.f44465b == null) {
            synchronized (this) {
                if (this.f44465b == null) {
                    this.f44465b = Collections.newSetFromMap(new ConcurrentHashMap());
                    d();
                }
            }
        }
        return Collections.unmodifiableSet(this.f44465b);
    }
}

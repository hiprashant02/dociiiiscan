package com.google.firebase.concurrent;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
/* compiled from: DelegatingScheduledFuture.java */
/* loaded from: classes2.dex */
class p<V> extends androidx.concurrent.futures.a<V> implements ScheduledFuture<V> {

    /* renamed from: h  reason: collision with root package name */
    private final ScheduledFuture<?> f18531h;

    /* compiled from: DelegatingScheduledFuture.java */
    /* loaded from: classes2.dex */
    class a implements b<V> {
        a() {
        }

        @Override // com.google.firebase.concurrent.p.b
        public void a(Throwable th2) {
            p.this.p(th2);
        }

        @Override // com.google.firebase.concurrent.p.b
        public void set(V v10) {
            p.this.o(v10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DelegatingScheduledFuture.java */
    /* loaded from: classes2.dex */
    public interface b<T> {
        void a(Throwable th2);

        void set(T t10);
    }

    /* compiled from: DelegatingScheduledFuture.java */
    /* loaded from: classes2.dex */
    interface c<T> {
        ScheduledFuture<?> a(b<T> bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(c<V> cVar) {
        this.f18531h = cVar.a(new a());
    }

    @Override // androidx.concurrent.futures.a
    protected void b() {
        this.f18531h.cancel(r());
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit timeUnit) {
        return this.f18531h.getDelay(timeUnit);
    }

    @Override // java.lang.Comparable
    /* renamed from: u */
    public int compareTo(Delayed delayed) {
        return this.f18531h.compareTo(delayed);
    }
}

package androidx.camera.core.impl;

import androidx.camera.core.impl.e1;
import androidx.camera.core.impl.k1;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
/* compiled from: LiveDataObservable.java */
/* loaded from: classes.dex */
public final class e1<T> implements k1<T> {

    /* renamed from: a  reason: collision with root package name */
    final androidx.lifecycle.t<b<T>> f2906a = new androidx.lifecycle.t<>();

    /* renamed from: b  reason: collision with root package name */
    private final Map<k1.a<? super T>, a<T>> f2907b = new HashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveDataObservable.java */
    /* loaded from: classes.dex */
    public static final class a<T> implements androidx.lifecycle.u<b<T>> {

        /* renamed from: a  reason: collision with root package name */
        final AtomicBoolean f2908a = new AtomicBoolean(true);

        /* renamed from: b  reason: collision with root package name */
        final k1.a<? super T> f2909b;

        /* renamed from: c  reason: collision with root package name */
        final Executor f2910c;

        a(Executor executor, k1.a<? super T> aVar) {
            this.f2910c = executor;
            this.f2909b = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(b bVar) {
            if (!this.f2908a.get()) {
                return;
            }
            if (bVar.a()) {
                this.f2909b.a((Object) bVar.d());
                return;
            }
            androidx.core.util.i.g(bVar.c());
            this.f2909b.onError(bVar.c());
        }

        void c() {
            this.f2908a.set(false);
        }

        @Override // androidx.lifecycle.u
        /* renamed from: e */
        public void a(final b<T> bVar) {
            this.f2910c.execute(new Runnable() { // from class: androidx.camera.core.impl.d1
                @Override // java.lang.Runnable
                public final void run() {
                    e1.a.this.d(bVar);
                }
            });
        }
    }

    /* compiled from: LiveDataObservable.java */
    /* loaded from: classes.dex */
    public static final class b<T> {

        /* renamed from: a  reason: collision with root package name */
        private final T f2911a;

        /* renamed from: b  reason: collision with root package name */
        private final Throwable f2912b;

        private b(T t10, Throwable th2) {
            this.f2911a = t10;
            this.f2912b = th2;
        }

        static <T> b<T> b(T t10) {
            return new b<>(t10, null);
        }

        public boolean a() {
            if (this.f2912b == null) {
                return true;
            }
            return false;
        }

        public Throwable c() {
            return this.f2912b;
        }

        public T d() {
            if (a()) {
                return this.f2911a;
            }
            throw new IllegalStateException("Result contains an error. Does not contain a value.");
        }

        public String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("[Result: <");
            if (a()) {
                str = "Value: " + this.f2911a;
            } else {
                str = "Error: " + this.f2912b;
            }
            sb2.append(str);
            sb2.append(">]");
            return sb2.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(a aVar, a aVar2) {
        if (aVar != null) {
            this.f2906a.n(aVar);
        }
        this.f2906a.j(aVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(a aVar) {
        this.f2906a.n(aVar);
    }

    @Override // androidx.camera.core.impl.k1
    public void a(Executor executor, k1.a<? super T> aVar) {
        synchronized (this.f2907b) {
            final a<T> aVar2 = this.f2907b.get(aVar);
            if (aVar2 != null) {
                aVar2.c();
            }
            final a<T> aVar3 = new a<>(executor, aVar);
            this.f2907b.put(aVar, aVar3);
            androidx.camera.core.impl.utils.executor.a.d().execute(new Runnable() { // from class: androidx.camera.core.impl.b1
                @Override // java.lang.Runnable
                public final void run() {
                    e1.this.e(aVar2, aVar3);
                }
            });
        }
    }

    @Override // androidx.camera.core.impl.k1
    public void b(k1.a<? super T> aVar) {
        synchronized (this.f2907b) {
            final a<T> remove = this.f2907b.remove(aVar);
            if (remove != null) {
                remove.c();
                androidx.camera.core.impl.utils.executor.a.d().execute(new Runnable() { // from class: androidx.camera.core.impl.c1
                    @Override // java.lang.Runnable
                    public final void run() {
                        e1.this.f(remove);
                    }
                });
            }
        }
    }

    public void g(T t10) {
        this.f2906a.m(b.b(t10));
    }
}

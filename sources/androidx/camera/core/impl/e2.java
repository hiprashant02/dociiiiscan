package androidx.camera.core.impl;

import androidx.camera.core.impl.k1;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: StateObservable.java */
/* loaded from: classes.dex */
public abstract class e2<T> implements k1<T> {

    /* renamed from: b  reason: collision with root package name */
    private final AtomicReference<Object> f2914b;

    /* renamed from: a  reason: collision with root package name */
    private final Object f2913a = new Object();

    /* renamed from: c  reason: collision with root package name */
    private int f2915c = 0;

    /* renamed from: d  reason: collision with root package name */
    private boolean f2916d = false;

    /* renamed from: e  reason: collision with root package name */
    private final Map<k1.a<? super T>, b<T>> f2917e = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    private final CopyOnWriteArraySet<b<T>> f2918f = new CopyOnWriteArraySet<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StateObservable.java */
    /* loaded from: classes.dex */
    public static abstract class a {
        static a b(Throwable th2) {
            return new i(th2);
        }

        public abstract Throwable a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: StateObservable.java */
    /* loaded from: classes.dex */
    public static final class b<T> implements Runnable {

        /* renamed from: h  reason: collision with root package name */
        private static final Object f2919h = new Object();

        /* renamed from: a  reason: collision with root package name */
        private final Executor f2920a;

        /* renamed from: b  reason: collision with root package name */
        private final k1.a<? super T> f2921b;

        /* renamed from: d  reason: collision with root package name */
        private final AtomicReference<Object> f2923d;

        /* renamed from: c  reason: collision with root package name */
        private final AtomicBoolean f2922c = new AtomicBoolean(true);

        /* renamed from: e  reason: collision with root package name */
        private Object f2924e = f2919h;

        /* renamed from: f  reason: collision with root package name */
        private int f2925f = -1;

        /* renamed from: g  reason: collision with root package name */
        private boolean f2926g = false;

        b(AtomicReference<Object> atomicReference, Executor executor, k1.a<? super T> aVar) {
            this.f2923d = atomicReference;
            this.f2920a = executor;
            this.f2921b = aVar;
        }

        void a() {
            this.f2922c.set(false);
        }

        void b(int i10) {
            synchronized (this) {
                if (!this.f2922c.get()) {
                    return;
                }
                if (i10 <= this.f2925f) {
                    return;
                }
                this.f2925f = i10;
                if (this.f2926g) {
                    return;
                }
                this.f2926g = true;
                try {
                    this.f2920a.execute(this);
                } finally {
                    synchronized (this) {
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                if (!this.f2922c.get()) {
                    this.f2926g = false;
                    return;
                }
                Object obj = this.f2923d.get();
                int i10 = this.f2925f;
                while (true) {
                    if (!Objects.equals(this.f2924e, obj)) {
                        this.f2924e = obj;
                        if (obj instanceof a) {
                            this.f2921b.onError(((a) obj).a());
                        } else {
                            this.f2921b.a(obj);
                        }
                    }
                    synchronized (this) {
                        if (i10 == this.f2925f || !this.f2922c.get()) {
                            break;
                        }
                        obj = this.f2923d.get();
                        i10 = this.f2925f;
                    }
                }
                this.f2926g = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e2(Object obj, boolean z10) {
        if (z10) {
            androidx.core.util.i.b(obj instanceof Throwable, "Initial errors must be Throwable");
            this.f2914b = new AtomicReference<>(a.b((Throwable) obj));
            return;
        }
        this.f2914b = new AtomicReference<>(obj);
    }

    private void d(k1.a<? super T> aVar) {
        b<T> remove = this.f2917e.remove(aVar);
        if (remove != null) {
            remove.a();
            this.f2918f.remove(remove);
        }
    }

    private void f(Object obj) {
        Iterator<b<T>> it2;
        int i10;
        synchronized (this.f2913a) {
            if (Objects.equals(this.f2914b.getAndSet(obj), obj)) {
                return;
            }
            int i11 = this.f2915c + 1;
            this.f2915c = i11;
            if (this.f2916d) {
                return;
            }
            this.f2916d = true;
            Iterator<b<T>> it3 = this.f2918f.iterator();
            while (true) {
                if (it3.hasNext()) {
                    it3.next().b(i11);
                } else {
                    synchronized (this.f2913a) {
                        if (this.f2915c == i11) {
                            this.f2916d = false;
                            return;
                        } else {
                            it2 = this.f2918f.iterator();
                            i10 = this.f2915c;
                        }
                    }
                    it3 = it2;
                    i11 = i10;
                }
            }
        }
    }

    @Override // androidx.camera.core.impl.k1
    public void a(Executor executor, k1.a<? super T> aVar) {
        b<T> bVar;
        synchronized (this.f2913a) {
            d(aVar);
            bVar = new b<>(this.f2914b, executor, aVar);
            this.f2917e.put(aVar, bVar);
            this.f2918f.add(bVar);
        }
        bVar.b(0);
    }

    @Override // androidx.camera.core.impl.k1
    public void b(k1.a<? super T> aVar) {
        synchronized (this.f2913a) {
            d(aVar);
        }
    }

    public com.google.common.util.concurrent.f<T> c() {
        Object obj = this.f2914b.get();
        if (obj instanceof a) {
            return z.n.n(((a) obj).a());
        }
        return z.n.p(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(T t10) {
        f(t10);
    }
}

package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
/* loaded from: classes.dex */
public abstract class LiveData<T> {

    /* renamed from: k  reason: collision with root package name */
    static final Object f5656k = new Object();

    /* renamed from: a  reason: collision with root package name */
    final Object f5657a;

    /* renamed from: b  reason: collision with root package name */
    private l.b<u<? super T>, LiveData<T>.c> f5658b;

    /* renamed from: c  reason: collision with root package name */
    int f5659c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f5660d;

    /* renamed from: e  reason: collision with root package name */
    private volatile Object f5661e;

    /* renamed from: f  reason: collision with root package name */
    volatile Object f5662f;

    /* renamed from: g  reason: collision with root package name */
    private int f5663g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f5664h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f5665i;

    /* renamed from: j  reason: collision with root package name */
    private final Runnable f5666j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class LifecycleBoundObserver extends LiveData<T>.c implements i {

        /* renamed from: e  reason: collision with root package name */
        final l f5667e;

        LifecycleBoundObserver(l lVar, u<? super T> uVar) {
            super(uVar);
            this.f5667e = lVar;
        }

        @Override // androidx.lifecycle.LiveData.c
        void c() {
            this.f5667e.getLifecycle().d(this);
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean e(l lVar) {
            if (this.f5667e == lVar) {
                return true;
            }
            return false;
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean f() {
            return this.f5667e.getLifecycle().b().isAtLeast(Lifecycle.State.STARTED);
        }

        @Override // androidx.lifecycle.i
        public void onStateChanged(l lVar, Lifecycle.Event event) {
            Lifecycle.State b10 = this.f5667e.getLifecycle().b();
            if (b10 == Lifecycle.State.DESTROYED) {
                LiveData.this.n(this.f5671a);
                return;
            }
            Lifecycle.State state = null;
            while (state != b10) {
                b(f());
                state = b10;
                b10 = this.f5667e.getLifecycle().b();
            }
        }
    }

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.f5657a) {
                obj = LiveData.this.f5662f;
                LiveData.this.f5662f = LiveData.f5656k;
            }
            LiveData.this.o(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b extends LiveData<T>.c {
        b(u<? super T> uVar) {
            super(uVar);
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean f() {
            return true;
        }
    }

    public LiveData(T t10) {
        this.f5657a = new Object();
        this.f5658b = new l.b<>();
        this.f5659c = 0;
        this.f5662f = f5656k;
        this.f5666j = new a();
        this.f5661e = t10;
        this.f5663g = 0;
    }

    static void b(String str) {
        if (k.c.h().c()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    private void d(LiveData<T>.c cVar) {
        if (!cVar.f5672b) {
            return;
        }
        if (!cVar.f()) {
            cVar.b(false);
            return;
        }
        int i10 = cVar.f5673c;
        int i11 = this.f5663g;
        if (i10 >= i11) {
            return;
        }
        cVar.f5673c = i11;
        cVar.f5671a.a((Object) this.f5661e);
    }

    void c(int i10) {
        boolean z10;
        boolean z11;
        int i11 = this.f5659c;
        this.f5659c = i10 + i11;
        if (this.f5660d) {
            return;
        }
        this.f5660d = true;
        while (true) {
            try {
                int i12 = this.f5659c;
                if (i11 != i12) {
                    if (i11 == 0 && i12 > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (i11 > 0 && i12 == 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z10) {
                        k();
                    } else if (z11) {
                        l();
                    }
                    i11 = i12;
                } else {
                    return;
                }
            } finally {
                this.f5660d = false;
            }
        }
    }

    void e(LiveData<T>.c cVar) {
        if (this.f5664h) {
            this.f5665i = true;
            return;
        }
        this.f5664h = true;
        do {
            this.f5665i = false;
            if (cVar != null) {
                d(cVar);
                cVar = null;
            } else {
                l.b<u<? super T>, LiveData<T>.c>.d c10 = this.f5658b.c();
                while (c10.hasNext()) {
                    d((c) c10.next().getValue());
                    if (this.f5665i) {
                        break;
                    }
                }
            }
        } while (this.f5665i);
        this.f5664h = false;
    }

    public T f() {
        T t10 = (T) this.f5661e;
        if (t10 != f5656k) {
            return t10;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int g() {
        return this.f5663g;
    }

    public boolean h() {
        if (this.f5659c > 0) {
            return true;
        }
        return false;
    }

    public void i(l lVar, u<? super T> uVar) {
        b("observe");
        if (lVar.getLifecycle().b() == Lifecycle.State.DESTROYED) {
            return;
        }
        LifecycleBoundObserver lifecycleBoundObserver = new LifecycleBoundObserver(lVar, uVar);
        LiveData<T>.c f10 = this.f5658b.f(uVar, lifecycleBoundObserver);
        if (f10 != null && !f10.e(lVar)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (f10 != null) {
            return;
        }
        lVar.getLifecycle().a(lifecycleBoundObserver);
    }

    public void j(u<? super T> uVar) {
        b("observeForever");
        b bVar = new b(uVar);
        LiveData<T>.c f10 = this.f5658b.f(uVar, bVar);
        if (!(f10 instanceof LifecycleBoundObserver)) {
            if (f10 != null) {
                return;
            }
            bVar.b(true);
            return;
        }
        throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void m(T t10) {
        boolean z10;
        synchronized (this.f5657a) {
            if (this.f5662f == f5656k) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f5662f = t10;
        }
        if (!z10) {
            return;
        }
        k.c.h().d(this.f5666j);
    }

    public void n(u<? super T> uVar) {
        b("removeObserver");
        LiveData<T>.c g10 = this.f5658b.g(uVar);
        if (g10 == null) {
            return;
        }
        g10.c();
        g10.b(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void o(T t10) {
        b("setValue");
        this.f5663g++;
        this.f5661e = t10;
        e(null);
    }

    public LiveData() {
        this.f5657a = new Object();
        this.f5658b = new l.b<>();
        this.f5659c = 0;
        Object obj = f5656k;
        this.f5662f = obj;
        this.f5666j = new a();
        this.f5661e = obj;
        this.f5663g = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public abstract class c {

        /* renamed from: a  reason: collision with root package name */
        final u<? super T> f5671a;

        /* renamed from: b  reason: collision with root package name */
        boolean f5672b;

        /* renamed from: c  reason: collision with root package name */
        int f5673c = -1;

        c(u<? super T> uVar) {
            this.f5671a = uVar;
        }

        void b(boolean z10) {
            int i10;
            if (z10 == this.f5672b) {
                return;
            }
            this.f5672b = z10;
            LiveData liveData = LiveData.this;
            if (z10) {
                i10 = 1;
            } else {
                i10 = -1;
            }
            liveData.c(i10);
            if (this.f5672b) {
                LiveData.this.e(this);
            }
        }

        boolean e(l lVar) {
            return false;
        }

        abstract boolean f();

        void c() {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void k() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void l() {
    }
}

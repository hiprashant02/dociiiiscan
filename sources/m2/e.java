package m2;

import bolts.ExecutorException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
/* compiled from: Task.java */
/* loaded from: classes.dex */
public class e<TResult> {

    /* renamed from: i  reason: collision with root package name */
    public static final ExecutorService f48662i = m2.b.a();

    /* renamed from: j  reason: collision with root package name */
    private static final Executor f48663j = m2.b.b();

    /* renamed from: k  reason: collision with root package name */
    public static final Executor f48664k = m2.a.c();

    /* renamed from: l  reason: collision with root package name */
    private static e<?> f48665l = new e<>((Object) null);

    /* renamed from: m  reason: collision with root package name */
    private static e<Boolean> f48666m = new e<>(Boolean.TRUE);

    /* renamed from: n  reason: collision with root package name */
    private static e<Boolean> f48667n = new e<>(Boolean.FALSE);

    /* renamed from: o  reason: collision with root package name */
    private static e<?> f48668o = new e<>(true);

    /* renamed from: b  reason: collision with root package name */
    private boolean f48670b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f48671c;

    /* renamed from: d  reason: collision with root package name */
    private TResult f48672d;

    /* renamed from: e  reason: collision with root package name */
    private Exception f48673e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f48674f;

    /* renamed from: g  reason: collision with root package name */
    private g f48675g;

    /* renamed from: a  reason: collision with root package name */
    private final Object f48669a = new Object();

    /* renamed from: h  reason: collision with root package name */
    private List<m2.d<TResult, Void>> f48676h = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Task.java */
    /* loaded from: classes.dex */
    public class a implements m2.d<TResult, Void> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f48677a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ m2.d f48678b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Executor f48679c;

        a(f fVar, m2.d dVar, Executor executor, m2.c cVar) {
            this.f48677a = fVar;
            this.f48678b = dVar;
            this.f48679c = executor;
        }

        @Override // m2.d
        /* renamed from: b */
        public Void a(e<TResult> eVar) {
            e.e(this.f48677a, this.f48678b, eVar, this.f48679c, null);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Task.java */
    /* loaded from: classes.dex */
    public static class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f48681a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ m2.d f48682b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ e f48683c;

        b(m2.c cVar, f fVar, m2.d dVar, e eVar) {
            this.f48681a = fVar;
            this.f48682b = dVar;
            this.f48683c = eVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f48681a.d(this.f48682b.a(this.f48683c));
            } catch (CancellationException unused) {
                this.f48681a.b();
            } catch (Exception e10) {
                this.f48681a.c(e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Task.java */
    /* loaded from: classes.dex */
    public static class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f48684a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Callable f48685b;

        c(m2.c cVar, f fVar, Callable callable) {
            this.f48684a = fVar;
            this.f48685b = callable;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f48684a.d(this.f48685b.call());
            } catch (CancellationException unused) {
                this.f48684a.b();
            } catch (Exception e10) {
                this.f48684a.c(e10);
            }
        }
    }

    /* compiled from: Task.java */
    /* loaded from: classes.dex */
    public interface d {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e() {
    }

    public static <TResult> e<TResult> b(Callable<TResult> callable, Executor executor) {
        return c(callable, executor, null);
    }

    public static <TResult> e<TResult> c(Callable<TResult> callable, Executor executor, m2.c cVar) {
        f fVar = new f();
        try {
            executor.execute(new c(cVar, fVar, callable));
        } catch (Exception e10) {
            fVar.c(new ExecutorException(e10));
        }
        return fVar.a();
    }

    public static <TResult> e<TResult> d(Callable<TResult> callable) {
        return c(callable, f48662i, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <TContinuationResult, TResult> void e(f<TContinuationResult> fVar, m2.d<TResult, TContinuationResult> dVar, e<TResult> eVar, Executor executor, m2.c cVar) {
        try {
            executor.execute(new b(cVar, fVar, dVar, eVar));
        } catch (Exception e10) {
            fVar.c(new ExecutorException(e10));
        }
    }

    public static d k() {
        return null;
    }

    private void n() {
        synchronized (this.f48669a) {
            for (m2.d<TResult, Void> dVar : this.f48676h) {
                try {
                    dVar.a(this);
                } catch (RuntimeException e10) {
                    throw e10;
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
            }
            this.f48676h = null;
        }
    }

    public <TContinuationResult> e<TContinuationResult> f(m2.d<TResult, TContinuationResult> dVar) {
        return h(dVar, f48663j, null);
    }

    public <TContinuationResult> e<TContinuationResult> g(m2.d<TResult, TContinuationResult> dVar, Executor executor) {
        return h(dVar, executor, null);
    }

    public <TContinuationResult> e<TContinuationResult> h(m2.d<TResult, TContinuationResult> dVar, Executor executor, m2.c cVar) {
        boolean l10;
        f fVar = new f();
        synchronized (this.f48669a) {
            l10 = l();
            if (!l10) {
                this.f48676h.add(new a(fVar, dVar, executor, cVar));
            }
        }
        if (l10) {
            e(fVar, dVar, this, executor, cVar);
        }
        return fVar.a();
    }

    public Exception i() {
        Exception exc;
        synchronized (this.f48669a) {
            if (this.f48673e != null) {
                this.f48674f = true;
                g gVar = this.f48675g;
                if (gVar != null) {
                    gVar.a();
                    this.f48675g = null;
                }
            }
            exc = this.f48673e;
        }
        return exc;
    }

    public TResult j() {
        TResult tresult;
        synchronized (this.f48669a) {
            tresult = this.f48672d;
        }
        return tresult;
    }

    public boolean l() {
        boolean z10;
        synchronized (this.f48669a) {
            z10 = this.f48670b;
        }
        return z10;
    }

    public boolean m() {
        boolean z10;
        synchronized (this.f48669a) {
            if (i() != null) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean o() {
        synchronized (this.f48669a) {
            if (this.f48670b) {
                return false;
            }
            this.f48670b = true;
            this.f48671c = true;
            this.f48669a.notifyAll();
            n();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean p(Exception exc) {
        synchronized (this.f48669a) {
            if (this.f48670b) {
                return false;
            }
            this.f48670b = true;
            this.f48673e = exc;
            this.f48674f = false;
            this.f48669a.notifyAll();
            n();
            if (!this.f48674f) {
                k();
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean q(TResult tresult) {
        synchronized (this.f48669a) {
            if (this.f48670b) {
                return false;
            }
            this.f48670b = true;
            this.f48672d = tresult;
            this.f48669a.notifyAll();
            n();
            return true;
        }
    }

    private e(TResult tresult) {
        q(tresult);
    }

    private e(boolean z10) {
        if (z10) {
            o();
        } else {
            q(null);
        }
    }
}

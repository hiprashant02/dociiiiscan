package z;

import androidx.concurrent.futures.c;
import com.ironsource.b9;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import z.o;
/* compiled from: Futures.java */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a */
    private static final m.a<?, ?> f55471a = new b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Futures.java */
    /* loaded from: classes.dex */
    public class a<I, O> implements z.a<I, O> {

        /* renamed from: a */
        final /* synthetic */ m.a f55472a;

        a(m.a aVar) {
            this.f55472a = aVar;
        }

        @Override // z.a
        public com.google.common.util.concurrent.f<O> apply(I i10) {
            return n.p(this.f55472a.apply(i10));
        }
    }

    /* compiled from: Futures.java */
    /* loaded from: classes.dex */
    public class c<I> implements z.c<I> {

        /* renamed from: a */
        final /* synthetic */ c.a f55473a;

        /* renamed from: b */
        final /* synthetic */ m.a f55474b;

        c(c.a aVar, m.a aVar2) {
            this.f55473a = aVar;
            this.f55474b = aVar2;
        }

        @Override // z.c
        public void a(Throwable th2) {
            this.f55473a.f(th2);
        }

        @Override // z.c
        public void onSuccess(I i10) {
            try {
                this.f55473a.c(this.f55474b.apply(i10));
            } catch (Throwable th2) {
                this.f55473a.f(th2);
            }
        }
    }

    /* compiled from: Futures.java */
    /* loaded from: classes.dex */
    public class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ com.google.common.util.concurrent.f f55475a;

        d(com.google.common.util.concurrent.f fVar) {
            this.f55475a = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f55475a.cancel(true);
        }
    }

    /* compiled from: Futures.java */
    /* loaded from: classes.dex */
    public static final class e<V> implements Runnable {

        /* renamed from: a */
        final Future<V> f55476a;

        /* renamed from: b */
        final z.c<? super V> f55477b;

        e(Future<V> future, z.c<? super V> cVar) {
            this.f55476a = future;
            this.f55477b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f55477b.onSuccess(n.l(this.f55476a));
            } catch (Error e10) {
                e = e10;
                this.f55477b.a(e);
            } catch (RuntimeException e11) {
                e = e11;
                this.f55477b.a(e);
            } catch (ExecutionException e12) {
                Throwable cause = e12.getCause();
                if (cause == null) {
                    this.f55477b.a(e12);
                } else {
                    this.f55477b.a(cause);
                }
            }
        }

        public String toString() {
            return e.class.getSimpleName() + SchemaConstants.SEPARATOR_COMMA + this.f55477b;
        }
    }

    public static <V> com.google.common.util.concurrent.f<V> A(long j10, ScheduledExecutorService scheduledExecutorService, V v10, boolean z10, com.google.common.util.concurrent.f<V> fVar) {
        return androidx.concurrent.futures.c.a(new i(fVar, scheduledExecutorService, v10, z10, j10));
    }

    public static <V> com.google.common.util.concurrent.f<V> B(com.google.common.util.concurrent.f<V> fVar) {
        androidx.core.util.i.g(fVar);
        if (fVar.isDone()) {
            return fVar;
        }
        return androidx.concurrent.futures.c.a(new m(fVar));
    }

    public static <V> void C(com.google.common.util.concurrent.f<V> fVar, c.a<V> aVar) {
        D(fVar, f55471a, aVar, androidx.camera.core.impl.utils.executor.a.a());
    }

    public static <I, O> void D(com.google.common.util.concurrent.f<I> fVar, m.a<? super I, ? extends O> aVar, c.a<O> aVar2, Executor executor) {
        E(true, fVar, aVar, aVar2, executor);
    }

    private static <I, O> void E(boolean z10, com.google.common.util.concurrent.f<I> fVar, m.a<? super I, ? extends O> aVar, c.a<O> aVar2, Executor executor) {
        androidx.core.util.i.g(fVar);
        androidx.core.util.i.g(aVar);
        androidx.core.util.i.g(aVar2);
        androidx.core.util.i.g(executor);
        j(fVar, new c(aVar2, aVar), executor);
        if (z10) {
            aVar2.a(new d(fVar), androidx.camera.core.impl.utils.executor.a.a());
        }
    }

    public static <V> com.google.common.util.concurrent.f<List<V>> F(Collection<? extends com.google.common.util.concurrent.f<? extends V>> collection) {
        return new p(new ArrayList(collection), false, androidx.camera.core.impl.utils.executor.a.a());
    }

    public static <I, O> com.google.common.util.concurrent.f<O> G(com.google.common.util.concurrent.f<I> fVar, m.a<? super I, ? extends O> aVar, Executor executor) {
        androidx.core.util.i.g(aVar);
        return H(fVar, new a(aVar), executor);
    }

    public static <I, O> com.google.common.util.concurrent.f<O> H(com.google.common.util.concurrent.f<I> fVar, z.a<? super I, ? extends O> aVar, Executor executor) {
        z.b bVar = new z.b(aVar, fVar);
        fVar.addListener(bVar, executor);
        return bVar;
    }

    public static <V> com.google.common.util.concurrent.f<Void> I(com.google.common.util.concurrent.f<V> fVar) {
        return androidx.concurrent.futures.c.a(new h(fVar));
    }

    public static <V> void j(com.google.common.util.concurrent.f<V> fVar, z.c<? super V> cVar, Executor executor) {
        androidx.core.util.i.g(cVar);
        fVar.addListener(new e(fVar, cVar), executor);
    }

    public static <V> com.google.common.util.concurrent.f<List<V>> k(Collection<? extends com.google.common.util.concurrent.f<? extends V>> collection) {
        return new p(new ArrayList(collection), true, androidx.camera.core.impl.utils.executor.a.a());
    }

    public static <V> V l(Future<V> future) {
        boolean isDone = future.isDone();
        androidx.core.util.i.j(isDone, "Future was expected to be done, " + future);
        return (V) m(future);
    }

    public static <V> V m(Future<V> future) {
        V v10;
        boolean z10 = false;
        while (true) {
            try {
                v10 = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return v10;
    }

    public static <V> com.google.common.util.concurrent.f<V> n(Throwable th2) {
        return new o.a(th2);
    }

    public static <V> ScheduledFuture<V> o(Throwable th2) {
        return new o.b(th2);
    }

    public static <V> com.google.common.util.concurrent.f<V> p(V v10) {
        if (v10 == null) {
            return o.a();
        }
        return new o.c(v10);
    }

    public static /* synthetic */ Boolean q(c.a aVar, com.google.common.util.concurrent.f fVar, long j10) {
        return Boolean.valueOf(aVar.f(new TimeoutException("Future[" + fVar + "] is not done within " + j10 + " ms.")));
    }

    public static /* synthetic */ Object s(com.google.common.util.concurrent.f fVar, ScheduledExecutorService scheduledExecutorService, long j10, c.a aVar) {
        C(fVar, aVar);
        if (!fVar.isDone()) {
            fVar.addListener(new g(scheduledExecutorService.schedule(new f(aVar, fVar, j10), j10, TimeUnit.MILLISECONDS)), androidx.camera.core.impl.utils.executor.a.a());
        }
        return "TimeoutFuture[" + fVar + b9.i.f23668e;
    }

    public static /* synthetic */ void t(c.a aVar, Object obj, boolean z10, com.google.common.util.concurrent.f fVar) {
        aVar.c(obj);
        if (z10) {
            fVar.cancel(true);
        }
    }

    public static /* synthetic */ Object v(com.google.common.util.concurrent.f fVar, ScheduledExecutorService scheduledExecutorService, Object obj, boolean z10, long j10, c.a aVar) {
        C(fVar, aVar);
        if (!fVar.isDone()) {
            fVar.addListener(new l(scheduledExecutorService.schedule(new k(aVar, obj, z10, fVar), j10, TimeUnit.MILLISECONDS)), androidx.camera.core.impl.utils.executor.a.a());
        }
        return "TimeoutFuture[" + fVar + b9.i.f23668e;
    }

    public static /* synthetic */ Object w(com.google.common.util.concurrent.f fVar, c.a aVar) {
        E(false, fVar, f55471a, aVar, androidx.camera.core.impl.utils.executor.a.a());
        return "nonCancellationPropagating[" + fVar + b9.i.f23668e;
    }

    public static /* synthetic */ Object y(com.google.common.util.concurrent.f fVar, c.a aVar) {
        fVar.addListener(new j(aVar), androidx.camera.core.impl.utils.executor.a.a());
        return "transformVoidFuture [" + fVar + b9.i.f23668e;
    }

    public static <V> com.google.common.util.concurrent.f<V> z(long j10, ScheduledExecutorService scheduledExecutorService, com.google.common.util.concurrent.f<V> fVar) {
        return androidx.concurrent.futures.c.a(new z.e(fVar, scheduledExecutorService, j10));
    }

    /* compiled from: Futures.java */
    /* loaded from: classes.dex */
    class b implements m.a<Object, Object> {
        b() {
        }

        @Override // m.a
        public Object apply(Object obj) {
            return obj;
        }
    }
}

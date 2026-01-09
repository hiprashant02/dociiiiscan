package androidx.work.impl.utils.futures;

import com.ironsource.b9;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
/* compiled from: AbstractFuture.java */
/* loaded from: classes.dex */
public abstract class a<V> implements com.google.common.util.concurrent.f<V> {

    /* renamed from: d  reason: collision with root package name */
    static final boolean f7240d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", TelemetryEventStrings.Value.FALSE));

    /* renamed from: e  reason: collision with root package name */
    private static final Logger f7241e = Logger.getLogger(a.class.getName());

    /* renamed from: f  reason: collision with root package name */
    static final b f7242f;

    /* renamed from: g  reason: collision with root package name */
    private static final Object f7243g;

    /* renamed from: a  reason: collision with root package name */
    volatile Object f7244a;

    /* renamed from: b  reason: collision with root package name */
    volatile e f7245b;

    /* renamed from: c  reason: collision with root package name */
    volatile i f7246c;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    public static abstract class b {
        private b() {
        }

        abstract boolean a(a<?> aVar, e eVar, e eVar2);

        abstract boolean b(a<?> aVar, Object obj, Object obj2);

        abstract boolean c(a<?> aVar, i iVar, i iVar2);

        abstract void d(i iVar, i iVar2);

        abstract void e(i iVar, Thread thread);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: c  reason: collision with root package name */
        static final c f7247c;

        /* renamed from: d  reason: collision with root package name */
        static final c f7248d;

        /* renamed from: a  reason: collision with root package name */
        final boolean f7249a;

        /* renamed from: b  reason: collision with root package name */
        final Throwable f7250b;

        static {
            if (a.f7240d) {
                f7248d = null;
                f7247c = null;
                return;
            }
            f7248d = new c(false, null);
            f7247c = new c(true, null);
        }

        c(boolean z10, Throwable th2) {
            this.f7249a = z10;
            this.f7250b = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: b  reason: collision with root package name */
        static final d f7251b = new d(new C0104a("Failure occurred while trying to finish a future."));

        /* renamed from: a  reason: collision with root package name */
        final Throwable f7252a;

        /* compiled from: AbstractFuture.java */
        /* renamed from: androidx.work.impl.utils.futures.a$d$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0104a extends Throwable {
            C0104a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        d(Throwable th2) {
            this.f7252a = (Throwable) a.d(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: d  reason: collision with root package name */
        static final e f7253d = new e(null, null);

        /* renamed from: a  reason: collision with root package name */
        final Runnable f7254a;

        /* renamed from: b  reason: collision with root package name */
        final Executor f7255b;

        /* renamed from: c  reason: collision with root package name */
        e f7256c;

        e(Runnable runnable, Executor executor) {
            this.f7254a = runnable;
            this.f7255b = executor;
        }
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    private static final class f extends b {

        /* renamed from: a  reason: collision with root package name */
        final AtomicReferenceFieldUpdater<i, Thread> f7257a;

        /* renamed from: b  reason: collision with root package name */
        final AtomicReferenceFieldUpdater<i, i> f7258b;

        /* renamed from: c  reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, i> f7259c;

        /* renamed from: d  reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, e> f7260d;

        /* renamed from: e  reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, Object> f7261e;

        f(AtomicReferenceFieldUpdater<i, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<i, i> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<a, i> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<a, e> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<a, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f7257a = atomicReferenceFieldUpdater;
            this.f7258b = atomicReferenceFieldUpdater2;
            this.f7259c = atomicReferenceFieldUpdater3;
            this.f7260d = atomicReferenceFieldUpdater4;
            this.f7261e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean a(a<?> aVar, e eVar, e eVar2) {
            return androidx.concurrent.futures.b.a(this.f7260d, aVar, eVar, eVar2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean b(a<?> aVar, Object obj, Object obj2) {
            return androidx.concurrent.futures.b.a(this.f7261e, aVar, obj, obj2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean c(a<?> aVar, i iVar, i iVar2) {
            return androidx.concurrent.futures.b.a(this.f7259c, aVar, iVar, iVar2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void d(i iVar, i iVar2) {
            this.f7258b.lazySet(iVar, iVar2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void e(i iVar, Thread thread) {
            this.f7257a.lazySet(iVar, thread);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    public static final class g<V> implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final a<V> f7262a;

        /* renamed from: b  reason: collision with root package name */
        final com.google.common.util.concurrent.f<? extends V> f7263b;

        g(a<V> aVar, com.google.common.util.concurrent.f<? extends V> fVar) {
            this.f7262a = aVar;
            this.f7263b = fVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f7262a.f7244a != this) {
                return;
            }
            if (a.f7242f.b(this.f7262a, this, a.i(this.f7263b))) {
                a.f(this.f7262a);
            }
        }
    }

    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    private static final class h extends b {
        h() {
            super();
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean a(a<?> aVar, e eVar, e eVar2) {
            synchronized (aVar) {
                if (aVar.f7245b == eVar) {
                    aVar.f7245b = eVar2;
                    return true;
                }
                return false;
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean b(a<?> aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                if (aVar.f7244a == obj) {
                    aVar.f7244a = obj2;
                    return true;
                }
                return false;
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean c(a<?> aVar, i iVar, i iVar2) {
            synchronized (aVar) {
                if (aVar.f7246c == iVar) {
                    aVar.f7246c = iVar2;
                    return true;
                }
                return false;
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void d(i iVar, i iVar2) {
            iVar.f7266b = iVar2;
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void e(i iVar, Thread thread) {
            iVar.f7265a = thread;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AbstractFuture.java */
    /* loaded from: classes.dex */
    public static final class i {

        /* renamed from: c  reason: collision with root package name */
        static final i f7264c = new i(false);

        /* renamed from: a  reason: collision with root package name */
        volatile Thread f7265a;

        /* renamed from: b  reason: collision with root package name */
        volatile i f7266b;

        i(boolean z10) {
        }

        void a(i iVar) {
            a.f7242f.d(this, iVar);
        }

        void b() {
            Thread thread = this.f7265a;
            if (thread != null) {
                this.f7265a = null;
                LockSupport.unpark(thread);
            }
        }

        i() {
            a.f7242f.e(this, Thread.currentThread());
        }
    }

    static {
        b hVar;
        try {
            hVar = new f(AtomicReferenceFieldUpdater.newUpdater(i.class, Thread.class, dh.a.f41463a), AtomicReferenceFieldUpdater.newUpdater(i.class, i.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, i.class, "c"), AtomicReferenceFieldUpdater.newUpdater(a.class, e.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, dh.a.f41463a));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            hVar = new h();
        }
        f7242f = hVar;
        if (th != null) {
            f7241e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        f7243g = new Object();
    }

    private void a(StringBuilder sb2) {
        try {
            Object j10 = j(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(r(j10));
            sb2.append(b9.i.f23668e);
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (RuntimeException e10) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e10.getClass());
            sb2.append(" thrown from get()]");
        } catch (ExecutionException e11) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e11.getCause());
            sb2.append(b9.i.f23668e);
        }
    }

    private static CancellationException c(String str, Throwable th2) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th2);
        return cancellationException;
    }

    static <T> T d(T t10) {
        t10.getClass();
        return t10;
    }

    private e e(e eVar) {
        e eVar2;
        do {
            eVar2 = this.f7245b;
        } while (!f7242f.a(this, eVar2, e.f7253d));
        e eVar3 = eVar;
        e eVar4 = eVar2;
        while (eVar4 != null) {
            e eVar5 = eVar4.f7256c;
            eVar4.f7256c = eVar3;
            eVar3 = eVar4;
            eVar4 = eVar5;
        }
        return eVar3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [androidx.work.impl.utils.futures.a$b] */
    /* JADX WARN: Type inference failed for: r4v0, types: [androidx.work.impl.utils.futures.a<?>] */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.work.impl.utils.futures.a] */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.work.impl.utils.futures.a<V>, androidx.work.impl.utils.futures.a] */
    static void f(a<?> aVar) {
        e eVar = null;
        while (true) {
            aVar.m();
            aVar.b();
            e e10 = aVar.e(eVar);
            while (e10 != null) {
                eVar = e10.f7256c;
                Runnable runnable = e10.f7254a;
                if (runnable instanceof g) {
                    g gVar = (g) runnable;
                    aVar = gVar.f7262a;
                    if (aVar.f7244a == gVar) {
                        if (f7242f.b(aVar, gVar, i(gVar.f7263b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    g(runnable, e10.f7255b);
                }
                e10 = eVar;
            }
            return;
        }
    }

    private static void g(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            Logger logger = f7241e;
            Level level = Level.SEVERE;
            logger.log(level, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private V h(Object obj) {
        if (!(obj instanceof c)) {
            if (!(obj instanceof d)) {
                if (obj == f7243g) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((d) obj).f7252a);
        }
        throw c("Task was cancelled.", ((c) obj).f7250b);
    }

    static Object i(com.google.common.util.concurrent.f<?> fVar) {
        if (fVar instanceof a) {
            Object obj = ((a) fVar).f7244a;
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (cVar.f7249a) {
                    if (cVar.f7250b != null) {
                        return new c(false, cVar.f7250b);
                    }
                    return c.f7248d;
                }
                return obj;
            }
            return obj;
        }
        boolean isCancelled = fVar.isCancelled();
        if ((!f7240d) & isCancelled) {
            return c.f7248d;
        }
        try {
            Object j10 = j(fVar);
            if (j10 == null) {
                return f7243g;
            }
            return j10;
        } catch (CancellationException e10) {
            if (!isCancelled) {
                return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + fVar, e10));
            }
            return new c(false, e10);
        } catch (ExecutionException e11) {
            return new d(e11.getCause());
        } catch (Throwable th2) {
            return new d(th2);
        }
    }

    private static <V> V j(Future<V> future) {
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

    private void m() {
        i iVar;
        do {
            iVar = this.f7246c;
        } while (!f7242f.c(this, iVar, i.f7264c));
        while (iVar != null) {
            iVar.b();
            iVar = iVar.f7266b;
        }
    }

    private void n(i iVar) {
        iVar.f7265a = null;
        while (true) {
            i iVar2 = this.f7246c;
            if (iVar2 == i.f7264c) {
                return;
            }
            i iVar3 = null;
            while (iVar2 != null) {
                i iVar4 = iVar2.f7266b;
                if (iVar2.f7265a != null) {
                    iVar3 = iVar2;
                } else if (iVar3 != null) {
                    iVar3.f7266b = iVar4;
                    if (iVar3.f7265a == null) {
                        break;
                    }
                } else if (!f7242f.c(this, iVar2, iVar4)) {
                    break;
                }
                iVar2 = iVar4;
            }
            return;
        }
    }

    private String r(Object obj) {
        if (obj == this) {
            return "this future";
        }
        return String.valueOf(obj);
    }

    @Override // com.google.common.util.concurrent.f
    public final void addListener(Runnable runnable, Executor executor) {
        d(runnable);
        d(executor);
        e eVar = this.f7245b;
        if (eVar != e.f7253d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f7256c = eVar;
                if (f7242f.a(this, eVar, eVar2)) {
                    return;
                }
                eVar = this.f7245b;
            } while (eVar != e.f7253d);
            g(runnable, executor);
        }
        g(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        boolean z11;
        c cVar;
        boolean z12;
        Object obj = this.f7244a;
        if (obj == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!(z11 | (obj instanceof g))) {
            return false;
        }
        if (f7240d) {
            cVar = new c(z10, new CancellationException("Future.cancel() was called."));
        } else if (z10) {
            cVar = c.f7247c;
        } else {
            cVar = c.f7248d;
        }
        a<V> aVar = this;
        boolean z13 = false;
        while (true) {
            if (f7242f.b(aVar, obj, cVar)) {
                if (z10) {
                    aVar.k();
                }
                f(aVar);
                if (!(obj instanceof g)) {
                    return true;
                }
                com.google.common.util.concurrent.f<? extends V> fVar = ((g) obj).f7263b;
                if (fVar instanceof a) {
                    aVar = (a) fVar;
                    obj = aVar.f7244a;
                    if (obj == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (!(z12 | (obj instanceof g))) {
                        return true;
                    }
                    z13 = true;
                } else {
                    fVar.cancel(z10);
                    return true;
                }
            } else {
                obj = aVar.f7244a;
                if (!(obj instanceof g)) {
                    return z13;
                }
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final V get(long j10, TimeUnit timeUnit) {
        Locale locale;
        long nanos = timeUnit.toNanos(j10);
        if (!Thread.interrupted()) {
            Object obj = this.f7244a;
            if ((obj != null) & (!(obj instanceof g))) {
                return h(obj);
            }
            long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                i iVar = this.f7246c;
                if (iVar != i.f7264c) {
                    i iVar2 = new i();
                    do {
                        iVar2.a(iVar);
                        if (f7242f.c(this, iVar, iVar2)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f7244a;
                                    if ((obj2 != null) & (!(obj2 instanceof g))) {
                                        return h(obj2);
                                    }
                                    nanos = nanoTime - System.nanoTime();
                                } else {
                                    n(iVar2);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            n(iVar2);
                        } else {
                            iVar = this.f7246c;
                        }
                    } while (iVar != i.f7264c);
                    return h(this.f7244a);
                }
                return h(this.f7244a);
            }
            while (nanos > 0) {
                Object obj3 = this.f7244a;
                if ((obj3 != null) & (!(obj3 instanceof g))) {
                    return h(obj3);
                }
                if (!Thread.interrupted()) {
                    nanos = nanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String aVar = toString();
            String lowerCase = timeUnit.toString().toLowerCase(Locale.ROOT);
            String str = "Waited " + j10 + TokenAuthenticationScheme.SCHEME_DELIMITER + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String str2 = str + " (plus ";
                long j11 = -nanos;
                long convert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
                long nanos2 = j11 - timeUnit.toNanos(convert);
                int i10 = (convert > 0L ? 1 : (convert == 0L ? 0 : -1));
                boolean z10 = i10 == 0 || nanos2 > 1000;
                if (i10 > 0) {
                    String str3 = str2 + convert + TokenAuthenticationScheme.SCHEME_DELIMITER + lowerCase;
                    if (z10) {
                        str3 = str3 + SchemaConstants.SEPARATOR_COMMA;
                    }
                    str2 = str3 + TokenAuthenticationScheme.SCHEME_DELIMITER;
                }
                if (z10) {
                    str2 = str2 + nanos2 + " nanoseconds ";
                }
                str = str2 + "delay)";
            }
            if (isDone()) {
                throw new TimeoutException(str + " but future completed as timeout expired");
            }
            throw new TimeoutException(str + " for " + aVar);
        }
        throw new InterruptedException();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f7244a instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj;
        boolean z10;
        if (this.f7244a != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        return (!(obj instanceof g)) & z10;
    }

    protected String l() {
        Object obj = this.f7244a;
        if (obj instanceof g) {
            return "setFuture=[" + r(((g) obj).f7263b) + b9.i.f23668e;
        } else if (this instanceof ScheduledFuture) {
            return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
        } else {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean o(V v10) {
        if (v10 == null) {
            v10 = (V) f7243g;
        }
        if (f7242f.b(this, null, v10)) {
            f(this);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean p(Throwable th2) {
        if (f7242f.b(this, null, new d((Throwable) d(th2)))) {
            f(this);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean q(com.google.common.util.concurrent.f<? extends V> fVar) {
        d dVar;
        d(fVar);
        Object obj = this.f7244a;
        if (obj == null) {
            if (fVar.isDone()) {
                if (!f7242f.b(this, null, i(fVar))) {
                    return false;
                }
                f(this);
                return true;
            }
            g gVar = new g(this, fVar);
            if (f7242f.b(this, null, gVar)) {
                try {
                    fVar.addListener(gVar, DirectExecutor.INSTANCE);
                } catch (Throwable th2) {
                    try {
                        dVar = new d(th2);
                    } catch (Throwable unused) {
                        dVar = d.f7251b;
                    }
                    f7242f.b(this, gVar, dVar);
                }
                return true;
            }
            obj = this.f7244a;
        }
        if (obj instanceof c) {
            fVar.cancel(((c) obj).f7249a);
        }
        return false;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            a(sb2);
        } else {
            try {
                str = l();
            } catch (RuntimeException e10) {
                str = "Exception thrown from implementation: " + e10.getClass();
            }
            if (str != null && !str.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(str);
                sb2.append(b9.i.f23668e);
            } else if (isDone()) {
                a(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append(b9.i.f23668e);
        return sb2.toString();
    }

    protected void b() {
    }

    protected void k() {
    }

    @Override // java.util.concurrent.Future
    public final V get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f7244a;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return h(obj2);
            }
            i iVar = this.f7246c;
            if (iVar != i.f7264c) {
                i iVar2 = new i();
                do {
                    iVar2.a(iVar);
                    if (f7242f.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f7244a;
                            } else {
                                n(iVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return h(obj);
                    }
                    iVar = this.f7246c;
                } while (iVar != i.f7264c);
                return h(this.f7244a);
            }
            return h(this.f7244a);
        }
        throw new InterruptedException();
    }
}

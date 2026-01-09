package f3;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import com.box.androidsdk.content.models.BoxEvent;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: GlideExecutor.java */
/* loaded from: classes.dex */
public final class a implements ExecutorService {

    /* renamed from: b  reason: collision with root package name */
    private static final long f42503b = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: c  reason: collision with root package name */
    private static volatile int f42504c;

    /* renamed from: a  reason: collision with root package name */
    private final ExecutorService f42505a;

    /* compiled from: GlideExecutor.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final boolean f42506a;

        /* renamed from: b  reason: collision with root package name */
        private int f42507b;

        /* renamed from: c  reason: collision with root package name */
        private int f42508c;

        /* renamed from: d  reason: collision with root package name */
        private ThreadFactory f42509d = new c();

        /* renamed from: e  reason: collision with root package name */
        private e f42510e = e.f42524d;

        /* renamed from: f  reason: collision with root package name */
        private String f42511f;

        /* renamed from: g  reason: collision with root package name */
        private long f42512g;

        b(boolean z10) {
            this.f42506a = z10;
        }

        public a a() {
            if (!TextUtils.isEmpty(this.f42511f)) {
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f42507b, this.f42508c, this.f42512g, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new d(this.f42509d, this.f42511f, this.f42510e, this.f42506a));
                if (this.f42512g != 0) {
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                }
                return new a(threadPoolExecutor);
            }
            throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f42511f);
        }

        public b b(String str) {
            this.f42511f = str;
            return this;
        }

        public b c(int i10) {
            this.f42507b = i10;
            this.f42508c = i10;
            return this;
        }
    }

    /* compiled from: GlideExecutor.java */
    /* loaded from: classes.dex */
    private static final class c implements ThreadFactory {

        /* compiled from: GlideExecutor.java */
        /* renamed from: f3.a$c$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0530a extends Thread {
            C0530a(Runnable runnable) {
                super(runnable);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                super.run();
            }
        }

        private c() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0530a(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GlideExecutor.java */
    /* loaded from: classes.dex */
    public static final class d implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        private final ThreadFactory f42514a;

        /* renamed from: b  reason: collision with root package name */
        private final String f42515b;

        /* renamed from: c  reason: collision with root package name */
        final e f42516c;

        /* renamed from: d  reason: collision with root package name */
        final boolean f42517d;

        /* renamed from: e  reason: collision with root package name */
        private final AtomicInteger f42518e = new AtomicInteger();

        /* compiled from: GlideExecutor.java */
        /* renamed from: f3.a$d$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0531a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Runnable f42519a;

            RunnableC0531a(Runnable runnable) {
                this.f42519a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (d.this.f42517d) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    this.f42519a.run();
                } catch (Throwable th2) {
                    d.this.f42516c.a(th2);
                }
            }
        }

        d(ThreadFactory threadFactory, String str, e eVar, boolean z10) {
            this.f42514a = threadFactory;
            this.f42515b = str;
            this.f42516c = eVar;
            this.f42517d = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread newThread = this.f42514a.newThread(new RunnableC0531a(runnable));
            newThread.setName("glide-" + this.f42515b + "-thread-" + this.f42518e.getAndIncrement());
            return newThread;
        }
    }

    a(ExecutorService executorService) {
        this.f42505a = executorService;
    }

    static int a() {
        if (b() >= 4) {
            return 2;
        }
        return 1;
    }

    public static int b() {
        if (f42504c == 0) {
            f42504c = Math.min(4, f3.b.a());
        }
        return f42504c;
    }

    public static b c() {
        return new b(true).c(a()).b("animation");
    }

    public static a d() {
        return c().a();
    }

    public static b e() {
        return new b(true).c(1).b("disk-cache");
    }

    public static a f() {
        return e().a();
    }

    public static b g() {
        return new b(false).c(b()).b(BoxEvent.FIELD_SOURCE);
    }

    public static a h() {
        return g().a();
    }

    public static a i() {
        return new a(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f42503b, TimeUnit.MILLISECONDS, new SynchronousQueue(), new d(new c(), "source-unlimited", e.f42524d, false)));
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, TimeUnit timeUnit) {
        return this.f42505a.awaitTermination(j10, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f42505a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) {
        return this.f42505a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) {
        return (T) this.f42505a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f42505a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f42505a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f42505a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return this.f42505a.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return this.f42505a.submit(runnable);
    }

    public String toString() {
        return this.f42505a.toString();
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) {
        return this.f42505a.invokeAll(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) {
        return (T) this.f42505a.invokeAny(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t10) {
        return this.f42505a.submit(runnable, t10);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return this.f42505a.submit(callable);
    }

    /* compiled from: GlideExecutor.java */
    /* loaded from: classes.dex */
    public interface e {

        /* renamed from: a  reason: collision with root package name */
        public static final e f42521a = new C0532a();

        /* renamed from: b  reason: collision with root package name */
        public static final e f42522b;

        /* renamed from: c  reason: collision with root package name */
        public static final e f42523c;

        /* renamed from: d  reason: collision with root package name */
        public static final e f42524d;

        /* compiled from: GlideExecutor.java */
        /* loaded from: classes.dex */
        class b implements e {
            b() {
            }

            @Override // f3.a.e
            public void a(Throwable th2) {
                if (th2 != null && Log.isLoggable("GlideExecutor", 6)) {
                    Log.e("GlideExecutor", "Request threw uncaught throwable", th2);
                }
            }
        }

        /* compiled from: GlideExecutor.java */
        /* loaded from: classes.dex */
        class c implements e {
            c() {
            }

            @Override // f3.a.e
            public void a(Throwable th2) {
                if (th2 == null) {
                    return;
                }
                throw new RuntimeException("Request threw uncaught throwable", th2);
            }
        }

        static {
            b bVar = new b();
            f42522b = bVar;
            f42523c = new c();
            f42524d = bVar;
        }

        void a(Throwable th2);

        /* compiled from: GlideExecutor.java */
        /* renamed from: f3.a$e$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0532a implements e {
            C0532a() {
            }

            @Override // f3.a.e
            public void a(Throwable th2) {
            }
        }
    }
}

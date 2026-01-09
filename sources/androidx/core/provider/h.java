package androidx.core.provider;

import android.os.Handler;
import android.os.Process;
import com.ironsource.f4;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
/* compiled from: RequestExecutor.java */
/* loaded from: classes.dex */
class h {

    /* compiled from: RequestExecutor.java */
    /* loaded from: classes.dex */
    private static class a implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        private String f4733a;

        /* renamed from: b  reason: collision with root package name */
        private int f4734b;

        /* compiled from: RequestExecutor.java */
        /* renamed from: androidx.core.provider.h$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0055a extends Thread {

            /* renamed from: a  reason: collision with root package name */
            private final int f4735a;

            C0055a(Runnable runnable, String str, int i10) {
                super(runnable, str);
                this.f4735a = i10;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.f4735a);
                super.run();
            }
        }

        a(String str, int i10) {
            this.f4733a = str;
            this.f4734b = i10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0055a(runnable, this.f4733a, this.f4734b);
        }
    }

    /* compiled from: RequestExecutor.java */
    /* loaded from: classes.dex */
    private static class b<T> implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private Callable<T> f4736a;

        /* renamed from: b  reason: collision with root package name */
        private androidx.core.util.a<T> f4737b;

        /* renamed from: c  reason: collision with root package name */
        private Handler f4738c;

        /* compiled from: RequestExecutor.java */
        /* loaded from: classes.dex */
        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ androidx.core.util.a f4739a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Object f4740b;

            a(androidx.core.util.a aVar, Object obj) {
                this.f4739a = aVar;
                this.f4740b = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                this.f4739a.accept(this.f4740b);
            }
        }

        b(Handler handler, Callable<T> callable, androidx.core.util.a<T> aVar) {
            this.f4736a = callable;
            this.f4737b = aVar;
            this.f4738c = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            T t10;
            try {
                t10 = this.f4736a.call();
            } catch (Exception unused) {
                t10 = null;
            }
            this.f4738c.post(new a(this.f4737b, t10));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ThreadPoolExecutor a(String str, int i10, int i11) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i11, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i10));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> void b(Executor executor, Callable<T> callable, androidx.core.util.a<T> aVar) {
        executor.execute(new b(androidx.core.provider.b.a(), callable, aVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> T c(ExecutorService executorService, Callable<T> callable, int i10) {
        try {
            return executorService.submit(callable).get(i10, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            throw e10;
        } catch (ExecutionException e11) {
            throw new RuntimeException(e11);
        } catch (TimeoutException unused) {
            throw new InterruptedException(f4.f24321f);
        }
    }
}

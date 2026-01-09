package hd;

import com.google.firebase.messaging.threads.ThreadPriority;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* compiled from: PoolableExecutors.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final hd.a f44472a;

    /* renamed from: b  reason: collision with root package name */
    private static volatile hd.a f44473b;

    /* compiled from: PoolableExecutors.java */
    /* renamed from: hd.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    private static class C0565b implements hd.a {
        private C0565b() {
        }

        @Override // hd.a
        public ExecutorService a(ThreadFactory threadFactory, ThreadPriority threadPriority) {
            return b(1, threadFactory, threadPriority);
        }

        public ExecutorService b(int i10, ThreadFactory threadFactory, ThreadPriority threadPriority) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i10, i10, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            return Executors.unconfigurableExecutorService(threadPoolExecutor);
        }
    }

    static {
        C0565b c0565b = new C0565b();
        f44472a = c0565b;
        f44473b = c0565b;
    }

    public static hd.a a() {
        return f44473b;
    }
}

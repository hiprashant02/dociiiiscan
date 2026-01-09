package w2;

import java.lang.ref.WeakReference;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* compiled from: StringMappedThreadPoolExecutor.java */
/* loaded from: classes.dex */
public final class h extends ThreadPoolExecutor {

    /* renamed from: a  reason: collision with root package name */
    private final ConcurrentHashMap<String, WeakReference<Runnable>> f54098a;

    public h(int i10, int i11, long j10, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
        super(i10, i11, j10, timeUnit, blockingQueue, threadFactory);
        this.f54098a = new ConcurrentHashMap<>();
    }

    public Runnable a(String str) {
        WeakReference<Runnable> weakReference = this.f54098a.get(str);
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable runnable, Throwable th2) {
        super.afterExecute(runnable, th2);
        this.f54098a.remove(runnable.toString());
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void beforeExecute(Thread thread, Runnable runnable) {
        super.beforeExecute(thread, runnable);
        this.f54098a.put(runnable.toString(), new WeakReference<>(runnable));
    }
}

package androidx.camera.core.impl.utils.executor;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
/* compiled from: HighPriorityExecutor.java */
/* loaded from: classes.dex */
final class d implements Executor {

    /* renamed from: b  reason: collision with root package name */
    private static volatile Executor f3113b;

    /* renamed from: a  reason: collision with root package name */
    private final ExecutorService f3114a = Executors.newSingleThreadExecutor(new a());

    /* compiled from: HighPriorityExecutor.java */
    /* loaded from: classes.dex */
    class a implements ThreadFactory {
        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setPriority(10);
            thread.setName("CameraX-camerax_high_priority");
            return thread;
        }
    }

    d() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Executor a() {
        if (f3113b != null) {
            return f3113b;
        }
        synchronized (d.class) {
            if (f3113b == null) {
                f3113b = new d();
            }
        }
        return f3113b;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f3114a.execute(runnable);
    }
}

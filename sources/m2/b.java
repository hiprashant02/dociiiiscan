package m2;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
/* compiled from: BoltsExecutors.java */
/* loaded from: classes.dex */
final class b {

    /* renamed from: d  reason: collision with root package name */
    private static final b f48657d = new b();

    /* renamed from: a  reason: collision with root package name */
    private final ExecutorService f48658a;

    /* renamed from: b  reason: collision with root package name */
    private final ScheduledExecutorService f48659b;

    /* renamed from: c  reason: collision with root package name */
    private final Executor f48660c;

    /* compiled from: BoltsExecutors.java */
    /* renamed from: m2.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class ExecutorC0629b implements Executor {

        /* renamed from: a  reason: collision with root package name */
        private ThreadLocal<Integer> f48661a;

        private ExecutorC0629b() {
            this.f48661a = new ThreadLocal<>();
        }

        private int a() {
            Integer num = this.f48661a.get();
            if (num == null) {
                num = 0;
            }
            int intValue = num.intValue() - 1;
            if (intValue == 0) {
                this.f48661a.remove();
            } else {
                this.f48661a.set(Integer.valueOf(intValue));
            }
            return intValue;
        }

        private int b() {
            Integer num = this.f48661a.get();
            if (num == null) {
                num = 0;
            }
            int intValue = num.intValue() + 1;
            this.f48661a.set(Integer.valueOf(intValue));
            return intValue;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            try {
                if (b() <= 15) {
                    runnable.run();
                } else {
                    b.a().execute(runnable);
                }
            } finally {
                a();
            }
        }
    }

    private b() {
        ExecutorService b10;
        if (!c()) {
            b10 = Executors.newCachedThreadPool();
        } else {
            b10 = m2.a.b();
        }
        this.f48658a = b10;
        this.f48659b = Executors.newSingleThreadScheduledExecutor();
        this.f48660c = new ExecutorC0629b();
    }

    public static ExecutorService a() {
        return f48657d.f48658a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Executor b() {
        return f48657d.f48660c;
    }

    private static boolean c() {
        String property = System.getProperty("java.runtime.name");
        if (property == null) {
            return false;
        }
        return property.toLowerCase(Locale.US).contains("android");
    }
}

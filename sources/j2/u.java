package j2;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
/* compiled from: SerialExecutorImpl.java */
/* loaded from: classes.dex */
public class u implements k2.a {

    /* renamed from: b  reason: collision with root package name */
    private final Executor f46910b;

    /* renamed from: c  reason: collision with root package name */
    private Runnable f46911c;

    /* renamed from: a  reason: collision with root package name */
    private final ArrayDeque<a> f46909a = new ArrayDeque<>();

    /* renamed from: d  reason: collision with root package name */
    final Object f46912d = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SerialExecutorImpl.java */
    /* loaded from: classes.dex */
    public static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final u f46913a;

        /* renamed from: b  reason: collision with root package name */
        final Runnable f46914b;

        a(u uVar, Runnable runnable) {
            this.f46913a = uVar;
            this.f46914b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f46914b.run();
                synchronized (this.f46913a.f46912d) {
                    this.f46913a.a();
                }
            } catch (Throwable th2) {
                synchronized (this.f46913a.f46912d) {
                    this.f46913a.a();
                    throw th2;
                }
            }
        }
    }

    public u(Executor executor) {
        this.f46910b = executor;
    }

    @Override // k2.a
    public boolean T() {
        boolean z10;
        synchronized (this.f46912d) {
            if (!this.f46909a.isEmpty()) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    void a() {
        a poll = this.f46909a.poll();
        this.f46911c = poll;
        if (poll != null) {
            this.f46910b.execute(poll);
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.f46912d) {
            this.f46909a.add(new a(this, runnable));
            if (this.f46911c == null) {
                a();
            }
        }
    }
}

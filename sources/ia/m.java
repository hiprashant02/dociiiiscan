package ia;

import java.util.concurrent.Executor;
/* compiled from: SafeLoggingExecutor.java */
/* loaded from: classes2.dex */
class m implements Executor {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f45120a;

    /* compiled from: SafeLoggingExecutor.java */
    /* loaded from: classes2.dex */
    static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final Runnable f45121a;

        a(Runnable runnable) {
            this.f45121a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f45121a.run();
            } catch (Exception e10) {
                la.a.d("Executor", "Background execution failure.", e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(Executor executor) {
        this.f45120a = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f45120a.execute(new a(runnable));
    }
}

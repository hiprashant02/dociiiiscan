package androidx.camera.core.impl.utils.executor;

import java.util.concurrent.Executor;
/* compiled from: DirectExecutor.java */
/* loaded from: classes.dex */
final class b implements Executor {

    /* renamed from: a  reason: collision with root package name */
    private static volatile b f3100a;

    b() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Executor a() {
        if (f3100a != null) {
            return f3100a;
        }
        synchronized (b.class) {
            if (f3100a == null) {
                f3100a = new b();
            }
        }
        return f3100a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}

package a0;

import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.w1;
import java.util.concurrent.Executor;
/* compiled from: ThreadConfig.java */
/* loaded from: classes.dex */
public interface l extends w1 {

    /* renamed from: d  reason: collision with root package name */
    public static final Config.a<Executor> f36d = Config.a.a("camerax.core.thread.backgroundExecutor", Executor.class);

    default Executor U(Executor executor) {
        return (Executor) g(f36d, executor);
    }
}

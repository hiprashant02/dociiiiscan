package androidx.camera.core.impl.utils.executor;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ScheduledExecutorService;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MainThreadExecutor.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private static volatile ScheduledExecutorService f3120a;

    private f() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ScheduledExecutorService a() {
        if (f3120a != null) {
            return f3120a;
        }
        synchronized (f.class) {
            if (f3120a == null) {
                f3120a = new c(new Handler(Looper.getMainLooper()));
            }
        }
        return f3120a;
    }
}

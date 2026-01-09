package androidx.camera.core.impl;

import android.os.Handler;
import java.util.concurrent.Executor;
/* compiled from: CameraThreadConfig.java */
/* loaded from: classes.dex */
public abstract class e0 {
    public static e0 a(Executor executor, Handler handler) {
        return new c(executor, handler);
    }

    public abstract Executor b();

    public abstract Handler c();
}

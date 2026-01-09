package y;

import android.os.Handler;
import android.os.Looper;
/* compiled from: Threads.java */
/* loaded from: classes.dex */
public final class l {
    public static void a() {
        androidx.core.util.i.j(c(), "Not in application's main thread");
    }

    private static Handler b() {
        return new Handler(Looper.getMainLooper());
    }

    public static boolean c() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return true;
        }
        return false;
    }

    public static void d(Runnable runnable) {
        if (c()) {
            runnable.run();
        } else {
            androidx.core.util.i.j(b().post(runnable), "Unable to post to main thread");
        }
    }
}

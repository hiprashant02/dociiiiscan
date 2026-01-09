package y;

import android.os.Handler;
import android.os.Looper;
/* compiled from: MainThreadAsyncHandler.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    private static volatile Handler f54974a;

    private h() {
    }

    public static Handler a() {
        if (f54974a != null) {
            return f54974a;
        }
        synchronized (h.class) {
            if (f54974a == null) {
                f54974a = androidx.core.os.j.a(Looper.getMainLooper());
            }
        }
        return f54974a;
    }
}

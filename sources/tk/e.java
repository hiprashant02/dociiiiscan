package tk;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import kotlin.jvm.internal.r;
import xj.p;
import xj.q;
/* compiled from: HandlerDispatcher.kt */
/* loaded from: classes5.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static final d f53087a;
    private static volatile Choreographer choreographer;

    static {
        Object b10;
        d dVar = null;
        try {
            p.a aVar = p.f54856b;
            b10 = p.b(new c(a(Looper.getMainLooper(), true), null, 2, null));
        } catch (Throwable th2) {
            p.a aVar2 = p.f54856b;
            b10 = p.b(q.a(th2));
        }
        if (!p.g(b10)) {
            dVar = b10;
        }
        f53087a = dVar;
    }

    public static final Handler a(Looper looper, boolean z10) {
        if (z10) {
            if (Build.VERSION.SDK_INT >= 28) {
                Object invoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
                r.e(invoke, "null cannot be cast to non-null type android.os.Handler");
                return (Handler) invoke;
            }
            try {
                return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
                return new Handler(looper);
            }
        }
        return new Handler(looper);
    }
}

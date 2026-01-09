package xk;

import java.util.Collection;
import java.util.List;
import java.util.ServiceLoader;
/* compiled from: CoroutineExceptionHandlerImpl.kt */
/* loaded from: classes5.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    private static final Collection<sk.e0> f54896a;

    static {
        qk.d c10;
        List k10;
        c10 = qk.j.c(ServiceLoader.load(sk.e0.class, sk.e0.class.getClassLoader()).iterator());
        k10 = qk.l.k(c10);
        f54896a = k10;
    }

    public static final Collection<sk.e0> a() {
        return f54896a;
    }

    public static final void b(Throwable th2) {
        Thread currentThread = Thread.currentThread();
        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th2);
    }
}

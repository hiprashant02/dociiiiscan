package sk;
/* compiled from: EventLoop.common.kt */
/* loaded from: classes5.dex */
public final class j2 {

    /* renamed from: a  reason: collision with root package name */
    public static final j2 f52543a = new j2();

    /* renamed from: b  reason: collision with root package name */
    private static final ThreadLocal<y0> f52544b = xk.l0.a(new xk.g0("ThreadLocalEventLoop"));

    private j2() {
    }

    public final y0 a() {
        return f52544b.get();
    }

    public final y0 b() {
        ThreadLocal<y0> threadLocal = f52544b;
        y0 y0Var = threadLocal.get();
        if (y0Var == null) {
            y0 a10 = b1.a();
            threadLocal.set(a10);
            return a10;
        }
        return y0Var;
    }

    public final void c() {
        f52544b.set(null);
    }

    public final void d(y0 y0Var) {
        f52544b.set(y0Var);
    }
}

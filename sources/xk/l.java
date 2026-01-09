package xk;

import xj.p;
/* compiled from: FastServiceLoader.kt */
/* loaded from: classes5.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f54914a;

    static {
        Object b10;
        try {
            p.a aVar = xj.p.f54856b;
            b10 = xj.p.b(Class.forName("android.os.Build"));
        } catch (Throwable th2) {
            p.a aVar2 = xj.p.f54856b;
            b10 = xj.p.b(xj.q.a(th2));
        }
        f54914a = xj.p.h(b10);
    }

    public static final boolean a() {
        return f54914a;
    }
}

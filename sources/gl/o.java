package gl;

import java.util.List;
import xj.p;
/* compiled from: Caching.kt */
/* loaded from: classes5.dex */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f43922a;

    static {
        Object b10;
        try {
            p.a aVar = xj.p.f54856b;
            b10 = xj.p.b(Class.forName("java.lang.ClassValue"));
        } catch (Throwable th2) {
            p.a aVar2 = xj.p.f54856b;
            b10 = xj.p.b(xj.q.a(th2));
        }
        if (xj.p.h(b10)) {
            Class cls = (Class) b10;
            b10 = Boolean.TRUE;
        }
        Object b11 = xj.p.b(b10);
        Boolean bool = Boolean.FALSE;
        if (xj.p.g(b11)) {
            b11 = bool;
        }
        f43922a = ((Boolean) b11).booleanValue();
    }

    public static final <T> b2<T> a(jk.l<? super pk.c<?>, ? extends cl.c<T>> factory) {
        kotlin.jvm.internal.r.g(factory, "factory");
        if (f43922a) {
            return new s(factory);
        }
        return new w(factory);
    }

    public static final <T> m1<T> b(jk.p<? super pk.c<Object>, ? super List<? extends pk.k>, ? extends cl.c<T>> factory) {
        kotlin.jvm.internal.r.g(factory, "factory");
        if (f43922a) {
            return new t(factory);
        }
        return new x(factory);
    }
}

package xj;

import xj.p;
/* compiled from: Result.kt */
/* loaded from: classes5.dex */
public final class q {
    public static final Object a(Throwable exception) {
        kotlin.jvm.internal.r.g(exception, "exception");
        return new p.b(exception);
    }

    public static final void b(Object obj) {
        if (!(obj instanceof p.b)) {
            return;
        }
        throw ((p.b) obj).f54858a;
    }
}

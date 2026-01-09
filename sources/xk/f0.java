package xk;

import xj.p;
/* compiled from: StackTraceRecovery.kt */
/* loaded from: classes5.dex */
public final class f0 {

    /* renamed from: a  reason: collision with root package name */
    private static final StackTraceElement f54893a = new a.a().a();

    /* renamed from: b  reason: collision with root package name */
    private static final String f54894b;

    /* renamed from: c  reason: collision with root package name */
    private static final String f54895c;

    static {
        Object b10;
        Object b11;
        try {
            p.a aVar = xj.p.f54856b;
            b10 = xj.p.b(kotlin.coroutines.jvm.internal.a.class.getCanonicalName());
        } catch (Throwable th2) {
            p.a aVar2 = xj.p.f54856b;
            b10 = xj.p.b(xj.q.a(th2));
        }
        if (xj.p.e(b10) != null) {
            b10 = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        f54894b = (String) b10;
        try {
            b11 = xj.p.b(f0.class.getCanonicalName());
        } catch (Throwable th3) {
            p.a aVar3 = xj.p.f54856b;
            b11 = xj.p.b(xj.q.a(th3));
        }
        if (xj.p.e(b11) != null) {
            b11 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        f54895c = (String) b11;
    }

    public static final <E extends Throwable> E a(E e10) {
        return e10;
    }
}

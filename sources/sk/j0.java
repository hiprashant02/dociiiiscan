package sk;

import xj.p;
/* compiled from: DebugStrings.kt */
/* loaded from: classes5.dex */
public final class j0 {
    public static final String a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static final String b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final String c(bk.e<?> eVar) {
        String b10;
        if (eVar instanceof xk.i) {
            return eVar.toString();
        }
        try {
            p.a aVar = xj.p.f54856b;
            b10 = xj.p.b(eVar + '@' + b(eVar));
        } catch (Throwable th2) {
            p.a aVar2 = xj.p.f54856b;
            b10 = xj.p.b(xj.q.a(th2));
        }
        if (xj.p.e(b10) != null) {
            b10 = eVar.getClass().getName() + '@' + b(eVar);
        }
        return (String) b10;
    }
}

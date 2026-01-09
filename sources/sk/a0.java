package sk;

import xj.p;
/* compiled from: CompletionState.kt */
/* loaded from: classes5.dex */
public final class a0 {
    public static final <T> Object a(Object obj, bk.e<? super T> eVar) {
        if (obj instanceof x) {
            p.a aVar = xj.p.f54856b;
            return xj.p.b(xj.q.a(((x) obj).f52604a));
        }
        return xj.p.b(obj);
    }

    public static final <T> Object b(Object obj, jk.l<? super Throwable, xj.e0> lVar) {
        Throwable e10 = xj.p.e(obj);
        if (e10 == null) {
            if (lVar != null) {
                return new y(obj, lVar);
            }
            return obj;
        }
        return new x(e10, false, 2, null);
    }

    public static final <T> Object c(Object obj, m<?> mVar) {
        Throwable e10 = xj.p.e(obj);
        if (e10 != null) {
            return new x(e10, false, 2, null);
        }
        return obj;
    }

    public static /* synthetic */ Object d(Object obj, jk.l lVar, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            lVar = null;
        }
        return b(obj, lVar);
    }
}

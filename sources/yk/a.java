package yk;

import bk.e;
import jk.l;
import xj.e0;
import xj.p;
import xj.q;
import xk.j;
/* compiled from: Cancellable.kt */
/* loaded from: classes5.dex */
public final class a {
    private static final void a(e<?> eVar, Throwable th2) {
        p.a aVar = p.f54856b;
        eVar.resumeWith(p.b(q.a(th2)));
        throw th2;
    }

    public static final void b(e<? super e0> eVar, e<?> eVar2) {
        e c10;
        try {
            c10 = ck.b.c(eVar);
            p.a aVar = p.f54856b;
            j.c(c10, p.b(e0.f54843a), null, 2, null);
        } catch (Throwable th2) {
            a(eVar2, th2);
        }
    }

    public static final <R, T> void c(jk.p<? super R, ? super e<? super T>, ? extends Object> pVar, R r10, e<? super T> eVar, l<? super Throwable, e0> lVar) {
        e a10;
        e c10;
        try {
            a10 = ck.b.a(pVar, r10, eVar);
            c10 = ck.b.c(a10);
            p.a aVar = p.f54856b;
            j.b(c10, p.b(e0.f54843a), lVar);
        } catch (Throwable th2) {
            a(eVar, th2);
        }
    }

    public static /* synthetic */ void d(jk.p pVar, Object obj, e eVar, l lVar, int i10, Object obj2) {
        if ((i10 & 4) != 0) {
            lVar = null;
        }
        c(pVar, obj, eVar, lVar);
    }
}

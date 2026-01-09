package bk;

import jk.p;
import kotlin.jvm.internal.r;
import xj.e0;
import xj.p;
/* compiled from: Continuation.kt */
/* loaded from: classes5.dex */
public final class g {
    public static final <R, T> void a(p<? super R, ? super e<? super T>, ? extends Object> pVar, R r10, e<? super T> completion) {
        e a10;
        e c10;
        r.g(pVar, "<this>");
        r.g(completion, "completion");
        a10 = ck.b.a(pVar, r10, completion);
        c10 = ck.b.c(a10);
        p.a aVar = xj.p.f54856b;
        c10.resumeWith(xj.p.b(e0.f54843a));
    }
}

package kotlinx.serialization.json;

import xj.e0;
/* compiled from: Json.kt */
/* loaded from: classes5.dex */
public final class o {
    public static final a a(a from, jk.l<? super d, e0> builderAction) {
        kotlin.jvm.internal.r.g(from, "from");
        kotlin.jvm.internal.r.g(builderAction, "builderAction");
        d dVar = new d(from);
        builderAction.invoke(dVar);
        return new n(dVar.a(), dVar.b());
    }

    public static /* synthetic */ a b(a aVar, jk.l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = a.f48137d;
        }
        return a(aVar, lVar);
    }
}

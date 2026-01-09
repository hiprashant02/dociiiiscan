package okhttp3;

import jk.l;
import kotlin.jvm.internal.r;
import okhttp3.Interceptor;
/* compiled from: Interceptor.kt */
/* loaded from: classes5.dex */
public final class Interceptor$Companion$invoke$1 implements Interceptor {
    final /* synthetic */ l<Interceptor.Chain, Response> $block;

    /* JADX WARN: Multi-variable type inference failed */
    public Interceptor$Companion$invoke$1(l<? super Interceptor.Chain, Response> lVar) {
        this.$block = lVar;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain it2) {
        r.g(it2, "it");
        return this.$block.invoke(it2);
    }
}

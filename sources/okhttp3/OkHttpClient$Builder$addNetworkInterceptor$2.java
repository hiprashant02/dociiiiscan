package okhttp3;

import jk.l;
import kotlin.jvm.internal.r;
import okhttp3.Interceptor;
/* compiled from: OkHttpClient.kt */
/* loaded from: classes5.dex */
public final class OkHttpClient$Builder$addNetworkInterceptor$2 implements Interceptor {
    final /* synthetic */ l<Interceptor.Chain, Response> $block;

    /* JADX WARN: Multi-variable type inference failed */
    public OkHttpClient$Builder$addNetworkInterceptor$2(l<? super Interceptor.Chain, Response> lVar) {
        this.$block = lVar;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        r.g(chain, "chain");
        return this.$block.invoke(chain);
    }
}

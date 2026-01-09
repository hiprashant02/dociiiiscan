package zendesk.support;

import bj.g;
import okhttp3.Interceptor;
import okhttp3.Response;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class HelpCenterCachingInterceptor implements Interceptor {
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        Response proceed = chain.proceed(chain.request());
        if (g.b(proceed.headers().get("X-ZD-Cache-Control"))) {
            return proceed.newBuilder().header("Cache-Control", proceed.header("X-ZD-Cache-Control")).build();
        }
        return proceed;
    }
}

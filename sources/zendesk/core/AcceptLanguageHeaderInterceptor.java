package zendesk.core;

import android.content.Context;
import bj.d;
import bj.g;
import java.util.Locale;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class AcceptLanguageHeaderInterceptor implements Interceptor {
    private Context context;

    public AcceptLanguageHeaderInterceptor(Context context) {
        this.context = context;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        Locale currentLocale = DeviceInfo.getCurrentLocale(this.context);
        if (g.d(request.header(Constants.ACCEPT_LANGUAGE)) && currentLocale != null) {
            return chain.proceed(request.newBuilder().addHeader(Constants.ACCEPT_LANGUAGE, d.d(currentLocale)).build());
        }
        return chain.proceed(request);
    }
}

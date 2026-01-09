package zendesk.core;

import dagger.internal.b;
import dagger.internal.d;
import okhttp3.logging.HttpLoggingInterceptor;
/* loaded from: classes5.dex */
public final class ZendeskApplicationModule_ProvideHttpLoggingInterceptorFactory implements b<HttpLoggingInterceptor> {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static final class InstanceHolder {
        private static final ZendeskApplicationModule_ProvideHttpLoggingInterceptorFactory INSTANCE = new ZendeskApplicationModule_ProvideHttpLoggingInterceptorFactory();

        private InstanceHolder() {
        }
    }

    public static ZendeskApplicationModule_ProvideHttpLoggingInterceptorFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static HttpLoggingInterceptor provideHttpLoggingInterceptor() {
        return (HttpLoggingInterceptor) d.e(ZendeskApplicationModule.provideHttpLoggingInterceptor());
    }

    @Override // vj.a
    public HttpLoggingInterceptor get() {
        return provideHttpLoggingInterceptor();
    }
}

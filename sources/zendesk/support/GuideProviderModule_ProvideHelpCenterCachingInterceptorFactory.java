package zendesk.support;

import dagger.internal.b;
import dagger.internal.d;
/* loaded from: classes5.dex */
public final class GuideProviderModule_ProvideHelpCenterCachingInterceptorFactory implements b<HelpCenterCachingInterceptor> {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static final class InstanceHolder {
        private static final GuideProviderModule_ProvideHelpCenterCachingInterceptorFactory INSTANCE = new GuideProviderModule_ProvideHelpCenterCachingInterceptorFactory();

        private InstanceHolder() {
        }
    }

    public static GuideProviderModule_ProvideHelpCenterCachingInterceptorFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static HelpCenterCachingInterceptor provideHelpCenterCachingInterceptor() {
        return (HelpCenterCachingInterceptor) d.e(GuideProviderModule.provideHelpCenterCachingInterceptor());
    }

    @Override // vj.a
    public HelpCenterCachingInterceptor get() {
        return provideHelpCenterCachingInterceptor();
    }
}

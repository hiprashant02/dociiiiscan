package zendesk.support;

import dagger.internal.b;
import dagger.internal.d;
import zendesk.core.ZendeskLocaleConverter;
/* loaded from: classes5.dex */
public final class GuideProviderModule_ProvideZendeskLocaleConverterFactory implements b<ZendeskLocaleConverter> {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static final class InstanceHolder {
        private static final GuideProviderModule_ProvideZendeskLocaleConverterFactory INSTANCE = new GuideProviderModule_ProvideZendeskLocaleConverterFactory();

        private InstanceHolder() {
        }
    }

    public static GuideProviderModule_ProvideZendeskLocaleConverterFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ZendeskLocaleConverter provideZendeskLocaleConverter() {
        return (ZendeskLocaleConverter) d.e(GuideProviderModule.provideZendeskLocaleConverter());
    }

    @Override // vj.a
    public ZendeskLocaleConverter get() {
        return provideZendeskLocaleConverter();
    }
}

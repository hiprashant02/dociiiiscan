package zendesk.support;

import dagger.internal.d;
import dagger.internal.e;
import java.util.Locale;
import vj.a;
import zendesk.core.BlipsProvider;
import zendesk.core.CoreModule;
import zendesk.core.CoreModule_GetBlipsProviderFactory;
import zendesk.core.CoreModule_GetRestServiceProviderFactory;
import zendesk.core.CoreModule_GetSessionStorageFactory;
import zendesk.core.CoreModule_GetSettingsProviderFactory;
import zendesk.core.RestServiceProvider;
import zendesk.core.SessionStorage;
import zendesk.core.SettingsProvider;
import zendesk.core.ZendeskLocaleConverter;
/* loaded from: classes5.dex */
final class DaggerGuideSdkProvidersComponent {

    /* loaded from: classes5.dex */
    static final class Builder {
        private CoreModule coreModule;
        private GuideProviderModule guideProviderModule;

        public GuideSdkProvidersComponent build() {
            d.a(this.coreModule, CoreModule.class);
            d.a(this.guideProviderModule, GuideProviderModule.class);
            return new GuideSdkProvidersComponentImpl(this.coreModule, this.guideProviderModule);
        }

        public Builder coreModule(CoreModule coreModule) {
            this.coreModule = (CoreModule) d.b(coreModule);
            return this;
        }

        public Builder guideProviderModule(GuideProviderModule guideProviderModule) {
            this.guideProviderModule = (GuideProviderModule) d.b(guideProviderModule);
            return this;
        }

        private Builder() {
        }
    }

    /* loaded from: classes5.dex */
    private static final class GuideSdkProvidersComponentImpl implements GuideSdkProvidersComponent {
        private a<BlipsProvider> getBlipsProvider;
        private a<RestServiceProvider> getRestServiceProvider;
        private a<SessionStorage> getSessionStorageProvider;
        private a<SettingsProvider> getSettingsProvider;
        private final GuideSdkProvidersComponentImpl guideSdkProvidersComponentImpl;
        private a<ArticleVoteStorage> provideArticleVoteStorageProvider;
        private a<HelpCenterCachingNetworkConfig> provideCustomNetworkConfigProvider;
        private a<Locale> provideDeviceLocaleProvider;
        private a<GuideModule> provideGuideModuleProvider;
        private a<HelpCenterCachingInterceptor> provideHelpCenterCachingInterceptorProvider;
        private a<HelpCenterProvider> provideHelpCenterProvider;
        private a<HelpCenterSessionCache> provideHelpCenterSessionCacheProvider;
        private a<HelpCenterSettingsProvider> provideSettingsProvider;
        private a<ZendeskHelpCenterService> provideZendeskHelpCenterServiceProvider;
        private a<ZendeskLocaleConverter> provideZendeskLocaleConverterProvider;
        private a<HelpCenterBlipsProvider> providesHelpCenterBlipsProvider;
        private a<HelpCenterService> providesHelpCenterServiceProvider;

        private void initialize(CoreModule coreModule, GuideProviderModule guideProviderModule) {
            this.getSettingsProvider = CoreModule_GetSettingsProviderFactory.create(coreModule);
            this.provideZendeskLocaleConverterProvider = dagger.internal.a.a(GuideProviderModule_ProvideZendeskLocaleConverterFactory.create());
            a<Locale> a10 = dagger.internal.a.a(GuideProviderModule_ProvideDeviceLocaleFactory.create(guideProviderModule));
            this.provideDeviceLocaleProvider = a10;
            this.provideSettingsProvider = dagger.internal.a.a(GuideProviderModule_ProvideSettingsProviderFactory.create(guideProviderModule, this.getSettingsProvider, this.provideZendeskLocaleConverterProvider, a10));
            CoreModule_GetBlipsProviderFactory create = CoreModule_GetBlipsProviderFactory.create(coreModule);
            this.getBlipsProvider = create;
            this.providesHelpCenterBlipsProvider = dagger.internal.a.a(GuideProviderModule_ProvidesHelpCenterBlipsProviderFactory.create(guideProviderModule, create, this.provideDeviceLocaleProvider));
            this.getRestServiceProvider = CoreModule_GetRestServiceProviderFactory.create(coreModule);
            a<HelpCenterCachingInterceptor> a11 = e.a(GuideProviderModule_ProvideHelpCenterCachingInterceptorFactory.create());
            this.provideHelpCenterCachingInterceptorProvider = a11;
            a<HelpCenterCachingNetworkConfig> a12 = e.a(GuideProviderModule_ProvideCustomNetworkConfigFactory.create(a11));
            this.provideCustomNetworkConfigProvider = a12;
            a<HelpCenterService> a13 = dagger.internal.a.a(GuideProviderModule_ProvidesHelpCenterServiceFactory.create(this.getRestServiceProvider, a12));
            this.providesHelpCenterServiceProvider = a13;
            this.provideZendeskHelpCenterServiceProvider = dagger.internal.a.a(GuideProviderModule_ProvideZendeskHelpCenterServiceFactory.create(a13, this.provideZendeskLocaleConverterProvider));
            a<HelpCenterSessionCache> a14 = dagger.internal.a.a(GuideProviderModule_ProvideHelpCenterSessionCacheFactory.create());
            this.provideHelpCenterSessionCacheProvider = a14;
            this.provideHelpCenterProvider = dagger.internal.a.a(GuideProviderModule_ProvideHelpCenterProviderFactory.create(guideProviderModule, this.provideSettingsProvider, this.providesHelpCenterBlipsProvider, this.provideZendeskHelpCenterServiceProvider, a14));
            CoreModule_GetSessionStorageFactory create2 = CoreModule_GetSessionStorageFactory.create(coreModule);
            this.getSessionStorageProvider = create2;
            a<ArticleVoteStorage> a15 = dagger.internal.a.a(GuideProviderModule_ProvideArticleVoteStorageFactory.create(create2));
            this.provideArticleVoteStorageProvider = a15;
            this.provideGuideModuleProvider = dagger.internal.a.a(GuideProviderModule_ProvideGuideModuleFactory.create(guideProviderModule, this.provideHelpCenterProvider, this.provideSettingsProvider, this.providesHelpCenterBlipsProvider, a15, this.getRestServiceProvider));
        }

        private Guide injectGuide(Guide guide) {
            Guide_MembersInjector.injectGuideModule(guide, this.provideGuideModuleProvider.get());
            Guide_MembersInjector.injectBlipsProvider(guide, this.providesHelpCenterBlipsProvider.get());
            return guide;
        }

        @Override // zendesk.support.GuideSdkProvidersComponent
        public Guide inject(Guide guide) {
            return injectGuide(guide);
        }

        private GuideSdkProvidersComponentImpl(CoreModule coreModule, GuideProviderModule guideProviderModule) {
            this.guideSdkProvidersComponentImpl = this;
            initialize(coreModule, guideProviderModule);
        }
    }

    private DaggerGuideSdkProvidersComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }
}

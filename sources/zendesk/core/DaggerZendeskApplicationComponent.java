package zendesk.core;

import android.content.Context;
import android.net.ConnectivityManager;
import com.google.gson.Gson;
import dagger.internal.d;
import dagger.internal.e;
import dp.y;
import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import okhttp3.Cache;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import vj.a;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public final class DaggerZendeskApplicationComponent {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static final class Builder {
        private ZendeskApplicationModule zendeskApplicationModule;
        private ZendeskNetworkModule zendeskNetworkModule;

        public ZendeskApplicationComponent build() {
            d.a(this.zendeskApplicationModule, ZendeskApplicationModule.class);
            if (this.zendeskNetworkModule == null) {
                this.zendeskNetworkModule = new ZendeskNetworkModule();
            }
            return new ZendeskApplicationComponentImpl(this.zendeskApplicationModule, this.zendeskNetworkModule);
        }

        public Builder zendeskApplicationModule(ZendeskApplicationModule zendeskApplicationModule) {
            this.zendeskApplicationModule = (ZendeskApplicationModule) d.b(zendeskApplicationModule);
            return this;
        }

        public Builder zendeskNetworkModule(ZendeskNetworkModule zendeskNetworkModule) {
            this.zendeskNetworkModule = (ZendeskNetworkModule) d.b(zendeskNetworkModule);
            return this;
        }

        @Deprecated
        public Builder zendeskProvidersModule(ZendeskProvidersModule zendeskProvidersModule) {
            d.b(zendeskProvidersModule);
            return this;
        }

        @Deprecated
        public Builder zendeskStorageModule(ZendeskStorageModule zendeskStorageModule) {
            d.b(zendeskStorageModule);
            return this;
        }

        private Builder() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static final class ZendeskApplicationComponentImpl implements ZendeskApplicationComponent {
        private a<ActionHandlerRegistry> actionHandlerRegistryProvider;
        private a<AcceptLanguageHeaderInterceptor> provideAcceptLanguageHeaderInterceptorProvider;
        private a<ZendeskAccessInterceptor> provideAccessInterceptorProvider;
        private a<AccessProvider> provideAccessProvider;
        private a<AccessService> provideAccessServiceProvider;
        private a<BaseStorage> provideAdditionalSdkBaseStorageProvider;
        private a<ApplicationConfiguration> provideApplicationConfigurationProvider;
        private a<Context> provideApplicationContextProvider;
        private a<ZendeskAuthHeaderInterceptor> provideAuthHeaderInterceptorProvider;
        private a<AuthenticationProvider> provideAuthProvider;
        private a<Serializer> provideBase64SerializerProvider;
        private a<OkHttpClient> provideBaseOkHttpClientProvider;
        private a<BlipsService> provideBlipsServiceProvider;
        private a<Cache> provideCacheProvider;
        private a<CachingInterceptor> provideCachingInterceptorProvider;
        private a<OkHttpClient> provideCoreOkHttpClientProvider;
        private a<y> provideCoreRetrofitProvider;
        private a<CoreModule> provideCoreSdkModuleProvider;
        private a<CoreSettingsStorage> provideCoreSettingsStorageProvider;
        private a<DeviceInfo> provideDeviceInfoProvider;
        private a<ScheduledExecutorService> provideExecutorProvider;
        private a<ExecutorService> provideExecutorServiceProvider;
        private a<Gson> provideGsonProvider;
        private a<HttpLoggingInterceptor> provideHttpLoggingInterceptorProvider;
        private a<BaseStorage> provideIdentityBaseStorageProvider;
        private a<IdentityManager> provideIdentityManagerProvider;
        private a<IdentityStorage> provideIdentityStorageProvider;
        private a<SharedPreferencesStorage> provideLegacyIdentityBaseStorageProvider;
        private a<LegacyIdentityMigrator> provideLegacyIdentityStorageProvider;
        private a<SharedPreferencesStorage> provideLegacyPushBaseStorageProvider;
        private a<MachineIdStorage> provideMachineIdStorageProvider;
        private a<OkHttpClient> provideMediaOkHttpClientProvider;
        private a<MemoryCache> provideMemoryCacheProvider;
        private a<OkHttpClient> provideOkHttpClientProvider;
        private a<ProviderStore> provideProviderStoreProvider;
        private a<PushDeviceIdStorage> providePushDeviceIdStorageProvider;
        private a<ZendeskPushInterceptor> providePushInterceptorProvider;
        private a<y> providePushProviderRetrofitProvider;
        private a<PushRegistrationProvider> providePushRegistrationProvider;
        private a<PushRegistrationProviderInternal> providePushRegistrationProviderInternalProvider;
        private a<PushRegistrationService> providePushRegistrationServiceProvider;
        private a<RestServiceProvider> provideRestServiceProvider;
        private a<y> provideRetrofitProvider;
        private a<BaseStorage> provideSdkBaseStorageProvider;
        private a<SettingsProvider> provideSdkSettingsProvider;
        private a<SdkSettingsProviderInternal> provideSdkSettingsProviderInternalProvider;
        private a<SdkSettingsService> provideSdkSettingsServiceProvider;
        private a<Storage> provideSdkStorageProvider;
        private a<Serializer> provideSerializerProvider;
        private a<SessionStorage> provideSessionStorageProvider;
        private a<BaseStorage> provideSettingsBaseStorageProvider;
        private a<ZendeskSettingsInterceptor> provideSettingsInterceptorProvider;
        private a<SettingsStorage> provideSettingsStorageProvider;
        private a<UserProvider> provideUserProvider;
        private a<UserService> provideUserServiceProvider;
        private a<ZendeskOauthIdHeaderInterceptor> provideZendeskBasicHeadersInterceptorProvider;
        private a<ZendeskLocaleConverter> provideZendeskLocaleConverterProvider;
        private a<ZendeskShadow> provideZendeskProvider;
        private a<ZendeskSettingsProvider> provideZendeskSdkSettingsProvider;
        private a<ZendeskUnauthorizedInterceptor> provideZendeskUnauthorizedInterceptorProvider;
        private a<BlipsCoreProvider> providerBlipsCoreProvider;
        private a<BlipsProvider> providerBlipsProvider;
        private a<ConnectivityManager> providerConnectivityManagerProvider;
        private a<NetworkInfoProvider> providerNetworkInfoProvider;
        private a<ZendeskBlipsProvider> providerZendeskBlipsProvider;
        private a<AcceptHeaderInterceptor> providesAcceptHeaderInterceptorProvider;
        private a<File> providesBelvedereDirProvider;
        private a<File> providesCacheDirProvider;
        private a<File> providesDataDirProvider;
        private a<BaseStorage> providesDiskLruStorageProvider;
        private a<UserAgentAndClientHeadersInterceptor> providesUserAgentHeaderInterceptorProvider;
        private final ZendeskApplicationComponentImpl zendeskApplicationComponentImpl;

        private void initialize(ZendeskApplicationModule zendeskApplicationModule, ZendeskNetworkModule zendeskNetworkModule) {
            this.provideApplicationContextProvider = dagger.internal.a.a(ZendeskApplicationModule_ProvideApplicationContextFactory.create(zendeskApplicationModule));
            a<Gson> a10 = e.a(ZendeskApplicationModule_ProvideGsonFactory.create());
            this.provideGsonProvider = a10;
            a<Serializer> a11 = dagger.internal.a.a(ZendeskStorageModule_ProvideSerializerFactory.create(a10));
            this.provideSerializerProvider = a11;
            a<BaseStorage> a12 = dagger.internal.a.a(ZendeskStorageModule_ProvideSettingsBaseStorageFactory.create(this.provideApplicationContextProvider, a11));
            this.provideSettingsBaseStorageProvider = a12;
            this.provideSettingsStorageProvider = dagger.internal.a.a(ZendeskStorageModule_ProvideSettingsStorageFactory.create(a12));
            a<BaseStorage> a13 = dagger.internal.a.a(ZendeskStorageModule_ProvideIdentityBaseStorageFactory.create(this.provideApplicationContextProvider, this.provideSerializerProvider));
            this.provideIdentityBaseStorageProvider = a13;
            this.provideIdentityStorageProvider = dagger.internal.a.a(ZendeskStorageModule_ProvideIdentityStorageFactory.create(a13));
            this.provideAdditionalSdkBaseStorageProvider = dagger.internal.a.a(ZendeskStorageModule_ProvideAdditionalSdkBaseStorageFactory.create(this.provideApplicationContextProvider, this.provideSerializerProvider));
            a<File> a14 = dagger.internal.a.a(ZendeskStorageModule_ProvidesCacheDirFactory.create(this.provideApplicationContextProvider));
            this.providesCacheDirProvider = a14;
            this.providesDiskLruStorageProvider = dagger.internal.a.a(ZendeskStorageModule_ProvidesDiskLruStorageFactory.create(a14, this.provideSerializerProvider));
            this.provideCacheProvider = dagger.internal.a.a(ZendeskStorageModule_ProvideCacheFactory.create(this.providesCacheDirProvider));
            this.providesDataDirProvider = dagger.internal.a.a(ZendeskStorageModule_ProvidesDataDirFactory.create(this.provideApplicationContextProvider));
            a<File> a15 = dagger.internal.a.a(ZendeskStorageModule_ProvidesBelvedereDirFactory.create(this.provideApplicationContextProvider));
            this.providesBelvedereDirProvider = a15;
            this.provideSessionStorageProvider = dagger.internal.a.a(ZendeskStorageModule_ProvideSessionStorageFactory.create(this.provideIdentityStorageProvider, this.provideAdditionalSdkBaseStorageProvider, this.providesDiskLruStorageProvider, this.provideCacheProvider, this.providesCacheDirProvider, this.providesDataDirProvider, a15));
            this.provideSdkBaseStorageProvider = dagger.internal.a.a(ZendeskStorageModule_ProvideSdkBaseStorageFactory.create(this.provideApplicationContextProvider, this.provideSerializerProvider));
            a<MemoryCache> a16 = dagger.internal.a.a(ZendeskStorageModule_ProvideMemoryCacheFactory.create());
            this.provideMemoryCacheProvider = a16;
            this.provideSdkStorageProvider = dagger.internal.a.a(ZendeskStorageModule_ProvideSdkStorageFactory.create(this.provideSettingsStorageProvider, this.provideSessionStorageProvider, this.provideSdkBaseStorageProvider, a16));
            this.provideLegacyIdentityBaseStorageProvider = dagger.internal.a.a(ZendeskStorageModule_ProvideLegacyIdentityBaseStorageFactory.create(this.provideApplicationContextProvider, this.provideSerializerProvider));
            this.provideLegacyPushBaseStorageProvider = dagger.internal.a.a(ZendeskStorageModule_ProvideLegacyPushBaseStorageFactory.create(this.provideApplicationContextProvider, this.provideSerializerProvider));
            this.provideIdentityManagerProvider = dagger.internal.a.a(ZendeskStorageModule_ProvideIdentityManagerFactory.create(this.provideIdentityStorageProvider));
            a<PushDeviceIdStorage> a17 = dagger.internal.a.a(ZendeskStorageModule_ProvidePushDeviceIdStorageFactory.create(this.provideAdditionalSdkBaseStorageProvider));
            this.providePushDeviceIdStorageProvider = a17;
            this.provideLegacyIdentityStorageProvider = dagger.internal.a.a(ZendeskStorageModule_ProvideLegacyIdentityStorageFactory.create(this.provideLegacyIdentityBaseStorageProvider, this.provideLegacyPushBaseStorageProvider, this.provideIdentityStorageProvider, this.provideIdentityManagerProvider, a17));
            this.provideApplicationConfigurationProvider = dagger.internal.a.a(ZendeskApplicationModule_ProvideApplicationConfigurationFactory.create(zendeskApplicationModule));
            this.provideHttpLoggingInterceptorProvider = e.a(ZendeskApplicationModule_ProvideHttpLoggingInterceptorFactory.create());
            this.provideZendeskBasicHeadersInterceptorProvider = e.a(ZendeskNetworkModule_ProvideZendeskBasicHeadersInterceptorFactory.create(zendeskNetworkModule, this.provideApplicationConfigurationProvider));
            this.providesUserAgentHeaderInterceptorProvider = e.a(ZendeskNetworkModule_ProvidesUserAgentHeaderInterceptorFactory.create(zendeskNetworkModule));
            a<ScheduledExecutorService> a18 = dagger.internal.a.a(ZendeskApplicationModule_ProvideExecutorFactory.create());
            this.provideExecutorProvider = a18;
            a<ExecutorService> a19 = dagger.internal.a.a(ZendeskApplicationModule_ProvideExecutorServiceFactory.create(a18));
            this.provideExecutorServiceProvider = a19;
            this.provideBaseOkHttpClientProvider = dagger.internal.a.a(ZendeskNetworkModule_ProvideBaseOkHttpClientFactory.create(zendeskNetworkModule, this.provideHttpLoggingInterceptorProvider, this.provideZendeskBasicHeadersInterceptorProvider, this.providesUserAgentHeaderInterceptorProvider, a19));
            this.provideAcceptLanguageHeaderInterceptorProvider = e.a(ZendeskNetworkModule_ProvideAcceptLanguageHeaderInterceptorFactory.create(this.provideApplicationContextProvider));
            a<AcceptHeaderInterceptor> a20 = e.a(ZendeskNetworkModule_ProvidesAcceptHeaderInterceptorFactory.create());
            this.providesAcceptHeaderInterceptorProvider = a20;
            a<OkHttpClient> a21 = dagger.internal.a.a(ZendeskNetworkModule_ProvideCoreOkHttpClientFactory.create(zendeskNetworkModule, this.provideBaseOkHttpClientProvider, this.provideAcceptLanguageHeaderInterceptorProvider, a20));
            this.provideCoreOkHttpClientProvider = a21;
            a<y> a22 = dagger.internal.a.a(ZendeskNetworkModule_ProvideCoreRetrofitFactory.create(this.provideApplicationConfigurationProvider, this.provideGsonProvider, a21));
            this.provideCoreRetrofitProvider = a22;
            this.provideBlipsServiceProvider = dagger.internal.a.a(ZendeskProvidersModule_ProvideBlipsServiceFactory.create(a22));
            this.provideDeviceInfoProvider = dagger.internal.a.a(ZendeskApplicationModule_ProvideDeviceInfoFactory.create(this.provideApplicationContextProvider));
            this.provideBase64SerializerProvider = e.a(ZendeskApplicationModule_ProvideBase64SerializerFactory.create(zendeskApplicationModule, this.provideSerializerProvider));
            a<CoreSettingsStorage> a23 = dagger.internal.a.a(ZendeskStorageModule_ProvideCoreSettingsStorageFactory.create(this.provideSettingsStorageProvider));
            this.provideCoreSettingsStorageProvider = a23;
            a<ZendeskBlipsProvider> a24 = dagger.internal.a.a(ZendeskProvidersModule_ProviderZendeskBlipsProviderFactory.create(this.provideBlipsServiceProvider, this.provideDeviceInfoProvider, this.provideBase64SerializerProvider, this.provideIdentityManagerProvider, this.provideApplicationConfigurationProvider, a23, this.provideExecutorServiceProvider));
            this.providerZendeskBlipsProvider = a24;
            this.providerBlipsCoreProvider = dagger.internal.a.a(ZendeskProvidersModule_ProviderBlipsCoreProviderFactory.create(a24));
            a<ZendeskAuthHeaderInterceptor> a25 = e.a(ZendeskNetworkModule_ProvideAuthHeaderInterceptorFactory.create(this.provideIdentityManagerProvider));
            this.provideAuthHeaderInterceptorProvider = a25;
            a<y> a26 = dagger.internal.a.a(ZendeskNetworkModule_ProvidePushProviderRetrofitFactory.create(this.provideApplicationConfigurationProvider, this.provideGsonProvider, this.provideCoreOkHttpClientProvider, a25));
            this.providePushProviderRetrofitProvider = a26;
            this.providePushRegistrationServiceProvider = e.a(ZendeskProvidersModule_ProvidePushRegistrationServiceFactory.create(a26));
            this.provideSdkSettingsServiceProvider = e.a(ZendeskProvidersModule_ProvideSdkSettingsServiceFactory.create(this.provideCoreRetrofitProvider));
            this.actionHandlerRegistryProvider = dagger.internal.a.a(ZendeskProvidersModule_ActionHandlerRegistryFactory.create());
            a<ZendeskLocaleConverter> a27 = dagger.internal.a.a(ZendeskApplicationModule_ProvideZendeskLocaleConverterFactory.create(zendeskApplicationModule));
            this.provideZendeskLocaleConverterProvider = a27;
            a<ZendeskSettingsProvider> a28 = dagger.internal.a.a(ZendeskProvidersModule_ProvideZendeskSdkSettingsProviderFactory.create(this.provideSdkSettingsServiceProvider, this.provideSettingsStorageProvider, this.provideCoreSettingsStorageProvider, this.actionHandlerRegistryProvider, this.provideSerializerProvider, a27, this.provideApplicationConfigurationProvider, this.provideApplicationContextProvider));
            this.provideZendeskSdkSettingsProvider = a28;
            a<SettingsProvider> a29 = dagger.internal.a.a(ZendeskProvidersModule_ProvideSdkSettingsProviderFactory.create(a28));
            this.provideSdkSettingsProvider = a29;
            this.providePushRegistrationProvider = dagger.internal.a.a(ZendeskProvidersModule_ProvidePushRegistrationProviderFactory.create(this.providePushRegistrationServiceProvider, this.provideIdentityManagerProvider, a29, this.providerBlipsCoreProvider, this.providePushDeviceIdStorageProvider, this.provideApplicationContextProvider));
            a<AccessService> a30 = e.a(ZendeskProvidersModule_ProvideAccessServiceFactory.create(this.provideCoreRetrofitProvider));
            this.provideAccessServiceProvider = a30;
            a<AccessProvider> a31 = dagger.internal.a.a(ZendeskProvidersModule_ProvideAccessProviderFactory.create(this.provideIdentityManagerProvider, a30));
            this.provideAccessProvider = a31;
            this.provideAccessInterceptorProvider = e.a(ZendeskNetworkModule_ProvideAccessInterceptorFactory.create(this.provideIdentityManagerProvider, a31, this.provideSdkStorageProvider, this.provideCoreSettingsStorageProvider));
            this.provideZendeskUnauthorizedInterceptorProvider = e.a(ZendeskNetworkModule_ProvideZendeskUnauthorizedInterceptorFactory.create(this.provideSessionStorageProvider, this.provideIdentityManagerProvider));
            a<SdkSettingsProviderInternal> a32 = dagger.internal.a.a(ZendeskProvidersModule_ProvideSdkSettingsProviderInternalFactory.create(this.provideZendeskSdkSettingsProvider));
            this.provideSdkSettingsProviderInternalProvider = a32;
            this.provideSettingsInterceptorProvider = e.a(ZendeskNetworkModule_ProvideSettingsInterceptorFactory.create(a32, this.provideSettingsStorageProvider));
            a<PushRegistrationProviderInternal> a33 = dagger.internal.a.a(ZendeskProvidersModule_ProvidePushRegistrationProviderInternalFactory.create(this.providePushRegistrationProvider));
            this.providePushRegistrationProviderInternalProvider = a33;
            a<ZendeskPushInterceptor> a34 = e.a(ZendeskNetworkModule_ProvidePushInterceptorFactory.create(a33, this.providePushDeviceIdStorageProvider, this.provideIdentityStorageProvider));
            this.providePushInterceptorProvider = a34;
            a<OkHttpClient> a35 = dagger.internal.a.a(ZendeskNetworkModule_ProvideOkHttpClientFactory.create(zendeskNetworkModule, this.provideBaseOkHttpClientProvider, this.provideAccessInterceptorProvider, this.provideZendeskUnauthorizedInterceptorProvider, this.provideAuthHeaderInterceptorProvider, this.provideSettingsInterceptorProvider, this.providesAcceptHeaderInterceptorProvider, a34, this.provideCacheProvider));
            this.provideOkHttpClientProvider = a35;
            this.provideRetrofitProvider = dagger.internal.a.a(ZendeskNetworkModule_ProvideRetrofitFactory.create(this.provideApplicationConfigurationProvider, this.provideGsonProvider, a35));
            a<CachingInterceptor> a36 = e.a(ZendeskNetworkModule_ProvideCachingInterceptorFactory.create(this.providesDiskLruStorageProvider));
            this.provideCachingInterceptorProvider = a36;
            a<OkHttpClient> a37 = dagger.internal.a.a(ZendeskNetworkModule_ProvideMediaOkHttpClientFactory.create(zendeskNetworkModule, this.provideBaseOkHttpClientProvider, this.provideAccessInterceptorProvider, this.provideAuthHeaderInterceptorProvider, this.provideSettingsInterceptorProvider, a36, this.provideZendeskUnauthorizedInterceptorProvider));
            this.provideMediaOkHttpClientProvider = a37;
            this.provideRestServiceProvider = dagger.internal.a.a(ZendeskNetworkModule_ProvideRestServiceProviderFactory.create(zendeskNetworkModule, this.provideRetrofitProvider, a37, this.provideOkHttpClientProvider, this.provideCoreOkHttpClientProvider));
            this.providerBlipsProvider = dagger.internal.a.a(ZendeskProvidersModule_ProviderBlipsProviderFactory.create(this.providerZendeskBlipsProvider));
            a<ConnectivityManager> a38 = dagger.internal.a.a(ZendeskProvidersModule_ProviderConnectivityManagerFactory.create(this.provideApplicationContextProvider));
            this.providerConnectivityManagerProvider = a38;
            this.providerNetworkInfoProvider = dagger.internal.a.a(ZendeskProvidersModule_ProviderNetworkInfoProviderFactory.create(a38));
            this.provideAuthProvider = dagger.internal.a.a(ZendeskStorageModule_ProvideAuthProviderFactory.create(this.provideIdentityManagerProvider));
            a<MachineIdStorage> a39 = dagger.internal.a.a(ZendeskStorageModule_ProvideMachineIdStorageFactory.create(this.provideApplicationContextProvider));
            this.provideMachineIdStorageProvider = a39;
            this.provideCoreSdkModuleProvider = e.a(ZendeskProvidersModule_ProvideCoreSdkModuleFactory.create(this.provideSdkSettingsProvider, this.provideRestServiceProvider, this.providerBlipsProvider, this.provideSessionStorageProvider, this.providerNetworkInfoProvider, this.provideMemoryCacheProvider, this.actionHandlerRegistryProvider, this.provideExecutorProvider, this.provideApplicationContextProvider, this.provideAuthProvider, this.provideApplicationConfigurationProvider, this.providePushRegistrationProvider, a39));
            a<UserService> a40 = e.a(ZendeskProvidersModule_ProvideUserServiceFactory.create(this.provideRetrofitProvider));
            this.provideUserServiceProvider = a40;
            a<UserProvider> a41 = dagger.internal.a.a(ZendeskProvidersModule_ProvideUserProviderFactory.create(a40));
            this.provideUserProvider = a41;
            a<ProviderStore> a42 = dagger.internal.a.a(ZendeskProvidersModule_ProvideProviderStoreFactory.create(a41, this.providePushRegistrationProvider));
            this.provideProviderStoreProvider = a42;
            this.provideZendeskProvider = dagger.internal.a.a(ZendeskApplicationModule_ProvideZendeskFactory.create(this.provideSdkStorageProvider, this.provideLegacyIdentityStorageProvider, this.provideIdentityManagerProvider, this.providerBlipsCoreProvider, this.providePushRegistrationProvider, this.provideCoreSdkModuleProvider, a42));
        }

        @Override // zendesk.core.ZendeskApplicationComponent
        public ZendeskShadow zendeskShadow() {
            return this.provideZendeskProvider.get();
        }

        private ZendeskApplicationComponentImpl(ZendeskApplicationModule zendeskApplicationModule, ZendeskNetworkModule zendeskNetworkModule) {
            this.zendeskApplicationComponentImpl = this;
            initialize(zendeskApplicationModule, zendeskNetworkModule);
        }
    }

    private DaggerZendeskApplicationComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }
}

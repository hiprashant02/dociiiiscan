package zendesk.support.guide;

import jj.a;
import kp.b;
import okhttp3.OkHttpClient;
import zendesk.core.ActionHandlerRegistry;
import zendesk.core.ApplicationConfiguration;
import zendesk.core.NetworkInfoProvider;
import zendesk.support.ArticleVoteStorage;
import zendesk.support.HelpCenterProvider;
import zendesk.support.HelpCenterSettingsProvider;
/* loaded from: classes5.dex */
public final class ViewArticleActivity_MembersInjector implements a<ViewArticleActivity> {
    private final vj.a<ActionHandlerRegistry> actionHandlerRegistryProvider;
    private final vj.a<ApplicationConfiguration> applicationConfigurationProvider;
    private final vj.a<ArticleVoteStorage> articleVoteStorageProvider;
    private final vj.a<b> configurationHelperProvider;
    private final vj.a<HelpCenterProvider> helpCenterProvider;
    private final vj.a<NetworkInfoProvider> networkInfoProvider;
    private final vj.a<OkHttpClient> okHttpClientProvider;
    private final vj.a<HelpCenterSettingsProvider> settingsProvider;

    public ViewArticleActivity_MembersInjector(vj.a<OkHttpClient> aVar, vj.a<ApplicationConfiguration> aVar2, vj.a<HelpCenterProvider> aVar3, vj.a<ArticleVoteStorage> aVar4, vj.a<NetworkInfoProvider> aVar5, vj.a<HelpCenterSettingsProvider> aVar6, vj.a<ActionHandlerRegistry> aVar7, vj.a<b> aVar8) {
        this.okHttpClientProvider = aVar;
        this.applicationConfigurationProvider = aVar2;
        this.helpCenterProvider = aVar3;
        this.articleVoteStorageProvider = aVar4;
        this.networkInfoProvider = aVar5;
        this.settingsProvider = aVar6;
        this.actionHandlerRegistryProvider = aVar7;
        this.configurationHelperProvider = aVar8;
    }

    public static a<ViewArticleActivity> create(vj.a<OkHttpClient> aVar, vj.a<ApplicationConfiguration> aVar2, vj.a<HelpCenterProvider> aVar3, vj.a<ArticleVoteStorage> aVar4, vj.a<NetworkInfoProvider> aVar5, vj.a<HelpCenterSettingsProvider> aVar6, vj.a<ActionHandlerRegistry> aVar7, vj.a<b> aVar8) {
        return new ViewArticleActivity_MembersInjector(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8);
    }

    public static void injectActionHandlerRegistry(ViewArticleActivity viewArticleActivity, ActionHandlerRegistry actionHandlerRegistry) {
        viewArticleActivity.actionHandlerRegistry = actionHandlerRegistry;
    }

    public static void injectApplicationConfiguration(ViewArticleActivity viewArticleActivity, ApplicationConfiguration applicationConfiguration) {
        viewArticleActivity.applicationConfiguration = applicationConfiguration;
    }

    public static void injectArticleVoteStorage(ViewArticleActivity viewArticleActivity, ArticleVoteStorage articleVoteStorage) {
        viewArticleActivity.articleVoteStorage = articleVoteStorage;
    }

    public static void injectConfigurationHelper(ViewArticleActivity viewArticleActivity, b bVar) {
        viewArticleActivity.configurationHelper = bVar;
    }

    public static void injectHelpCenterProvider(ViewArticleActivity viewArticleActivity, HelpCenterProvider helpCenterProvider) {
        viewArticleActivity.helpCenterProvider = helpCenterProvider;
    }

    public static void injectNetworkInfoProvider(ViewArticleActivity viewArticleActivity, NetworkInfoProvider networkInfoProvider) {
        viewArticleActivity.networkInfoProvider = networkInfoProvider;
    }

    public static void injectOkHttpClient(ViewArticleActivity viewArticleActivity, OkHttpClient okHttpClient) {
        viewArticleActivity.okHttpClient = okHttpClient;
    }

    public static void injectSettingsProvider(ViewArticleActivity viewArticleActivity, HelpCenterSettingsProvider helpCenterSettingsProvider) {
        viewArticleActivity.settingsProvider = helpCenterSettingsProvider;
    }

    public void injectMembers(ViewArticleActivity viewArticleActivity) {
        injectOkHttpClient(viewArticleActivity, this.okHttpClientProvider.get());
        injectApplicationConfiguration(viewArticleActivity, this.applicationConfigurationProvider.get());
        injectHelpCenterProvider(viewArticleActivity, this.helpCenterProvider.get());
        injectArticleVoteStorage(viewArticleActivity, this.articleVoteStorageProvider.get());
        injectNetworkInfoProvider(viewArticleActivity, this.networkInfoProvider.get());
        injectSettingsProvider(viewArticleActivity, this.settingsProvider.get());
        injectActionHandlerRegistry(viewArticleActivity, this.actionHandlerRegistryProvider.get());
        injectConfigurationHelper(viewArticleActivity, this.configurationHelperProvider.get());
    }
}

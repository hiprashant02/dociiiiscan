package zendesk.support;

import jj.a;
import zendesk.core.ActionHandlerRegistry;
import zendesk.core.AuthenticationProvider;
/* loaded from: classes5.dex */
public final class Support_MembersInjector implements a<Support> {
    private final vj.a<ActionHandlerRegistry> actionHandlerRegistryProvider;
    private final vj.a<AuthenticationProvider> authenticationProvider;
    private final vj.a<SupportBlipsProvider> blipsProvider;
    private final vj.a<ProviderStore> providerStoreProvider;
    private final vj.a<RequestMigrator> requestMigratorProvider;
    private final vj.a<RequestProvider> requestProvider;
    private final vj.a<SupportModule> supportModuleProvider;

    public Support_MembersInjector(vj.a<ProviderStore> aVar, vj.a<SupportModule> aVar2, vj.a<RequestMigrator> aVar3, vj.a<SupportBlipsProvider> aVar4, vj.a<ActionHandlerRegistry> aVar5, vj.a<RequestProvider> aVar6, vj.a<AuthenticationProvider> aVar7) {
        this.providerStoreProvider = aVar;
        this.supportModuleProvider = aVar2;
        this.requestMigratorProvider = aVar3;
        this.blipsProvider = aVar4;
        this.actionHandlerRegistryProvider = aVar5;
        this.requestProvider = aVar6;
        this.authenticationProvider = aVar7;
    }

    public static a<Support> create(vj.a<ProviderStore> aVar, vj.a<SupportModule> aVar2, vj.a<RequestMigrator> aVar3, vj.a<SupportBlipsProvider> aVar4, vj.a<ActionHandlerRegistry> aVar5, vj.a<RequestProvider> aVar6, vj.a<AuthenticationProvider> aVar7) {
        return new Support_MembersInjector(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7);
    }

    public static void injectActionHandlerRegistry(Support support, ActionHandlerRegistry actionHandlerRegistry) {
        support.actionHandlerRegistry = actionHandlerRegistry;
    }

    public static void injectAuthenticationProvider(Support support, AuthenticationProvider authenticationProvider) {
        support.authenticationProvider = authenticationProvider;
    }

    public static void injectBlipsProvider(Support support, SupportBlipsProvider supportBlipsProvider) {
        support.blipsProvider = supportBlipsProvider;
    }

    public static void injectProviderStore(Support support, ProviderStore providerStore) {
        support.providerStore = providerStore;
    }

    public static void injectRequestMigrator(Support support, Object obj) {
        support.requestMigrator = (RequestMigrator) obj;
    }

    public static void injectRequestProvider(Support support, RequestProvider requestProvider) {
        support.requestProvider = requestProvider;
    }

    public static void injectSupportModule(Support support, SupportModule supportModule) {
        support.supportModule = supportModule;
    }

    public void injectMembers(Support support) {
        injectProviderStore(support, this.providerStoreProvider.get());
        injectSupportModule(support, this.supportModuleProvider.get());
        injectRequestMigrator(support, this.requestMigratorProvider.get());
        injectBlipsProvider(support, this.blipsProvider.get());
        injectActionHandlerRegistry(support, this.actionHandlerRegistryProvider.get());
        injectRequestProvider(support, this.requestProvider.get());
        injectAuthenticationProvider(support, this.authenticationProvider.get());
    }
}

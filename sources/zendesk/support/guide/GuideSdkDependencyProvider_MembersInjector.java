package zendesk.support.guide;

import jj.a;
import zendesk.core.ActionHandler;
import zendesk.core.ActionHandlerRegistry;
/* loaded from: classes5.dex */
public final class GuideSdkDependencyProvider_MembersInjector implements a<GuideSdkDependencyProvider> {
    private final vj.a<ActionHandler> actionHandlerProvider;
    private final vj.a<ActionHandlerRegistry> registryProvider;

    public GuideSdkDependencyProvider_MembersInjector(vj.a<ActionHandlerRegistry> aVar, vj.a<ActionHandler> aVar2) {
        this.registryProvider = aVar;
        this.actionHandlerProvider = aVar2;
    }

    public static a<GuideSdkDependencyProvider> create(vj.a<ActionHandlerRegistry> aVar, vj.a<ActionHandler> aVar2) {
        return new GuideSdkDependencyProvider_MembersInjector(aVar, aVar2);
    }

    public static void injectActionHandler(Object obj, ActionHandler actionHandler) {
        ((GuideSdkDependencyProvider) obj).actionHandler = actionHandler;
    }

    public static void injectRegistry(Object obj, ActionHandlerRegistry actionHandlerRegistry) {
        ((GuideSdkDependencyProvider) obj).registry = actionHandlerRegistry;
    }

    public void injectMembers(GuideSdkDependencyProvider guideSdkDependencyProvider) {
        injectRegistry(guideSdkDependencyProvider, this.registryProvider.get());
        injectActionHandler(guideSdkDependencyProvider, this.actionHandlerProvider.get());
    }
}

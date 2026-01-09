package zendesk.support.guide;

import dagger.internal.b;
import dagger.internal.d;
import zendesk.core.ActionHandler;
/* loaded from: classes5.dex */
public final class GuideSdkModule_ViewArticleActionHandlerFactory implements b<ActionHandler> {

    /* loaded from: classes5.dex */
    private static final class InstanceHolder {
        private static final GuideSdkModule_ViewArticleActionHandlerFactory INSTANCE = new GuideSdkModule_ViewArticleActionHandlerFactory();

        private InstanceHolder() {
        }
    }

    public static GuideSdkModule_ViewArticleActionHandlerFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ActionHandler viewArticleActionHandler() {
        return (ActionHandler) d.e(GuideSdkModule.viewArticleActionHandler());
    }

    @Override // vj.a
    public ActionHandler get() {
        return viewArticleActionHandler();
    }
}

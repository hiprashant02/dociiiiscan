package zendesk.support.request;

import bj.g;
import com.zendesk.logger.Logger;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import zendesk.support.AttachmentFile;
import zendesk.support.IdUtil;
import zendesk.support.SupportBlipsProvider;
import zendesk.support.SupportUiStorage;
import zendesk.support.request.AsyncMiddleware;
import zendesk.support.request.ComponentPersistence;
import zendesk.support.suas.Dispatcher;
import zendesk.support.suas.GetState;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class ActionInstallConfiguration implements AsyncMiddleware.AsyncAction {

    /* renamed from: af  reason: collision with root package name */
    private final ActionFactory f56708af;
    private final SupportBlipsProvider blipsProvider;
    private final Executor executor;
    private final Executor mainThreadExecutor;
    private final RequestConfiguration startConfig;
    private final SupportUiStorage supportUiStorage;

    /* renamed from: zendesk.support.request.ActionInstallConfiguration$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ AsyncMiddleware.Callback val$callback;
        final /* synthetic */ Dispatcher val$dispatcher;

        /* renamed from: zendesk.support.request.ActionInstallConfiguration$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes5.dex */
        class RunnableC07851 implements Runnable {
            final /* synthetic */ RequestConfiguration val$newConfig;

            RunnableC07851(RequestConfiguration requestConfiguration) {
                this.val$newConfig = requestConfiguration;
            }

            @Override // java.lang.Runnable
            public void run() {
                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                anonymousClass1.val$dispatcher.dispatch(ActionInstallConfiguration.this.f56708af.startConfig(this.val$newConfig));
                AnonymousClass1.this.val$callback.done();
            }
        }

        AnonymousClass1(Dispatcher dispatcher, AsyncMiddleware.Callback callback) {
            this.val$dispatcher = dispatcher;
            this.val$callback = callback;
        }

        @Override // java.lang.Runnable
        public void run() {
            List<AttachmentFile> arrayList;
            boolean b10 = g.b(ActionInstallConfiguration.this.startConfig.getRequestId());
            boolean b11 = g.b(ActionInstallConfiguration.this.startConfig.getLocalRequestId());
            String requestId = ActionInstallConfiguration.this.startConfig.getRequestId();
            String localRequestId = ActionInstallConfiguration.this.startConfig.getLocalRequestId();
            if (!b10 || !b11) {
                ComponentPersistence.RequestIdMapper requestIdMapper = (ComponentPersistence.RequestIdMapper) ActionInstallConfiguration.this.supportUiStorage.read(SupportUiStorage.REQUEST_MAPPER, ComponentPersistence.RequestIdMapper.class);
                if (requestIdMapper != null) {
                    if (b11) {
                        requestId = requestIdMapper.getRemoteId(localRequestId);
                    } else if (b10) {
                        localRequestId = requestIdMapper.getLocalId(requestId);
                    }
                }
                if (!g.b(localRequestId)) {
                    localRequestId = IdUtil.newStringId();
                }
            }
            String str = requestId;
            String str2 = localRequestId;
            if (g.b(str)) {
                ActionInstallConfiguration.this.blipsProvider.requestViewed(str);
            }
            Logger.b("RequestActivity", "Request information loaded from disk. Remote id: '%s'. Local id: '%s'", str, str2);
            if (g.d(str)) {
                arrayList = ActionInstallConfiguration.this.startConfig.getFilesAsAttachments();
            } else {
                arrayList = new ArrayList<>();
            }
            ActionInstallConfiguration.this.mainThreadExecutor.execute(new RunnableC07851(new RequestConfiguration(ActionInstallConfiguration.this.startConfig.getRequestSubject(), ActionInstallConfiguration.this.startConfig.getTags(), str, str2, ActionInstallConfiguration.this.startConfig.getRequestStatus(), ActionInstallConfiguration.this.startConfig.getCustomFields(), ActionInstallConfiguration.this.startConfig.getTicketFormId(), arrayList, ActionInstallConfiguration.this.startConfig.hasAgentReplies(), ActionInstallConfiguration.this.startConfig.getConfigurations())));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ActionInstallConfiguration(SupportUiStorage supportUiStorage, RequestConfiguration requestConfiguration, Executor executor, Executor executor2, ActionFactory actionFactory, SupportBlipsProvider supportBlipsProvider) {
        this.supportUiStorage = supportUiStorage;
        this.startConfig = requestConfiguration;
        this.executor = executor;
        this.mainThreadExecutor = executor2;
        this.f56708af = actionFactory;
        this.blipsProvider = supportBlipsProvider;
    }

    @Override // zendesk.support.request.AsyncMiddleware.AsyncAction
    public void execute(Dispatcher dispatcher, GetState getState, AsyncMiddleware.Callback callback) {
        this.executor.execute(new AnonymousClass1(dispatcher, callback));
    }

    @Override // zendesk.support.request.AsyncMiddleware.AsyncAction
    public void actionQueued(Dispatcher dispatcher, GetState getState) {
    }
}

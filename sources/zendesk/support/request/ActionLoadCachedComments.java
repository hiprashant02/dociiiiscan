package zendesk.support.request;

import bj.g;
import com.zendesk.logger.Logger;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import zendesk.belvedere.a;
import zendesk.belvedere.t;
import zendesk.support.SupportUiStorage;
import zendesk.support.request.AsyncMiddleware;
import zendesk.support.request.ComponentPersistence;
import zendesk.support.suas.Action;
import zendesk.support.suas.Dispatcher;
import zendesk.support.suas.GetState;
/* loaded from: classes5.dex */
class ActionLoadCachedComments implements AsyncMiddleware.AsyncAction {

    /* renamed from: af  reason: collision with root package name */
    private final ActionFactory f56709af;
    private final a belvedere;
    private final Executor executorService;
    private final String sdkVersion;
    private final SupportUiStorage supportUiStorage;

    /* loaded from: classes5.dex */
    static class LoadComments implements Runnable {

        /* renamed from: af  reason: collision with root package name */
        private final ActionFactory f56710af;
        private final a belvedere;
        private final AsyncMiddleware.Callback callback;
        private final Dispatcher dispatcher;

        /* renamed from: id  reason: collision with root package name */
        private final String f56711id;
        private final String sdkVersion;
        private final SupportUiStorage supportUiStorage;

        LoadComments(String str, Dispatcher dispatcher, AsyncMiddleware.Callback callback, SupportUiStorage supportUiStorage, ActionFactory actionFactory, a aVar, String str2) {
            this.f56711id = str;
            this.dispatcher = dispatcher;
            this.callback = callback;
            this.supportUiStorage = supportUiStorage;
            this.f56710af = actionFactory;
            this.belvedere = aVar;
            this.sdkVersion = str2;
        }

        private StateMessage findLocalAttachmentForMessage(StateMessage stateMessage, StateIdMapper stateIdMapper, a aVar, String str) {
            List<StateRequestAttachment> attachments = stateMessage.getAttachments();
            if (bj.a.i(attachments)) {
                ArrayList arrayList = new ArrayList(stateMessage.getAttachments().size());
                for (StateRequestAttachment stateRequestAttachment : attachments) {
                    if (stateIdMapper.hasRemoteId(Long.valueOf(stateRequestAttachment.getId()))) {
                        arrayList.add(updateAttachment(stateRequestAttachment, UtilsAttachment.getLocalFile(aVar, str, stateIdMapper.getRemoteId(Long.valueOf(stateRequestAttachment.getId())).longValue(), stateRequestAttachment.getName())));
                    } else {
                        arrayList.add(stateRequestAttachment);
                    }
                }
                return stateMessage.withAttachments(arrayList);
            }
            return stateMessage;
        }

        private StateRequestAttachment updateAttachment(StateRequestAttachment stateRequestAttachment, t tVar) {
            File file;
            String str;
            if (stateRequestAttachment.getSize() == tVar.f().length()) {
                file = tVar.f();
                str = tVar.m().toString();
            } else {
                file = null;
                str = null;
            }
            return stateRequestAttachment.newBuilder().setLocalFile(file).setLocalUri(str).build();
        }

        String getId() {
            return this.f56711id;
        }

        StateConversation resolveAttachments(StateConversation stateConversation) {
            ArrayList arrayList = new ArrayList(stateConversation.getMessages().size());
            for (StateMessage stateMessage : stateConversation.getMessages()) {
                arrayList.add(findLocalAttachmentForMessage(stateMessage, stateConversation.getAttachmentIdMapper(), this.belvedere, stateConversation.getLocalId()));
            }
            return stateConversation.newBuilder().setMessages(arrayList).build();
        }

        @Override // java.lang.Runnable
        public void run() {
            Action loadCommentsFromCacheError;
            ComponentPersistence.RequestPersistenceModel requestPersistenceModel = (ComponentPersistence.RequestPersistenceModel) this.supportUiStorage.read(this.f56711id, ComponentPersistence.RequestPersistenceModel.class);
            if (requestPersistenceModel != null && requestPersistenceModel.getConversation() != null) {
                if (this.sdkVersion.equals(requestPersistenceModel.getVersion())) {
                    Logger.b("RequestActivity", "Successfully loaded request from disk", new Object[0]);
                    loadCommentsFromCacheError = this.f56710af.loadCommentsFromCacheSuccess(resolveAttachments(requestPersistenceModel.getConversation()));
                } else {
                    Logger.b("RequestActivity", "Cached version doesn't match with SDK version. Ignoring cached data. [%s, %s]", requestPersistenceModel.getVersion(), "5.1.2");
                    loadCommentsFromCacheError = this.f56710af.loadCommentsFromCacheError();
                }
            } else {
                Logger.b("RequestActivity", "Unable to loaded request from disk", new Object[0]);
                loadCommentsFromCacheError = this.f56710af.loadCommentsFromCacheError();
            }
            this.dispatcher.dispatch(loadCommentsFromCacheError);
            this.callback.done();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ActionLoadCachedComments(ActionFactory actionFactory, SupportUiStorage supportUiStorage, a aVar, Executor executor, String str) {
        this.f56709af = actionFactory;
        this.supportUiStorage = supportUiStorage;
        this.belvedere = aVar;
        this.executorService = executor;
        this.sdkVersion = str;
    }

    @Override // zendesk.support.request.AsyncMiddleware.AsyncAction
    public void actionQueued(Dispatcher dispatcher, GetState getState) {
        dispatcher.dispatch(this.f56709af.loadCommentsFromCache());
    }

    @Override // zendesk.support.request.AsyncMiddleware.AsyncAction
    public void execute(Dispatcher dispatcher, GetState getState, AsyncMiddleware.Callback callback) {
        StateConversation fromState = StateConversation.fromState(getState.getState());
        if (g.b(fromState.getLocalId())) {
            this.executorService.execute(new LoadComments(fromState.getLocalId(), dispatcher, callback, this.supportUiStorage, this.f56709af, this.belvedere, this.sdkVersion));
            return;
        }
        dispatcher.dispatch(this.f56709af.skipAction());
        callback.done();
    }
}

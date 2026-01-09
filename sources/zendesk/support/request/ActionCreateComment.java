package zendesk.support.request;

import aj.a;
import aj.f;
import bj.g;
import com.zendesk.logger.Logger;
import java.util.ArrayList;
import java.util.List;
import zendesk.support.Comment;
import zendesk.support.CreateRequest;
import zendesk.support.EndUserComment;
import zendesk.support.Request;
import zendesk.support.RequestProvider;
import zendesk.support.request.AsyncMiddleware;
import zendesk.support.request.AttachmentUploadService;
import zendesk.support.suas.Dispatcher;
import zendesk.support.suas.GetState;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class ActionCreateComment implements AsyncMiddleware.AsyncAction {

    /* renamed from: af  reason: collision with root package name */
    private final ActionFactory f56706af;
    private f<AttachmentUploadService.AttachmentUploadResult> attachmentCallback;
    private final AttachmentUploadService attachmentUploader;
    private final StateMessage message;
    private final RequestProvider requestProvider;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.request.ActionCreateComment$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 extends f<AttachmentUploadService.AttachmentUploadResult> {
        final /* synthetic */ AsyncMiddleware.Callback val$callback;
        final /* synthetic */ StateConversation val$con;
        final /* synthetic */ StateConfig val$config;
        final /* synthetic */ Dispatcher val$dispatcher;

        AnonymousClass1(StateConversation stateConversation, StateConfig stateConfig, Dispatcher dispatcher, AsyncMiddleware.Callback callback) {
            this.val$con = stateConversation;
            this.val$config = stateConfig;
            this.val$dispatcher = dispatcher;
            this.val$callback = callback;
        }

        @Override // aj.f
        public void onError(a aVar) {
            Logger.k("RequestActivity", "Attachment upload error. '%s'. Message Id: %s", aVar.getReason(), Long.valueOf(ActionCreateComment.this.message.getId()));
            StateMessage withError = ActionCreateComment.this.message.withError(aVar);
            if (g.b(this.val$con.getRemoteId())) {
                this.val$dispatcher.dispatch(ActionCreateComment.this.f56706af.createCommentError(aVar, withError));
            } else {
                this.val$dispatcher.dispatch(ActionCreateComment.this.f56706af.createRequestError(aVar, withError));
            }
            this.val$callback.done();
        }

        @Override // aj.f
        public void onSuccess(AttachmentUploadService.AttachmentUploadResult attachmentUploadResult) {
            Logger.b("RequestActivity", "Attachments resolved and uploaded. Message Id: %s", Long.valueOf(ActionCreateComment.this.message.getId()));
            ActionCreateComment.this.createMessage(this.val$con, this.val$config, this.val$dispatcher, this.val$callback, attachmentUploadResult);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.request.ActionCreateComment$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass2 extends f<Comment> {
        final /* synthetic */ AttachmentUploadService.AttachmentUploadResult val$attachments;
        final /* synthetic */ AsyncMiddleware.Callback val$callback;
        final /* synthetic */ StateConversation val$con;
        final /* synthetic */ Dispatcher val$dispatcher;
        final /* synthetic */ String val$requestId;

        AnonymousClass2(AttachmentUploadService.AttachmentUploadResult attachmentUploadResult, Dispatcher dispatcher, String str, StateConversation stateConversation, AsyncMiddleware.Callback callback) {
            this.val$attachments = attachmentUploadResult;
            this.val$dispatcher = dispatcher;
            this.val$requestId = str;
            this.val$con = stateConversation;
            this.val$callback = callback;
        }

        @Override // aj.f
        public void onError(a aVar) {
            Logger.k("RequestActivity", "Unable to add comment to request. Error: '%s'. Message Id: %d", aVar.getReason(), Long.valueOf(ActionCreateComment.this.message.getId()));
            if (aVar.c() && aVar.getStatus() == 422) {
                Logger.k("RequestActivity", "This request (%s) is closed. Error: '%s'. Message Id: %d", this.val$requestId, aVar.getReason(), Long.valueOf(ActionCreateComment.this.message.getId()));
                this.val$dispatcher.dispatch(ActionCreateComment.this.f56706af.requestClosed());
            }
            this.val$dispatcher.dispatch(ActionCreateComment.this.f56706af.createCommentError(aVar, ActionCreateComment.this.message.withError(aVar)));
            this.val$callback.done();
        }

        @Override // aj.f
        public void onSuccess(Comment comment) {
            this.val$dispatcher.dispatch(ActionCreateComment.this.f56706af.createCommentSuccess(new CreateCommentResult(ActionCreateComment.this.message.withAttachments(this.val$attachments.getRequestAttachments()).withDelivered(), this.val$requestId, comment.getId().longValue(), this.val$attachments)));
            ActionCreateComment.this.requestProvider.markRequestAsRead(this.val$requestId, this.val$con.getMessageIdMapper().getRemoteIds().size());
            this.val$callback.done();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.request.ActionCreateComment$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass3 extends f<Request> {
        final /* synthetic */ AttachmentUploadService.AttachmentUploadResult val$attachments;
        final /* synthetic */ AsyncMiddleware.Callback val$callback;
        final /* synthetic */ Dispatcher val$dispatcher;

        AnonymousClass3(AttachmentUploadService.AttachmentUploadResult attachmentUploadResult, Dispatcher dispatcher, AsyncMiddleware.Callback callback) {
            this.val$attachments = attachmentUploadResult;
            this.val$dispatcher = dispatcher;
            this.val$callback = callback;
        }

        @Override // aj.f
        public void onError(a aVar) {
            this.val$dispatcher.dispatch(ActionCreateComment.this.f56706af.createRequestError(aVar, ActionCreateComment.this.message.withError(aVar)));
            this.val$callback.done();
        }

        @Override // aj.f
        public void onSuccess(Request request) {
            this.val$dispatcher.dispatch(ActionCreateComment.this.f56706af.createRequestSuccess(new CreateCommentResult(ActionCreateComment.this.message.withAttachments(this.val$attachments.getRequestAttachments()).withDelivered(), request.getId(), request.getLastComment().getId().longValue(), this.val$attachments)));
            this.val$callback.done();
            if (request.getId() != null) {
                ActionCreateComment.this.requestProvider.markRequestAsRead(request.getId(), 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class CreateCommentResult {
        private final long commentRemoteId;
        private final AttachmentUploadService.AttachmentUploadResult localToRemoteAttachments;
        private final StateMessage message;
        private final String requestId;

        CreateCommentResult(StateMessage stateMessage, String str, long j10, AttachmentUploadService.AttachmentUploadResult attachmentUploadResult) {
            this.message = stateMessage;
            this.requestId = str;
            this.commentRemoteId = j10;
            this.localToRemoteAttachments = attachmentUploadResult;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public long getCommentRemoteId() {
            return this.commentRemoteId;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public AttachmentUploadService.AttachmentUploadResult getLocalToRemoteAttachments() {
            return this.localToRemoteAttachments;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public StateMessage getMessage() {
            return this.message;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public String getRequestId() {
            return this.requestId;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ActionCreateComment(ActionFactory actionFactory, RequestProvider requestProvider, AttachmentUploadService attachmentUploadService, StateMessage stateMessage) {
        this.f56706af = actionFactory;
        this.requestProvider = requestProvider;
        this.message = stateMessage;
        this.attachmentUploader = attachmentUploadService;
    }

    private void addComment(AsyncMiddleware.Callback callback, Dispatcher dispatcher, StateConversation stateConversation, AttachmentUploadService.AttachmentUploadResult attachmentUploadResult) {
        EndUserComment endUserComment = new EndUserComment();
        endUserComment.setValue(this.message.getBody());
        endUserComment.setAttachments(getAttachmentToken(attachmentUploadResult.getRequestAttachments()));
        String remoteId = stateConversation.getRemoteId();
        this.requestProvider.addComment(remoteId, endUserComment, new AnonymousClass2(attachmentUploadResult, dispatcher, remoteId, stateConversation, callback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createMessage(StateConversation stateConversation, StateConfig stateConfig, Dispatcher dispatcher, AsyncMiddleware.Callback callback, AttachmentUploadService.AttachmentUploadResult attachmentUploadResult) {
        if (g.b(stateConversation.getRemoteId())) {
            Logger.b("RequestActivity", "Adding a comment to an existing request. Message Id %s", Long.valueOf(this.message.getId()));
            addComment(callback, dispatcher, stateConversation, attachmentUploadResult);
            return;
        }
        Logger.b("RequestActivity", "Creating a new request. Message Id %s", Long.valueOf(this.message.getId()));
        createRequest(callback, dispatcher, attachmentUploadResult, stateConfig);
    }

    private void createRequest(AsyncMiddleware.Callback callback, Dispatcher dispatcher, AttachmentUploadService.AttachmentUploadResult attachmentUploadResult, StateConfig stateConfig) {
        CreateRequest createRequest = new CreateRequest();
        createRequest.setDescription(this.message.getBody());
        createRequest.setAttachments(getAttachmentToken(attachmentUploadResult.getRequestAttachments()));
        if (bj.a.i(stateConfig.getTags())) {
            createRequest.setTags(stateConfig.getTags());
        }
        if (g.b(stateConfig.getSubject())) {
            createRequest.setSubject(stateConfig.getSubject());
        }
        if (stateConfig.getTicketForm() != null) {
            if (stateConfig.getTicketForm().getId() != -1) {
                createRequest.setTicketFormId(Long.valueOf(stateConfig.getTicketForm().getId()));
            }
            createRequest.setCustomFields(stateConfig.getTicketForm().getTicketFieldsForApi());
        }
        this.requestProvider.createRequest(createRequest, new AnonymousClass3(attachmentUploadResult, dispatcher, callback));
    }

    private List<String> getAttachmentToken(List<StateRequestAttachment> list) {
        ArrayList arrayList = new ArrayList();
        for (StateRequestAttachment stateRequestAttachment : list) {
            arrayList.add(stateRequestAttachment.getToken());
        }
        return arrayList;
    }

    private void waitForAttachments(Dispatcher dispatcher, GetState getState, AsyncMiddleware.Callback callback) {
        StateConversation fromState = StateConversation.fromState(getState.getState());
        StateConfig fromState2 = StateConfig.fromState(getState.getState());
        Logger.b("RequestActivity", "Waiting for attachments to be uploaded. Message Id: %s", Long.valueOf(this.message.getId()));
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(fromState, fromState2, dispatcher, callback);
        this.attachmentCallback = anonymousClass1;
        this.attachmentUploader.setResultListener(anonymousClass1);
    }

    @Override // zendesk.support.request.AsyncMiddleware.AsyncAction
    public void actionQueued(Dispatcher dispatcher, GetState getState) {
        List<StateRequestAttachment> attachments = this.message.getAttachments();
        String localId = StateConversation.fromState(getState.getState()).getLocalId();
        if (bj.a.i(attachments)) {
            Logger.b("RequestActivity", "Start uploading %d attachments. Message Id: %s", Integer.valueOf(attachments.size()), Long.valueOf(this.message.getId()));
            this.attachmentUploader.start(localId);
        }
        dispatcher.dispatch(this.f56706af.createComment(this.message.withPending()));
    }

    @Override // zendesk.support.request.AsyncMiddleware.AsyncAction
    public void execute(Dispatcher dispatcher, GetState getState, AsyncMiddleware.Callback callback) {
        waitForAttachments(dispatcher, getState, callback);
    }
}

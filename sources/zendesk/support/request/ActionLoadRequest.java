package zendesk.support.request;

import aj.a;
import aj.f;
import bj.g;
import com.zendesk.logger.Logger;
import zendesk.support.Request;
import zendesk.support.RequestProvider;
import zendesk.support.request.AsyncMiddleware;
import zendesk.support.suas.Dispatcher;
import zendesk.support.suas.GetState;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class ActionLoadRequest implements AsyncMiddleware.AsyncAction {

    /* renamed from: af  reason: collision with root package name */
    private final ActionFactory f56712af;
    private final RequestProvider requestProvider;

    /* renamed from: zendesk.support.request.ActionLoadRequest$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1 extends f<Request> {
        final /* synthetic */ AsyncMiddleware.Callback val$callback;
        final /* synthetic */ Dispatcher val$dispatcher;

        AnonymousClass1(Dispatcher dispatcher, AsyncMiddleware.Callback callback) {
            this.val$dispatcher = dispatcher;
            this.val$callback = callback;
        }

        @Override // aj.f
        public void onError(a aVar) {
            Logger.k("RequestActivity", "Error loading request. Error: '%s'", aVar.getReason());
            this.val$dispatcher.dispatch(ActionLoadRequest.this.f56712af.loadRequestError(aVar));
            this.val$callback.done();
        }

        @Override // aj.f
        public void onSuccess(Request request) {
            this.val$dispatcher.dispatch(ActionLoadRequest.this.f56712af.loadRequestSuccess(request));
            this.val$callback.done();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ActionLoadRequest(ActionFactory actionFactory, RequestProvider requestProvider) {
        this.f56712af = actionFactory;
        this.requestProvider = requestProvider;
    }

    @Override // zendesk.support.request.AsyncMiddleware.AsyncAction
    public void actionQueued(Dispatcher dispatcher, GetState getState) {
        dispatcher.dispatch(this.f56712af.loadRequest());
    }

    @Override // zendesk.support.request.AsyncMiddleware.AsyncAction
    public void execute(Dispatcher dispatcher, GetState getState, AsyncMiddleware.Callback callback) {
        StateConversation fromState = StateConversation.fromState(getState.getState());
        String remoteId = fromState.getRemoteId();
        if (!g.b(remoteId)) {
            Logger.b("RequestActivity", "Skip loading request. No remote id found.", new Object[0]);
            dispatcher.dispatch(this.f56712af.skipAction());
            callback.done();
        } else if (fromState.getStatus() != null) {
            Logger.b("RequestActivity", "Skip loading request. Request status already available.", new Object[0]);
            dispatcher.dispatch(this.f56712af.skipAction());
            callback.done();
        } else {
            this.requestProvider.getRequest(remoteId, new AnonymousClass1(dispatcher, callback));
        }
    }
}

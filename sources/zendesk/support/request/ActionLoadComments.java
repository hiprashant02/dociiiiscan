package zendesk.support.request;

import aj.f;
import android.os.Handler;
import android.os.Looper;
import bj.g;
import com.zendesk.logger.Logger;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import zendesk.belvedere.a;
import zendesk.belvedere.t;
import zendesk.support.Attachment;
import zendesk.support.CommentResponse;
import zendesk.support.CommentsResponse;
import zendesk.support.RequestProvider;
import zendesk.support.request.AsyncMiddleware;
import zendesk.support.suas.Dispatcher;
import zendesk.support.suas.GetState;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class ActionLoadComments implements AsyncMiddleware.AsyncAction {
    private final ActionFactory actionFactory;
    private final a belvedere;
    private final Handler handler;
    private final boolean initialLoad;
    private final RequestProvider requestProvider;

    /* renamed from: zendesk.support.request.ActionLoadComments$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1 extends MinimumTimeCallback<CommentsResponse> {
        final /* synthetic */ AsyncMiddleware.Callback val$callback;
        final /* synthetic */ StateConversation val$con;
        final /* synthetic */ Dispatcher val$dispatcher;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Handler handler, long j10, TimeUnit timeUnit, StateConversation stateConversation, Dispatcher dispatcher, AsyncMiddleware.Callback callback) {
            super(handler, j10, timeUnit);
            this.val$con = stateConversation;
            this.val$dispatcher = dispatcher;
            this.val$callback = callback;
        }

        @Override // zendesk.support.request.ActionLoadComments.MinimumTimeCallback
        public void onDelayedError(aj.a aVar) {
            Logger.k("RequestActivity", "Unable to load comments. Error: '%s'", aVar.getReason());
            this.val$dispatcher.dispatch(ActionLoadComments.this.actionFactory.loadCommentsError(ActionLoadComments.this.initialLoad, aVar));
            this.val$callback.done();
        }

        @Override // zendesk.support.request.ActionLoadComments.MinimumTimeCallback
        public void onDelayedSuccess(CommentsResponse commentsResponse) {
            HashSet hashSet = new HashSet(this.val$con.getMessageIdMapper().getRemoteIds());
            for (CommentResponse commentResponse : commentsResponse.getComments()) {
                hashSet.add(commentResponse.getId());
            }
            ActionLoadComments.this.requestProvider.markRequestAsRead(this.val$con.getRemoteId(), hashSet.size());
            this.val$dispatcher.dispatch(ActionLoadComments.this.actionFactory.loadCommentsSuccess(ActionLoadComments.this.initialLoad, commentsResponse, ActionLoadComments.this.findAttachments(this.val$con.getLocalId(), commentsResponse)));
            this.val$callback.done();
        }
    }

    /* loaded from: classes5.dex */
    private static abstract class MinimumTimeCallback<E> extends f<E> {
        private final Handler handler;
        private final long minTime;
        private final TimeUnit minTimeUnit;
        private final long start = System.nanoTime();

        /* renamed from: zendesk.support.request.ActionLoadComments$MinimumTimeCallback$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ Object val$e;

            AnonymousClass1(Object obj) {
                this.val$e = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                MinimumTimeCallback.this.onDelayedSuccess(this.val$e);
            }
        }

        /* renamed from: zendesk.support.request.ActionLoadComments$MinimumTimeCallback$2  reason: invalid class name */
        /* loaded from: classes5.dex */
        class AnonymousClass2 implements Runnable {
            final /* synthetic */ aj.a val$errorResponse;

            AnonymousClass2(aj.a aVar) {
                this.val$errorResponse = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                MinimumTimeCallback.this.onDelayedError(this.val$errorResponse);
            }
        }

        MinimumTimeCallback(Handler handler, long j10, TimeUnit timeUnit) {
            this.handler = handler;
            this.minTime = j10;
            this.minTimeUnit = timeUnit;
        }

        private long remainingTime() {
            long nanoTime = System.nanoTime() - this.start;
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long convert = timeUnit.convert(this.minTime, this.minTimeUnit);
            if (nanoTime < convert) {
                return TimeUnit.MILLISECONDS.convert(convert - nanoTime, timeUnit);
            }
            return 0L;
        }

        public abstract void onDelayedError(aj.a aVar);

        public abstract void onDelayedSuccess(E e10);

        @Override // aj.f
        public void onError(aj.a aVar) {
            this.handler.postDelayed(new AnonymousClass2(aVar), remainingTime());
        }

        @Override // aj.f
        public void onSuccess(E e10) {
            this.handler.postDelayed(new AnonymousClass1(e10), remainingTime());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ActionLoadComments(ActionFactory actionFactory, RequestProvider requestProvider, a aVar, boolean z10) {
        this(actionFactory, requestProvider, aVar, new Handler(Looper.getMainLooper()), z10);
    }

    private StateMessage find2ndLastDeliveredMessage(List<StateMessage> list) {
        ListIterator<StateMessage> listIterator = list.listIterator(list.size());
        int i10 = 0;
        while (listIterator.hasPrevious()) {
            StateMessage previous = listIterator.previous();
            if (previous.getState().getStatus() == 2 && (i10 = i10 + 1) == 2) {
                return previous;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<Long, t> findAttachments(String str, CommentsResponse commentsResponse) {
        List<CommentResponse> comments = commentsResponse.getComments();
        HashMap hashMap = new HashMap();
        for (CommentResponse commentResponse : comments) {
            for (Attachment attachment : commentResponse.getAttachments()) {
                t localFile = UtilsAttachment.getLocalFile(this.belvedere, str, attachment.getId().longValue(), attachment.getFileName());
                if (attachment.getSize().longValue() == localFile.f().length()) {
                    hashMap.put(attachment.getId(), localFile);
                }
            }
        }
        return hashMap;
    }

    @Override // zendesk.support.request.AsyncMiddleware.AsyncAction
    public void actionQueued(Dispatcher dispatcher, GetState getState) {
        dispatcher.dispatch(this.actionFactory.loadComments(this.initialLoad));
    }

    @Override // zendesk.support.request.AsyncMiddleware.AsyncAction
    public void execute(Dispatcher dispatcher, GetState getState, AsyncMiddleware.Callback callback) {
        StateConversation fromState = StateConversation.fromState(getState.getState());
        if (!g.b(fromState.getRemoteId())) {
            Logger.b("RequestActivity", "Skip loading comments. No remote id found.", new Object[0]);
            dispatcher.dispatch(this.actionFactory.skipAction());
            callback.done();
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.handler, 1L, TimeUnit.SECONDS, fromState, dispatcher, callback);
        StateMessage find2ndLastDeliveredMessage = find2ndLastDeliveredMessage(fromState.getMessages());
        if (find2ndLastDeliveredMessage != null) {
            this.requestProvider.getCommentsSince(fromState.getRemoteId(), find2ndLastDeliveredMessage.getDate(), false, anonymousClass1);
        } else {
            this.requestProvider.getComments(fromState.getRemoteId(), anonymousClass1);
        }
    }

    ActionLoadComments(ActionFactory actionFactory, RequestProvider requestProvider, a aVar, Handler handler, boolean z10) {
        this.actionFactory = actionFactory;
        this.requestProvider = requestProvider;
        this.belvedere = aVar;
        this.handler = handler;
        this.initialLoad = z10;
    }
}

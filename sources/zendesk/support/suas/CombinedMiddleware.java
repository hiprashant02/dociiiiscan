package zendesk.support.suas;

import java.util.Collection;
import java.util.Iterator;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class CombinedMiddleware implements Middleware {
    private final Collection<Middleware> middleware;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.suas.CombinedMiddleware$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 implements Continuation {
        final /* synthetic */ Continuation val$continuation;
        final /* synthetic */ Dispatcher val$dispatcher;
        final /* synthetic */ Iterator val$middleware;
        final /* synthetic */ GetState val$state;

        AnonymousClass1(GetState getState, Dispatcher dispatcher, Continuation continuation, Iterator it2) {
            this.val$state = getState;
            this.val$dispatcher = dispatcher;
            this.val$continuation = continuation;
            this.val$middleware = it2;
        }

        @Override // zendesk.support.suas.Continuation
        public void next(Action<?> action) {
            CombinedMiddleware.this.loopThroughMiddleware(action, this.val$state, this.val$dispatcher, this.val$continuation, this.val$middleware);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CombinedMiddleware(Collection<Middleware> collection) {
        if (collection != null && collection.size() != 0) {
            this.middleware = collection;
        } else {
            this.middleware = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loopThroughMiddleware(Action<?> action, GetState getState, Dispatcher dispatcher, Continuation continuation, Iterator<Middleware> it2) {
        if (it2.hasNext()) {
            it2.next().onAction(action, getState, dispatcher, new AnonymousClass1(getState, dispatcher, continuation, it2));
        } else {
            continuation.next(action);
        }
    }

    @Override // zendesk.support.suas.Middleware
    public void onAction(Action<?> action, GetState getState, Dispatcher dispatcher, Continuation continuation) {
        Collection<Middleware> collection = this.middleware;
        if (collection != null) {
            loopThroughMiddleware(action, getState, dispatcher, continuation, collection.iterator());
        } else {
            continuation.next(action);
        }
    }
}

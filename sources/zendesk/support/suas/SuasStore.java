package zendesk.support.suas;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import zendesk.support.suas.CombinedReducer;
import zendesk.support.suas.Listeners;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class SuasStore implements Store {
    private final Filter defaultFilter;
    private final Executor executor;
    private final CombinedMiddleware middleware;
    private final CombinedReducer reducer;
    private State state;
    private final AtomicBoolean isReducing = new AtomicBoolean(false);
    private final Set<Listener<Action<?>>> actionListener = Collections.synchronizedSet(new HashSet());
    private final Map<Listener, Listeners.StateListener> listenerStateListenerMap = new ConcurrentHashMap();

    /* renamed from: zendesk.support.suas.SuasStore$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ Action val$action;

        /* renamed from: zendesk.support.suas.SuasStore$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes5.dex */
        class C07921 implements Continuation {
            C07921() {
            }

            @Override // zendesk.support.suas.Continuation
            public void next(Action<?> action) {
                if (SuasStore.this.isReducing.compareAndSet(false, true)) {
                    State state = SuasStore.this.getState();
                    CombinedReducer.ReduceResult reduce = SuasStore.this.reducer.reduce(SuasStore.this.getState(), action);
                    SuasStore.this.state = reduce.getNewState();
                    SuasStore.this.isReducing.set(false);
                    SuasStore suasStore = SuasStore.this;
                    suasStore.notifyListener(state, suasStore.getState(), reduce.getUpdatedKeys());
                    return;
                }
                throw new RuntimeException("You must not dispatch actions in your reducer. Seriously. (╯°□°）╯︵ ┻━┻");
            }
        }

        AnonymousClass1(Action action) {
            this.val$action = action;
        }

        @Override // java.lang.Runnable
        public void run() {
            SuasStore.this.notifyActionListener(this.val$action);
            CombinedMiddleware combinedMiddleware = SuasStore.this.middleware;
            Action<?> action = this.val$action;
            SuasStore suasStore = SuasStore.this;
            combinedMiddleware.onAction(action, suasStore, suasStore, new C07921());
        }
    }

    /* loaded from: classes5.dex */
    private class ActionListenerSubscription implements Subscription {
        private final Listener<Action<?>> listener;

        /* synthetic */ ActionListenerSubscription(SuasStore suasStore, Listener listener, AnonymousClass1 anonymousClass1) {
            this(listener);
        }

        @Override // zendesk.support.suas.Subscription
        public void addListener() {
            SuasStore.this.actionListener.add(this.listener);
        }

        @Override // zendesk.support.suas.Subscription
        public void removeListener() {
            SuasStore.this.removeListener(this.listener);
        }

        private ActionListenerSubscription(Listener<Action<?>> listener) {
            this.listener = listener;
        }

        @Override // zendesk.support.suas.Subscription
        public void informWithCurrentState() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public class DefaultSubscription implements Subscription {
        private final Listener listener;
        private final Listeners.StateListener stateListener;

        DefaultSubscription(Listeners.StateListener stateListener, Listener listener) {
            this.stateListener = stateListener;
            this.listener = listener;
        }

        @Override // zendesk.support.suas.Subscription
        public void addListener() {
            SuasStore.this.listenerStateListenerMap.put(this.listener, this.stateListener);
        }

        @Override // zendesk.support.suas.Subscription
        public void informWithCurrentState() {
            this.stateListener.update(null, SuasStore.this.getState(), true);
        }

        @Override // zendesk.support.suas.Subscription
        public void removeListener() {
            SuasStore.this.removeListener(this.listener);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SuasStore(State state, CombinedReducer combinedReducer, CombinedMiddleware combinedMiddleware, Filter<Object> filter, Executor executor) {
        this.state = state;
        this.reducer = combinedReducer;
        this.middleware = combinedMiddleware;
        this.defaultFilter = filter;
        this.executor = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyActionListener(Action<?> action) {
        for (Listener<Action<?>> listener : this.actionListener) {
            listener.update(action);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyListener(State state, State state2, Collection<String> collection) {
        for (Listeners.StateListener stateListener : this.listenerStateListenerMap.values()) {
            if (stateListener.getStateKey() == null || collection.contains(stateListener.getStateKey())) {
                stateListener.update(state, state2, false);
            }
        }
    }

    private Subscription registerListener(Listener listener, Listeners.StateListener stateListener) {
        DefaultSubscription defaultSubscription = new DefaultSubscription(stateListener, listener);
        defaultSubscription.addListener();
        return defaultSubscription;
    }

    @Override // zendesk.support.suas.Store
    public Subscription addActionListener(Listener<Action<?>> listener) {
        ActionListenerSubscription actionListenerSubscription = new ActionListenerSubscription(this, listener, null);
        actionListenerSubscription.addListener();
        return actionListenerSubscription;
    }

    @Override // zendesk.support.suas.Store
    public <E> Subscription addListener(String str, Listener<E> listener) {
        return registerListener(listener, Listeners.create(str, this.defaultFilter, listener));
    }

    @Override // zendesk.support.suas.Store, zendesk.support.suas.Dispatcher
    public synchronized void dispatch(Action action) {
        this.executor.execute(new AnonymousClass1(action));
    }

    @Override // zendesk.support.suas.Store, zendesk.support.suas.GetState
    public State getState() {
        return this.state.copy();
    }

    @Override // zendesk.support.suas.Store
    public void removeListener(Listener listener) {
        this.listenerStateListenerMap.remove(listener);
        this.actionListener.remove(listener);
    }

    @Override // zendesk.support.suas.Store
    public void reset(State state) {
        State state2 = getState();
        State mergeStates = State.mergeStates(this.reducer.getEmptyState(), state);
        this.state = mergeStates;
        notifyListener(state2, mergeStates, this.reducer.getAllKeys());
    }

    @Override // zendesk.support.suas.Store
    public <E> Subscription addListener(String str, Filter<E> filter, Listener<E> listener) {
        return registerListener(listener, Listeners.create(str, filter, listener));
    }

    @Override // zendesk.support.suas.Store
    public <E> Subscription addListener(StateSelector<E> stateSelector, Listener<E> listener) {
        return registerListener(listener, Listeners.create(stateSelector, this.defaultFilter, listener));
    }

    @Override // zendesk.support.suas.Store
    public <E> Subscription addListener(Filter<State> filter, StateSelector<E> stateSelector, Listener<E> listener) {
        return registerListener(listener, Listeners.create(stateSelector, filter, listener));
    }

    @Override // zendesk.support.suas.Store
    public <E> Subscription addListener(Class<E> cls, Listener<E> listener) {
        return registerListener(listener, Listeners.create(cls, this.defaultFilter, listener));
    }

    @Override // zendesk.support.suas.Store
    public <E> Subscription addListener(Class<E> cls, Filter<E> filter, Listener<E> listener) {
        return registerListener(listener, Listeners.create(cls, filter, listener));
    }

    @Override // zendesk.support.suas.Store
    public <E> Subscription addListener(String str, Class<E> cls, Listener<E> listener) {
        return registerListener(listener, Listeners.create(str, cls, this.defaultFilter, listener));
    }

    @Override // zendesk.support.suas.Store
    public <E> Subscription addListener(String str, Class<E> cls, Filter<E> filter, Listener<E> listener) {
        return registerListener(listener, Listeners.create(str, cls, filter, listener));
    }

    @Override // zendesk.support.suas.Store
    public Subscription addListener(Listener<State> listener) {
        return registerListener(listener, Listeners.create(this.defaultFilter, listener));
    }

    @Override // zendesk.support.suas.Store
    public Subscription addListener(Filter<State> filter, Listener<State> listener) {
        return registerListener(listener, Listeners.create(filter, listener));
    }
}

package zendesk.support.suas;

import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes5.dex */
class Listeners {
    private static final String KEY_NOT_FOUND = "Requested stateKey not found in store";
    private static final Logger L = Logger.getLogger("Suas");
    private static final String WRONG_TYPE = "Either new value or old value cannot be converted to type expected type.";

    /* loaded from: classes5.dex */
    private static class ClassKeyedListener<E> implements StateListener {
        private final Class<E> clazz;
        private final Filter<E> filter;
        private final Listener<E> listener;

        @Override // zendesk.support.suas.Listeners.StateListener
        public String getStateKey() {
            return State.keyForClass(this.clazz);
        }

        @Override // zendesk.support.suas.Listeners.StateListener
        public void update(State state, State state2, boolean z10) {
            Object obj;
            Object obj2 = null;
            if (state != null) {
                obj = state.getState(this.clazz);
            } else {
                obj = null;
            }
            if (state2 != null) {
                obj2 = state2.getState(this.clazz);
            }
            Listeners.update(obj2, obj, this.filter, this.listener, z10);
        }

        private ClassKeyedListener(Class<E> cls, Listener<E> listener, Filter<E> filter) {
            this.clazz = cls;
            this.listener = listener;
            this.filter = filter;
        }
    }

    /* loaded from: classes5.dex */
    private static class ClassStringKeyedListener<E> implements StateListener {
        private final Class<E> clazz;
        private final Filter<E> filter;
        private final Listener<E> listener;
        private final String stateKey;

        @Override // zendesk.support.suas.Listeners.StateListener
        public String getStateKey() {
            return this.stateKey;
        }

        @Override // zendesk.support.suas.Listeners.StateListener
        public void update(State state, State state2, boolean z10) {
            Object obj;
            Object obj2 = null;
            if (state != null) {
                obj = state.getState(this.stateKey, this.clazz);
            } else {
                obj = null;
            }
            if (state2 != null) {
                obj2 = state2.getState(this.stateKey, this.clazz);
            }
            Listeners.update(obj2, obj, this.filter, this.listener, z10);
        }

        private ClassStringKeyedListener(String str, Class<E> cls, Listener<E> listener, Filter<E> filter) {
            this.clazz = cls;
            this.listener = listener;
            this.stateKey = str;
            this.filter = filter;
        }
    }

    /* loaded from: classes5.dex */
    private static class Default implements StateListener {
        private final Filter<State> filter;
        private final Listener<State> listener;

        @Override // zendesk.support.suas.Listeners.StateListener
        public String getStateKey() {
            return null;
        }

        @Override // zendesk.support.suas.Listeners.StateListener
        public void update(State state, State state2, boolean z10) {
            if ((z10 && state2 != null) || (state != null && state2 != null && this.filter.filter(state, state2))) {
                this.listener.update(state2);
            }
        }

        private Default(Listener<State> listener, Filter<State> filter) {
            this.listener = listener;
            this.filter = filter;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public interface StateListener {
        String getStateKey();

        void update(State state, State state2, boolean z10);
    }

    /* loaded from: classes5.dex */
    private static class StateSelectorListener<E> implements StateListener {
        private final Filter<State> filter;
        private final Listener<E> listener;
        private final StateSelector<E> stateSelector;

        @Override // zendesk.support.suas.Listeners.StateListener
        public String getStateKey() {
            return null;
        }

        @Override // zendesk.support.suas.Listeners.StateListener
        public void update(State state, State state2, boolean z10) {
            E selectData;
            if (((z10 && state2 != null) || (state != null && state2 != null && this.filter.filter(state, state2))) && (selectData = this.stateSelector.selectData(state2)) != null) {
                this.listener.update(selectData);
            }
        }

        private StateSelectorListener(Listener<E> listener, StateSelector<E> stateSelector, Filter<State> filter) {
            this.listener = listener;
            this.stateSelector = stateSelector;
            this.filter = filter;
        }
    }

    /* loaded from: classes5.dex */
    private static class StringKeyedListener<E> implements StateListener {
        private final Filter<E> filter;
        private final Listener<E> listener;
        private final String stateKey;

        @Override // zendesk.support.suas.Listeners.StateListener
        public String getStateKey() {
            return this.stateKey;
        }

        @Override // zendesk.support.suas.Listeners.StateListener
        public void update(State state, State state2, boolean z10) {
            Object state3;
            Object obj = null;
            if (state != null) {
                try {
                    state3 = state.getState(this.stateKey);
                } catch (ClassCastException unused) {
                    Listeners.L.log(Level.WARNING, Listeners.WRONG_TYPE);
                    return;
                }
            } else {
                state3 = null;
            }
            if (state2 != null) {
                obj = state2.getState(this.stateKey);
            }
            Listeners.update(obj, state3, this.filter, this.listener, z10);
        }

        private StringKeyedListener(String str, Listener<E> listener, Filter<E> filter) {
            this.stateKey = str;
            this.listener = listener;
            this.filter = filter;
        }
    }

    private Listeners() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <E> StateListener create(String str, Filter<E> filter, Listener<E> listener) {
        return new StringKeyedListener(str, listener, filter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <E> void update(E e10, E e11, Filter<E> filter, Listener<E> listener, boolean z10) {
        if (e10 != null && z10) {
            listener.update(e10);
        } else if (e10 != null && e11 != null) {
            if (filter.filter(e11, e10)) {
                listener.update(e10);
            }
        } else {
            L.log(Level.WARNING, KEY_NOT_FOUND);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <E> StateListener create(Class<E> cls, Filter<E> filter, Listener<E> listener) {
        return new ClassKeyedListener(cls, listener, filter);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <E> StateListener create(String str, Class<E> cls, Filter<E> filter, Listener<E> listener) {
        return new ClassStringKeyedListener(str, cls, listener, filter);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static StateListener create(Filter<State> filter, Listener<State> listener) {
        return new Default(listener, filter);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <E> StateListener create(StateSelector<E> stateSelector, Filter<State> filter, Listener<E> listener) {
        return new StateSelectorListener(listener, stateSelector, filter);
    }
}

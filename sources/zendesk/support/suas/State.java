package zendesk.support.suas;

import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes5.dex */
public class State implements Serializable {
    private final Map<String, Object> state;

    /* JADX INFO: Access modifiers changed from: package-private */
    public State(Map<String, Object> map) {
        this.state = new HashMap(map);
    }

    private Collection<String> getStateKeys() {
        return this.state.keySet();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String keyForClass(Class cls) {
        return cls.getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static State mergeStates(State state, State state2) {
        if (state2 != null) {
            State copy = state2.copy();
            for (String str : state.getStateKeys()) {
                if (copy.getState(str) == null) {
                    copy.updateKey(str, state.getState(str));
                }
            }
            return copy;
        }
        return state;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public State copy() {
        return new State(new HashMap(this.state));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return this.state.equals(((State) obj).state);
        }
        return false;
    }

    public Object getState(String str) {
        return this.state.get(str);
    }

    public int hashCode() {
        return this.state.hashCode();
    }

    public String toString() {
        return this.state.toString();
    }

    public void updateKey(String str, Object obj) {
        this.state.put(str, obj);
    }

    public <E> E getState(Class<E> cls) {
        E e10 = (E) this.state.get(keyForClass(cls));
        if (cls.isInstance(e10)) {
            return e10;
        }
        return null;
    }

    public <E> void updateKey(Class<E> cls, E e10) {
        this.state.put(keyForClass(cls), e10);
    }

    public State() {
        this.state = new HashMap();
    }

    public <E> E getState(String str, Class<E> cls) {
        E e10 = (E) this.state.get(str);
        if (cls.isInstance(e10)) {
            return e10;
        }
        return null;
    }

    Map<String, Object> getState() {
        return this.state;
    }
}

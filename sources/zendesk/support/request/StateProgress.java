package zendesk.support.request;

import java.io.Serializable;
import zendesk.support.suas.State;
/* loaded from: classes5.dex */
class StateProgress implements Serializable {
    private final int runningRequests;

    /* JADX INFO: Access modifiers changed from: package-private */
    public StateProgress() {
        this.runningRequests = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static StateProgress fomState(State state) {
        StateProgress stateProgress = (StateProgress) state.getState(StateProgress.class);
        if (stateProgress != null) {
            return stateProgress;
        }
        return new StateProgress();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public StateProgress decrement() {
        int i10 = this.runningRequests;
        if (i10 > 0) {
            return new StateProgress(i10 - 1);
        }
        return new StateProgress(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getRunningRequests() {
        return this.runningRequests;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public StateProgress increment() {
        return new StateProgress(this.runningRequests + 1);
    }

    public String toString() {
        return "Progress{runningRequests=" + this.runningRequests + '}';
    }

    StateProgress(int i10) {
        this.runningRequests = i10;
    }
}

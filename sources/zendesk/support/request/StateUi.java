package zendesk.support.request;

import java.io.Serializable;
import zendesk.support.suas.State;
/* loaded from: classes5.dex */
class StateUi implements Serializable {
    private final DialogState dialogState;

    /* loaded from: classes5.dex */
    interface DialogState {
        boolean isVisible();

        DialogState setVisible(boolean z10);
    }

    StateUi(DialogState dialogState) {
        this.dialogState = dialogState;
    }

    static StateUi fromState(State state) {
        StateUi stateUi = (StateUi) state.getState(StateUi.class);
        if (stateUi != null) {
            return stateUi;
        }
        return new StateUi();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DialogState getDialogState() {
        return this.dialogState;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public StateUi setDialogState(DialogState dialogState) {
        return new StateUi(dialogState);
    }

    public String toString() {
        return "UiState{dialogState=" + this.dialogState + '}';
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public StateUi() {
        this.dialogState = null;
    }
}

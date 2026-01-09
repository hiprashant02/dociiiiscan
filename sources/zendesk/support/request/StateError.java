package zendesk.support.request;

import java.io.Serializable;
import zendesk.support.suas.State;
/* loaded from: classes5.dex */
class StateError implements Serializable {
    private final String message;
    private final ErrorType state;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public enum ErrorType {
        InitialGetComments,
        InputFormSubmission,
        NoAccess,
        NoError
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public StateError() {
        this(ErrorType.NoError, "=)");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static StateError fromState(State state) {
        StateError stateError = (StateError) state.getState(StateError.class);
        if (stateError != null) {
            return stateError;
        }
        return new StateError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getMessage() {
        return this.message;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ErrorType getState() {
        return this.state;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public StateError(ErrorType errorType, String str) {
        this.state = errorType;
        this.message = str;
    }
}

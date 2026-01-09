package zendesk.support.request;

import java.io.Serializable;
/* loaded from: classes5.dex */
class StateMessageStatus implements Serializable {
    static final int DELIVERED = 2;
    static final int ERROR = 1;
    static final int PENDING = 3;
    private final String errorResponse;
    private final int status;

    private StateMessageStatus(int i10, String str) {
        this.status = i10;
        this.errorResponse = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static StateMessageStatus delivered() {
        return new StateMessageStatus(2, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static StateMessageStatus error(String str) {
        return new StateMessageStatus(1, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static StateMessageStatus pending() {
        return new StateMessageStatus(3, null);
    }

    String getErrorResponse() {
        return this.errorResponse;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getStatus() {
        return this.status;
    }

    public String toString() {
        String str;
        int i10 = this.status;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    str = "Unknown";
                } else {
                    str = "Pending";
                }
            } else {
                str = "Delivered";
            }
        } else {
            str = "Error";
        }
        return "MessageState{status=" + str + ", errorResponse=" + this.errorResponse + '}';
    }
}

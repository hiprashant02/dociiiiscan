package zendesk.support.request;

import android.view.View;
import androidx.core.util.d;
import bj.a;
import com.zendesk.sdk.R$id;
import com.zendesk.sdk.R$string;
import zendesk.support.CommentsResponse;
import zendesk.support.request.ActionCreateComment;
import zendesk.support.suas.Action;
import zendesk.support.suas.Listener;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class RequestAccessibilityHerald implements Listener<Action<?>> {
    private final View view;

    RequestAccessibilityHerald(View view) {
        this.view = view;
    }

    private void announce(int i10, Object... objArr) {
        this.view.announceForAccessibility(this.view.getContext().getString(i10, objArr));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static RequestAccessibilityHerald create(RequestActivity requestActivity) {
        return new RequestAccessibilityHerald(requestActivity.findViewById(R$id.activity_request_root));
    }

    @Override // zendesk.support.suas.Listener
    public void update(Action<?> action) {
        F f10;
        String actionType = action.getActionType();
        actionType.hashCode();
        char c10 = 65535;
        switch (actionType.hashCode()) {
            case -1679314784:
                if (actionType.equals("CREATE_COMMENT_SUCCESS")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1319777819:
                if (actionType.equals("CREATE_COMMENT_ERROR")) {
                    c10 = 1;
                    break;
                }
                break;
            case -292168757:
                if (actionType.equals("LOAD_COMMENT_INITIAL")) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                announce(R$string.zs_request_announce_comment_created_accessibility, ((ActionCreateComment.CreateCommentResult) action.getData()).getMessage().getPlainBody());
                return;
            case 1:
                announce(R$string.zs_request_announce_comment_failed_accessibility, ((StateMessage) action.getData()).getPlainBody());
                return;
            case 2:
                d dVar = (d) action.getData();
                if (dVar == null || (f10 = dVar.f4785a) == 0 || !a.i(((CommentsResponse) f10).getComments())) {
                    return;
                }
                announce(R$string.zs_request_announce_comments_loaded_accessibility, new Object[0]);
                return;
            default:
                return;
        }
    }
}

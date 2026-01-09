package zendesk.support;

import android.content.Context;
import android.content.Intent;
import androidx.core.app.f1;
import com.google.gson.i;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kp.a;
import zendesk.core.ActionDescription;
import zendesk.core.ActionHandler;
import zendesk.support.requestlist.RequestListActivity;
/* loaded from: classes5.dex */
class DeepLinkToRequestActionHandler implements ActionHandler {
    private static final String BACK_STACK_ACTIVITIES = "back_stack_activities";
    private static final String REQUEST_INTENT = "request_ui_config";
    static final String REQUEST_VIEW_CONVERSATION = "request_view_conversation";

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Map<String, Object> data(Intent intent, List<Intent> list) {
        HashMap hashMap = new HashMap();
        hashMap.put(REQUEST_INTENT, intent);
        hashMap.put(BACK_STACK_ACTIVITIES, list);
        return hashMap;
    }

    @Override // zendesk.core.ActionHandler
    public boolean canHandle(String str) {
        return str.equals(REQUEST_VIEW_CONVERSATION);
    }

    @Override // zendesk.core.ActionHandler
    public ActionDescription getActionDescription() {
        return null;
    }

    @Override // zendesk.core.ActionHandler
    public int getPriority() {
        return 0;
    }

    @Override // zendesk.core.ActionHandler
    public void handle(Map<String, Object> map, Context context) {
        f1 e10 = f1.e(context);
        if (map != null) {
            for (Intent intent : (List) map.get(BACK_STACK_ACTIVITIES)) {
                e10.b(intent);
            }
        }
        e10.b(RequestListActivity.builder().intent(context, new a[0]));
        if (map != null) {
            e10.b((Intent) map.get(REQUEST_INTENT));
        }
        e10.f();
    }

    @Override // zendesk.core.ActionHandler
    public void updateSettings(Map<String, i> map) {
    }
}

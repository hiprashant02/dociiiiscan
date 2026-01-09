package zendesk.support;

import android.content.Context;
import com.google.gson.i;
import com.zendesk.logger.Logger;
import com.zendesk.sdk.R$drawable;
import com.zendesk.sdk.R$string;
import java.util.List;
import java.util.Map;
import kp.a;
import kp.c;
import zendesk.core.ActionDescription;
import zendesk.core.ActionHandler;
import zendesk.core.Zendesk;
import zendesk.support.request.RequestActivity;
/* loaded from: classes5.dex */
public final class CreateRequestActionHandler implements ActionHandler {
    private static final String LOG_TAG = "CreateRequestActionHandler";
    private final Context context;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CreateRequestActionHandler(Context context) {
        this.context = context;
    }

    private static boolean isInitialized() {
        if (Support.INSTANCE.isInitialized() && Zendesk.INSTANCE.isInitialized()) {
            return true;
        }
        Logger.k(LOG_TAG, "Support SDK contact handler returning false because Support.init(..) or Zendesk.init(..) has not been called!", new Object[0]);
        return false;
    }

    @Override // zendesk.core.ActionHandler
    public boolean canHandle(String str) {
        if (isInitialized() && "action_contact_option".equals(str)) {
            return true;
        }
        return false;
    }

    List<a> extractConfigs(Map<String, Object> map) {
        a f10 = c.f(map, a.class);
        if (f10 != null) {
            return f10.getConfigurations();
        }
        return null;
    }

    @Override // zendesk.core.ActionHandler
    public ActionDescription getActionDescription() {
        String string = this.context.getString(R$string.zs_request_contact_option_leave_a_message);
        return new ActionDescription(string, string, R$drawable.zs_contact_leave_message);
    }

    @Override // zendesk.core.ActionHandler
    public int getPriority() {
        return 0;
    }

    @Override // zendesk.core.ActionHandler
    public void handle(Map<String, Object> map, Context context) {
        if (isInitialized()) {
            List<a> extractConfigs = extractConfigs(map);
            if (extractConfigs != null) {
                RequestActivity.builder().show(context, extractConfigs);
            } else {
                RequestActivity.builder().show(context, new a[0]);
            }
        }
    }

    @Override // zendesk.core.ActionHandler
    public void updateSettings(Map<String, i> map) {
    }
}

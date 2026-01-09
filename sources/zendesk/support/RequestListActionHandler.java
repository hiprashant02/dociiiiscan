package zendesk.support;

import android.content.Context;
import com.google.gson.JsonSyntaxException;
import com.google.gson.d;
import com.google.gson.i;
import com.zendesk.logger.Logger;
import java.util.Map;
import kp.c;
import zendesk.core.ActionDescription;
import zendesk.core.ActionHandler;
import zendesk.support.requestlist.RequestListActivity;
import zendesk.support.requestlist.RequestListConfiguration;
/* loaded from: classes5.dex */
class RequestListActionHandler implements ActionHandler {
    private static final String LOG_TAG = "RequestListActionHandler";
    private boolean conversationsEnabled;

    @Override // zendesk.core.ActionHandler
    public boolean canHandle(String str) {
        if (str.equals("action_conversation_list") && this.conversationsEnabled) {
            return true;
        }
        return false;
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
        RequestListActivity.builder().show(context, (RequestListConfiguration) c.f(map, RequestListConfiguration.class));
    }

    @Override // zendesk.core.ActionHandler
    public void updateSettings(Map<String, i> map) {
        i iVar;
        if (map == null) {
            iVar = null;
        } else {
            try {
                iVar = map.get("support");
            } catch (JsonSyntaxException e10) {
                Logger.j(LOG_TAG, "Unable to read settings.", e10, new Object[0]);
                return;
            }
        }
        SupportSettings supportSettings = (SupportSettings) new d().b().h(iVar, SupportSettings.class);
        if (supportSettings != null) {
            this.conversationsEnabled = supportSettings.getConversations().isEnabled();
        }
    }
}

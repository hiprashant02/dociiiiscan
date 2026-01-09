package zendesk.support.request;

import android.content.Context;
import android.text.format.DateUtils;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import bj.a;
import bj.g;
import com.squareup.picasso.Picasso;
import com.zendesk.sdk.R$id;
import com.zendesk.sdk.R$string;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import z1.d;
import z1.o;
import zendesk.support.suas.Listener;
import zendesk.support.suas.State;
import zendesk.support.suas.StateSelector;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class ComponentToolbar implements Listener<ToolbarModel> {
    private final ViewToolbarAvatar avatarContainer;
    private final View container;
    private final Context context;
    private final Picasso picasso;
    private final ViewAlmostRealProgressBar progressBar;
    private final TextView subTitle;
    private final TextView title;
    private final Toolbar toolbar;
    private ToolbarModel toolbarModel;
    private final d fadeTransition = new d();
    private final ToolbarSelector toolbarSelector = new ToolbarSelector();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class ToolbarModel {
        static int STATE_AGENT_INFO = 3;
        static int STATE_LOADING = 1;
        static int STATE_TITLE = 2;
        private final List<StateRequestUser> agent;
        private final boolean isProgressEnabled;
        private final Date lastReply;
        private final int toolbarContentState;

        ToolbarModel(boolean z10, int i10, List<StateRequestUser> list, Date date) {
            this.isProgressEnabled = z10;
            this.toolbarContentState = i10;
            this.agent = list;
            this.lastReply = date;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ToolbarModel toolbarModel = (ToolbarModel) obj;
            if (this.isProgressEnabled != toolbarModel.isProgressEnabled || this.toolbarContentState != toolbarModel.toolbarContentState) {
                return false;
            }
            List<StateRequestUser> list = this.agent;
            if (list == null ? toolbarModel.agent != null : !list.equals(toolbarModel.agent)) {
                return false;
            }
            Date date = this.lastReply;
            Date date2 = toolbarModel.lastReply;
            if (date != null) {
                return date.equals(date2);
            }
            if (date2 == null) {
                return true;
            }
            return false;
        }

        List<StateRequestUser> getAgents() {
            return this.agent;
        }

        List<androidx.core.util.d<String, String>> getAvatarUrls() {
            ArrayList arrayList = new ArrayList();
            for (StateRequestUser stateRequestUser : this.agent) {
                arrayList.add(androidx.core.util.d.a(stateRequestUser.getAvatar(), stateRequestUser.getName()));
            }
            return arrayList;
        }

        Date getLastReply() {
            return this.lastReply;
        }

        String getNameOfFirstAgent() {
            if (a.i(this.agent)) {
                return this.agent.get(0).getName();
            }
            return "";
        }

        int getToolbarContentState() {
            return this.toolbarContentState;
        }

        public int hashCode() {
            int i10;
            int i11 = (((this.isProgressEnabled ? 1 : 0) * 31) + this.toolbarContentState) * 31;
            List<StateRequestUser> list = this.agent;
            int i12 = 0;
            if (list != null) {
                i10 = list.hashCode();
            } else {
                i10 = 0;
            }
            int i13 = (i11 + i10) * 31;
            Date date = this.lastReply;
            if (date != null) {
                i12 = date.hashCode();
            }
            return i13 + i12;
        }

        boolean isProgressEnabled() {
            return this.isProgressEnabled;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public static class ToolbarSelector implements StateSelector<ToolbarModel> {
        ToolbarSelector() {
        }

        private StateMessage findLastAgentReply(List<StateMessage> list, Map<Long, StateRequestUser> map) {
            for (int size = list.size() - 1; size >= 0; size--) {
                StateMessage stateMessage = list.get(size);
                if (map.containsKey(Long.valueOf(stateMessage.getUserId()))) {
                    return stateMessage;
                }
            }
            return null;
        }

        private List<StateRequestUser> getInvolvedAgents(List<StateMessage> list, Map<Long, StateRequestUser> map) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (int size = list.size() - 1; size >= 0; size--) {
                StateMessage stateMessage = list.get(size);
                if (map.containsKey(Long.valueOf(stateMessage.getUserId()))) {
                    linkedHashSet.add(map.get(Long.valueOf(stateMessage.getUserId())));
                }
            }
            return new ArrayList(linkedHashSet);
        }

        private boolean isProgressEnabled(State state) {
            if (StateProgress.fomState(state).getRunningRequests() > 0) {
                return true;
            }
            return false;
        }

        private Map<Long, StateRequestUser> mapAgents(List<StateRequestUser> list) {
            HashMap hashMap = new HashMap();
            for (StateRequestUser stateRequestUser : list) {
                if (stateRequestUser.isAgent()) {
                    hashMap.put(Long.valueOf(stateRequestUser.getId()), stateRequestUser);
                }
            }
            return hashMap;
        }

        @Override // zendesk.support.suas.StateSelector
        public ToolbarModel selectData(State state) {
            int i10;
            boolean isProgressEnabled = isProgressEnabled(state);
            StateConversation fromState = StateConversation.fromState(state);
            Map<Long, StateRequestUser> mapAgents = mapAgents(fromState.getUsers());
            ArrayList arrayList = new ArrayList();
            if (!g.b(fromState.getLocalId()) && !g.b(fromState.getRemoteId())) {
                i10 = ToolbarModel.STATE_LOADING;
            } else if (fromState.hasAgentReplies() && mapAgents.size() == 0) {
                i10 = ToolbarModel.STATE_LOADING;
            } else if (fromState.hasAgentReplies() && mapAgents.size() > 0) {
                int i11 = ToolbarModel.STATE_AGENT_INFO;
                StateMessage findLastAgentReply = findLastAgentReply(fromState.getMessages(), mapAgents);
                r4 = findLastAgentReply != null ? findLastAgentReply.getDate() : null;
                arrayList.addAll(getInvolvedAgents(fromState.getMessages(), mapAgents));
                i10 = i11;
            } else {
                i10 = ToolbarModel.STATE_TITLE;
            }
            return new ToolbarModel(isProgressEnabled, i10, arrayList, r4);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ComponentToolbar(Picasso picasso, Toolbar toolbar, ViewAlmostRealProgressBar viewAlmostRealProgressBar) {
        this.picasso = picasso;
        this.progressBar = viewAlmostRealProgressBar;
        this.toolbar = toolbar;
        this.context = toolbar.getContext();
        this.container = toolbar.findViewById(R$id.activity_request_toolbar_container);
        this.title = (TextView) toolbar.findViewById(R$id.activity_request_toolbar_custom_title);
        this.subTitle = (TextView) toolbar.findViewById(R$id.activity_request_toolbar_custom_sub_title);
        this.avatarContainer = (ViewToolbarAvatar) toolbar.findViewById(R$id.activity_request_toolbar_avatar_holder);
    }

    private void updateProgressBar(boolean z10) {
        if (z10) {
            this.progressBar.start(ViewAlmostRealProgressBar.DONT_STOP_MOVING);
        } else {
            this.progressBar.stop(300L);
        }
    }

    private void updateToolbar(ToolbarModel toolbarModel) {
        if (toolbarModel.getToolbarContentState() == ToolbarModel.STATE_LOADING) {
            this.container.setVisibility(8);
            this.toolbar.setTitle("");
        } else if (toolbarModel.getToolbarContentState() == ToolbarModel.STATE_AGENT_INFO) {
            this.title.setText(toolbarModel.getNameOfFirstAgent());
            CharSequence relativeTimeSpanString = DateUtils.getRelativeTimeSpanString(this.context, toolbarModel.getLastReply().getTime(), true);
            this.subTitle.setText(this.context.getString(R$string.request_toolbar_last_reply, relativeTimeSpanString));
            this.toolbar.setTitle("");
            this.avatarContainer.setImageUrls(this.picasso, toolbarModel.getAvatarUrls());
            o.a(this.toolbar, this.fadeTransition);
            this.container.setVisibility(0);
            this.container.setContentDescription(this.container.getContext().getString(R$string.zs_request_toolbar_accessibility, toolbarModel.getNameOfFirstAgent(), relativeTimeSpanString));
        } else if (toolbarModel.getToolbarContentState() == ToolbarModel.STATE_TITLE) {
            this.container.setVisibility(8);
            this.toolbar.setTitle(R$string.request_activity_title);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ToolbarSelector getToolbarSelector() {
        return this.toolbarSelector;
    }

    @Override // zendesk.support.suas.Listener
    public void update(ToolbarModel toolbarModel) {
        if (toolbarModel.equals(this.toolbarModel)) {
            return;
        }
        this.toolbarModel = toolbarModel;
        updateProgressBar(toolbarModel.isProgressEnabled());
        updateToolbar(toolbarModel);
    }
}

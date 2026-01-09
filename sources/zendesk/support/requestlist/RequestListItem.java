package zendesk.support.requestlist;

import bj.g;
import java.util.Date;
import java.util.List;
import zendesk.support.request.RequestConfiguration;
import zendesk.support.requestlist.RequestInfo;
import zi.a;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class RequestListItem {
    private final RequestInfo requestInfo;

    /* renamed from: zendesk.support.requestlist.RequestListItem$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1 implements a<RequestInfo.AgentInfo, String> {
        AnonymousClass1() {
        }

        @Override // zi.a
        public String apply(RequestInfo.AgentInfo agentInfo) {
            return agentInfo.getName();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RequestListItem(RequestInfo requestInfo) {
        this.requestInfo = requestInfo;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RequestConfiguration.Builder configure(RequestConfiguration.Builder builder) {
        return builder.withRequestInfo(this.requestInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getAvatar() {
        if (hasAgentReplied()) {
            return this.requestInfo.getAgentInfos().get(0).getAvatar();
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getFirstMessage() {
        return this.requestInfo.getFirstMessageInfo().getBody();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getItemId() {
        int hashCode;
        String localId = this.requestInfo.getLocalId();
        String remoteId = this.requestInfo.getRemoteId();
        if (g.b(localId)) {
            hashCode = localId.hashCode();
        } else {
            hashCode = remoteId.hashCode();
        }
        return hashCode;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<String> getLastCommentingAgentNames() {
        return bj.a.k(this.requestInfo.getAgentInfos(), new AnonymousClass1());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getLastMessage() {
        return this.requestInfo.getLastMessageInfo().getBody();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Date getLastUpdated() {
        return this.requestInfo.getLastUpdated();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean hasAgentReplied() {
        return bj.a.i(this.requestInfo.getAgentInfos());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isClosed() {
        return this.requestInfo.isClosed();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isFailed() {
        return bj.a.i(this.requestInfo.getFailedMessageIds());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isUnread() {
        return this.requestInfo.isUnread();
    }
}

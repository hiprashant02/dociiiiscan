package zendesk.support.request;

import bj.g;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import zendesk.support.Attachment;
import zendesk.support.User;
/* loaded from: classes5.dex */
class StateRequestUser implements Serializable {
    private final String avatar;

    /* renamed from: id  reason: collision with root package name */
    private final long f56728id;
    private final boolean isAgent;
    private final String name;

    StateRequestUser(String str, String str2, boolean z10, long j10) {
        this.name = str;
        this.avatar = str2;
        this.isAgent = z10;
        this.f56728id = j10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean containsAgent(List<StateRequestUser> list) {
        for (StateRequestUser stateRequestUser : list) {
            if (stateRequestUser.isAgent()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<StateRequestUser> convert(List<User> list) {
        String str;
        ArrayList arrayList = new ArrayList(list.size());
        for (User user : list) {
            if (user.getId() != null) {
                Attachment photo = user.getPhoto();
                if (photo != null && g.b(photo.getContentUrl())) {
                    str = photo.getContentUrl();
                } else {
                    str = "";
                }
                arrayList.add(new StateRequestUser(user.getName(), str, user.isAgent(), user.getId().longValue()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getAvatar() {
        return this.avatar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getId() {
        return this.f56728id;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getName() {
        return this.name;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isAgent() {
        return this.isAgent;
    }
}

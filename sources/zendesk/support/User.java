package zendesk.support;

import bj.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes5.dex */
public class User implements Serializable {
    private boolean agent;

    /* renamed from: id  reason: collision with root package name */
    private Long f56703id;
    private String name;
    private Long organizationId;
    private Attachment photo;
    private List<String> tags;
    private Map<String, String> userFields;

    public User(Long l10, String str, Attachment attachment, boolean z10, Long l11, List<String> list, Map<String, String> map) {
        this.f56703id = l10;
        this.name = str;
        this.photo = attachment;
        this.agent = z10;
        this.organizationId = l11;
        this.tags = list;
        this.userFields = map;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        User user = (User) obj;
        if (this.agent != user.agent) {
            return false;
        }
        Long l10 = this.f56703id;
        if (l10 == null ? user.f56703id != null : !l10.equals(user.f56703id)) {
            return false;
        }
        Attachment attachment = this.photo;
        if (attachment == null ? user.photo != null : !attachment.equals(user.photo)) {
            return false;
        }
        Long l11 = this.organizationId;
        if (l11 == null ? user.organizationId != null : !l11.equals(user.organizationId)) {
            return false;
        }
        List<String> list = this.tags;
        if (list == null ? user.tags != null : !list.equals(user.tags)) {
            return false;
        }
        Map<String, String> map = this.userFields;
        Map<String, String> map2 = user.userFields;
        if (map != null) {
            return map.equals(map2);
        }
        if (map2 == null) {
            return true;
        }
        return false;
    }

    public Long getId() {
        return this.f56703id;
    }

    public String getName() {
        return this.name;
    }

    public Long getOrganizationId() {
        return this.organizationId;
    }

    public Attachment getPhoto() {
        return this.photo;
    }

    public List<String> getTags() {
        return a.c(this.tags);
    }

    public Map<String, String> getUserFields() {
        return a.d(this.userFields);
    }

    public int hashCode() {
        int i10;
        int i11;
        int i12;
        int i13;
        Long l10 = this.f56703id;
        int i14 = 0;
        if (l10 != null) {
            i10 = l10.hashCode();
        } else {
            i10 = 0;
        }
        int i15 = i10 * 31;
        Attachment attachment = this.photo;
        if (attachment != null) {
            i11 = attachment.hashCode();
        } else {
            i11 = 0;
        }
        int i16 = (((i15 + i11) * 31) + (this.agent ? 1 : 0)) * 31;
        Long l11 = this.organizationId;
        if (l11 != null) {
            i12 = l11.hashCode();
        } else {
            i12 = 0;
        }
        int i17 = (i16 + i12) * 31;
        List<String> list = this.tags;
        if (list != null) {
            i13 = list.hashCode();
        } else {
            i13 = 0;
        }
        int i18 = (i17 + i13) * 31;
        Map<String, String> map = this.userFields;
        if (map != null) {
            i14 = map.hashCode();
        }
        return i18 + i14;
    }

    public boolean isAgent() {
        return this.agent;
    }

    public User() {
        this.f56703id = -1L;
        this.name = "";
        this.photo = null;
        this.agent = false;
        this.organizationId = -1L;
        this.tags = new ArrayList();
        this.userFields = new HashMap();
    }
}

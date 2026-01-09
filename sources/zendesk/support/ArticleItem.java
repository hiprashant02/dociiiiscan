package zendesk.support;

import md.c;
/* loaded from: classes5.dex */
public class ArticleItem implements HelpItem {

    /* renamed from: id  reason: collision with root package name */
    private Long f56681id;
    private String name;
    @c("section_id")
    private Long sectionId;

    public ArticleItem(Long l10, Long l11, String str) {
        this.f56681id = l10;
        this.sectionId = l11;
        this.name = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ArticleItem articleItem = (ArticleItem) obj;
        Long l10 = this.f56681id;
        if (l10 == null ? articleItem.f56681id != null : !l10.equals(articleItem.f56681id)) {
            return false;
        }
        Long l11 = this.sectionId;
        Long l12 = articleItem.sectionId;
        if (l11 != null) {
            return l11.equals(l12);
        }
        if (l12 == null) {
            return true;
        }
        return false;
    }

    @Override // zendesk.support.HelpItem
    public Long getId() {
        return this.f56681id;
    }

    @Override // zendesk.support.HelpItem
    public String getName() {
        String str = this.name;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // zendesk.support.HelpItem
    public Long getParentId() {
        return this.sectionId;
    }

    @Override // zendesk.support.HelpItem
    public int getViewType() {
        return 3;
    }

    public int hashCode() {
        int i10;
        Long l10 = this.f56681id;
        int i11 = 0;
        if (l10 != null) {
            i10 = l10.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = i10 * 31;
        Long l11 = this.sectionId;
        if (l11 != null) {
            i11 = l11.hashCode();
        }
        return i12 + i11;
    }
}

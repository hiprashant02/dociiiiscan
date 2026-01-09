package zendesk.support;

import bj.a;
import java.util.List;
import md.c;
/* loaded from: classes5.dex */
public class CategoryItem implements HelpItem {
    private boolean expanded = true;
    @c("id")

    /* renamed from: id  reason: collision with root package name */
    private Long f56685id;
    @c("name")
    private String name;
    @c("section_count")
    private int sectionCount;
    private List<SectionItem> sections;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Long l10 = this.f56685id;
        Long l11 = ((CategoryItem) obj).f56685id;
        if (l10 != null) {
            return l10.equals(l11);
        }
        if (l11 == null) {
            return true;
        }
        return false;
    }

    @Override // zendesk.support.HelpItem
    public Long getId() {
        return this.f56685id;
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
        return null;
    }

    public List<SectionItem> getSections() {
        return a.c(this.sections);
    }

    @Override // zendesk.support.HelpItem
    public int getViewType() {
        return 1;
    }

    public int hashCode() {
        Long l10 = this.f56685id;
        if (l10 != null) {
            return l10.hashCode();
        }
        return 0;
    }

    public boolean isExpanded() {
        return this.expanded;
    }

    public boolean setExpanded(boolean z10) {
        this.expanded = z10;
        return z10;
    }

    public void setSections(List<SectionItem> list) {
        this.sections = a.c(list);
    }
}

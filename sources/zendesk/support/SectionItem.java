package zendesk.support;

import java.util.ArrayList;
import java.util.List;
import md.c;
/* loaded from: classes5.dex */
public class SectionItem implements HelpItem {
    private List<ArticleItem> articles;
    @c("category_id")
    private Long categoryId;
    @c("name")
    private String name;
    @c("id")
    private Long sectionId;
    @c("article_count")
    private int totalArticlesCount;

    public void addArticle(ArticleItem articleItem) {
        if (this.articles == null) {
            this.articles = new ArrayList();
        }
        this.articles.add(articleItem);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SectionItem sectionItem = (SectionItem) obj;
        Long l10 = this.sectionId;
        if (l10 == null ? sectionItem.sectionId != null : !l10.equals(sectionItem.sectionId)) {
            return false;
        }
        Long l11 = this.categoryId;
        Long l12 = sectionItem.categoryId;
        if (l11 != null) {
            return l11.equals(l12);
        }
        if (l12 == null) {
            return true;
        }
        return false;
    }

    public List<HelpItem> getChildren() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.articles);
        if (this.articles.size() < this.totalArticlesCount) {
            arrayList.add(new SeeAllArticlesItem(this));
        }
        return arrayList;
    }

    @Override // zendesk.support.HelpItem
    public Long getId() {
        return this.sectionId;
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
        return this.categoryId;
    }

    public int getTotalArticlesCount() {
        return this.totalArticlesCount;
    }

    @Override // zendesk.support.HelpItem
    public int getViewType() {
        return 2;
    }

    public int hashCode() {
        int i10;
        Long l10 = this.sectionId;
        int i11 = 0;
        if (l10 != null) {
            i10 = l10.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = i10 * 31;
        Long l11 = this.categoryId;
        if (l11 != null) {
            i11 = l11.hashCode();
        }
        return i12 + i11;
    }
}

package zendesk.support.guide;

import aj.f;
import java.util.List;
import zendesk.support.ArticleItem;
import zendesk.support.HelpItem;
import zendesk.support.SectionItem;
/* loaded from: classes5.dex */
public interface HelpMvp$Model {
    void getArticles(List<Long> list, List<Long> list2, String[] strArr, f<List<HelpItem>> fVar);

    void getArticlesForSection(SectionItem sectionItem, String[] strArr, f<List<ArticleItem>> fVar);
}

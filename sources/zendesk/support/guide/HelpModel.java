package zendesk.support.guide;

import aj.a;
import aj.b;
import aj.f;
import bj.g;
import java.util.ArrayList;
import java.util.List;
import zendesk.support.Article;
import zendesk.support.ArticleItem;
import zendesk.support.HelpCenterProvider;
import zendesk.support.HelpItem;
import zendesk.support.HelpRequest;
import zendesk.support.SectionItem;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class HelpModel implements HelpMvp$Model {
    private HelpCenterProvider provider;

    /* renamed from: zendesk.support.guide.HelpModel$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1 extends f<List<Article>> {
        final /* synthetic */ f val$callback;

        AnonymousClass1(f fVar) {
            this.val$callback = fVar;
        }

        @Override // aj.f
        public void onError(a aVar) {
            f fVar = this.val$callback;
            if (fVar != null) {
                fVar.onError(aVar);
            }
        }

        @Override // aj.f
        public void onSuccess(List<Article> list) {
            ArrayList arrayList = new ArrayList(list.size());
            for (Article article : list) {
                arrayList.add(HelpModel.this.convertArticle(article));
            }
            f fVar = this.val$callback;
            if (fVar != null) {
                fVar.onSuccess(arrayList);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public HelpModel(HelpCenterProvider helpCenterProvider) {
        this.provider = helpCenterProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ArticleItem convertArticle(Article article) {
        return new ArticleItem(article.getId(), article.getSectionId(), article.getTitle());
    }

    @Override // zendesk.support.guide.HelpMvp$Model
    public void getArticles(List<Long> list, List<Long> list2, String[] strArr, f<List<HelpItem>> fVar) {
        this.provider.getHelp(new HelpRequest.Builder().withCategoryIds(list).withSectionIds(list2).withLabelNames(strArr).includeCategories().includeSections().build(), fVar);
    }

    @Override // zendesk.support.guide.HelpMvp$Model
    public void getArticlesForSection(SectionItem sectionItem, String[] strArr, f<List<ArticleItem>> fVar) {
        if (sectionItem != null && sectionItem.getId() != null) {
            this.provider.getArticles(sectionItem.getId(), g.g(strArr), new AnonymousClass1(fVar));
        } else {
            fVar.onError(new b("SectionItem or its ID was null, cannot load more articles."));
        }
    }
}

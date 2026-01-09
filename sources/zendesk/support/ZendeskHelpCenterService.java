package zendesk.support;

import aj.b;
import aj.d;
import aj.f;
import bj.a;
import com.zendesk.logger.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import zendesk.core.ZendeskLocaleConverter;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class ZendeskHelpCenterService {
    private static final String LOG_TAG = "ZendeskHelpCenterService";
    private static final int NUMBER_PER_PAGE = 1000;
    private final HelpCenterService helpCenterService;
    private final ZendeskLocaleConverter localeConverter;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.ZendeskHelpCenterService$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 implements d.b<CategoriesResponse, List<Category>> {
        AnonymousClass1() {
        }

        @Override // aj.d.b
        public List<Category> extract(CategoriesResponse categoriesResponse) {
            return categoriesResponse.getCategories();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.ZendeskHelpCenterService$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass2 implements d.b<SectionsResponse, List<Section>> {
        AnonymousClass2() {
        }

        @Override // aj.d.b
        public List<Section> extract(SectionsResponse sectionsResponse) {
            return sectionsResponse.getSections();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.ZendeskHelpCenterService$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass3 implements d.b<ArticlesListResponse, List<Article>> {
        AnonymousClass3() {
        }

        @Override // aj.d.b
        public List<Article> extract(ArticlesListResponse articlesListResponse) {
            return ZendeskHelpCenterService.this.matchArticlesWithUsers(articlesListResponse.getUsers(), articlesListResponse.getArticles());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.ZendeskHelpCenterService$4  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass4 implements d.b<ArticleResponse, Article> {
        AnonymousClass4() {
        }

        @Override // aj.d.b
        public Article extract(ArticleResponse articleResponse) {
            return ZendeskHelpCenterService.this.matchArticleWithUsers(articleResponse.getArticle(), a.e(articleResponse.getUsers()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.ZendeskHelpCenterService$5  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass5 implements d.b<SectionResponse, Section> {
        AnonymousClass5() {
        }

        @Override // aj.d.b
        public Section extract(SectionResponse sectionResponse) {
            return sectionResponse.getSection();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.ZendeskHelpCenterService$6  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass6 implements d.b<CategoryResponse, Category> {
        AnonymousClass6() {
        }

        @Override // aj.d.b
        public Category extract(CategoryResponse categoryResponse) {
            return categoryResponse.getCategory();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.ZendeskHelpCenterService$7  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass7 implements d.b<AttachmentResponse, List<HelpCenterAttachment>> {
        AnonymousClass7() {
        }

        @Override // aj.d.b
        public List<HelpCenterAttachment> extract(AttachmentResponse attachmentResponse) {
            return attachmentResponse.getArticleAttachments();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ZendeskHelpCenterService(HelpCenterService helpCenterService, ZendeskLocaleConverter zendeskLocaleConverter) {
        this.helpCenterService = helpCenterService;
        this.localeConverter = zendeskLocaleConverter;
    }

    public void deleteVote(Long l10, f<Void> fVar) {
        if (l10 == null) {
            Logger.e(LOG_TAG, "The vote id was null, can not delete the vote", new Object[0]);
            if (fVar != null) {
                fVar.onError(new b("The vote id was null, can not delete the vote"));
                return;
            }
            return;
        }
        this.helpCenterService.deleteVote(l10).f(new d(fVar));
    }

    public void downvoteArticle(Long l10, String str, f<ArticleVoteResponse> fVar) {
        if (l10 == null) {
            Logger.e(LOG_TAG, "The article id was null, can not create down vote", new Object[0]);
            if (fVar != null) {
                fVar.onError(new b("The article id was null, can not create down vote"));
                return;
            }
            return;
        }
        this.helpCenterService.downvoteArticle(l10, str).f(new d(fVar));
    }

    public void getArticle(Long l10, Locale locale, String str, f<Article> fVar) {
        String helpCenterLocaleString = this.localeConverter.toHelpCenterLocaleString(locale);
        this.helpCenterService.getArticle(helpCenterLocaleString, l10, str).f(new d(fVar, new AnonymousClass4()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void getArticlesForSection(Long l10, Locale locale, String str, String str2, f<List<Article>> fVar) {
        this.helpCenterService.getArticles(this.localeConverter.toHelpCenterLocaleString(locale), l10, str2, str, 1000).f(new d(fVar, new AnonymousClass3()));
    }

    public void getAttachments(Locale locale, Long l10, AttachmentType attachmentType, f<List<HelpCenterAttachment>> fVar) {
        if (attachmentType == null) {
            Logger.e(LOG_TAG, "getAttachments() was called with null attachment type", new Object[0]);
            if (fVar != null) {
                fVar.onError(new b("getAttachments() was called with null attachment type"));
                return;
            }
            return;
        }
        this.helpCenterService.getAttachments(this.localeConverter.toHelpCenterLocaleString(locale), l10, attachmentType.getAttachmentType()).f(new d(fVar, new AnonymousClass7()));
    }

    public void getCategories(Locale locale, f<List<Category>> fVar) {
        this.helpCenterService.getCategories(this.localeConverter.toHelpCenterLocaleString(locale)).f(new d(fVar, new AnonymousClass1()));
    }

    public void getCategoryById(Long l10, Locale locale, f<Category> fVar) {
        this.helpCenterService.getCategoryById(this.localeConverter.toHelpCenterLocaleString(locale), l10).f(new d(fVar, new AnonymousClass6()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void getHelp(Locale locale, String str, String str2, String str3, int i10, String str4, f<HelpResponse> fVar) {
        this.helpCenterService.getHelp(this.localeConverter.toHelpCenterLocaleString(locale), str, str2, str3, i10, str4, 1000, SortBy.CREATED_AT.getApiValue(), SortOrder.DESCENDING.getApiValue()).f(new d(fVar));
    }

    public void getSectionById(Long l10, Locale locale, f<Section> fVar) {
        this.helpCenterService.getSectionById(this.localeConverter.toHelpCenterLocaleString(locale), l10).f(new d(fVar, new AnonymousClass5()));
    }

    public void getSectionsForCategory(Long l10, Locale locale, f<List<Section>> fVar) {
        this.helpCenterService.getSections(this.localeConverter.toHelpCenterLocaleString(locale), l10, 1000).f(new d(fVar, new AnonymousClass2()));
    }

    public void getSuggestedArticles(String str, Locale locale, String str2, Long l10, Long l11, f<Object> fVar) {
        String helpCenterLocaleString = this.localeConverter.toHelpCenterLocaleString(locale);
        this.helpCenterService.getSuggestedArticles(str, helpCenterLocaleString, str2, l10, l11).f(new d(fVar));
    }

    public void listArticles(String str, Locale locale, String str2, String str3, String str4, Integer num, Integer num2, f<ArticlesListResponse> fVar) {
        this.helpCenterService.listArticles(this.localeConverter.toHelpCenterLocaleString(locale), str, str2, str3, str4, num, num2).f(new d(fVar));
    }

    Article matchArticleWithUsers(Article article, List<zendesk.core.User> list) {
        if (article == null) {
            return new Article();
        }
        Iterator<zendesk.core.User> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            zendesk.core.User next = it2.next();
            if (next.getId() != null && next.getId().equals(article.getAuthorId())) {
                article.setAuthor(next);
                break;
            }
        }
        return article;
    }

    List<Article> matchArticlesWithUsers(List<zendesk.core.User> list, List<Article> list2) {
        HashMap hashMap = new HashMap();
        for (zendesk.core.User user : list) {
            hashMap.put(user.getId(), user);
        }
        ArrayList arrayList = new ArrayList();
        for (Article article : list2) {
            zendesk.core.User user2 = (zendesk.core.User) hashMap.get(article.getAuthorId());
            if (user2 != null) {
                article.setAuthor(user2);
            }
            arrayList.add(article);
        }
        return arrayList;
    }

    public void searchArticles(String str, Locale locale, String str2, String str3, String str4, String str5, Integer num, Integer num2, f<ArticlesSearchResponse> fVar) {
        this.helpCenterService.searchArticles(str, this.localeConverter.toHelpCenterLocaleString(locale), str2, str3, str4, str5, num, num2).f(new d(fVar));
    }

    public void submitRecordArticleView(Long l10, Locale locale, RecordArticleViewRequest recordArticleViewRequest, f<Void> fVar) {
        this.helpCenterService.submitRecordArticleView(l10, this.localeConverter.toHelpCenterLocaleString(locale), recordArticleViewRequest).f(new d(fVar));
    }

    public void upvoteArticle(Long l10, String str, f<ArticleVoteResponse> fVar) {
        if (l10 == null) {
            Logger.e(LOG_TAG, "The article id was null, can not create up vote", new Object[0]);
            if (fVar != null) {
                fVar.onError(new b("The article id was null, can not create up vote"));
                return;
            }
            return;
        }
        this.helpCenterService.upvoteArticle(l10, str).f(new d(fVar));
    }
}

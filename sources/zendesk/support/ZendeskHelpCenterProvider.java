package zendesk.support;

import aj.b;
import aj.f;
import bj.a;
import bj.d;
import bj.g;
import com.zendesk.logger.Logger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class ZendeskHelpCenterProvider implements HelpCenterProvider {
    private static final String EMPTY_JSON_BODY = "{}";
    private static final String LOG_TAG = "ZendeskHelpCenterProvider";
    private final HelpCenterBlipsProvider blipsProvider;
    private final ZendeskHelpCenterService helpCenterService;
    private final HelpCenterSessionCache helpCenterSessionCache;
    private final HelpCenterTracker helpCenterTracker;
    private final HelpCenterSettingsProvider settingsProvider;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.ZendeskHelpCenterProvider$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 extends ZendeskCallbackSuccess<HelpCenterSettings> {
        final /* synthetic */ f val$callback;
        final /* synthetic */ HelpRequest val$request;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.ZendeskHelpCenterProvider$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes5.dex */
        public class C07811 extends ZendeskCallbackSuccess<HelpResponse> {
            C07811(f fVar) {
                super(fVar);
            }

            @Override // zendesk.support.ZendeskHelpCenterProvider.ZendeskCallbackSuccess, aj.f
            public void onSuccess(HelpResponse helpResponse) {
                ZendeskHelpCenterProvider.this.helpCenterTracker.helpCenterLoaded();
                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                f fVar = anonymousClass1.val$callback;
                if (fVar != null) {
                    fVar.onSuccess(ZendeskHelpCenterProvider.this.convert(helpResponse));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(f fVar, f fVar2, HelpRequest helpRequest) {
            super(fVar);
            this.val$callback = fVar2;
            this.val$request = helpRequest;
        }

        @Override // zendesk.support.ZendeskHelpCenterProvider.ZendeskCallbackSuccess, aj.f
        public void onSuccess(HelpCenterSettings helpCenterSettings) {
            if (ZendeskHelpCenterProvider.this.sanityCheckHelpCenterSettings(this.val$callback, helpCenterSettings)) {
                return;
            }
            ZendeskHelpCenterProvider.this.helpCenterService.getHelp(ZendeskHelpCenterProvider.this.getLocale(helpCenterSettings), this.val$request.getCategoryIds(), this.val$request.getSectionIds(), this.val$request.getIncludes(), this.val$request.getArticlesPerPageLimit(), g.g(this.val$request.getLabelNames()), new C07811(this.val$callback));
        }
    }

    /* renamed from: zendesk.support.ZendeskHelpCenterProvider$10  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass10 extends ZendeskCallbackSuccess<HelpCenterSettings> {
        final /* synthetic */ f val$callback;
        final /* synthetic */ Long val$categoryId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass10(f fVar, f fVar2, Long l10) {
            super(fVar);
            this.val$callback = fVar2;
            this.val$categoryId = l10;
        }

        @Override // zendesk.support.ZendeskHelpCenterProvider.ZendeskCallbackSuccess, aj.f
        public void onSuccess(HelpCenterSettings helpCenterSettings) {
            if (ZendeskHelpCenterProvider.this.sanityCheckHelpCenterSettings(this.val$callback, helpCenterSettings)) {
                return;
            }
            ZendeskHelpCenterProvider.this.helpCenterService.getCategoryById(this.val$categoryId, ZendeskHelpCenterProvider.this.getLocale(helpCenterSettings), this.val$callback);
        }
    }

    /* renamed from: zendesk.support.ZendeskHelpCenterProvider$11  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass11 extends ZendeskCallbackSuccess<HelpCenterSettings> {
        final /* synthetic */ Long val$articleId;
        final /* synthetic */ AttachmentType val$attachmentType;
        final /* synthetic */ f val$callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass11(f fVar, f fVar2, Long l10, AttachmentType attachmentType) {
            super(fVar);
            this.val$callback = fVar2;
            this.val$articleId = l10;
            this.val$attachmentType = attachmentType;
        }

        @Override // zendesk.support.ZendeskHelpCenterProvider.ZendeskCallbackSuccess, aj.f
        public void onSuccess(HelpCenterSettings helpCenterSettings) {
            if (ZendeskHelpCenterProvider.this.sanityCheckHelpCenterSettings(this.val$callback, helpCenterSettings)) {
                return;
            }
            ZendeskHelpCenterProvider.this.helpCenterService.getAttachments(ZendeskHelpCenterProvider.this.getLocale(helpCenterSettings), this.val$articleId, this.val$attachmentType, this.val$callback);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.ZendeskHelpCenterProvider$12  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass12 extends ZendeskCallbackSuccess<HelpCenterSettings> {
        final /* synthetic */ Long val$articleId;
        final /* synthetic */ f val$callback;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.ZendeskHelpCenterProvider$12$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass1 extends ZendeskCallbackSuccess<ArticleVoteResponse> {
            AnonymousClass1(f fVar) {
                super(fVar);
            }

            @Override // zendesk.support.ZendeskHelpCenterProvider.ZendeskCallbackSuccess, aj.f
            public void onSuccess(ArticleVoteResponse articleVoteResponse) {
                f fVar = AnonymousClass12.this.val$callback;
                if (fVar != null) {
                    fVar.onSuccess(articleVoteResponse.getVote());
                }
                ZendeskHelpCenterProvider.this.blipsProvider.articleVote(AnonymousClass12.this.val$articleId, 1);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass12(f fVar, f fVar2, Long l10) {
            super(fVar);
            this.val$callback = fVar2;
            this.val$articleId = l10;
        }

        @Override // zendesk.support.ZendeskHelpCenterProvider.ZendeskCallbackSuccess, aj.f
        public void onSuccess(HelpCenterSettings helpCenterSettings) {
            if (ZendeskHelpCenterProvider.this.checkSettingsAndVotingEnabled(this.val$callback, helpCenterSettings)) {
                ZendeskHelpCenterProvider.this.helpCenterService.upvoteArticle(this.val$articleId, ZendeskHelpCenterProvider.EMPTY_JSON_BODY, new AnonymousClass1(this.val$callback));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.ZendeskHelpCenterProvider$13  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass13 extends ZendeskCallbackSuccess<HelpCenterSettings> {
        final /* synthetic */ Long val$articleId;
        final /* synthetic */ f val$callback;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.ZendeskHelpCenterProvider$13$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass1 extends ZendeskCallbackSuccess<ArticleVoteResponse> {
            AnonymousClass1(f fVar) {
                super(fVar);
            }

            @Override // zendesk.support.ZendeskHelpCenterProvider.ZendeskCallbackSuccess, aj.f
            public void onSuccess(ArticleVoteResponse articleVoteResponse) {
                f fVar = AnonymousClass13.this.val$callback;
                if (fVar != null) {
                    fVar.onSuccess(articleVoteResponse.getVote());
                }
                ZendeskHelpCenterProvider.this.blipsProvider.articleVote(AnonymousClass13.this.val$articleId, -1);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass13(f fVar, f fVar2, Long l10) {
            super(fVar);
            this.val$callback = fVar2;
            this.val$articleId = l10;
        }

        @Override // zendesk.support.ZendeskHelpCenterProvider.ZendeskCallbackSuccess, aj.f
        public void onSuccess(HelpCenterSettings helpCenterSettings) {
            if (ZendeskHelpCenterProvider.this.checkSettingsAndVotingEnabled(this.val$callback, helpCenterSettings)) {
                ZendeskHelpCenterProvider.this.helpCenterService.downvoteArticle(this.val$articleId, ZendeskHelpCenterProvider.EMPTY_JSON_BODY, new AnonymousClass1(this.val$callback));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.ZendeskHelpCenterProvider$14  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass14 extends ZendeskCallbackSuccess<HelpCenterSettings> {
        final /* synthetic */ f val$callback;
        final /* synthetic */ Long val$voteId;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.ZendeskHelpCenterProvider$14$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass1 extends ZendeskCallbackSuccess<Void> {
            AnonymousClass1(f fVar) {
                super(fVar);
            }

            @Override // zendesk.support.ZendeskHelpCenterProvider.ZendeskCallbackSuccess, aj.f
            public void onSuccess(Void r22) {
                f fVar = AnonymousClass14.this.val$callback;
                if (fVar != null) {
                    fVar.onSuccess(r22);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass14(f fVar, f fVar2, Long l10) {
            super(fVar);
            this.val$callback = fVar2;
            this.val$voteId = l10;
        }

        @Override // zendesk.support.ZendeskHelpCenterProvider.ZendeskCallbackSuccess, aj.f
        public void onSuccess(HelpCenterSettings helpCenterSettings) {
            if (ZendeskHelpCenterProvider.this.checkSettingsAndVotingEnabled(this.val$callback, helpCenterSettings)) {
                ZendeskHelpCenterProvider.this.helpCenterService.deleteVote(this.val$voteId, new AnonymousClass1(this.val$callback));
            }
        }
    }

    /* renamed from: zendesk.support.ZendeskHelpCenterProvider$15  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass15 extends ZendeskCallbackSuccess<HelpCenterSettings> {
        final /* synthetic */ f val$callback;
        final /* synthetic */ SuggestedArticleSearch val$suggestedArticleSearch;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass15(f fVar, f fVar2, SuggestedArticleSearch suggestedArticleSearch) {
            super(fVar);
            this.val$callback = fVar2;
            this.val$suggestedArticleSearch = suggestedArticleSearch;
        }

        @Override // zendesk.support.ZendeskHelpCenterProvider.ZendeskCallbackSuccess, aj.f
        public void onSuccess(HelpCenterSettings helpCenterSettings) {
            if (ZendeskHelpCenterProvider.this.sanityCheckHelpCenterSettings(this.val$callback, helpCenterSettings)) {
                return;
            }
            ZendeskHelpCenterProvider.this.helpCenterService.getSuggestedArticles(this.val$suggestedArticleSearch.getQuery(), this.val$suggestedArticleSearch.getLocale() == null ? ZendeskHelpCenterProvider.this.getLocale(helpCenterSettings) : this.val$suggestedArticleSearch.getLocale(), g.d(this.val$suggestedArticleSearch.getLabelNames()) ? null : g.g(this.val$suggestedArticleSearch.getLabelNames()), this.val$suggestedArticleSearch.getCategoryId(), this.val$suggestedArticleSearch.getSectionId(), this.val$callback);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.ZendeskHelpCenterProvider$16  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass16 extends ZendeskCallbackSuccess<HelpCenterSettings> {
        final /* synthetic */ Article val$article;
        final /* synthetic */ f val$callback;
        final /* synthetic */ Locale val$locale;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.ZendeskHelpCenterProvider$16$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass1 extends ZendeskCallbackSuccess<Void> {
            AnonymousClass1(f fVar) {
                super(fVar);
            }

            @Override // zendesk.support.ZendeskHelpCenterProvider.ZendeskCallbackSuccess, aj.f
            public void onSuccess(Void r22) {
                ZendeskHelpCenterProvider.this.helpCenterSessionCache.unsetUniqueSearchResultClick();
                f fVar = AnonymousClass16.this.val$callback;
                if (fVar != null) {
                    fVar.onSuccess(r22);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass16(f fVar, f fVar2, Article article, Locale locale) {
            super(fVar);
            this.val$callback = fVar2;
            this.val$article = article;
            this.val$locale = locale;
        }

        @Override // zendesk.support.ZendeskHelpCenterProvider.ZendeskCallbackSuccess, aj.f
        public void onSuccess(HelpCenterSettings helpCenterSettings) {
            if (ZendeskHelpCenterProvider.this.sanityCheckHelpCenterSettings(this.val$callback, helpCenterSettings)) {
                return;
            }
            ZendeskHelpCenterProvider.this.helpCenterService.submitRecordArticleView(this.val$article.getId(), this.val$locale, new RecordArticleViewRequest(ZendeskHelpCenterProvider.this.helpCenterSessionCache.getLastSearch(), ZendeskHelpCenterProvider.this.helpCenterSessionCache.isUniqueSearchResultClick()), new AnonymousClass1(this.val$callback));
        }
    }

    /* renamed from: zendesk.support.ZendeskHelpCenterProvider$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass2 extends ZendeskCallbackSuccess<HelpCenterSettings> {
        final /* synthetic */ f val$callback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(f fVar, f fVar2) {
            super(fVar);
            this.val$callback = fVar2;
        }

        @Override // zendesk.support.ZendeskHelpCenterProvider.ZendeskCallbackSuccess, aj.f
        public void onSuccess(HelpCenterSettings helpCenterSettings) {
            if (ZendeskHelpCenterProvider.this.sanityCheckHelpCenterSettings(this.val$callback, helpCenterSettings)) {
                return;
            }
            ZendeskHelpCenterProvider.this.helpCenterService.getCategories(ZendeskHelpCenterProvider.this.getLocale(helpCenterSettings), this.val$callback);
        }
    }

    /* renamed from: zendesk.support.ZendeskHelpCenterProvider$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass3 extends ZendeskCallbackSuccess<HelpCenterSettings> {
        final /* synthetic */ f val$callback;
        final /* synthetic */ Long val$categoryId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(f fVar, f fVar2, Long l10) {
            super(fVar);
            this.val$callback = fVar2;
            this.val$categoryId = l10;
        }

        @Override // zendesk.support.ZendeskHelpCenterProvider.ZendeskCallbackSuccess, aj.f
        public void onSuccess(HelpCenterSettings helpCenterSettings) {
            if (ZendeskHelpCenterProvider.this.sanityCheckHelpCenterSettings(this.val$callback, helpCenterSettings)) {
                return;
            }
            ZendeskHelpCenterProvider.this.helpCenterService.getSectionsForCategory(this.val$categoryId, ZendeskHelpCenterProvider.this.getLocale(helpCenterSettings), this.val$callback);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.ZendeskHelpCenterProvider$4  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass4 extends ZendeskCallbackSuccess<HelpCenterSettings> {
        final /* synthetic */ f val$callback;
        final /* synthetic */ String val$labelNames;
        final /* synthetic */ Long val$sectionId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(f fVar, f fVar2, Long l10, String str) {
            super(fVar);
            this.val$callback = fVar2;
            this.val$sectionId = l10;
            this.val$labelNames = str;
        }

        @Override // zendesk.support.ZendeskHelpCenterProvider.ZendeskCallbackSuccess, aj.f
        public void onSuccess(HelpCenterSettings helpCenterSettings) {
            if (ZendeskHelpCenterProvider.this.sanityCheckHelpCenterSettings(this.val$callback, helpCenterSettings)) {
                return;
            }
            ZendeskHelpCenterProvider.this.helpCenterService.getArticlesForSection(this.val$sectionId, ZendeskHelpCenterProvider.this.getLocale(helpCenterSettings), "users", this.val$labelNames, this.val$callback);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.ZendeskHelpCenterProvider$5  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass5 extends ZendeskCallbackSuccess<HelpCenterSettings> {
        final /* synthetic */ f val$callback;
        final /* synthetic */ ListArticleQuery val$query;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.ZendeskHelpCenterProvider$5$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass1 extends ZendeskCallbackSuccess<ArticlesListResponse> {
            AnonymousClass1(f fVar) {
                super(fVar);
            }

            @Override // zendesk.support.ZendeskHelpCenterProvider.ZendeskCallbackSuccess, aj.f
            public void onSuccess(ArticlesListResponse articlesListResponse) {
                List<SearchArticle> asSearchArticleList = ZendeskHelpCenterProvider.this.asSearchArticleList(articlesListResponse);
                f fVar = AnonymousClass5.this.val$callback;
                if (fVar != null) {
                    fVar.onSuccess(asSearchArticleList);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(f fVar, f fVar2, ListArticleQuery listArticleQuery) {
            super(fVar);
            this.val$callback = fVar2;
            this.val$query = listArticleQuery;
        }

        @Override // zendesk.support.ZendeskHelpCenterProvider.ZendeskCallbackSuccess, aj.f
        public void onSuccess(HelpCenterSettings helpCenterSettings) {
            String include;
            if (ZendeskHelpCenterProvider.this.sanityCheckHelpCenterSettings(this.val$callback, helpCenterSettings)) {
                return;
            }
            if (this.val$query.getInclude() == null) {
                include = g.g("categories", "sections", "users");
            } else {
                include = this.val$query.getInclude();
            }
            String str = include;
            ZendeskHelpCenterProvider.this.helpCenterService.listArticles(g.g(this.val$query.getLabelNames()), this.val$query.getLocale() == null ? ZendeskHelpCenterProvider.this.getLocale(helpCenterSettings) : this.val$query.getLocale(), str, (this.val$query.getSortBy() == null ? SortBy.CREATED_AT : this.val$query.getSortBy()).getApiValue(), (this.val$query.getSortOrder() == null ? SortOrder.DESCENDING : this.val$query.getSortOrder()).getApiValue(), this.val$query.getPage(), this.val$query.getResultsPerPage(), new AnonymousClass1(this.val$callback));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.ZendeskHelpCenterProvider$6  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass6 extends ZendeskCallbackSuccess<HelpCenterSettings> {
        final /* synthetic */ f val$callback;
        final /* synthetic */ ListArticleQuery val$query;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.ZendeskHelpCenterProvider$6$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass1 extends ZendeskCallbackSuccess<ArticlesListResponse> {
            AnonymousClass1(f fVar) {
                super(fVar);
            }

            @Override // zendesk.support.ZendeskHelpCenterProvider.ZendeskCallbackSuccess, aj.f
            public void onSuccess(ArticlesListResponse articlesListResponse) {
                List<FlatArticle> asFlatArticleList = ZendeskHelpCenterProvider.this.asFlatArticleList(articlesListResponse);
                f fVar = AnonymousClass6.this.val$callback;
                if (fVar != null) {
                    fVar.onSuccess(asFlatArticleList);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass6(f fVar, f fVar2, ListArticleQuery listArticleQuery) {
            super(fVar);
            this.val$callback = fVar2;
            this.val$query = listArticleQuery;
        }

        @Override // zendesk.support.ZendeskHelpCenterProvider.ZendeskCallbackSuccess, aj.f
        public void onSuccess(HelpCenterSettings helpCenterSettings) {
            if (ZendeskHelpCenterProvider.this.sanityCheckHelpCenterSettings(this.val$callback, helpCenterSettings)) {
                return;
            }
            ZendeskHelpCenterProvider.this.helpCenterService.listArticles(g.g(this.val$query.getLabelNames()), this.val$query.getLocale() == null ? ZendeskHelpCenterProvider.this.getLocale(helpCenterSettings) : this.val$query.getLocale(), "categories,sections", (this.val$query.getSortBy() == null ? SortBy.CREATED_AT : this.val$query.getSortBy()).getApiValue(), (this.val$query.getSortOrder() == null ? SortOrder.DESCENDING : this.val$query.getSortOrder()).getApiValue(), this.val$query.getPage(), this.val$query.getResultsPerPage(), new AnonymousClass1(this.val$callback));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.ZendeskHelpCenterProvider$7  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass7 extends ZendeskCallbackSuccess<HelpCenterSettings> {
        final /* synthetic */ f val$callback;
        final /* synthetic */ HelpCenterSearch val$search;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.ZendeskHelpCenterProvider$7$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass1 extends ZendeskCallbackSuccess<ArticlesSearchResponse> {
            AnonymousClass1(f fVar) {
                super(fVar);
            }

            @Override // zendesk.support.ZendeskHelpCenterProvider.ZendeskCallbackSuccess, aj.f
            public void onSuccess(ArticlesSearchResponse articlesSearchResponse) {
                ZendeskHelpCenterProvider.this.helpCenterTracker.helpCenterSearched(AnonymousClass7.this.val$search.getQuery());
                ZendeskHelpCenterProvider.this.helpCenterSessionCache.setLastSearch(AnonymousClass7.this.val$search.getQuery(), (articlesSearchResponse == null || !a.i(articlesSearchResponse.getArticles())) ? 0 : articlesSearchResponse.getArticles().size());
                List<SearchArticle> asSearchArticleList = ZendeskHelpCenterProvider.this.asSearchArticleList(articlesSearchResponse);
                f fVar = AnonymousClass7.this.val$callback;
                if (fVar != null) {
                    fVar.onSuccess(asSearchArticleList);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass7(f fVar, f fVar2, HelpCenterSearch helpCenterSearch) {
            super(fVar);
            this.val$callback = fVar2;
            this.val$search = helpCenterSearch;
        }

        @Override // zendesk.support.ZendeskHelpCenterProvider.ZendeskCallbackSuccess, aj.f
        public void onSuccess(HelpCenterSettings helpCenterSettings) {
            Locale locale;
            if (ZendeskHelpCenterProvider.this.sanityCheckHelpCenterSettings(this.val$callback, helpCenterSettings)) {
                return;
            }
            String g10 = g.d(this.val$search.getInclude()) ? g.g("categories", "sections", "users") : g.g(this.val$search.getInclude());
            String g11 = g.d(this.val$search.getLabelNames()) ? null : g.g(this.val$search.getLabelNames());
            if (this.val$search.getLocale() == null) {
                locale = ZendeskHelpCenterProvider.this.getLocale(helpCenterSettings);
            } else {
                locale = this.val$search.getLocale();
            }
            ZendeskHelpCenterProvider.this.helpCenterService.searchArticles(this.val$search.getQuery(), locale, g10, g11, this.val$search.getCategoryIds(), this.val$search.getSectionIds(), this.val$search.getPage(), this.val$search.getPerPage(), new AnonymousClass1(this.val$callback));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.ZendeskHelpCenterProvider$8  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass8 extends ZendeskCallbackSuccess<HelpCenterSettings> {
        final /* synthetic */ Long val$articleId;
        final /* synthetic */ f val$callback;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.ZendeskHelpCenterProvider$8$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass1 extends ZendeskCallbackSuccess<Article> {

            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: zendesk.support.ZendeskHelpCenterProvider$8$1$1  reason: invalid class name and collision with other inner class name */
            /* loaded from: classes5.dex */
            public class C07821 extends f<Void> {
                C07821() {
                }

                @Override // aj.f
                public void onError(aj.a aVar) {
                    Logger.e(ZendeskHelpCenterProvider.LOG_TAG, "Error submitting Help Center reporting: [reason] %s [isNetworkError] %s [status] %d", aVar.getReason(), Boolean.valueOf(aVar.c()), Integer.valueOf(aVar.getStatus()));
                }

                @Override // aj.f
                public void onSuccess(Void r12) {
                }
            }

            AnonymousClass1(f fVar) {
                super(fVar);
            }

            @Override // zendesk.support.ZendeskHelpCenterProvider.ZendeskCallbackSuccess, aj.f
            public void onSuccess(Article article) {
                ZendeskHelpCenterProvider.this.submitRecordArticleView(article, d.c(article.getLocale()), new C07821());
                f fVar = AnonymousClass8.this.val$callback;
                if (fVar != null) {
                    fVar.onSuccess(article);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass8(f fVar, f fVar2, Long l10) {
            super(fVar);
            this.val$callback = fVar2;
            this.val$articleId = l10;
        }

        @Override // zendesk.support.ZendeskHelpCenterProvider.ZendeskCallbackSuccess, aj.f
        public void onSuccess(HelpCenterSettings helpCenterSettings) {
            if (ZendeskHelpCenterProvider.this.sanityCheckHelpCenterSettings(this.val$callback, helpCenterSettings)) {
                return;
            }
            ZendeskHelpCenterProvider.this.helpCenterService.getArticle(this.val$articleId, ZendeskHelpCenterProvider.this.getLocale(helpCenterSettings), "users", new AnonymousClass1(this.val$callback));
        }
    }

    /* renamed from: zendesk.support.ZendeskHelpCenterProvider$9  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass9 extends ZendeskCallbackSuccess<HelpCenterSettings> {
        final /* synthetic */ f val$callback;
        final /* synthetic */ Long val$sectionId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass9(f fVar, f fVar2, Long l10) {
            super(fVar);
            this.val$callback = fVar2;
            this.val$sectionId = l10;
        }

        @Override // zendesk.support.ZendeskHelpCenterProvider.ZendeskCallbackSuccess, aj.f
        public void onSuccess(HelpCenterSettings helpCenterSettings) {
            if (ZendeskHelpCenterProvider.this.sanityCheckHelpCenterSettings(this.val$callback, helpCenterSettings)) {
                return;
            }
            ZendeskHelpCenterProvider.this.helpCenterService.getSectionById(this.val$sectionId, ZendeskHelpCenterProvider.this.getLocale(helpCenterSettings), this.val$callback);
        }
    }

    /* loaded from: classes5.dex */
    static abstract class ZendeskCallbackSuccess<E> extends f<E> {
        private final f callback;

        ZendeskCallbackSuccess(f fVar) {
            this.callback = fVar;
        }

        @Override // aj.f
        public void onError(aj.a aVar) {
            f fVar = this.callback;
            if (fVar != null) {
                fVar.onError(aVar);
            }
        }

        @Override // aj.f
        public abstract void onSuccess(E e10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ZendeskHelpCenterProvider(HelpCenterSettingsProvider helpCenterSettingsProvider, HelpCenterBlipsProvider helpCenterBlipsProvider, ZendeskHelpCenterService zendeskHelpCenterService, HelpCenterSessionCache helpCenterSessionCache, HelpCenterTracker helpCenterTracker) {
        this.settingsProvider = helpCenterSettingsProvider;
        this.blipsProvider = helpCenterBlipsProvider;
        this.helpCenterService = zendeskHelpCenterService;
        this.helpCenterSessionCache = helpCenterSessionCache;
        this.helpCenterTracker = helpCenterTracker;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkSettingsAndVotingEnabled(f<?> fVar, HelpCenterSettings helpCenterSettings) {
        if (!sanityCheckHelpCenterSettings(fVar, helpCenterSettings)) {
            if (helpCenterSettings.isArticleVotingEnabled()) {
                return true;
            }
            Logger.e(LOG_TAG, "Help Center voting is disabled in your app's settings. Can not continue with the call", new Object[0]);
            if (fVar != null) {
                fVar.onError(new b("Help Center voting is disabled in your app's settings. Can not continue with the call"));
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<HelpItem> convert(HelpResponse helpResponse) {
        if (helpResponse == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (CategoryItem categoryItem : helpResponse.getCategories()) {
            arrayList.add(categoryItem);
            for (SectionItem sectionItem : categoryItem.getSections()) {
                arrayList.add(sectionItem);
                arrayList.addAll(sectionItem.getChildren());
            }
        }
        return arrayList;
    }

    List<FlatArticle> asFlatArticleList(ArticlesResponse articlesResponse) {
        if (articlesResponse == null) {
            return new ArrayList();
        }
        List<Category> categories = articlesResponse.getCategories();
        List<Section> sections = articlesResponse.getSections();
        List<Article> articles = articlesResponse.getArticles();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        List<FlatArticle> arrayList = new ArrayList<>();
        if (a.i(articles)) {
            for (Category category : categories) {
                hashMap.put(category.getId(), category);
            }
            for (Section section : sections) {
                hashMap2.put(section.getId(), section);
            }
            for (Article article : articles) {
                Section section2 = (Section) hashMap2.get(article.getSectionId());
                arrayList.add(new FlatArticle((Category) hashMap.get(section2.getCategoryId()), section2, article));
            }
        } else {
            Logger.b(LOG_TAG, "There are no articles contained in this account", new Object[0]);
            arrayList = Collections.emptyList();
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    List<SearchArticle> asSearchArticleList(ArticlesResponse articlesResponse) {
        Section section;
        ArrayList arrayList = new ArrayList();
        if (articlesResponse == null) {
            return arrayList;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        List<Article> e10 = a.e(articlesResponse.getArticles());
        List<Section> e11 = a.e(articlesResponse.getSections());
        List<Category> e12 = a.e(articlesResponse.getCategories());
        List<zendesk.core.User> e13 = a.e(articlesResponse.getUsers());
        for (Section section2 : e11) {
            if (section2.getId() != null) {
                hashMap.put(section2.getId(), section2);
            }
        }
        for (Category category : e12) {
            if (category.getId() != null) {
                hashMap2.put(category.getId(), category);
            }
        }
        for (zendesk.core.User user : e13) {
            if (user.getId() != null) {
                hashMap3.put(user.getId(), user);
            }
        }
        for (Article article : e10) {
            Category category2 = null;
            if (article.getSectionId() != null) {
                section = (Section) hashMap.get(article.getSectionId());
            } else {
                Logger.k(LOG_TAG, "Unable to determine section as section id was null.", new Object[0]);
                section = null;
            }
            if (section != null && section.getCategoryId() != null) {
                category2 = (Category) hashMap2.get(section.getCategoryId());
            } else {
                Logger.k(LOG_TAG, "Unable to determine category as section was null.", new Object[0]);
            }
            if (article.getAuthorId() != null) {
                article.setAuthor((zendesk.core.User) hashMap3.get(article.getAuthorId()));
            } else {
                Logger.k(LOG_TAG, "Unable to determine author as author id was null.", new Object[0]);
            }
            arrayList.add(new SearchArticle(article, section, category2));
        }
        return arrayList;
    }

    @Override // zendesk.support.HelpCenterProvider
    public void deleteVote(Long l10, f<Void> fVar) {
        if (sanityCheck(fVar, l10)) {
            return;
        }
        this.settingsProvider.getSettings(new AnonymousClass14(fVar, fVar, l10));
    }

    @Override // zendesk.support.HelpCenterProvider
    public void downvoteArticle(Long l10, f<ArticleVote> fVar) {
        if (sanityCheck(fVar, l10)) {
            return;
        }
        this.settingsProvider.getSettings(new AnonymousClass13(fVar, fVar, l10));
    }

    @Override // zendesk.support.HelpCenterProvider
    public void getArticle(Long l10, f<Article> fVar) {
        if (sanityCheck(fVar, l10)) {
            return;
        }
        this.settingsProvider.getSettings(new AnonymousClass8(fVar, fVar, l10));
    }

    @Override // zendesk.support.HelpCenterProvider
    public void getArticles(Long l10, f<List<Article>> fVar) {
        getArticles(l10, null, fVar);
    }

    @Override // zendesk.support.HelpCenterProvider
    public void getAttachments(Long l10, AttachmentType attachmentType, f<List<HelpCenterAttachment>> fVar) {
        if (sanityCheck(fVar, l10, attachmentType)) {
            return;
        }
        this.settingsProvider.getSettings(new AnonymousClass11(fVar, fVar, l10, attachmentType));
    }

    @Override // zendesk.support.HelpCenterProvider
    public void getCategories(f<List<Category>> fVar) {
        if (sanityCheck(fVar, new Object[0])) {
            return;
        }
        this.settingsProvider.getSettings(new AnonymousClass2(fVar, fVar));
    }

    @Override // zendesk.support.HelpCenterProvider
    public void getCategory(Long l10, f<Category> fVar) {
        if (sanityCheck(fVar, l10)) {
            return;
        }
        this.settingsProvider.getSettings(new AnonymousClass10(fVar, fVar, l10));
    }

    @Override // zendesk.support.HelpCenterProvider
    public void getHelp(HelpRequest helpRequest, f<List<HelpItem>> fVar) {
        this.settingsProvider.getSettings(new AnonymousClass1(fVar, fVar, helpRequest));
    }

    Locale getLocale(HelpCenterSettings helpCenterSettings) {
        String str;
        Guide guide = Guide.INSTANCE;
        if (guide.getHelpCenterLocaleOverride() != null) {
            return guide.getHelpCenterLocaleOverride();
        }
        if (helpCenterSettings != null) {
            str = helpCenterSettings.getLocale();
        } else {
            str = "";
        }
        if (g.d(str)) {
            return Locale.getDefault();
        }
        return d.c(str);
    }

    @Override // zendesk.support.HelpCenterProvider
    public void getSection(Long l10, f<Section> fVar) {
        if (sanityCheck(fVar, l10)) {
            return;
        }
        this.settingsProvider.getSettings(new AnonymousClass9(fVar, fVar, l10));
    }

    @Override // zendesk.support.HelpCenterProvider
    public void getSections(Long l10, f<List<Section>> fVar) {
        if (sanityCheck(fVar, l10)) {
            return;
        }
        this.settingsProvider.getSettings(new AnonymousClass3(fVar, fVar, l10));
    }

    @Override // zendesk.support.HelpCenterProvider
    public void getSuggestedArticles(SuggestedArticleSearch suggestedArticleSearch, f<Object> fVar) {
        if (sanityCheck(fVar, suggestedArticleSearch)) {
            return;
        }
        this.settingsProvider.getSettings(new AnonymousClass15(fVar, fVar, suggestedArticleSearch));
    }

    @Override // zendesk.support.HelpCenterProvider
    public void listArticles(ListArticleQuery listArticleQuery, f<List<SearchArticle>> fVar) {
        if (sanityCheck(fVar, listArticleQuery)) {
            return;
        }
        this.settingsProvider.getSettings(new AnonymousClass5(fVar, fVar, listArticleQuery));
    }

    @Override // zendesk.support.HelpCenterProvider
    public void listArticlesFlat(ListArticleQuery listArticleQuery, f<List<FlatArticle>> fVar) {
        if (sanityCheck(fVar, listArticleQuery)) {
            return;
        }
        this.settingsProvider.getSettings(new AnonymousClass6(fVar, fVar, listArticleQuery));
    }

    boolean sanityCheck(f<?> fVar, Object... objArr) {
        if (objArr != null) {
            boolean z10 = true;
            for (Object obj : objArr) {
                if (obj == null) {
                    z10 = false;
                }
            }
            if (!z10) {
                Logger.e(LOG_TAG, "One or more provided parameters are null.", new Object[0]);
                if (fVar != null) {
                    fVar.onError(new b("One or more provided parameters are null."));
                }
                return true;
            }
        }
        return false;
    }

    boolean sanityCheckHelpCenterSettings(f<?> fVar, HelpCenterSettings helpCenterSettings) {
        if (helpCenterSettings == null) {
            Logger.e(LOG_TAG, "Help Center settings are null. Can not continue with the call", new Object[0]);
            if (fVar != null) {
                fVar.onError(new b("Help Center settings are null. Can not continue with the call"));
            }
            return true;
        } else if (helpCenterSettings.isEnabled()) {
            return false;
        } else {
            Logger.e(LOG_TAG, "Help Center is disabled in your app's settings. Can not continue with the call", new Object[0]);
            if (fVar != null) {
                fVar.onError(new b("Help Center is disabled in your app's settings. Can not continue with the call"));
            }
            return true;
        }
    }

    @Override // zendesk.support.HelpCenterProvider
    public void searchArticles(HelpCenterSearch helpCenterSearch, f<List<SearchArticle>> fVar) {
        if (sanityCheck(fVar, helpCenterSearch)) {
            return;
        }
        this.blipsProvider.helpCenterSearch(helpCenterSearch.getQuery());
        this.settingsProvider.getSettings(new AnonymousClass7(fVar, fVar, helpCenterSearch));
    }

    @Override // zendesk.support.HelpCenterProvider
    public void submitRecordArticleView(Article article, Locale locale, f<Void> fVar) {
        if (sanityCheck(fVar, article)) {
            return;
        }
        this.helpCenterTracker.helpCenterArticleViewed();
        this.blipsProvider.articleView(article);
        this.settingsProvider.getSettings(new AnonymousClass16(fVar, fVar, article, locale));
    }

    @Override // zendesk.support.HelpCenterProvider
    public void upvoteArticle(Long l10, f<ArticleVote> fVar) {
        if (sanityCheck(fVar, l10)) {
            return;
        }
        this.settingsProvider.getSettings(new AnonymousClass12(fVar, fVar, l10));
    }

    @Override // zendesk.support.HelpCenterProvider
    public void getArticles(Long l10, String str, f<List<Article>> fVar) {
        if (sanityCheck(fVar, l10)) {
            return;
        }
        this.settingsProvider.getSettings(new AnonymousClass4(fVar, fVar, l10, str));
    }
}

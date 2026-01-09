package zendesk.support;

import fp.a;
import fp.b;
import fp.f;
import fp.o;
import fp.s;
import fp.t;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public interface HelpCenterService {
    @b("/api/v2/help_center/votes/{vote_id}.json")
    dp.b<Void> deleteVote(@s("vote_id") Long l10);

    @o("/api/v2/help_center/articles/{article_id}/down.json")
    dp.b<ArticleVoteResponse> downvoteArticle(@s("article_id") Long l10, @a String str);

    @f("/hc/api/mobile/{locale}/articles/{article_id}.json?respect_sanitization_settings=true")
    dp.b<ArticleResponse> getArticle(@s("locale") String str, @s("article_id") Long l10, @t("include") String str2);

    @f("/api/v2/help_center/{locale}/sections/{id}/articles.json?respect_sanitization_settings=true")
    dp.b<ArticlesListResponse> getArticles(@s("locale") String str, @s("id") Long l10, @t("label_names") String str2, @t("include") String str3, @t("per_page") int i10);

    @f("/api/v2/help_center/{locale}/articles/{article_id}/attachments/{attachment_type}.json")
    dp.b<AttachmentResponse> getAttachments(@s("locale") String str, @s("article_id") Long l10, @s("attachment_type") String str2);

    @f("/api/v2/help_center/{locale}/categories.json?per_page=1000")
    dp.b<CategoriesResponse> getCategories(@s("locale") String str);

    @f("/api/v2/help_center/{locale}/categories/{category_id}.json")
    dp.b<CategoryResponse> getCategoryById(@s("locale") String str, @s("category_id") Long l10);

    @f("/hc/api/mobile/{locale}/article_tree.json")
    dp.b<HelpResponse> getHelp(@s("locale") String str, @t("category_ids") String str2, @t("section_ids") String str3, @t("include") String str4, @t("limit") int i10, @t("article_labels") String str5, @t("per_page") int i11, @t("sort_by") String str6, @t("sort_order") String str7);

    @f("/api/v2/help_center/{locale}/sections/{section_id}.json")
    dp.b<SectionResponse> getSectionById(@s("locale") String str, @s("section_id") Long l10);

    @f("/api/v2/help_center/{locale}/categories/{id}/sections.json")
    dp.b<SectionsResponse> getSections(@s("locale") String str, @s("id") Long l10, @t("per_page") int i10);

    @f("/api/mobile/help_center/search/deflect.json?respect_sanitization_settings=true")
    dp.b<Object> getSuggestedArticles(@t("query") String str, @t("locale") String str2, @t("label_names") String str3, @t("category") Long l10, @t("section") Long l11);

    @f("/api/v2/help_center/{locale}/articles.json?respect_sanitization_settings=true")
    dp.b<ArticlesListResponse> listArticles(@s("locale") String str, @t("label_names") String str2, @t("include") String str3, @t("sort_by") String str4, @t("sort_order") String str5, @t("page") Integer num, @t("per_page") Integer num2);

    @f("/api/v2/help_center/articles/search.json?respect_sanitization_settings=true&origin=mobile_sdk")
    dp.b<ArticlesSearchResponse> searchArticles(@t("query") String str, @t("locale") String str2, @t("include") String str3, @t("label_names") String str4, @t("category") String str5, @t("section") String str6, @t("page") Integer num, @t("per_page") Integer num2);

    @o("/api/v2/help_center/{locale}/articles/{article_id}/stats/view.json")
    dp.b<Void> submitRecordArticleView(@s("article_id") Long l10, @s("locale") String str, @a RecordArticleViewRequest recordArticleViewRequest);

    @o("/api/v2/help_center/articles/{article_id}/up.json")
    dp.b<ArticleVoteResponse> upvoteArticle(@s("article_id") Long l10, @a String str);
}

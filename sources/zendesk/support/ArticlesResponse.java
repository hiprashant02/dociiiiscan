package zendesk.support;

import java.util.List;
/* loaded from: classes5.dex */
interface ArticlesResponse {
    List<Article> getArticles();

    List<Category> getCategories();

    List<Section> getSections();

    List<zendesk.core.User> getUsers();
}

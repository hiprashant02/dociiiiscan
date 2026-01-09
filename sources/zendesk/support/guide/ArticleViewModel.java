package zendesk.support.guide;

import java.io.Serializable;
import java.util.Date;
import zendesk.support.Article;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class ArticleViewModel implements Serializable {
    private final String authorName;
    private final String body;
    private final Date createdAt;

    /* renamed from: id  reason: collision with root package name */
    private final long f56704id;
    private final String title;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArticleViewModel(Article article) {
        String name;
        this.f56704id = article.getId().longValue();
        this.title = article.getTitle();
        this.body = article.getBody();
        this.createdAt = article.getCreatedAt();
        if (article.getAuthor() == null) {
            name = null;
        } else {
            name = article.getAuthor().getName();
        }
        this.authorName = name;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getAuthorName() {
        return this.authorName;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getBody() {
        return this.body;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Date getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getId() {
        return this.f56704id;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getTitle() {
        return this.title;
    }
}

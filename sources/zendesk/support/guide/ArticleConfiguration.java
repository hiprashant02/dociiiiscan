package zendesk.support.guide;

import android.content.Context;
import android.content.Intent;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kp.a;
import kp.b;
import zendesk.classic.messaging.EngineListRegistry;
import zendesk.classic.messaging.c;
import zendesk.support.Article;
/* loaded from: classes5.dex */
public class ArticleConfiguration implements a {
    static final int ARTICLE_ID = 1;
    static final int ARTICLE_MODEL = 2;
    static final int UNKNOWN = -1;
    private final ArticleViewModel article;
    private final long articleId;
    private final int configurationState;
    private final List<a> configurations;
    private final boolean contactUsVisible;
    private final String engineRegistryId;

    /* loaded from: classes5.dex */
    public static class Builder {
        private ArticleViewModel article;
        private long articleId;
        private boolean contactUsVisible = true;
        private List<a> configurations = Collections.emptyList();
        private List<c> engines = Collections.emptyList();
        private int configurationState = -1;

        public Builder(long j10) {
            this.articleId = j10;
        }

        private void setConfigurations(List<a> list) {
            if (bj.a.i(list)) {
                this.configurations = list;
                ArticleConfiguration articleConfiguration = (ArticleConfiguration) b.h().e(list, ArticleConfiguration.class);
                if (articleConfiguration != null) {
                    this.contactUsVisible = articleConfiguration.isContactUsButtonVisible();
                    this.engines = EngineListRegistry.INSTANCE.retrieveEngineList(articleConfiguration.engineRegistryId);
                }
            }
        }

        public a config() {
            return new ArticleConfiguration(this, EngineListRegistry.INSTANCE.register(this.engines));
        }

        public Intent intent(Context context, a... aVarArr) {
            return intent(context, Arrays.asList(aVarArr));
        }

        public void show(Context context, a... aVarArr) {
            context.startActivity(intent(context, aVarArr));
        }

        public Builder withContactUsButtonVisible(boolean z10) {
            this.contactUsVisible = z10;
            return this;
        }

        public Builder withEngines(List<c> list) {
            this.engines = list;
            return this;
        }

        public Intent intent(Context context, List<a> list) {
            setConfigurations(list);
            a config = config();
            Intent intent = new Intent(context, ViewArticleActivity.class);
            b.h().c(intent, config);
            return intent;
        }

        public void show(Context context, List<a> list) {
            context.startActivity(intent(context, list));
        }

        public Builder withEngines(c... cVarArr) {
            return withEngines(Arrays.asList(cVarArr));
        }

        public Builder(Article article) {
            this.article = new ArticleViewModel(article);
        }

        public Builder() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArticleViewModel getArticle() {
        return this.article;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getArticleId() {
        return this.articleId;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getConfigurationState() {
        return this.configurationState;
    }

    @Override // kp.a
    public List<a> getConfigurations() {
        return b.h().a(this.configurations, this);
    }

    public List<c> getEngines() {
        return EngineListRegistry.INSTANCE.retrieveEngineList(this.engineRegistryId);
    }

    public boolean isContactUsButtonVisible() {
        return this.contactUsVisible;
    }

    private ArticleConfiguration(Builder builder, String str) {
        this.configurationState = builder.configurationState;
        this.article = builder.article;
        this.articleId = builder.articleId;
        this.contactUsVisible = builder.contactUsVisible;
        this.configurations = builder.configurations;
        this.engineRegistryId = str;
    }
}

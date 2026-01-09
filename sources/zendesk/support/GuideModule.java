package zendesk.support;

import java.util.UUID;
import okhttp3.OkHttpClient;
/* loaded from: classes5.dex */
public class GuideModule {
    private final ArticleVoteStorage articleVoteStorage;
    private final HelpCenterBlipsProvider blipsProvider;
    private final HelpCenterProvider helpCenterProvider;
    private final HelpCenterTracker helpCenterTracker;

    /* renamed from: id  reason: collision with root package name */
    private final UUID f56690id = UUID.randomUUID();
    private final OkHttpClient okHttpClient;
    private final HelpCenterSettingsProvider settingsProvider;

    public GuideModule(HelpCenterProvider helpCenterProvider, HelpCenterSettingsProvider helpCenterSettingsProvider, HelpCenterBlipsProvider helpCenterBlipsProvider, HelpCenterTracker helpCenterTracker, ArticleVoteStorage articleVoteStorage, OkHttpClient okHttpClient) {
        this.helpCenterProvider = helpCenterProvider;
        this.settingsProvider = helpCenterSettingsProvider;
        this.blipsProvider = helpCenterBlipsProvider;
        this.helpCenterTracker = helpCenterTracker;
        this.articleVoteStorage = articleVoteStorage;
        this.okHttpClient = okHttpClient;
    }

    public UUID getId() {
        return this.f56690id;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArticleVoteStorage providesArticleVoteStorage() {
        return this.articleVoteStorage;
    }

    HelpCenterBlipsProvider providesBlipsProvider() {
        return this.blipsProvider;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public HelpCenterProvider providesHelpCenterProvider() {
        return this.helpCenterProvider;
    }

    HelpCenterTracker providesHelpCenterTracker() {
        return this.helpCenterTracker;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public OkHttpClient providesOkHttpClient() {
        return this.okHttpClient;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public HelpCenterSettingsProvider providesSettingsProvider() {
        return this.settingsProvider;
    }
}

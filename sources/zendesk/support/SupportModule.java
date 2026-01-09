package zendesk.support;

import java.util.UUID;
import okhttp3.OkHttpClient;
/* loaded from: classes5.dex */
public class SupportModule {
    private final ArticleVoteStorage articleVoteStorage;
    private final SupportBlipsProvider blipsProvider;
    private final HelpCenterProvider helpCenterProvider;

    /* renamed from: id  reason: collision with root package name */
    private final UUID f56699id = UUID.randomUUID();
    private final OkHttpClient okHttpClient;
    private final RequestProvider requestProvider;
    private final SupportSettingsProvider settingsProvider;
    private final UploadProvider uploadProvider;
    private final ZendeskTracker zendeskTracker;

    public SupportModule(RequestProvider requestProvider, UploadProvider uploadProvider, HelpCenterProvider helpCenterProvider, SupportSettingsProvider supportSettingsProvider, SupportBlipsProvider supportBlipsProvider, OkHttpClient okHttpClient, ZendeskTracker zendeskTracker, ArticleVoteStorage articleVoteStorage) {
        this.requestProvider = requestProvider;
        this.uploadProvider = uploadProvider;
        this.helpCenterProvider = helpCenterProvider;
        this.settingsProvider = supportSettingsProvider;
        this.blipsProvider = supportBlipsProvider;
        this.okHttpClient = okHttpClient;
        this.zendeskTracker = zendeskTracker;
        this.articleVoteStorage = articleVoteStorage;
    }

    public UUID getId() {
        return this.f56699id;
    }

    ArticleVoteStorage providesArticleVoteStorage() {
        return this.articleVoteStorage;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SupportBlipsProvider providesBlipsProvider() {
        return this.blipsProvider;
    }

    HelpCenterProvider providesHelpCenterProvider() {
        return this.helpCenterProvider;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public OkHttpClient providesOkHttpClient() {
        return this.okHttpClient;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RequestProvider providesRequestProvider() {
        return this.requestProvider;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SupportSettingsProvider providesSettingsProvider() {
        return this.settingsProvider;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public UploadProvider providesUploadProvider() {
        return this.uploadProvider;
    }

    ZendeskTracker providesZendeskTracker() {
        return this.zendeskTracker;
    }
}

package zendesk.support.guide;

import aj.a;
import aj.e;
import aj.f;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.d;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import bj.g;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import com.microsoft.identity.common.java.commands.parameters.CommandParameters;
import com.zendesk.guide.sdk.R$id;
import com.zendesk.guide.sdk.R$layout;
import com.zendesk.guide.sdk.R$string;
import com.zendesk.guide.sdk.R$style;
import com.zendesk.logger.Logger;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.text.DateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kp.b;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import zendesk.classic.messaging.MessagingActivity;
import zendesk.classic.messaging.c;
import zendesk.core.ActionDescription;
import zendesk.core.ActionHandler;
import zendesk.core.ActionHandlerRegistry;
import zendesk.core.AnonymousIdentity;
import zendesk.core.ApplicationConfiguration;
import zendesk.core.Identity;
import zendesk.core.NetworkAware;
import zendesk.core.NetworkInfoProvider;
import zendesk.core.UrlHelper;
import zendesk.core.Zendesk;
import zendesk.support.Article;
import zendesk.support.ArticleVoteStorage;
import zendesk.support.AttachmentType;
import zendesk.support.HelpCenterAttachment;
import zendesk.support.HelpCenterProvider;
import zendesk.support.HelpCenterSettings;
import zendesk.support.HelpCenterSettingsProvider;
import zendesk.support.guide.ArticleConfiguration;
/* loaded from: classes5.dex */
public class ViewArticleActivity extends d implements AdapterView.OnItemClickListener {
    private static final String ARTICLE_DETAIL_FORMAT_STRING = "%s %s <span dir=\"auto\">%s</span>";
    private static final String CSS_FILE = "file:///android_asset/help_center_article_style.css";
    private static final long FETCH_ATTACHMENTS_DELAY_MILLIS = 250;
    static final String LOG_TAG = "ViewArticleActivity";
    private static final Integer NETWORK_AWARE_ID = 57564;
    private static final String TYPE_TEXT_HTML = "text/html";
    private static final String UTF_8_ENCODING_TYPE = "UTF-8";
    ActionHandlerRegistry actionHandlerRegistry;
    private ArticleAttachmentAdapter adapter;
    ApplicationConfiguration applicationConfiguration;
    private ArticleViewModel article;
    private WebView articleContentWebView;
    private Long articleId;
    ArticleVoteStorage articleVoteStorage;
    private ArticleVotingView articleVotingView;
    private ListView attachmentListView;
    private e<List<HelpCenterAttachment>> attachmentRequestCallback;
    private ArticleConfiguration config;
    b configurationHelper;
    private CoordinatorLayout coordinatorLayout;
    private List<c> engines;
    HelpCenterProvider helpCenterProvider;
    NetworkInfoProvider networkInfoProvider;
    OkHttpClient okHttpClient;
    private ProgressBar progressView;
    HelpCenterSettingsProvider settingsProvider;
    private Snackbar snackbar;
    private final AggregatedCallback<HelpCenterSettings> settingsAggregatedCallback = new AggregatedCallback<>();
    private final Handler handler = new Handler();
    private final NetworkAware networkConnectionCallbacks = new AnonymousClass6();

    /* renamed from: zendesk.support.guide.ViewArticleActivity$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1 implements View.OnClickListener {
        AnonymousClass1() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ViewArticleActivity.this.showContactZendesk();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.guide.ViewArticleActivity$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass2 extends WebViewClient {
        AnonymousClass2() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [java.io.InputStream] */
        /* JADX WARN: Type inference failed for: r0v14 */
        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            InputStream inputStream;
            String str2;
            InputStream inputStream2;
            String str3;
            String zendeskUrl = ViewArticleActivity.this.applicationConfiguration.getZendeskUrl();
            if (!g.d(zendeskUrl) && str.startsWith(zendeskUrl)) {
                Identity identity = Zendesk.INSTANCE.getIdentity();
                if (UrlHelper.isGuideRequest(str) && (identity instanceof AnonymousIdentity)) {
                    Logger.k(ViewArticleActivity.LOG_TAG, "Will not intercept request because it is anonymous guide request", new Object[0]);
                    return super.shouldInterceptRequest(webView, str);
                }
                String str4 = null;
                try {
                    Response execute = ViewArticleActivity.this.okHttpClient.newCall(new Request.Builder().url(str).build()).execute();
                    if (execute != null && execute.isSuccessful() && execute.body() != null) {
                        inputStream = execute.body().byteStream();
                        try {
                            MediaType contentType = execute.body().contentType();
                            if (contentType != null) {
                                if (g.b(contentType.type()) && g.b(contentType.subtype())) {
                                    str2 = String.format(Locale.US, CommandParameters.APPLICATION_IDENTIFIER_FORMAT, contentType.type(), contentType.subtype());
                                } else {
                                    str2 = null;
                                }
                                try {
                                    Charset charset = contentType.charset();
                                    if (charset != null) {
                                        str4 = charset.name();
                                    }
                                    str3 = str4;
                                } catch (Exception e10) {
                                    e = e10;
                                    Logger.d(ViewArticleActivity.LOG_TAG, "Exception encountered when trying to intercept request", e, new Object[0]);
                                    inputStream2 = inputStream;
                                    return new WebResourceResponse(str2, str4, inputStream2);
                                }
                            } else {
                                str3 = null;
                                str2 = null;
                            }
                            str4 = inputStream;
                        } catch (Exception e11) {
                            e = e11;
                            str2 = null;
                        }
                    } else {
                        str3 = null;
                        str2 = null;
                    }
                    inputStream2 = str4;
                    str4 = str3;
                } catch (Exception e12) {
                    e = e12;
                    inputStream = null;
                    str2 = null;
                }
                return new WebResourceResponse(str2, str4, inputStream2);
            }
            Logger.k(ViewArticleActivity.LOG_TAG, "Will not intercept request because the url is not hosted by Zendesk" + str, new Object[0]);
            return super.shouldInterceptRequest(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            ActionHandler handlerByAction = ViewArticleActivity.this.actionHandlerRegistry.handlerByAction(str);
            if (handlerByAction != null) {
                HashMap hashMap = new HashMap();
                hashMap.put("help_center_view_article", str);
                ViewArticleActivity viewArticleActivity = ViewArticleActivity.this;
                viewArticleActivity.configurationHelper.d(hashMap, viewArticleActivity.config);
                handlerByAction.handle(hashMap, ViewArticleActivity.this);
                return true;
            }
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            if (intent.resolveActivity(webView.getContext().getPackageManager()) != null) {
                webView.getContext().startActivity(intent);
                return true;
            }
            Logger.b(ViewArticleActivity.LOG_TAG, "No browser available to open url: " + str, new Object[0]);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.guide.ViewArticleActivity$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass3 extends f<Article> {
        AnonymousClass3() {
        }

        @Override // aj.f
        public void onError(a aVar) {
            ViewArticleActivity.this.setLoadingState(LoadingState.ERRORED);
        }

        @Override // aj.f
        public void onSuccess(Article article) {
            ViewArticleActivity.this.article = new ArticleViewModel(article);
            ViewArticleActivity.this.loadArticleBody();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.guide.ViewArticleActivity$4  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass4 implements Runnable {
        AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewArticleActivity viewArticleActivity = ViewArticleActivity.this;
            viewArticleActivity.fetchAttachmentsForArticle(viewArticleActivity.article.getId());
            ViewArticleActivity.this.applyVoteButtonSettings();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.guide.ViewArticleActivity$5  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass5 implements View.OnClickListener {
        AnonymousClass5() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ViewArticleActivity.this.articleId != null && ViewArticleActivity.this.article == null) {
                ViewArticleActivity viewArticleActivity = ViewArticleActivity.this;
                viewArticleActivity.fetchArticle(viewArticleActivity.articleId.longValue());
            } else if (ViewArticleActivity.this.article != null) {
                ViewArticleActivity viewArticleActivity2 = ViewArticleActivity.this;
                viewArticleActivity2.fetchAttachmentsForArticle(viewArticleActivity2.article.getId());
            }
            ViewArticleActivity.this.dimissSnackBar();
        }
    }

    /* renamed from: zendesk.support.guide.ViewArticleActivity$6  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass6 implements NetworkAware {
        boolean connected = true;

        AnonymousClass6() {
        }

        @Override // zendesk.core.NetworkAware
        public void onNetworkAvailable() {
            if (NetworkUtils.isConnectedOrConnecting(ViewArticleActivity.this)) {
                ViewArticleActivity.this.dimissSnackBar();
                this.connected = true;
                if (ViewArticleActivity.this.articleId != null && ViewArticleActivity.this.article == null) {
                    ViewArticleActivity viewArticleActivity = ViewArticleActivity.this;
                    viewArticleActivity.fetchArticle(viewArticleActivity.articleId.longValue());
                } else if (ViewArticleActivity.this.article != null) {
                    ViewArticleActivity viewArticleActivity2 = ViewArticleActivity.this;
                    viewArticleActivity2.fetchAttachmentsForArticle(viewArticleActivity2.article.getId());
                }
            }
        }

        @Override // zendesk.core.NetworkAware
        public void onNetworkUnavailable() {
            if (!NetworkUtils.isConnectedOrConnecting(ViewArticleActivity.this) && this.connected) {
                this.connected = false;
                ViewArticleActivity.this.dimissSnackBar();
                ViewArticleActivity viewArticleActivity = ViewArticleActivity.this;
                viewArticleActivity.snackbar = Snackbar.n0(viewArticleActivity.coordinatorLayout, R$string.zg_general_no_connection_message, -2);
                ViewArticleActivity.this.snackbar.Y();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.guide.ViewArticleActivity$7  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass7 extends f<HelpCenterSettings> {
        AnonymousClass7() {
        }

        @Override // aj.f
        public void onError(a aVar) {
            ViewArticleActivity.this.articleVotingView.setVisibility(8);
        }

        @Override // aj.f
        public void onSuccess(HelpCenterSettings helpCenterSettings) {
            if (helpCenterSettings.isArticleVotingEnabled()) {
                ViewArticleActivity.this.articleVotingView.setVisibility(0);
            } else {
                ViewArticleActivity.this.articleVotingView.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.guide.ViewArticleActivity$8  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass8 {
        static final /* synthetic */ int[] $SwitchMap$zendesk$support$guide$ViewArticleActivity$LoadingState;

        static {
            int[] iArr = new int[LoadingState.values().length];
            $SwitchMap$zendesk$support$guide$ViewArticleActivity$LoadingState = iArr;
            try {
                iArr[LoadingState.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$zendesk$support$guide$ViewArticleActivity$LoadingState[LoadingState.DISPLAYING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$zendesk$support$guide$ViewArticleActivity$LoadingState[LoadingState.ERRORED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$zendesk$support$guide$ViewArticleActivity$LoadingState[LoadingState.ERRORED_ATTACHMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static class ArticleAttachmentAdapter extends ArrayAdapter<HelpCenterAttachment> {
        ArticleAttachmentAdapter(Context context) {
            super(context, R$layout.zs_row_article_attachment);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            ArticleAttachmentRow articleAttachmentRow;
            if (view instanceof ArticleAttachmentRow) {
                articleAttachmentRow = (ArticleAttachmentRow) view;
            } else {
                articleAttachmentRow = new ArticleAttachmentRow(getContext());
            }
            articleAttachmentRow.bind((HelpCenterAttachment) getItem(i10));
            return articleAttachmentRow;
        }
    }

    /* loaded from: classes5.dex */
    private static class ArticleAttachmentRow extends RelativeLayout {
        private final TextView fileName;
        private final TextView fileSize;

        public ArticleAttachmentRow(Context context) {
            super(context);
            View.inflate(context, R$layout.zs_row_article_attachment, this);
            this.fileName = (TextView) findViewById(R$id.article_attachment_row_filename_text);
            this.fileSize = (TextView) findViewById(R$id.article_attachment_row_filesize_text);
        }

        public void bind(HelpCenterAttachment helpCenterAttachment) {
            this.fileName.setText(helpCenterAttachment.getFileName());
            this.fileSize.setText(bj.c.b(helpCenterAttachment.getSize()));
        }
    }

    /* loaded from: classes5.dex */
    class AttachmentRequestCallback extends f<List<HelpCenterAttachment>> {
        AttachmentRequestCallback() {
        }

        @Override // aj.f
        public void onError(a aVar) {
            ViewArticleActivity.this.adapter.clear();
            ViewArticleActivity.this.setLoadingState(LoadingState.ERRORED_ATTACHMENT);
            Logger.c(ViewArticleActivity.LOG_TAG, aVar);
        }

        @Override // aj.f
        public void onSuccess(List<HelpCenterAttachment> list) {
            ViewArticleActivity.this.adapter.clear();
            ViewArticleActivity.this.adapter.addAll(list);
            ViewArticleActivity.setListViewHeightBasedOnChildren(ViewArticleActivity.this.attachmentListView);
            ViewArticleActivity.this.setLoadingState(LoadingState.DISPLAYING);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public enum LoadingState {
        LOADING,
        DISPLAYING,
        ERRORED,
        ERRORED_ATTACHMENT
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void applyVoteButtonSettings() {
        loadSettings(new AnonymousClass7());
    }

    public static ArticleConfiguration.Builder builder(Article article) {
        return new ArticleConfiguration.Builder(article);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dimissSnackBar() {
        Snackbar snackbar = this.snackbar;
        if (snackbar != null) {
            snackbar.y();
            this.snackbar = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchArticle(long j10) {
        setLoadingState(LoadingState.LOADING);
        this.helpCenterProvider.getArticle(Long.valueOf(j10), new AnonymousClass3());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchAttachmentsForArticle(long j10) {
        setLoadingState(LoadingState.LOADING);
        this.helpCenterProvider.getAttachments(Long.valueOf(j10), AttachmentType.BLOCK, this.attachmentRequestCallback);
    }

    private androidx.appcompat.app.a initToolbar() {
        findViewById(R$id.view_article_compat_shadow).setVisibility(8);
        setSupportActionBar((Toolbar) findViewById(R$id.view_article_toolbar));
        return getSupportActionBar();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadArticleBody() {
        String str;
        String str2;
        setTitle(getString(R$string.zs_view_article_loaded_accessibility, this.article.getTitle()));
        setLoadingState(LoadingState.DISPLAYING);
        androidx.appcompat.app.a supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.z(UiUtils.decodeHtmlEntities(this.article.getTitle()));
        }
        String authorName = this.article.getAuthorName();
        if (this.article.getCreatedAt() != null) {
            str = DateFormat.getDateInstance(1, androidx.core.os.f.a(getResources().getConfiguration()).c(0)).format(this.article.getCreatedAt());
        } else {
            str = null;
        }
        if (str != null && authorName != null) {
            str2 = String.format(Locale.US, ARTICLE_DETAIL_FORMAT_STRING, authorName, getString(R$string.view_article_seperator), str);
        } else {
            str2 = "";
        }
        this.articleContentWebView.loadDataWithBaseURL(this.applicationConfiguration.getZendeskUrl(), getString(R$string.view_article_html_body, CSS_FILE, this.article.getTitle(), this.article.getBody(), str2), "text/html", "UTF-8", null);
        this.handler.postDelayed(new AnonymousClass4(), FETCH_ATTACHMENTS_DELAY_MILLIS);
    }

    private void loadSettings(f<HelpCenterSettings> fVar) {
        if (this.settingsAggregatedCallback.add(fVar)) {
            this.settingsProvider.getSettings(this.settingsAggregatedCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void setListViewHeightBasedOnChildren(ListView listView) {
        ListAdapter adapter = listView.getAdapter();
        if (adapter == null) {
            return;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(listView.getWidth(), 0);
        View view = null;
        int i10 = 0;
        for (int i11 = 0; i11 < adapter.getCount(); i11++) {
            view = adapter.getView(i11, view, listView);
            if (i11 == 0) {
                view.setLayoutParams(new ViewGroup.LayoutParams(makeMeasureSpec, -2));
            }
            view.measure(makeMeasureSpec, 0);
            i10 += view.getMeasuredHeight();
        }
        ViewGroup.LayoutParams layoutParams = listView.getLayoutParams();
        layoutParams.height = i10 + (listView.getDividerHeight() * (adapter.getCount() - 1));
        listView.setLayoutParams(layoutParams);
        listView.requestLayout();
    }

    private void setupRequestInterceptor() {
        WebView webView = this.articleContentWebView;
        if (webView == null) {
            Logger.k(LOG_TAG, "The webview is null. Make sure you initialise it before trying to add the interceptor", new Object[0]);
        } else {
            webView.setWebViewClient(new AnonymousClass2());
        }
    }

    private boolean shouldShowContactUsButton() {
        boolean z10;
        if (this.actionHandlerRegistry.handlerByAction("action_contact_option") != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean i10 = bj.a.i(this.engines);
        if (this.config.isContactUsButtonVisible() && (z10 || i10)) {
            return true;
        }
        return false;
    }

    private void showCreateRequest(Map<String, Object> map) {
        String simpleName;
        ActionHandler handlerByAction = this.actionHandlerRegistry.handlerByAction("action_contact_option");
        if (handlerByAction != null) {
            ActionDescription actionDescription = handlerByAction.getActionDescription();
            if (actionDescription != null) {
                simpleName = actionDescription.getLocalizedLabel();
            } else {
                simpleName = handlerByAction.getClass().getSimpleName();
            }
            Logger.b(LOG_TAG, "No Deflection ActionHandler Available, opening %s", simpleName);
            handlerByAction.handle(map, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getTheme().applyStyle(R$style.ZendeskActivityDefaultTheme, true);
        setContentView(R$layout.zs_activity_view_article);
        GuideSdkDependencyProvider guideSdkDependencyProvider = GuideSdkDependencyProvider.INSTANCE;
        if (!guideSdkDependencyProvider.isInitialized()) {
            Logger.e(LOG_TAG, GuideSdkDependencyProvider.NOT_INITIALIZED_LOG, new Object[0]);
            finish();
            return;
        }
        guideSdkDependencyProvider.provideGuideSdkComponent().inject(this);
        androidx.appcompat.app.a initToolbar = initToolbar();
        ArticleConfiguration articleConfiguration = (ArticleConfiguration) this.configurationHelper.f(getIntent().getExtras(), ArticleConfiguration.class);
        this.config = articleConfiguration;
        if (articleConfiguration != null && articleConfiguration.getConfigurationState() != -1) {
            this.engines = this.config.getEngines();
            this.attachmentListView = (ListView) findViewById(R$id.view_article_attachment_list);
            ArticleAttachmentAdapter articleAttachmentAdapter = new ArticleAttachmentAdapter(this);
            this.adapter = articleAttachmentAdapter;
            this.attachmentListView.setAdapter((ListAdapter) articleAttachmentAdapter);
            this.attachmentListView.setOnItemClickListener(this);
            if (initToolbar != null) {
                initToolbar.s(true);
            }
            WebView webView = (WebView) findViewById(R$id.view_article_content_webview);
            this.articleContentWebView = webView;
            webView.setWebChromeClient(new WebChromeClient());
            this.articleContentWebView.getSettings().setJavaScriptEnabled(true);
            setupRequestInterceptor();
            this.articleContentWebView.getSettings().setMixedContentMode(0);
            this.progressView = (ProgressBar) findViewById(R$id.view_article_progress);
            this.coordinatorLayout = (CoordinatorLayout) findViewById(R$id.view_article_attachment_coordinator);
            if (this.config.getConfigurationState() == 2) {
                ArticleViewModel article = this.config.getArticle();
                this.article = article;
                if (article != null) {
                    this.articleId = Long.valueOf(article.getId());
                }
                loadArticleBody();
            } else {
                fetchArticle(this.config.getArticleId());
                this.articleId = Long.valueOf(this.config.getArticleId());
            }
            if (shouldShowContactUsButton()) {
                FloatingActionButton floatingActionButton = (FloatingActionButton) findViewById(R$id.contact_us_button);
                floatingActionButton.setOnClickListener(new AnonymousClass1());
                floatingActionButton.setVisibility(0);
            }
            ArticleVotingView articleVotingView = (ArticleVotingView) findViewById(R$id.article_voting_container);
            this.articleVotingView = articleVotingView;
            articleVotingView.bindTo(this.articleId, this.articleVoteStorage, this.helpCenterProvider);
            this.articleVotingView.setVisibility(8);
            applyVoteButtonSettings();
            return;
        }
        Logger.e(LOG_TAG, "No configuration found. Please use ViewArticleActivity.builder()", new Object[0]);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.settingsAggregatedCallback.cancel();
        WebView webView = this.articleContentWebView;
        if (webView != null) {
            webView.destroy();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        Object itemAtPosition = adapterView.getItemAtPosition(i10);
        if (itemAtPosition instanceof HelpCenterAttachment) {
            HelpCenterAttachment helpCenterAttachment = (HelpCenterAttachment) itemAtPosition;
            if (helpCenterAttachment.getContentUrl() != null) {
                Uri parse = Uri.parse(helpCenterAttachment.getContentUrl());
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(parse);
                startActivity(intent);
                return;
            }
            Logger.k(LOG_TAG, "Unable to launch viewer, unable to parse URI for attachment", new Object[0]);
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStart() {
        super.onStart();
        this.attachmentRequestCallback = e.a(new AttachmentRequestCallback());
        this.networkInfoProvider.addNetworkAwareListener(NETWORK_AWARE_ID, this.networkConnectionCallbacks);
        this.networkInfoProvider.register();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStop() {
        super.onStop();
        e<List<HelpCenterAttachment>> eVar = this.attachmentRequestCallback;
        if (eVar != null) {
            eVar.cancel();
            this.attachmentRequestCallback = null;
        }
        this.networkInfoProvider.removeNetworkAwareListener(NETWORK_AWARE_ID);
        this.networkInfoProvider.unregister();
    }

    protected void setLoadingState(LoadingState loadingState) {
        if (loadingState == null) {
            Logger.k(LOG_TAG, "LoadingState was null, nothing to do", new Object[0]);
            return;
        }
        int i10 = AnonymousClass8.$SwitchMap$zendesk$support$guide$ViewArticleActivity$LoadingState[loadingState.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        showLoadingErrorState(R$string.view_article_attachments_error);
                        return;
                    }
                    return;
                }
                showLoadingErrorState(R$string.zs_view_article_error);
                return;
            }
            UiUtils.setVisibility(this.progressView, 8);
            UiUtils.setVisibility(this.attachmentListView, 0);
            return;
        }
        UiUtils.setVisibility(this.progressView, 0);
        UiUtils.setVisibility(this.attachmentListView, 8);
    }

    public void showContactZendesk() {
        HashMap hashMap = new HashMap();
        this.configurationHelper.d(hashMap, this.config);
        if (bj.a.i(this.engines)) {
            MessagingActivity.M().k(this.engines).j(this, this.config.getConfigurations());
        } else {
            showCreateRequest(hashMap);
        }
    }

    public void showLoadingErrorState(int i10) {
        UiUtils.setVisibility(this.progressView, 8);
        UiUtils.setVisibility(this.attachmentListView, 8);
        dimissSnackBar();
        Snackbar q02 = Snackbar.n0(this.coordinatorLayout, i10, -2).q0(R$string.zui_retry_button_label, new AnonymousClass5());
        this.snackbar = q02;
        q02.Y();
    }

    public static ArticleConfiguration.Builder builder(long j10) {
        return new ArticleConfiguration.Builder(j10);
    }

    public static ArticleConfiguration.Builder builder() {
        return new ArticleConfiguration.Builder();
    }
}

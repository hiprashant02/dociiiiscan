package zendesk.support.guide;

import aj.a;
import aj.f;
import com.zendesk.logger.Logger;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import zendesk.classic.messaging.c;
import zendesk.core.ActionHandlerRegistry;
import zendesk.core.NetworkAware;
import zendesk.core.NetworkInfoProvider;
import zendesk.core.RetryAction;
import zendesk.support.HelpCenterSettings;
import zendesk.support.SearchArticle;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class HelpCenterPresenter implements HelpCenterMvp$Presenter, NetworkAware {
    private static final Integer NETWORK_AWARE_ID = 31;
    private static final Integer RETRY_ACTION_ID = 8642;
    private ActionHandlerRegistry actionHandlerRegistry;
    private HelpCenterConfiguration config;
    private List<c> engines;
    private HelpCenterSettings helpCenterSettings;
    private Set<RetryAction> internalRetryActions = new HashSet();
    private HelpCenterMvp$Model model;
    private NetworkInfoProvider networkInfoProvider;
    private boolean networkPreviouslyUnavailable;
    private HelpCenterMvp$View view;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.guide.HelpCenterPresenter$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 implements RetryAction {
        final /* synthetic */ String val$query;

        AnonymousClass1(String str) {
            this.val$query = str;
        }

        @Override // zendesk.core.RetryAction
        public void onRetry() {
            HelpCenterPresenter.this.onSearchSubmit(this.val$query);
        }
    }

    /* renamed from: zendesk.support.guide.HelpCenterPresenter$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass2 implements RetryAction {
        AnonymousClass2() {
        }

        @Override // zendesk.core.RetryAction
        public void onRetry() {
            HelpCenterPresenter.this.view.showContactUsButton();
        }
    }

    /* renamed from: zendesk.support.guide.HelpCenterPresenter$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass3 implements RetryAction {
        final /* synthetic */ RetryAction val$action;
        final /* synthetic */ HelpCenterMvp$ErrorType val$errorType;

        AnonymousClass3(HelpCenterMvp$ErrorType helpCenterMvp$ErrorType, RetryAction retryAction) {
            this.val$errorType = helpCenterMvp$ErrorType;
            this.val$action = retryAction;
        }

        @Override // zendesk.core.RetryAction
        public void onRetry() {
            if (HelpCenterPresenter.this.view != null && HelpCenterPresenter.this.view.isShowingHelp()) {
                HelpCenterPresenter.this.view.hideLoadingState();
                HelpCenterPresenter.this.view.showLoadArticleErrorWithRetry(this.val$errorType, this.val$action);
            }
        }
    }

    /* renamed from: zendesk.support.guide.HelpCenterPresenter$4  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass4 implements RetryAction {
        AnonymousClass4() {
        }

        @Override // zendesk.core.RetryAction
        public void onRetry() {
            HelpCenterPresenter.this.view.dismissError();
        }
    }

    /* renamed from: zendesk.support.guide.HelpCenterPresenter$5  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass5 extends f<HelpCenterSettings> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.guide.HelpCenterPresenter$5$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass1 implements RetryAction {
            AnonymousClass1() {
            }

            @Override // zendesk.core.RetryAction
            public void onRetry() {
                HelpCenterPresenter.this.view.hideLoadingState();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.guide.HelpCenterPresenter$5$2  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass2 implements RetryAction {
            AnonymousClass2() {
            }

            @Override // zendesk.core.RetryAction
            public void onRetry() {
                HelpCenterPresenter.this.view.showHelp(HelpCenterPresenter.this.config);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.guide.HelpCenterPresenter$5$3  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass3 implements RetryAction {
            AnonymousClass3() {
            }

            @Override // zendesk.core.RetryAction
            public void onRetry() {
                HelpCenterPresenter.this.view.showContactUsButton();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.guide.HelpCenterPresenter$5$4  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass4 implements RetryAction {
            AnonymousClass4() {
            }

            @Override // zendesk.core.RetryAction
            public void onRetry() {
                HelpCenterPresenter.this.view.showRequestList();
                HelpCenterPresenter.this.view.exitActivity();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.guide.HelpCenterPresenter$5$5  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes5.dex */
        public class C07835 implements RetryAction {
            C07835() {
            }

            @Override // zendesk.core.RetryAction
            public void onRetry() {
                HelpCenterPresenter.this.view.showContactZendesk();
                HelpCenterPresenter.this.view.exitActivity();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.guide.HelpCenterPresenter$5$6  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass6 implements RetryAction {
            AnonymousClass6() {
            }

            @Override // zendesk.core.RetryAction
            public void onRetry() {
                HelpCenterPresenter.this.view.exitActivity();
            }
        }

        /* renamed from: zendesk.support.guide.HelpCenterPresenter$5$7  reason: invalid class name */
        /* loaded from: classes5.dex */
        class AnonymousClass7 implements RetryAction {
            AnonymousClass7() {
            }

            @Override // zendesk.core.RetryAction
            public void onRetry() {
                HelpCenterPresenter.this.view.hideLoadingState();
                HelpCenterPresenter.this.view.exitActivity();
            }
        }

        AnonymousClass5() {
        }

        @Override // aj.f
        public void onError(a aVar) {
            Logger.e("HelpCenterActivity", "Failed to get mobile settings. Cannot determine start screen.", new Object[0]);
            Logger.c("HelpCenterActivity", aVar);
            if (HelpCenterPresenter.this.view != null) {
                HelpCenterPresenter.this.view.hideLoadingState();
                HelpCenterPresenter.this.view.exitActivity();
                return;
            }
            HelpCenterPresenter.this.internalRetryActions.add(new AnonymousClass7());
        }

        @Override // aj.f
        public void onSuccess(HelpCenterSettings helpCenterSettings) {
            if (HelpCenterPresenter.this.view != null) {
                HelpCenterPresenter.this.view.hideLoadingState();
            } else {
                HelpCenterPresenter.this.internalRetryActions.add(new AnonymousClass1());
            }
            HelpCenterPresenter.this.helpCenterSettings = helpCenterSettings;
            if (helpCenterSettings.isEnabled()) {
                Logger.b("HelpCenterActivity", "Help center is enabled. starting with Help Center", new Object[0]);
                if (HelpCenterPresenter.this.view != null) {
                    HelpCenterPresenter.this.view.showHelp(HelpCenterPresenter.this.config);
                } else {
                    HelpCenterPresenter.this.internalRetryActions.add(new AnonymousClass2());
                }
                if (HelpCenterPresenter.this.shouldShowContactUsButton()) {
                    Logger.b("HelpCenterActivity", "Saved instance states that we should show the contact FAB", new Object[0]);
                    if (HelpCenterPresenter.this.view != null) {
                        HelpCenterPresenter.this.view.showContactUsButton();
                        return;
                    } else {
                        HelpCenterPresenter.this.internalRetryActions.add(new AnonymousClass3());
                        return;
                    }
                }
                return;
            }
            Logger.b("HelpCenterActivity", "Help center is disabled", new Object[0]);
            if (HelpCenterPresenter.this.actionHandlerRegistry.handlerByAction("action_conversation_list") != null) {
                Logger.b("HelpCenterActivity", "Starting with conversations", new Object[0]);
                if (HelpCenterPresenter.this.view != null) {
                    HelpCenterPresenter.this.view.showRequestList();
                    HelpCenterPresenter.this.view.exitActivity();
                    return;
                }
                HelpCenterPresenter.this.internalRetryActions.add(new AnonymousClass4());
            } else if (HelpCenterPresenter.this.actionHandlerRegistry.handlerByAction("action_contact_option") != null) {
                Logger.b("HelpCenterActivity", "Starting with contact", new Object[0]);
                if (HelpCenterPresenter.this.view != null) {
                    HelpCenterPresenter.this.view.showContactZendesk();
                    HelpCenterPresenter.this.view.exitActivity();
                    return;
                }
                HelpCenterPresenter.this.internalRetryActions.add(new C07835());
            } else {
                Logger.b("HelpCenterActivity", "Support SDK is not present, nothing to fall back to. Closing Activity.", new Object[0]);
                if (HelpCenterPresenter.this.view != null) {
                    HelpCenterPresenter.this.view.exitActivity();
                } else {
                    HelpCenterPresenter.this.internalRetryActions.add(new AnonymousClass6());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes5.dex */
    public class ViewSafeRetryZendeskCallback extends f<List<SearchArticle>> {
        private String query;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.guide.HelpCenterPresenter$ViewSafeRetryZendeskCallback$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass1 implements RetryAction {
            final /* synthetic */ List val$searchArticles;

            AnonymousClass1(List list) {
                this.val$searchArticles = list;
            }

            @Override // zendesk.core.RetryAction
            public void onRetry() {
                ViewSafeRetryZendeskCallback.this.onSuccess(this.val$searchArticles);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.guide.HelpCenterPresenter$ViewSafeRetryZendeskCallback$2  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass2 implements RetryAction {
            AnonymousClass2() {
            }

            @Override // zendesk.core.RetryAction
            public void onRetry() {
                ViewSafeRetryZendeskCallback viewSafeRetryZendeskCallback = ViewSafeRetryZendeskCallback.this;
                HelpCenterPresenter.this.onSearchSubmit(viewSafeRetryZendeskCallback.query);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: zendesk.support.guide.HelpCenterPresenter$ViewSafeRetryZendeskCallback$3  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass3 implements RetryAction {
            final /* synthetic */ a val$errorResponse;

            AnonymousClass3(a aVar) {
                this.val$errorResponse = aVar;
            }

            @Override // zendesk.core.RetryAction
            public void onRetry() {
                ViewSafeRetryZendeskCallback.this.onError(this.val$errorResponse);
            }
        }

        ViewSafeRetryZendeskCallback(String str) {
            this.query = str;
        }

        @Override // aj.f
        public void onError(a aVar) {
            if (HelpCenterPresenter.this.view != null) {
                HelpCenterPresenter.this.view.hideLoadingState();
                HelpCenterPresenter.this.view.showLoadArticleErrorWithRetry(HelpCenterMvp$ErrorType.ARTICLES_LOAD, new AnonymousClass2());
                return;
            }
            HelpCenterPresenter.this.internalRetryActions.add(new AnonymousClass3(aVar));
        }

        @Override // aj.f
        public void onSuccess(List<SearchArticle> list) {
            if (HelpCenterPresenter.this.view != null) {
                HelpCenterPresenter.this.view.hideLoadingState();
                HelpCenterPresenter.this.view.showSearchResults(list, this.query);
                if (HelpCenterPresenter.this.shouldShowContactUsButton()) {
                    HelpCenterPresenter.this.view.showContactUsButton();
                    return;
                }
                return;
            }
            HelpCenterPresenter.this.internalRetryActions.add(new AnonymousClass1(list));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public HelpCenterPresenter(HelpCenterMvp$View helpCenterMvp$View, HelpCenterMvp$Model helpCenterMvp$Model, NetworkInfoProvider networkInfoProvider, ActionHandlerRegistry actionHandlerRegistry) {
        this.view = helpCenterMvp$View;
        this.model = helpCenterMvp$Model;
        this.networkInfoProvider = networkInfoProvider;
        this.actionHandlerRegistry = actionHandlerRegistry;
    }

    private void invokeRetryActions() {
        for (RetryAction retryAction : this.internalRetryActions) {
            retryAction.onRetry();
        }
        this.internalRetryActions.clear();
    }

    @Override // zendesk.support.guide.HelpCenterMvp$Presenter
    public void init(HelpCenterConfiguration helpCenterConfiguration, List<c> list) {
        this.config = helpCenterConfiguration;
        this.engines = list;
        this.view.showLoadingState();
        this.model.getSettings(new AnonymousClass5());
    }

    @Override // zendesk.support.guide.HelpCenterMvp$Presenter
    public void onErrorWithRetry(HelpCenterMvp$ErrorType helpCenterMvp$ErrorType, RetryAction retryAction) {
        HelpCenterMvp$View helpCenterMvp$View = this.view;
        if (helpCenterMvp$View != null) {
            if (helpCenterMvp$View.isShowingHelp()) {
                this.view.hideLoadingState();
                this.view.showLoadArticleErrorWithRetry(helpCenterMvp$ErrorType, retryAction);
                return;
            }
            return;
        }
        this.internalRetryActions.add(new AnonymousClass3(helpCenterMvp$ErrorType, retryAction));
    }

    @Override // zendesk.support.guide.HelpCenterMvp$Presenter
    public void onLoad() {
        if (shouldShowContactUsButton()) {
            HelpCenterMvp$View helpCenterMvp$View = this.view;
            if (helpCenterMvp$View != null) {
                helpCenterMvp$View.showContactUsButton();
            } else {
                this.internalRetryActions.add(new AnonymousClass2());
            }
        }
        HelpCenterMvp$View helpCenterMvp$View2 = this.view;
        if (helpCenterMvp$View2 != null) {
            helpCenterMvp$View2.announceContentLoaded();
        }
    }

    @Override // zendesk.core.NetworkAware
    public void onNetworkAvailable() {
        Logger.b("HelpCenterActivity", "Network is available.", new Object[0]);
        if (!this.networkPreviouslyUnavailable) {
            Logger.b("HelpCenterActivity", "Network was not previously unavailable, no need to dismiss Snackbar", new Object[0]);
            return;
        }
        this.networkPreviouslyUnavailable = false;
        HelpCenterMvp$View helpCenterMvp$View = this.view;
        if (helpCenterMvp$View != null) {
            helpCenterMvp$View.setSearchEnabled(true);
            this.view.dismissError();
            return;
        }
        this.internalRetryActions.add(new AnonymousClass4());
    }

    @Override // zendesk.core.NetworkAware
    public void onNetworkUnavailable() {
        Logger.b("HelpCenterActivity", "Network is unavailable.", new Object[0]);
        this.networkPreviouslyUnavailable = true;
        HelpCenterMvp$View helpCenterMvp$View = this.view;
        if (helpCenterMvp$View != null) {
            helpCenterMvp$View.setSearchEnabled(false);
            this.view.showNoConnectionError();
            this.view.hideLoadingState();
        }
    }

    @Override // zendesk.support.guide.HelpCenterMvp$Presenter
    public void onPause() {
        this.view = null;
        this.networkInfoProvider.removeNetworkAwareListener(NETWORK_AWARE_ID);
        this.networkInfoProvider.removeRetryAction(RETRY_ACTION_ID);
        this.networkInfoProvider.unregister();
    }

    @Override // zendesk.support.guide.HelpCenterMvp$Presenter
    public void onResume(HelpCenterMvp$View helpCenterMvp$View) {
        this.view = helpCenterMvp$View;
        this.networkInfoProvider.addNetworkAwareListener(NETWORK_AWARE_ID, this);
        this.networkInfoProvider.register();
        if (!this.networkInfoProvider.isNetworkAvailable()) {
            helpCenterMvp$View.showNoConnectionError();
            helpCenterMvp$View.hideLoadingState();
            this.networkPreviouslyUnavailable = true;
        }
        invokeRetryActions();
    }

    @Override // zendesk.support.guide.HelpCenterMvp$Presenter
    public void onSearchSubmit(String str) {
        if (this.networkInfoProvider.isNetworkAvailable()) {
            this.view.dismissError();
            this.view.showLoadingState();
            this.view.clearSearchResults();
            this.model.search(this.config.getCategoryIds(), this.config.getSectionIds(), str, this.config.getLabelNames(), new ViewSafeRetryZendeskCallback(str));
            return;
        }
        this.networkInfoProvider.addRetryAction(RETRY_ACTION_ID, new AnonymousClass1(str));
    }

    boolean shouldShowContactUsButton() {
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

    @Override // zendesk.support.guide.HelpCenterMvp$Presenter
    public boolean shouldShowConversationsMenuItem() {
        if (this.actionHandlerRegistry.handlerByAction("action_conversation_list") != null && this.config.isShowConversationsMenuButton()) {
            return true;
        }
        return false;
    }

    @Override // zendesk.support.guide.HelpCenterMvp$Presenter
    public boolean shouldShowSearchMenuItem() {
        HelpCenterSettings helpCenterSettings = this.helpCenterSettings;
        if (helpCenterSettings != null && helpCenterSettings.isEnabled()) {
            return true;
        }
        return false;
    }
}

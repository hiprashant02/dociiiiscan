package zendesk.support.requestlist;

import aj.a;
import aj.e;
import aj.f;
import android.view.View;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import java.util.List;
import zendesk.support.SupportSdkSettings;
import zendesk.support.request.RequestActivity;
import zendesk.support.requestlist.RequestListView;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class RequestListPresenter {
    private final CancelableCompositeCallback callbacks = new CancelableCompositeCallback();
    private final RequestListModel model;
    private RequestListView view;

    /* renamed from: zendesk.support.requestlist.RequestListPresenter$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1 implements SettingsCallback {
        final /* synthetic */ boolean val$init;

        AnonymousClass1(boolean z10) {
            this.val$init = z10;
        }

        @Override // zendesk.support.requestlist.RequestListPresenter.SettingsCallback
        public void onSettings(SupportSdkSettings supportSdkSettings) {
            if (supportSdkSettings != null && supportSdkSettings.isConversationsEnabled()) {
                RequestListPresenter requestListPresenter = RequestListPresenter.this;
                requestListPresenter.setupLogoView(requestListPresenter.view, supportSdkSettings.isShowReferrerLogoEnabled(), supportSdkSettings.getReferrerUrl());
                RequestListPresenter.this.loadItems(this.val$init, supportSdkSettings);
                if (this.val$init) {
                    RequestListPresenter.this.model.trackRequestListViewed();
                }
            } else if (RequestListPresenter.this.view != null) {
                RequestListPresenter.this.view.finish("Conversations are disabled in sdk settings, closing the request list screen!");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.requestlist.RequestListPresenter$10  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass10 implements View.OnClickListener {
        final /* synthetic */ String val$url;
        final /* synthetic */ RequestListView val$view;

        AnonymousClass10(RequestListView requestListView, String str) {
            this.val$view = requestListView;
            this.val$url = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.val$view.startReferrerPage(this.val$url);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.requestlist.RequestListPresenter$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass2 implements SettingsCallback {
        AnonymousClass2() {
        }

        @Override // zendesk.support.requestlist.RequestListPresenter.SettingsCallback
        public void onSettings(SupportSdkSettings supportSdkSettings) {
            if (supportSdkSettings != null && supportSdkSettings.isConversationsEnabled()) {
                RequestListPresenter.this.loadItems(true, supportSdkSettings);
            } else if (RequestListPresenter.this.view != null) {
                RequestListPresenter.this.view.finish("Conversations are disabled in sdk settings, closing the request list screen!");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.requestlist.RequestListPresenter$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass3 extends f<List<RequestListItem>> {
        AnonymousClass3() {
        }

        @Override // aj.f
        public void onError(a aVar) {
            RequestListPresenter.this.showError(aVar);
        }

        @Override // aj.f
        public void onSuccess(List<RequestListItem> list) {
            RequestListPresenter.this.showRequestList(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.requestlist.RequestListPresenter$4  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass4 extends f<SupportSdkSettings> {
        final /* synthetic */ SettingsCallback val$callback;

        AnonymousClass4(SettingsCallback settingsCallback) {
            this.val$callback = settingsCallback;
        }

        @Override // aj.f
        public void onError(a aVar) {
            this.val$callback.onSettings(null);
            if (RequestListPresenter.this.view != null) {
                RequestListPresenter.this.view.finish("Conversations are disabled in sdk settings, closing the request list screen!");
            }
        }

        @Override // aj.f
        public void onSuccess(SupportSdkSettings supportSdkSettings) {
            RequestListPresenter.this.model.cacheSupportSdkSettings(supportSdkSettings);
            this.val$callback.onSettings(supportSdkSettings);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.requestlist.RequestListPresenter$5  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass5 implements View.OnClickListener {
        AnonymousClass5() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RequestListPresenter.this.view.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.requestlist.RequestListPresenter$6  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass6 implements View.OnClickListener {
        AnonymousClass6() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RequestListPresenter.this.refresh();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.requestlist.RequestListPresenter$7  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass7 implements RequestListView.OnItemClick {
        AnonymousClass7() {
        }

        @Override // zendesk.support.requestlist.RequestListView.OnItemClick
        public void onClick(RequestListItem requestListItem) {
            RequestListPresenter.this.view.startRequestActivity(requestListItem.configure(RequestActivity.builder()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.requestlist.RequestListPresenter$8  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass8 implements SwipeRefreshLayout.j {
        AnonymousClass8() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.j
        public void onRefresh() {
            RequestListPresenter.this.refresh();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.requestlist.RequestListPresenter$9  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass9 implements View.OnClickListener {
        AnonymousClass9() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RequestListPresenter.this.view.startRequestActivity(RequestActivity.builder());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public interface SettingsCallback {
        void onSettings(SupportSdkSettings supportSdkSettings);
    }

    public RequestListPresenter(RequestListModel requestListModel) {
        this.model = requestListModel;
    }

    private void fetchSettingsFromNetwork(SettingsCallback settingsCallback) {
        e a10 = e.a(new AnonymousClass4(settingsCallback));
        this.callbacks.add(a10);
        this.view.setLoading(true);
        this.model.loadSettings(a10);
    }

    private void loadSettings(SettingsCallback settingsCallback) {
        SupportSdkSettings cachedSettings = this.model.getCachedSettings();
        if (cachedSettings == null) {
            fetchSettingsFromNetwork(settingsCallback);
        } else {
            settingsCallback.onSettings(cachedSettings);
        }
    }

    private void setupCreateTicketClickListener() {
        this.view.setCreateRequestListener(new AnonymousClass9());
    }

    private void setupErrorClickListener() {
        this.view.setRetryClickListener(new AnonymousClass6());
    }

    private void setupItemClickListener() {
        this.view.setItemClickListener(new AnonymousClass7());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupLogoView(RequestListView requestListView, boolean z10, String str) {
        requestListView.setLogoClickListener(z10, new AnonymousClass10(requestListView, str));
    }

    private void setupNavigationClickListener() {
        this.view.setBackClickListener(new AnonymousClass5());
    }

    private void setupPullToRefreshListener() {
        this.view.setSwipeRefreshListener(new AnonymousClass8());
    }

    void loadItems(boolean z10, SupportSdkSettings supportSdkSettings) {
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        this.callbacks.add(e.a(anonymousClass3));
        this.view.setLoading(true);
        this.model.loadItems(z10, supportSdkSettings, anonymousClass3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onCreate(boolean z10, RequestListView requestListView) {
        this.view = requestListView;
        setupItemClickListener();
        setupPullToRefreshListener();
        setupNavigationClickListener();
        setupErrorClickListener();
        setupCreateTicketClickListener();
        loadSettings(new AnonymousClass1(z10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void onDestroy(boolean z10) {
        if (!z10) {
            this.model.cleanup();
        }
        this.view = null;
        this.callbacks.cancel();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void refresh() {
        loadSettings(new AnonymousClass2());
    }

    void showError(a aVar) {
        RequestListView requestListView = this.view;
        if (requestListView != null) {
            requestListView.setLoading(false);
            this.view.showErrorMessage();
        }
    }

    void showRequestList(List<RequestListItem> list) {
        RequestListView requestListView = this.view;
        if (requestListView != null) {
            requestListView.showRequestList(list);
            this.view.setLoading(false);
        }
    }
}

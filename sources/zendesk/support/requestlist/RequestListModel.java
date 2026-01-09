package zendesk.support.requestlist;

import aj.f;
import java.util.List;
import zendesk.core.MemoryCache;
import zendesk.support.AggregatedCallback;
import zendesk.support.SupportBlipsProvider;
import zendesk.support.SupportSdkSettings;
import zendesk.support.SupportSettingsProvider;
import zi.a;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class RequestListModel {
    static final String REQUEST_LIST_ITEMS_CACHE_KEY = "request_list_items";
    static final String SETTINGS_CACHE_KEY = "request_list_settings";
    private final SupportBlipsProvider blipsProvider;
    private final MemoryCache cache;
    private final RequestInfoDataSource requestInfoDataSource;
    private final SupportSettingsProvider settingsProvider;
    private final AggregatedCallback<SupportSdkSettings> settingsAggregatedCallback = new AggregatedCallback<>();
    private final a<RequestInfo, RequestListItem> mapper = new AnonymousClass2();

    /* renamed from: zendesk.support.requestlist.RequestListModel$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1 extends f<List<RequestInfo>> {
        final /* synthetic */ f val$callback;
        final /* synthetic */ SupportSdkSettings val$supportSdkSettings;

        AnonymousClass1(SupportSdkSettings supportSdkSettings, f fVar) {
            this.val$supportSdkSettings = supportSdkSettings;
            this.val$callback = fVar;
        }

        @Override // aj.f
        public void onError(aj.a aVar) {
            this.val$callback.onError(aVar);
        }

        @Override // aj.f
        public void onSuccess(List<RequestInfo> list) {
            List k10 = bj.a.k(RequestListModel.this.filterClosedRequests(list, this.val$supportSdkSettings.isShowClosedRequests()), RequestListModel.this.mapper);
            RequestListModel.this.cache.put(RequestListModel.REQUEST_LIST_ITEMS_CACHE_KEY, k10);
            this.val$callback.onSuccess(k10);
        }
    }

    /* renamed from: zendesk.support.requestlist.RequestListModel$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass2 implements a<RequestInfo, RequestListItem> {
        AnonymousClass2() {
        }

        @Override // zi.a
        public RequestListItem apply(RequestInfo requestInfo) {
            return new RequestListItem(requestInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: zendesk.support.requestlist.RequestListModel$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass3 implements a<RequestInfo, Boolean> {
        AnonymousClass3() {
        }

        @Override // zi.a
        public Boolean apply(RequestInfo requestInfo) {
            return Boolean.valueOf(!requestInfo.isClosed());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RequestListModel(RequestInfoDataSource requestInfoDataSource, MemoryCache memoryCache, SupportBlipsProvider supportBlipsProvider, SupportSettingsProvider supportSettingsProvider) {
        this.requestInfoDataSource = requestInfoDataSource;
        this.cache = memoryCache;
        this.blipsProvider = supportBlipsProvider;
        this.settingsProvider = supportSettingsProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<RequestInfo> filterClosedRequests(List<RequestInfo> list, boolean z10) {
        if (z10) {
            return list;
        }
        return bj.a.f(list, new AnonymousClass3());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void cacheSupportSdkSettings(SupportSdkSettings supportSdkSettings) {
        this.cache.put(SETTINGS_CACHE_KEY, supportSdkSettings);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void cleanup() {
        this.cache.remove(SETTINGS_CACHE_KEY);
        this.cache.remove(REQUEST_LIST_ITEMS_CACHE_KEY);
    }

    List<RequestListItem> getCachedRequestInfos() {
        return (List) this.cache.get(REQUEST_LIST_ITEMS_CACHE_KEY);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SupportSdkSettings getCachedSettings() {
        return (SupportSdkSettings) this.cache.get(SETTINGS_CACHE_KEY);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void loadItems(boolean z10, SupportSdkSettings supportSdkSettings, f<List<RequestListItem>> fVar) {
        if (!z10 && getCachedRequestInfos() != null) {
            fVar.onSuccess(getCachedRequestInfos());
        } else {
            this.requestInfoDataSource.load(new AnonymousClass1(supportSdkSettings, fVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void loadSettings(f<SupportSdkSettings> fVar) {
        if (this.settingsAggregatedCallback.add(fVar)) {
            this.settingsProvider.getSettings(this.settingsAggregatedCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void trackRequestListViewed() {
        this.blipsProvider.requestListViewed();
    }
}

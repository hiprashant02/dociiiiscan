package com.vungle.ads.internal.presenter;

import android.content.Context;
import android.view.MotionEvent;
import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import com.vungle.ads.AdNotLoadedCantPlay;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.HeartbeatMissingError;
import com.vungle.ads.IndexHtmlError;
import com.vungle.ads.LinkError;
import com.vungle.ads.MraidTemplateError;
import com.vungle.ads.NetworkUnreachable;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.VungleError;
import com.vungle.ads.WebViewError;
import com.vungle.ads.WebViewRenderProcessUnresponsive;
import com.vungle.ads.WebViewRenderingProcessGone;
import com.vungle.ads.a0;
import com.vungle.ads.internal.model.e;
import com.vungle.ads.internal.network.f;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.ui.view.d;
import com.vungle.ads.internal.util.o;
import com.vungle.ads.internal.util.p;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.w;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import xj.e0;
import xj.u;
import yj.j0;
/* compiled from: MRAIDPresenter.kt */
/* loaded from: classes5.dex */
public final class i implements d.a, d.b {
    private static final String ACTION = "action";
    public static final String ACTION_WITH_VALUE = "actionWithValue";
    public static final String CLOSE = "close";
    public static final String CONSENT_ACTION = "consentAction";
    public static final String CREATIVE_HEARTBEAT = "creativeHeartbeat";
    public static final String ERROR = "error";
    public static final String GET_AVAILABLE_DISK_SPACE = "getAvailableDiskSpace";
    private static final double HEARTBEAT_INTERVAL = 6.0d;
    public static final String OPEN = "open";
    private static final String OPEN_NON_MRAID = "openNonMraid";
    public static final String OPEN_PRIVACY = "openPrivacy";
    public static final String PING_URL = "pingUrl";
    public static final String SET_ORIENTATION_PROPERTIES = "setOrientationProperties";
    public static final String SUCCESSFUL_VIEW = "successfulView";
    private static final String TAG = "MRAIDPresenter";
    public static final String TPAT = "tpat";
    public static final String UPDATE_SIGNALS = "updateSignals";
    private static final String USE_CUSTOM_CLOSE = "useCustomClose";
    private static final String USE_CUSTOM_PRIVACY = "useCustomPrivacy";
    public static final String VIDEO_LENGTH = "videoLength";
    public static final String VIDEO_VIEWED = "videoViewed";
    private Long adStartTime;
    private boolean adViewed;
    private final com.vungle.ads.internal.ui.view.b adWidget;
    private final com.vungle.ads.internal.model.a advertisement;
    private boolean backEnabled;
    private final com.vungle.ads.internal.model.d bidPayload;
    private com.vungle.ads.internal.presenter.a bus;
    private final xj.j clickCoordinateTracker$delegate;
    private boolean cp0Fired;
    private Executor executor;
    private boolean heartbeatEnabled;
    private final AtomicBoolean isDestroying;
    private long lastUserInteractionTimestamp;
    private final xj.j logEntry$delegate;
    private final com.vungle.ads.internal.omsdk.d omTracker;
    private final xj.j pathProvider$delegate;
    private final com.vungle.ads.internal.model.i placement;
    private final com.vungle.ads.internal.platform.d platform;
    private n presenterDelegate;
    private final xj.j scheduler$delegate;
    private final AtomicBoolean sendReportIncentivized;
    private final xj.j signalManager$delegate;
    private final xj.j suspendableTimer$delegate;
    private final xj.j tpatSender$delegate;
    private String userId;
    private long videoLength;
    private final xj.j vungleApiClient$delegate;
    private final com.vungle.ads.internal.ui.j vungleWebClient;
    public static final a Companion = new a(null);
    private static final Map<String, Sdk$SDKMetric.SDKMetricType> eventMap = j0.j(u.a(com.vungle.ads.internal.e.CHECKPOINT_0, Sdk$SDKMetric.SDKMetricType.AD_START_EVENT), u.a(com.vungle.ads.internal.e.CLICK_URL, Sdk$SDKMetric.SDKMetricType.AD_CLICK_EVENT));

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MRAIDPresenter.kt */
    /* loaded from: classes5.dex */
    public static final class b extends s implements jk.a<com.vungle.ads.internal.c> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b() {
            super(0);
            i.this = r1;
        }

        @Override // jk.a
        public final com.vungle.ads.internal.c invoke() {
            Context context = i.this.adWidget.getContext();
            r.f(context, "adWidget.context");
            return new com.vungle.ads.internal.c(context, i.this.advertisement);
        }
    }

    /* compiled from: MRAIDPresenter.kt */
    /* loaded from: classes5.dex */
    public static final class c extends s implements jk.a<e0> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c() {
            super(0);
            i.this = r1;
        }

        @Override // jk.a
        public /* bridge */ /* synthetic */ e0 invoke() {
            invoke2();
            return e0.f54843a;
        }

        /* renamed from: invoke */
        public final void invoke2() {
            i.this.adWidget.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MRAIDPresenter.kt */
    /* loaded from: classes5.dex */
    public static final class d extends s implements jk.a<com.vungle.ads.internal.util.n> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d() {
            super(0);
            i.this = r1;
        }

        @Override // jk.a
        public final com.vungle.ads.internal.util.n invoke() {
            return i.this.advertisement.getLogEntry$vungle_ads_release();
        }
    }

    /* compiled from: MRAIDPresenter.kt */
    /* loaded from: classes5.dex */
    public static final class e implements com.vungle.ads.internal.network.b<Void> {
        e() {
            i.this = r1;
        }

        @Override // com.vungle.ads.internal.network.b
        public void onFailure(com.vungle.ads.internal.network.a<Void> aVar, Throwable th2) {
            String str;
            o.Companion.d(i.TAG, "send RI Failure");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Error RI API calls: ");
            if (th2 != null) {
                str = th2.getLocalizedMessage();
            } else {
                str = null;
            }
            sb2.append(str);
            new NetworkUnreachable(sb2.toString()).setLogEntry$vungle_ads_release(i.this.getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
        }

        @Override // com.vungle.ads.internal.network.b
        public void onResponse(com.vungle.ads.internal.network.a<Void> aVar, com.vungle.ads.internal.network.e<Void> eVar) {
            o.Companion.d(i.TAG, "send RI success");
        }
    }

    /* compiled from: MRAIDPresenter.kt */
    /* loaded from: classes5.dex */
    static final class f extends s implements jk.a<e0> {
        final /* synthetic */ MraidTemplateError $exception;
        final /* synthetic */ boolean $isFatal;
        final /* synthetic */ String $message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(MraidTemplateError mraidTemplateError, boolean z10, String str) {
            super(0);
            i.this = r1;
            this.$exception = mraidTemplateError;
            this.$isFatal = z10;
            this.$message = str;
        }

        @Override // jk.a
        public /* bridge */ /* synthetic */ e0 invoke() {
            invoke2();
            return e0.f54843a;
        }

        /* renamed from: invoke */
        public final void invoke2() {
            i.this.handleWebViewException(this.$exception, this.$isFatal, this.$message);
        }
    }

    /* compiled from: MRAIDPresenter.kt */
    /* loaded from: classes5.dex */
    public static final class g implements com.vungle.ads.internal.ui.c {
        final /* synthetic */ String $deeplinkUrl;
        final /* synthetic */ i this$0;

        g(String str, i iVar) {
            this.$deeplinkUrl = str;
            this.this$0 = iVar;
        }

        @Override // com.vungle.ads.internal.ui.c
        public void onDeeplinkClick(boolean z10) {
            if (!z10) {
                Sdk$SDKError.Reason reason = Sdk$SDKError.Reason.DEEPLINK_OPEN_FAILED;
                new LinkError(reason, "Fail to open " + this.$deeplinkUrl).setLogEntry$vungle_ads_release(this.this$0.getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
            }
            List<String> tpatUrls$default = com.vungle.ads.internal.model.a.getTpatUrls$default(this.this$0.advertisement, com.vungle.ads.internal.e.DEEPLINK_CLICK, String.valueOf(z10), null, 4, null);
            if (tpatUrls$default != null) {
                i iVar = this.this$0;
                for (String str : tpatUrls$default) {
                    com.vungle.ads.internal.network.h.sendTpat$default(iVar.getTpatSender(), new f.a(str).tpatKey(com.vungle.ads.internal.e.DEEPLINK_CLICK).withLogEntry(iVar.getLogEntry()).build(), false, 2, null);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MRAIDPresenter.kt */
    /* loaded from: classes5.dex */
    public static final class h extends s implements jk.a<com.vungle.ads.internal.util.h> {
        public static final h INSTANCE = new h();

        h() {
            super(0);
        }

        @Override // jk.a
        public final com.vungle.ads.internal.util.h invoke() {
            return new com.vungle.ads.internal.util.h();
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* renamed from: com.vungle.ads.internal.presenter.i$i */
    /* loaded from: classes5.dex */
    public static final class C0488i extends s implements jk.a<com.vungle.ads.internal.network.j> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0488i(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.network.j, java.lang.Object] */
        @Override // jk.a
        public final com.vungle.ads.internal.network.j invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.network.j.class);
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class j extends s implements jk.a<p> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.util.p, java.lang.Object] */
        @Override // jk.a
        public final p invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(p.class);
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class k extends s implements jk.a<com.vungle.ads.internal.signals.b> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.vungle.ads.internal.signals.b] */
        @Override // jk.a
        public final com.vungle.ads.internal.signals.b invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.signals.b.class);
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class l extends s implements jk.a<com.vungle.ads.internal.network.h> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.network.h, java.lang.Object] */
        @Override // jk.a
        public final com.vungle.ads.internal.network.h invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.network.h.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MRAIDPresenter.kt */
    /* loaded from: classes5.dex */
    public static final class m extends s implements jk.a<t> {

        /* compiled from: MRAIDPresenter.kt */
        /* loaded from: classes5.dex */
        public static final class a extends s implements jk.a<e0> {
            final /* synthetic */ i this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(i iVar) {
                super(0);
                this.this$0 = iVar;
            }

            @Override // jk.a
            public /* bridge */ /* synthetic */ e0 invoke() {
                invoke2();
                return e0.f54843a;
            }

            /* renamed from: invoke */
            public final void invoke2() {
                this.this$0.reportErrorAndCloseAd(new HeartbeatMissingError());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m() {
            super(0);
            i.this = r1;
        }

        @Override // jk.a
        public final t invoke() {
            return new t(i.HEARTBEAT_INTERVAL, true, null, new a(i.this), 4, null);
        }
    }

    public i(com.vungle.ads.internal.ui.view.b adWidget, com.vungle.ads.internal.model.a advertisement, com.vungle.ads.internal.model.i placement, com.vungle.ads.internal.ui.j vungleWebClient, Executor executor, com.vungle.ads.internal.omsdk.d omTracker, com.vungle.ads.internal.model.d dVar, com.vungle.ads.internal.platform.d platform) {
        xj.j b10;
        xj.j b11;
        xj.j b12;
        xj.j b13;
        xj.j a10;
        xj.j a11;
        xj.j a12;
        xj.j a13;
        r.g(adWidget, "adWidget");
        r.g(advertisement, "advertisement");
        r.g(placement, "placement");
        r.g(vungleWebClient, "vungleWebClient");
        r.g(executor, "executor");
        r.g(omTracker, "omTracker");
        r.g(platform, "platform");
        this.adWidget = adWidget;
        this.advertisement = advertisement;
        this.placement = placement;
        this.vungleWebClient = vungleWebClient;
        this.executor = executor;
        this.omTracker = omTracker;
        this.bidPayload = dVar;
        this.platform = platform;
        this.isDestroying = new AtomicBoolean(false);
        this.sendReportIncentivized = new AtomicBoolean(false);
        ServiceLocator.Companion companion = ServiceLocator.Companion;
        Context context = adWidget.getContext();
        r.f(context, "adWidget.context");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        b10 = xj.l.b(lazyThreadSafetyMode, new C0488i(context));
        this.vungleApiClient$delegate = b10;
        Context context2 = adWidget.getContext();
        r.f(context2, "adWidget.context");
        b11 = xj.l.b(lazyThreadSafetyMode, new j(context2));
        this.pathProvider$delegate = b11;
        Context context3 = adWidget.getContext();
        r.f(context3, "adWidget.context");
        b12 = xj.l.b(lazyThreadSafetyMode, new k(context3));
        this.signalManager$delegate = b12;
        Context context4 = adWidget.getContext();
        r.f(context4, "adWidget.context");
        b13 = xj.l.b(lazyThreadSafetyMode, new l(context4));
        this.tpatSender$delegate = b13;
        a10 = xj.l.a(h.INSTANCE);
        this.scheduler$delegate = a10;
        a11 = xj.l.a(new d());
        this.logEntry$delegate = a11;
        a12 = xj.l.a(new m());
        this.suspendableTimer$delegate = a12;
        a13 = xj.l.a(new b());
        this.clickCoordinateTracker$delegate = a13;
    }

    private final void closeView() {
        Long l10 = this.adStartTime;
        if (l10 != null) {
            List<String> tpatUrls = this.advertisement.getTpatUrls(com.vungle.ads.internal.e.AD_CLOSE, String.valueOf(System.currentTimeMillis() - l10.longValue()), String.valueOf(this.platform.getVolumeLevel()));
            if (tpatUrls != null) {
                for (String str : tpatUrls) {
                    com.vungle.ads.internal.network.h.sendTpat$default(getTpatSender(), new f.a(str).tpatKey(com.vungle.ads.internal.e.AD_CLOSE).withLogEntry(getLogEntry()).build(), false, 2, null);
                }
            }
        }
        w.INSTANCE.runOnUiThread(new c());
    }

    public final com.vungle.ads.internal.util.n getLogEntry() {
        return (com.vungle.ads.internal.util.n) this.logEntry$delegate.getValue();
    }

    private final p getPathProvider() {
        return (p) this.pathProvider$delegate.getValue();
    }

    private final com.vungle.ads.internal.util.h getScheduler() {
        return (com.vungle.ads.internal.util.h) this.scheduler$delegate.getValue();
    }

    private final com.vungle.ads.internal.signals.b getSignalManager() {
        return (com.vungle.ads.internal.signals.b) this.signalManager$delegate.getValue();
    }

    public final com.vungle.ads.internal.network.h getTpatSender() {
        return (com.vungle.ads.internal.network.h) this.tpatSender$delegate.getValue();
    }

    private final com.vungle.ads.internal.network.j getVungleApiClient() {
        return (com.vungle.ads.internal.network.j) this.vungleApiClient$delegate.getValue();
    }

    public final void handleWebViewException(VungleError vungleError, boolean z10, String str) {
        o.a aVar = o.Companion;
        aVar.e(TAG, "handleWebViewException: " + vungleError.getLocalizedMessage() + ", fatal: " + z10 + ", errorMsg: " + str);
        vungleError.setLogEntry$vungle_ads_release(getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
        if (z10) {
            makeBusError(vungleError);
            closeView();
        }
    }

    static /* synthetic */ void handleWebViewException$default(i iVar, VungleError vungleError, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = null;
        }
        iVar.handleWebViewException(vungleError, z10, str);
    }

    private final VungleError loadMraidAd(File file) {
        File file2 = new File(file.getPath(), com.vungle.ads.internal.e.AD_INDEX_FILE_NAME);
        if (!file2.exists()) {
            Sdk$SDKError.Reason reason = Sdk$SDKError.Reason.AD_HTML_FAILED_TO_LOAD;
            return new IndexHtmlError(reason, "Fail to load html " + file2.getPath());
        }
        com.vungle.ads.internal.ui.view.b bVar = this.adWidget;
        bVar.showWebsite(com.vungle.ads.internal.model.a.FILE_SCHEME + file2.getPath());
        return null;
    }

    private final void makeBusError(VungleError vungleError) {
        com.vungle.ads.internal.presenter.a aVar = this.bus;
        if (aVar != null) {
            aVar.onError(vungleError, this.placement.getReferenceId());
        }
    }

    /* renamed from: prepare$lambda-14 */
    public static final void m66prepare$lambda14(i this$0) {
        r.g(this$0, "this$0");
        this$0.backEnabled = true;
    }

    /* renamed from: processCommand$lambda-10 */
    public static final void m67processCommand$lambda10(i this$0) {
        r.g(this$0, "this$0");
        String referenceId = this$0.placement.getReferenceId();
        com.vungle.ads.internal.network.a<Void> ri2 = this$0.getVungleApiClient().ri(new e.i((List) null, (e.b) null, this$0.adStartTime, this$0.advertisement.advAppId(), referenceId, this$0.userId, 3, (kotlin.jvm.internal.j) null));
        if (ri2 == null) {
            o.Companion.e(TAG, "Invalid ri call.");
            new NetworkUnreachable("Error RI API for placement: " + this$0.placement.getReferenceId()).setLogEntry$vungle_ads_release(this$0.getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
            return;
        }
        ri2.enqueue(new e());
    }

    /* renamed from: processCommand$lambda-11 */
    public static final void m68processCommand$lambda11(i this$0) {
        r.g(this$0, "this$0");
        this$0.getSuspendableTimer$vungle_ads_release().reset();
    }

    /* renamed from: processCommand$lambda-12 */
    public static final void m69processCommand$lambda12(i this$0, long j10) {
        r.g(this$0, "this$0");
        this$0.vungleWebClient.notifyDiskAvailableSize(j10);
    }

    /* renamed from: processCommand$lambda-5 */
    public static final void m70processCommand$lambda5(i this$0) {
        r.g(this$0, "this$0");
        this$0.adWidget.setVisibility(0);
    }

    private final void recordPlayAssetMetric() {
        Sdk$SDKMetric.SDKMetricType sDKMetricType;
        if (this.advertisement.getAssetsFullyDownloaded()) {
            sDKMetricType = Sdk$SDKMetric.SDKMetricType.LOCAL_ASSETS_USED;
        } else {
            sDKMetricType = Sdk$SDKMetric.SDKMetricType.REMOTE_ASSETS_USED;
        }
        AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, new a0(sDKMetricType), getLogEntry(), (String) null, 4, (Object) null);
    }

    public final void reportErrorAndCloseAd(VungleError vungleError) {
        vungleError.setLogEntry$vungle_ads_release(getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
        makeBusError(vungleError);
        closeView();
    }

    private final void triggerEventMetricForTpat(String str) {
        Sdk$SDKMetric.SDKMetricType sDKMetricType = eventMap.get(str);
        if (sDKMetricType != null) {
            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, new a0(sDKMetricType), getLogEntry(), (String) null, 4, (Object) null);
        }
    }

    public final void detach(int i10) {
        boolean z10;
        com.vungle.ads.internal.presenter.a aVar;
        o.Companion.d(TAG, "detach()");
        boolean z11 = false;
        if ((i10 & 1) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        this.vungleWebClient.setWebViewObserver(null);
        this.vungleWebClient.setMraidDelegate(null);
        if (!z10 && z11 && !this.isDestroying.getAndSet(true) && (aVar = this.bus) != null) {
            aVar.onNext("end", null, this.placement.getReferenceId());
        }
        this.adWidget.destroyWebView(this.omTracker.stop());
        if (this.heartbeatEnabled) {
            getSuspendableTimer$vungle_ads_release().cancel();
        }
    }

    public final Long getAdStartTime$vungle_ads_release() {
        return this.adStartTime;
    }

    public final boolean getBackEnabled$vungle_ads_release() {
        return this.backEnabled;
    }

    public final com.vungle.ads.internal.presenter.a getBus() {
        return this.bus;
    }

    public final com.vungle.ads.internal.c getClickCoordinateTracker$vungle_ads_release() {
        return (com.vungle.ads.internal.c) this.clickCoordinateTracker$delegate.getValue();
    }

    public final boolean getHeartbeatEnabled$vungle_ads_release() {
        return this.heartbeatEnabled;
    }

    public final long getLastUserInteractionTimestamp$vungle_ads_release() {
        return this.lastUserInteractionTimestamp;
    }

    public final t getSuspendableTimer$vungle_ads_release() {
        return (t) this.suspendableTimer$delegate.getValue();
    }

    public final String getUserId$vungle_ads_release() {
        return this.userId;
    }

    public final long getVideoLength$vungle_ads_release() {
        return this.videoLength;
    }

    public final Long getViewStatus() {
        boolean z10 = this.adViewed;
        if (!z10 && !this.cp0Fired) {
            return 3L;
        }
        if (!this.cp0Fired) {
            return 1L;
        }
        if (!z10) {
            return 2L;
        }
        return null;
    }

    public final void handleExit() {
        if (this.backEnabled) {
            this.adWidget.showWebsite("javascript:window.vungle.mraidBridgeExt.requestMRAIDClose()");
        }
    }

    public final AtomicBoolean isDestroying$vungle_ads_release() {
        return this.isDestroying;
    }

    @Override // com.vungle.ads.internal.ui.view.d.b
    public void onReceivedError(String errorDesc, boolean z10) {
        r.g(errorDesc, "errorDesc");
        if (z10) {
            reportErrorAndCloseAd(new WebViewError(errorDesc));
        }
    }

    @Override // com.vungle.ads.internal.ui.view.d.b
    public void onRenderProcessUnresponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
        handleWebViewException$default(this, new WebViewRenderProcessUnresponsive("fatal=true"), true, null, 4, null);
    }

    public final void onViewConfigurationChanged() {
        this.vungleWebClient.notifyPropertiesChange(true);
    }

    public final void onViewTouched(MotionEvent motionEvent) {
        if (motionEvent != null) {
            o.Companion.d(TAG, "user interaction");
            this.lastUserInteractionTimestamp = System.currentTimeMillis();
            getClickCoordinateTracker$vungle_ads_release().trackCoordinate(motionEvent);
        }
    }

    @Override // com.vungle.ads.internal.ui.view.d.b
    public boolean onWebRenderingProcessGone(WebView webView, Boolean bool) {
        boolean z10;
        if (bool != null) {
            z10 = bool.booleanValue();
        } else {
            z10 = true;
        }
        handleWebViewException$default(this, new WebViewRenderingProcessGone("didCrash=" + z10), z10, null, 4, null);
        return true;
    }

    public final void prepare() {
        Integer num;
        int i10;
        String str;
        int settings;
        boolean z10;
        boolean z11 = false;
        this.isDestroying.set(false);
        this.adWidget.linkWebView(this.vungleWebClient, this.advertisement.getWebViewSettings());
        com.vungle.ads.b adConfig = this.advertisement.getAdConfig();
        if (adConfig != null && (settings = adConfig.getSettings()) > 0) {
            if ((settings & 2) == 2) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.backEnabled = z10;
        }
        this.heartbeatEnabled = this.advertisement.heartbeatEnabled();
        com.vungle.ads.b adConfig2 = this.advertisement.getAdConfig();
        String str2 = null;
        if (adConfig2 != null) {
            num = Integer.valueOf(adConfig2.getAdOrientation());
        } else {
            num = null;
        }
        if (num != null && num.intValue() == 0) {
            i10 = 7;
        } else if (num != null && num.intValue() == 1) {
            i10 = 6;
        } else {
            i10 = 4;
        }
        this.adWidget.setOrientation(i10);
        this.omTracker.start();
        this.vungleWebClient.setMraidDelegate(this);
        this.vungleWebClient.setErrorHandler(this);
        File assetDirectory = this.advertisement.getAssetDirectory();
        if (assetDirectory != null && assetDirectory.exists()) {
            VungleError loadMraidAd = loadMraidAd(assetDirectory);
            if (loadMraidAd != null) {
                reportErrorAndCloseAd(loadMraidAd);
                return;
            }
            this.adStartTime = Long.valueOf(System.currentTimeMillis());
            n nVar = this.presenterDelegate;
            if (nVar != null) {
                str = nVar.getUserId();
            } else {
                str = null;
            }
            this.userId = str;
            n nVar2 = this.presenterDelegate;
            String str3 = (nVar2 == null || (str3 = nVar2.getAlertTitleText()) == null) ? "" : "";
            n nVar3 = this.presenterDelegate;
            String str4 = (nVar3 == null || (str4 = nVar3.getAlertBodyText()) == null) ? "" : "";
            n nVar4 = this.presenterDelegate;
            String str5 = (nVar4 == null || (str5 = nVar4.getAlertContinueButtonText()) == null) ? "" : "";
            n nVar5 = this.presenterDelegate;
            this.advertisement.setIncentivizedText(str3, str4, str5, (nVar5 == null || (r7 = nVar5.getAlertCloseButtonText()) == null) ? "" : "");
            com.vungle.ads.internal.d dVar = com.vungle.ads.internal.d.INSTANCE;
            if (dVar.getGDPRIsCountryDataProtected() && r.b("unknown", PrivacyManager.INSTANCE.getConsentStatus())) {
                z11 = true;
            }
            this.vungleWebClient.setConsentStatus(z11, dVar.getGDPRConsentTitle(), dVar.getGDPRConsentMessage(), dVar.getGDPRButtonAccept(), dVar.getGDPRButtonDeny());
            if (z11) {
                PrivacyManager.INSTANCE.updateGdprConsent("opted_out_by_timeout", "vungle_modal", "");
            }
            int showCloseDelay = this.advertisement.getShowCloseDelay(Boolean.valueOf(this.placement.isRewardedVideo()));
            if (showCloseDelay > 0) {
                getScheduler().schedule(new com.vungle.ads.internal.presenter.d(this), showCloseDelay);
            } else {
                this.backEnabled = true;
            }
            com.vungle.ads.internal.presenter.a aVar = this.bus;
            if (aVar != null) {
                aVar.onNext("start", null, this.placement.getReferenceId());
            }
            if (this.heartbeatEnabled) {
                getSuspendableTimer$vungle_ads_release().start();
            }
            if (this.advertisement.adLoadOptimizationEnabled()) {
                recordPlayAssetMetric();
                return;
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("adv dir not exists: ");
        if (assetDirectory != null) {
            str2 = assetDirectory.getPath();
        }
        sb2.append(str2);
        reportErrorAndCloseAd(new AdNotLoadedCantPlay(sb2.toString()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:357:0x0210, code lost:
        if (r24.equals(com.vungle.ads.internal.presenter.i.OPEN) == false) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x0225, code lost:
        if (r24.equals(com.vungle.ads.internal.presenter.i.OPEN_NON_MRAID) == false) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x0229, code lost:
        r0 = r23.advertisement.adUnit();
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x022f, code lost:
        if (r0 == null) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x0231, code lost:
        r9 = r0.getDeeplinkUrl();
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x0235, code lost:
        r0 = com.vungle.ads.internal.util.m.INSTANCE.getContentStringValue(r25, "url");
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x0241, code lost:
        if (com.vungle.ads.internal.util.g.INSTANCE.isValidUrl(r0) != false) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x0243, code lost:
        new com.vungle.ads.InvalidCTAUrl("Unable to open CTA Url (" + r0 + ')').setLogEntry$vungle_ads_release(getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x026d, code lost:
        if (shouldBlockAutoRedirect$vungle_ads_release() == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x026f, code lost:
        r23.lastUserInteractionTimestamp = 0;
        com.vungle.ads.AnalyticsClient.logMetric$vungle_ads_release$default(com.vungle.ads.AnalyticsClient.INSTANCE, new com.vungle.ads.a0(com.vungle.ads.internal.protos.Sdk$SDKMetric.SDKMetricType.BANNER_AUTO_REDIRECT), getLogEntry(), (java.lang.String) null, 4, (java.lang.Object) null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x028b, code lost:
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x028c, code lost:
        r23.lastUserInteractionTimestamp = 0;
        r2 = r23.adWidget.getContext();
        kotlin.jvm.internal.r.f(r2, "adWidget.context");
        r0 = com.vungle.ads.internal.util.d.launch(r9, r0, r2, getLogEntry(), new com.vungle.ads.internal.presenter.i.g(r9, r23));
        r2 = r23.bus;
     */
    /* JADX WARN: Code restructure failed: missing block: B:377:0x02a8, code lost:
        if (r2 == null) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x02aa, code lost:
        r2.onNext(com.vungle.ads.internal.presenter.i.OPEN, "adClick", r23.placement.getReferenceId());
        r2 = xj.e0.f54843a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x02b7, code lost:
        if (r0 == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x02b9, code lost:
        r0 = r23.bus;
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x02bb, code lost:
        if (r0 == null) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x02bd, code lost:
        r0.onNext(com.vungle.ads.internal.presenter.i.OPEN, "adLeftApplication", r23.placement.getReferenceId());
        r0 = xj.e0.f54843a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x02c8, code lost:
        return true;
     */
    /* JADX WARN: Removed duplicated region for block: B:482:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x054b A[LOOP:1: B:488:0x0545->B:490:0x054b, LOOP_END] */
    @Override // com.vungle.ads.internal.ui.view.d.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean processCommand(java.lang.String r24, kotlinx.serialization.json.u r25) {
        /*
            Method dump skipped, instructions count: 1604
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.presenter.i.processCommand(java.lang.String, kotlinx.serialization.json.u):boolean");
    }

    public final void setAdStartTime$vungle_ads_release(Long l10) {
        this.adStartTime = l10;
    }

    public final void setAdVisibility(boolean z10) {
        this.vungleWebClient.setAdVisibility(z10);
    }

    public final void setBackEnabled$vungle_ads_release(boolean z10) {
        this.backEnabled = z10;
    }

    public final void setBus(com.vungle.ads.internal.presenter.a aVar) {
        this.bus = aVar;
    }

    public final void setEventListener(com.vungle.ads.internal.presenter.a aVar) {
        this.bus = aVar;
    }

    public final void setHeartbeatEnabled$vungle_ads_release(boolean z10) {
        this.heartbeatEnabled = z10;
    }

    public final void setLastUserInteractionTimestamp$vungle_ads_release(long j10) {
        this.lastUserInteractionTimestamp = j10;
    }

    public final void setPresenterDelegate$vungle_ads_release(n nVar) {
        this.presenterDelegate = nVar;
    }

    public final void setUserId$vungle_ads_release(String str) {
        this.userId = str;
    }

    public final void setVideoLength$vungle_ads_release(long j10) {
        this.videoLength = j10;
    }

    public final boolean shouldBlockAutoRedirect$vungle_ads_release() {
        com.vungle.ads.internal.d dVar = com.vungle.ads.internal.d.INSTANCE;
        if (dVar.allowAutoRedirects()) {
            return false;
        }
        if (this.lastUserInteractionTimestamp != 0 && System.currentTimeMillis() - this.lastUserInteractionTimestamp <= dVar.afterClickDuration()) {
            return false;
        }
        return true;
    }

    public final void start() {
        o.Companion.d(TAG, "start()");
        this.adWidget.resumeWeb();
        setAdVisibility(true);
    }

    public final void stop() {
        o.Companion.d(TAG, "stop()");
        this.adWidget.pauseWeb();
        setAdVisibility(false);
    }

    /* compiled from: MRAIDPresenter.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final Map<String, Sdk$SDKMetric.SDKMetricType> getEventMap$vungle_ads_release() {
            return i.eventMap;
        }

        public static /* synthetic */ void getACTION_WITH_VALUE$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getCLOSE$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getCONSENT_ACTION$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getCREATIVE_HEARTBEAT$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getERROR$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getEventMap$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getGET_AVAILABLE_DISK_SPACE$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getOPEN$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getOPEN_PRIVACY$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getPING_URL$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getSET_ORIENTATION_PROPERTIES$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getSUCCESSFUL_VIEW$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getTPAT$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getUPDATE_SIGNALS$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getVIDEO_LENGTH$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getVIDEO_VIEWED$vungle_ads_release$annotations() {
        }
    }

    public static /* synthetic */ void getAdStartTime$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getBackEnabled$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getBus$annotations() {
    }

    public static /* synthetic */ void getClickCoordinateTracker$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getHeartbeatEnabled$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getLastUserInteractionTimestamp$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getSuspendableTimer$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getUserId$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getVideoLength$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void isDestroying$vungle_ads_release$annotations() {
    }
}

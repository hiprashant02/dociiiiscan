package com.vungle.ads.internal.presenter;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.ContextThemeWrapper;
import android.view.View;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.LinkError;
import com.vungle.ads.PrivacyUrlError;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.TpatError;
import com.vungle.ads.a0;
import com.vungle.ads.internal.model.a;
import com.vungle.ads.internal.network.f;
import com.vungle.ads.internal.privacy.PrivacyConsent;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.util.o;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import xj.u;
import yj.j0;
/* compiled from: NativeAdPresenter.kt */
/* loaded from: classes5.dex */
public final class l {
    public static final String DOWNLOAD = "download";
    public static final String OPEN_PRIVACY = "openPrivacy";
    private static final String TAG = "NativeAdPresenter";
    public static final String TPAT = "tpat";
    public static final String VIDEO_VIEWED = "videoViewed";
    private Long adStartTime;
    private boolean adViewed;
    private final com.vungle.ads.internal.model.a advertisement;
    private com.vungle.ads.internal.presenter.a bus;
    private final Context context;
    private Dialog currentDialog;
    private final m delegate;
    private final xj.j logEntry$delegate;
    private com.vungle.ads.internal.omsdk.a omTracker;
    private final com.vungle.ads.internal.platform.d platform;
    private final xj.j tpatSender$delegate;
    public static final a Companion = new a(null);
    private static final Map<String, Sdk$SDKMetric.SDKMetricType> eventMap = j0.j(u.a(com.vungle.ads.internal.e.CHECKPOINT_0, Sdk$SDKMetric.SDKMetricType.AD_START_EVENT), u.a(com.vungle.ads.internal.e.CLICK_URL, Sdk$SDKMetric.SDKMetricType.AD_CLICK_EVENT));

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class b extends s implements jk.a<com.vungle.ads.internal.omsdk.c> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.vungle.ads.internal.omsdk.c] */
        @Override // jk.a
        public final com.vungle.ads.internal.omsdk.c invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.omsdk.c.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NativeAdPresenter.kt */
    /* loaded from: classes5.dex */
    public static final class c extends s implements jk.a<com.vungle.ads.internal.util.n> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c() {
            super(0);
            l.this = r1;
        }

        @Override // jk.a
        public final com.vungle.ads.internal.util.n invoke() {
            com.vungle.ads.internal.model.a aVar = l.this.advertisement;
            if (aVar != null) {
                return aVar.getLogEntry$vungle_ads_release();
            }
            return null;
        }
    }

    /* compiled from: NativeAdPresenter.kt */
    /* loaded from: classes5.dex */
    public static final class d implements com.vungle.ads.internal.ui.c {
        final /* synthetic */ String $deeplinkUrl;
        final /* synthetic */ l this$0;

        d(String str, l lVar) {
            this.$deeplinkUrl = str;
            this.this$0 = lVar;
        }

        @Override // com.vungle.ads.internal.ui.c
        public void onDeeplinkClick(boolean z10) {
            List<String> list;
            if (!z10) {
                new LinkError(Sdk$SDKError.Reason.DEEPLINK_OPEN_FAILED, "Fail to open " + this.$deeplinkUrl).setLogEntry$vungle_ads_release(this.this$0.getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
            }
            com.vungle.ads.internal.model.a aVar = this.this$0.advertisement;
            if (aVar != null) {
                list = com.vungle.ads.internal.model.a.getTpatUrls$default(aVar, com.vungle.ads.internal.e.DEEPLINK_CLICK, String.valueOf(z10), null, 4, null);
            } else {
                list = null;
            }
            if (list != null) {
                l lVar = this.this$0;
                for (String str : list) {
                    com.vungle.ads.internal.network.h.sendTpat$default(lVar.getTpatSender(), new f.a(str).tpatKey(com.vungle.ads.internal.e.DEEPLINK_CLICK).withLogEntry(lVar.getLogEntry()).build(), false, 2, null);
                }
            }
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class e extends s implements jk.a<com.vungle.ads.internal.network.h> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.network.h, java.lang.Object] */
        @Override // jk.a
        public final com.vungle.ads.internal.network.h invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.network.h.class);
        }
    }

    public l(Context context, m delegate, com.vungle.ads.internal.model.a aVar, com.vungle.ads.internal.platform.d platform) {
        xj.j b10;
        xj.j a10;
        r.g(context, "context");
        r.g(delegate, "delegate");
        r.g(platform, "platform");
        this.context = context;
        this.delegate = delegate;
        this.advertisement = aVar;
        this.platform = platform;
        ServiceLocator.Companion companion = ServiceLocator.Companion;
        b10 = xj.l.b(LazyThreadSafetyMode.SYNCHRONIZED, new e(context));
        this.tpatSender$delegate = b10;
        a10 = xj.l.a(new c());
        this.logEntry$delegate = a10;
    }

    public final com.vungle.ads.internal.util.n getLogEntry() {
        return (com.vungle.ads.internal.util.n) this.logEntry$delegate.getValue();
    }

    public final com.vungle.ads.internal.network.h getTpatSender() {
        return (com.vungle.ads.internal.network.h) this.tpatSender$delegate.getValue();
    }

    /* renamed from: initOMTracker$lambda-10 */
    private static final com.vungle.ads.internal.omsdk.c m71initOMTracker$lambda10(xj.j<com.vungle.ads.internal.omsdk.c> jVar) {
        return jVar.getValue();
    }

    private final boolean needShowGdpr() {
        if (com.vungle.ads.internal.d.INSTANCE.getGDPRIsCountryDataProtected() && r.b("unknown", PrivacyManager.INSTANCE.getConsentStatus())) {
            return true;
        }
        return false;
    }

    private final void onDownload(String str) {
        List<String> list;
        boolean z10;
        com.vungle.ads.internal.presenter.a aVar;
        a.c adUnit;
        com.vungle.ads.internal.model.a aVar2 = this.advertisement;
        String str2 = null;
        if (aVar2 != null) {
            list = com.vungle.ads.internal.model.a.getTpatUrls$default(aVar2, com.vungle.ads.internal.e.CLICK_URL, null, null, 6, null);
        } else {
            list = null;
        }
        List list2 = list;
        if (list2 != null && !list2.isEmpty()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            new TpatError(Sdk$SDKError.Reason.EMPTY_TPAT_ERROR, "Empty tpat key: clickUrl").setLogEntry$vungle_ads_release(getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
        } else {
            for (String str3 : list) {
                com.vungle.ads.internal.network.h.sendTpat$default(getTpatSender(), new f.a(str3).tpatKey(com.vungle.ads.internal.e.CLICK_URL).withLogEntry(getLogEntry()).build(), false, 2, null);
            }
        }
        if (str != null) {
            com.vungle.ads.internal.network.h.sendTpat$default(getTpatSender(), new f.a(str).tpatKey(com.vungle.ads.internal.e.CTA_URL).withLogEntry(getLogEntry()).build(), false, 2, null);
        }
        com.vungle.ads.internal.model.a aVar3 = this.advertisement;
        if (aVar3 != null && (adUnit = aVar3.adUnit()) != null) {
            str2 = adUnit.getDeeplinkUrl();
        }
        boolean launch = com.vungle.ads.internal.util.d.launch(str2, str, this.context, getLogEntry(), new d(str2, this));
        com.vungle.ads.internal.presenter.a aVar4 = this.bus;
        if (aVar4 != null) {
            aVar4.onNext(i.OPEN, "adClick", this.delegate.getPlacementRefId());
        }
        if (launch && (aVar = this.bus) != null) {
            aVar.onNext(i.OPEN, "adLeftApplication", this.delegate.getPlacementRefId());
        }
    }

    private final void onPrivacy(String str) {
        AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, new a0(Sdk$SDKMetric.SDKMetricType.PRIVACY_URL_OPENED), getLogEntry(), (String) null, 4, (Object) null);
        if (str != null) {
            if (!com.vungle.ads.internal.util.g.INSTANCE.isValidUrl(str)) {
                new PrivacyUrlError(str).setLogEntry$vungle_ads_release(getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
            } else if (com.vungle.ads.internal.util.d.launch$default(null, str, this.context, getLogEntry(), null, 16, null)) {
                com.vungle.ads.internal.presenter.a aVar = this.bus;
                if (aVar != null) {
                    aVar.onNext(i.OPEN, "adLeftApplication", this.delegate.getPlacementRefId());
                }
            } else {
                new PrivacyUrlError(str).setLogEntry$vungle_ads_release(getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
            }
        }
    }

    public static /* synthetic */ void processCommand$default(l lVar, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        lVar.processCommand(str, str2);
    }

    private final void showGdpr() {
        boolean z10;
        PrivacyManager.INSTANCE.updateGdprConsent("opted_out_by_timeout", "vungle_modal", null);
        if (!(this.context instanceof Activity)) {
            o.Companion.w(TAG, "We can not show GDPR dialog with application context.");
            return;
        }
        j jVar = new j(this);
        com.vungle.ads.internal.d dVar = com.vungle.ads.internal.d.INSTANCE;
        String gDPRConsentTitle = dVar.getGDPRConsentTitle();
        String gDPRConsentMessage = dVar.getGDPRConsentMessage();
        String gDPRButtonAccept = dVar.getGDPRButtonAccept();
        String gDPRButtonDeny = dVar.getGDPRButtonDeny();
        Context context = this.context;
        AlertDialog.Builder builder = new AlertDialog.Builder(new ContextThemeWrapper(context, ((Activity) context).getApplicationInfo().theme));
        boolean z11 = true;
        if (gDPRConsentTitle != null && gDPRConsentTitle.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            builder.setTitle(gDPRConsentTitle);
        }
        if (gDPRConsentMessage != null && gDPRConsentMessage.length() != 0) {
            z11 = false;
        }
        if (!z11) {
            builder.setMessage(gDPRConsentMessage);
        }
        builder.setPositiveButton(gDPRButtonAccept, jVar);
        builder.setNegativeButton(gDPRButtonDeny, jVar);
        builder.setCancelable(false);
        AlertDialog create = builder.create();
        create.setOnDismissListener(new k(this));
        this.currentDialog = create;
        create.show();
    }

    /* renamed from: showGdpr$lambda-8 */
    public static final void m72showGdpr$lambda8(l this$0, DialogInterface dialogInterface, int i10) {
        String value;
        r.g(this$0, "this$0");
        if (i10 != -2) {
            if (i10 != -1) {
                value = "opted_out_by_timeout";
            } else {
                value = PrivacyConsent.OPT_IN.getValue();
            }
        } else {
            value = PrivacyConsent.OPT_OUT.getValue();
        }
        PrivacyManager.INSTANCE.updateGdprConsent(value, "vungle_modal", null);
        this$0.start();
    }

    /* renamed from: showGdpr$lambda-9 */
    public static final void m73showGdpr$lambda9(l this$0, DialogInterface dialogInterface) {
        r.g(this$0, "this$0");
        this$0.currentDialog = null;
    }

    private final void start() {
        if (needShowGdpr()) {
            showGdpr();
        }
    }

    private final void triggerEventMetricForTpat(String str) {
        Sdk$SDKMetric.SDKMetricType sDKMetricType = eventMap.get(str);
        if (sDKMetricType != null) {
            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, new a0(sDKMetricType), getLogEntry(), (String) null, 4, (Object) null);
        }
    }

    public final void detach() {
        List<String> tpatUrls;
        com.vungle.ads.internal.omsdk.a aVar = this.omTracker;
        if (aVar != null) {
            aVar.stop();
        }
        Dialog dialog = this.currentDialog;
        if (dialog != null && dialog.isShowing()) {
            dialog.dismiss();
        }
        Long l10 = this.adStartTime;
        if (l10 != null) {
            long currentTimeMillis = System.currentTimeMillis() - l10.longValue();
            com.vungle.ads.internal.model.a aVar2 = this.advertisement;
            if (aVar2 != null && (tpatUrls = aVar2.getTpatUrls(com.vungle.ads.internal.e.AD_CLOSE, String.valueOf(currentTimeMillis), String.valueOf(this.platform.getVolumeLevel()))) != null) {
                for (String str : tpatUrls) {
                    com.vungle.ads.internal.network.h.sendTpat$default(getTpatSender(), new f.a(str).tpatKey(com.vungle.ads.internal.e.AD_CLOSE).withLogEntry(getLogEntry()).build(), false, 2, null);
                }
            }
        }
        com.vungle.ads.internal.presenter.a aVar3 = this.bus;
        if (aVar3 != null) {
            aVar3.onNext("end", null, this.delegate.getPlacementRefId());
        }
    }

    public final void initOMTracker(String omSdkData) {
        boolean z10;
        xj.j b10;
        r.g(omSdkData, "omSdkData");
        com.vungle.ads.internal.model.a aVar = this.advertisement;
        boolean z11 = false;
        if (aVar != null) {
            z10 = aVar.omEnabled();
        } else {
            z10 = false;
        }
        if (omSdkData.length() > 0) {
            z11 = true;
        }
        if (z11 && z10) {
            ServiceLocator.Companion companion = ServiceLocator.Companion;
            b10 = xj.l.b(LazyThreadSafetyMode.SYNCHRONIZED, new b(this.context));
            m71initOMTracker$lambda10(b10).init();
            String oMSDKJS$vungle_ads_release = m71initOMTracker$lambda10(b10).getOMSDKJS$vungle_ads_release();
            if (oMSDKJS$vungle_ads_release != null) {
                this.omTracker = new com.vungle.ads.internal.omsdk.a(omSdkData, oMSDKJS$vungle_ads_release);
            }
        }
    }

    public final void onImpression() {
        com.vungle.ads.internal.omsdk.a aVar = this.omTracker;
        if (aVar != null) {
            aVar.impressionOccurred();
        }
    }

    public final void prepare() {
        start();
        com.vungle.ads.internal.presenter.a aVar = this.bus;
        if (aVar != null) {
            aVar.onNext("start", null, this.delegate.getPlacementRefId());
        }
        this.adStartTime = Long.valueOf(System.currentTimeMillis());
    }

    public final void processCommand(String action, String str) {
        boolean z10;
        List<String> tpatUrls$default;
        r.g(action, "action");
        boolean z11 = true;
        switch (action.hashCode()) {
            case -511324706:
                if (action.equals("openPrivacy")) {
                    onPrivacy(str);
                    return;
                }
                break;
            case 3566511:
                if (action.equals("tpat")) {
                    if (str != null && str.length() != 0) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (z10) {
                        new TpatError(Sdk$SDKError.Reason.EMPTY_TPAT_ERROR, "Empty tpat key").setLogEntry$vungle_ads_release(getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
                        return;
                    }
                    triggerEventMetricForTpat(str);
                    if (r.b(str, com.vungle.ads.internal.e.CHECKPOINT_0)) {
                        com.vungle.ads.internal.model.a aVar = this.advertisement;
                        if (aVar != null) {
                            tpatUrls$default = aVar.getTpatUrls(str, this.platform.getCarrierName(), String.valueOf(this.platform.getVolumeLevel()));
                        }
                        tpatUrls$default = null;
                    } else {
                        com.vungle.ads.internal.model.a aVar2 = this.advertisement;
                        if (aVar2 != null) {
                            tpatUrls$default = com.vungle.ads.internal.model.a.getTpatUrls$default(aVar2, str, null, null, 6, null);
                        }
                        tpatUrls$default = null;
                    }
                    List<String> list = tpatUrls$default;
                    if (list != null && !list.isEmpty()) {
                        z11 = false;
                    }
                    if (z11) {
                        new TpatError(Sdk$SDKError.Reason.INVALID_TPAT_KEY, "Empty urls for tpat: " + str).setLogEntry$vungle_ads_release(getLogEntry()).logErrorNoReturnValue$vungle_ads_release();
                        return;
                    }
                    for (String str2 : tpatUrls$default) {
                        com.vungle.ads.internal.network.h.sendTpat$default(getTpatSender(), new f.a(str2).tpatKey(str).withLogEntry(getLogEntry()).build(), false, 2, null);
                    }
                    return;
                }
                break;
            case 1118284383:
                if (action.equals("videoViewed")) {
                    com.vungle.ads.internal.presenter.a aVar3 = this.bus;
                    if (aVar3 != null && !this.adViewed) {
                        this.adViewed = true;
                        if (aVar3 != null) {
                            aVar3.onNext("adViewed", null, this.delegate.getPlacementRefId());
                        }
                        List<String> impressionUrls = this.delegate.getImpressionUrls();
                        if (impressionUrls != null) {
                            for (String str3 : impressionUrls) {
                                com.vungle.ads.internal.network.h.sendTpat$default(getTpatSender(), new f.a(str3).tpatKey("impression").withLogEntry(getLogEntry()).build(), false, 2, null);
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                break;
            case 1427818632:
                if (action.equals(DOWNLOAD)) {
                    onDownload(str);
                    return;
                }
                break;
        }
        o.Companion.w(TAG, "Unknown native ad action: " + action);
    }

    public final void setEventListener(com.vungle.ads.internal.presenter.a aVar) {
        this.bus = aVar;
    }

    public final void startTracking(View rootView) {
        r.g(rootView, "rootView");
        com.vungle.ads.internal.omsdk.a aVar = this.omTracker;
        if (aVar != null) {
            aVar.start(rootView);
        }
    }

    /* compiled from: NativeAdPresenter.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final Map<String, Sdk$SDKMetric.SDKMetricType> getEventMap$vungle_ads_release() {
            return l.eventMap;
        }

        public static /* synthetic */ void getEventMap$vungle_ads_release$annotations() {
        }
    }
}

package com.vungle.ads;

import android.content.Context;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.internal.AdInternal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import kotlin.LazyThreadSafetyMode;
/* compiled from: BaseAd.kt */
/* loaded from: classes2.dex */
public abstract class h implements com.vungle.ads.a {
    private final com.vungle.ads.b adConfig;
    private final xj.j adInternal$delegate;
    private i adListener;
    private final Context context;
    private String creativeId;
    private final b0 displayToClickMetric;
    private String eventId;
    private final a0 leaveApplicationMetric;
    private final com.vungle.ads.internal.util.n logEntry;
    private final String placementId;
    private final b0 presentToDisplayMetric;
    private final b0 requestToResponseMetric;
    private final b0 responseToShowMetric;
    private final a0 rewardedMetric;
    private final b0 showToCloseMetric;
    private final b0 showToFailMetric;
    private final xj.j signalManager$delegate;
    private com.vungle.ads.internal.signals.c signaledAd;

    /* compiled from: BaseAd.kt */
    /* loaded from: classes2.dex */
    static final class a extends kotlin.jvm.internal.s implements jk.a<AdInternal> {
        a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // jk.a
        public final AdInternal invoke() {
            h hVar = h.this;
            AdInternal constructAdInternal$vungle_ads_release = hVar.constructAdInternal$vungle_ads_release(hVar.getContext());
            constructAdInternal$vungle_ads_release.setLogEntry$vungle_ads_release(h.this.getLogEntry$vungle_ads_release());
            return constructAdInternal$vungle_ads_release;
        }
    }

    /* compiled from: BaseAd.kt */
    /* loaded from: classes2.dex */
    public static final class b implements com.vungle.ads.internal.load.a {
        final /* synthetic */ String $adMarkup;

        b(String str) {
            this.$adMarkup = str;
        }

        @Override // com.vungle.ads.internal.load.a
        public void onFailure(VungleError error) {
            kotlin.jvm.internal.r.g(error, "error");
            h hVar = h.this;
            hVar.onLoadFailure$vungle_ads_release(hVar, error);
        }

        @Override // com.vungle.ads.internal.load.a
        public void onSuccess(com.vungle.ads.internal.model.a advertisement) {
            kotlin.jvm.internal.r.g(advertisement, "advertisement");
            h.this.onAdLoaded$vungle_ads_release(advertisement);
            h hVar = h.this;
            hVar.onLoadSuccess$vungle_ads_release(hVar, this.$adMarkup);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseAd.kt */
    /* loaded from: classes2.dex */
    public static final class c extends kotlin.jvm.internal.s implements jk.a<xj.e0> {
        final /* synthetic */ VungleError $vungleError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(VungleError vungleError) {
            super(0);
            this.$vungleError = vungleError;
        }

        @Override // jk.a
        public /* bridge */ /* synthetic */ xj.e0 invoke() {
            invoke2();
            return xj.e0.f54843a;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2() {
            i adListener = h.this.getAdListener();
            if (adListener != null) {
                adListener.onAdFailedToLoad(h.this, this.$vungleError);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: BaseAd.kt */
    /* loaded from: classes2.dex */
    public static final class d extends kotlin.jvm.internal.s implements jk.a<xj.e0> {
        d() {
            super(0);
        }

        @Override // jk.a
        public /* bridge */ /* synthetic */ xj.e0 invoke() {
            invoke2();
            return xj.e0.f54843a;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2() {
            i adListener = h.this.getAdListener();
            if (adListener != null) {
                adListener.onAdLoaded(h.this);
            }
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes2.dex */
    public static final class e extends kotlin.jvm.internal.s implements jk.a<com.vungle.ads.internal.signals.b> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.vungle.ads.internal.signals.b] */
        @Override // jk.a
        public final com.vungle.ads.internal.signals.b invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.signals.b.class);
        }
    }

    public h(Context context, String placementId, com.vungle.ads.b adConfig) {
        xj.j a10;
        xj.j b10;
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(placementId, "placementId");
        kotlin.jvm.internal.r.g(adConfig, "adConfig");
        this.context = context;
        this.placementId = placementId;
        this.adConfig = adConfig;
        a10 = xj.l.a(new a());
        this.adInternal$delegate = a10;
        ServiceLocator.Companion companion = ServiceLocator.Companion;
        b10 = xj.l.b(LazyThreadSafetyMode.SYNCHRONIZED, new e(context));
        this.signalManager$delegate = b10;
        com.vungle.ads.internal.util.n nVar = new com.vungle.ads.internal.util.n();
        nVar.setPlacementRefId$vungle_ads_release(placementId);
        this.logEntry = nVar;
        this.requestToResponseMetric = new b0(Sdk$SDKMetric.SDKMetricType.AD_REQUEST_TO_RESPONSE_DURATION_MS);
        this.responseToShowMetric = new b0(Sdk$SDKMetric.SDKMetricType.AD_RESPONSE_TO_SHOW_DURATION_MS);
        this.presentToDisplayMetric = new b0(Sdk$SDKMetric.SDKMetricType.AD_PRESENT_TO_DISPLAY_DURATION_MS);
        this.showToFailMetric = new b0(Sdk$SDKMetric.SDKMetricType.AD_SHOW_TO_FAIL_DURATION_MS);
        this.displayToClickMetric = new b0(Sdk$SDKMetric.SDKMetricType.AD_DISPLAY_TO_CLICK_DURATION_MS);
        this.leaveApplicationMetric = new a0(Sdk$SDKMetric.SDKMetricType.AD_LEAVE_APPLICATION);
        this.rewardedMetric = new a0(Sdk$SDKMetric.SDKMetricType.AD_REWARD_USER);
        this.showToCloseMetric = new b0(Sdk$SDKMetric.SDKMetricType.AD_SHOW_TO_CLOSE_DURATION_MS);
    }

    private final void onLoadEnd() {
        this.requestToResponseMetric.markEnd();
        AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, this.requestToResponseMetric, this.logEntry, (String) null, 4, (Object) null);
        this.responseToShowMetric.markStart();
    }

    @Override // com.vungle.ads.a
    public Boolean canPlayAd() {
        boolean z10 = false;
        if (AdInternal.canPlayAd$default(getAdInternal$vungle_ads_release(), false, 1, null) == null) {
            z10 = true;
        }
        return Boolean.valueOf(z10);
    }

    public abstract AdInternal constructAdInternal$vungle_ads_release(Context context);

    public final com.vungle.ads.b getAdConfig() {
        return this.adConfig;
    }

    public final AdInternal getAdInternal$vungle_ads_release() {
        return (AdInternal) this.adInternal$delegate.getValue();
    }

    public final i getAdListener() {
        return this.adListener;
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getCreativeId() {
        return this.creativeId;
    }

    public final b0 getDisplayToClickMetric$vungle_ads_release() {
        return this.displayToClickMetric;
    }

    public final String getEventId() {
        return this.eventId;
    }

    public final a0 getLeaveApplicationMetric$vungle_ads_release() {
        return this.leaveApplicationMetric;
    }

    public final com.vungle.ads.internal.util.n getLogEntry$vungle_ads_release() {
        return this.logEntry;
    }

    public final String getPlacementId() {
        return this.placementId;
    }

    public final b0 getPresentToDisplayMetric$vungle_ads_release() {
        return this.presentToDisplayMetric;
    }

    public final b0 getRequestToResponseMetric$vungle_ads_release() {
        return this.requestToResponseMetric;
    }

    public final b0 getResponseToShowMetric$vungle_ads_release() {
        return this.responseToShowMetric;
    }

    public final a0 getRewardedMetric$vungle_ads_release() {
        return this.rewardedMetric;
    }

    public final b0 getShowToCloseMetric$vungle_ads_release() {
        return this.showToCloseMetric;
    }

    public final b0 getShowToFailMetric$vungle_ads_release() {
        return this.showToFailMetric;
    }

    public final com.vungle.ads.internal.signals.b getSignalManager$vungle_ads_release() {
        return (com.vungle.ads.internal.signals.b) this.signalManager$delegate.getValue();
    }

    public final com.vungle.ads.internal.signals.c getSignaledAd$vungle_ads_release() {
        return this.signaledAd;
    }

    @Override // com.vungle.ads.a
    public void load(String str) {
        this.requestToResponseMetric.markStart();
        getAdInternal$vungle_ads_release().loadAd(this.placementId, str, new b(str));
    }

    public void onAdLoaded$vungle_ads_release(com.vungle.ads.internal.model.a advertisement) {
        kotlin.jvm.internal.r.g(advertisement, "advertisement");
        advertisement.setAdConfig(this.adConfig);
        this.creativeId = advertisement.getCreativeId();
        String eventId = advertisement.eventId();
        this.eventId = eventId;
        com.vungle.ads.internal.signals.c cVar = this.signaledAd;
        if (cVar != null) {
            cVar.setEventId(eventId);
        }
    }

    public void onLoadFailure$vungle_ads_release(h baseAd, VungleError vungleError) {
        kotlin.jvm.internal.r.g(baseAd, "baseAd");
        kotlin.jvm.internal.r.g(vungleError, "vungleError");
        com.vungle.ads.internal.util.w.INSTANCE.runOnUiThread(new c(vungleError));
        onLoadEnd();
    }

    public void onLoadSuccess$vungle_ads_release(h baseAd, String str) {
        kotlin.jvm.internal.r.g(baseAd, "baseAd");
        com.vungle.ads.internal.util.w.INSTANCE.runOnUiThread(new d());
        onLoadEnd();
    }

    public final void setAdListener(i iVar) {
        this.adListener = iVar;
    }

    public final void setSignaledAd$vungle_ads_release(com.vungle.ads.internal.signals.c cVar) {
        this.signaledAd = cVar;
    }

    public static /* synthetic */ void getRequestToResponseMetric$vungle_ads_release$annotations() {
    }
}

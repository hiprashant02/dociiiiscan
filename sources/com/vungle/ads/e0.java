package com.vungle.ads;

import android.content.Context;
import android.content.IntentFilter;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.internal.AdInternal;
import com.vungle.ads.internal.h;
import com.vungle.ads.internal.omsdk.d;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.ui.view.b;
import com.vungle.ads.internal.util.o;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.LazyThreadSafetyMode;
/* compiled from: VungleBannerView.kt */
/* loaded from: classes2.dex */
public final class e0 extends RelativeLayout {
    public static final b Companion = new b(null);
    private static final String TAG = "VungleBannerView";
    private com.vungle.ads.g adListener;
    private final c0 adSize;
    private final com.vungle.ads.internal.a adViewImpl;
    private com.vungle.ads.internal.ui.view.b adWidget;
    private int calculatedPixelHeight;
    private int calculatedPixelWidth;
    private final AtomicBoolean destroyed;
    private com.vungle.ads.internal.ui.k imageView;
    private final xj.j impressionTracker$delegate;
    private final AtomicBoolean isAdAttachedToWindow;
    private final AtomicBoolean isAdDownloaded;
    private final AtomicBoolean isInvisibleLogged;
    private boolean isOnImpressionCalled;
    private boolean isReceiverRegistered;
    private final String placementId;
    private com.vungle.ads.internal.presenter.i presenter;
    private final AtomicBoolean presenterStarted;
    private final com.vungle.ads.internal.util.r ringerModeReceiver;

    /* compiled from: VungleBannerView.kt */
    /* loaded from: classes2.dex */
    public static final class a implements com.vungle.ads.g {
        a() {
        }

        @Override // com.vungle.ads.g, com.vungle.ads.i
        public void onAdClicked(com.vungle.ads.h baseAd) {
            kotlin.jvm.internal.r.g(baseAd, "baseAd");
            com.vungle.ads.g adListener = e0.this.getAdListener();
            if (adListener != null) {
                adListener.onAdClicked(baseAd);
            }
        }

        @Override // com.vungle.ads.g, com.vungle.ads.i
        public void onAdEnd(com.vungle.ads.h baseAd) {
            kotlin.jvm.internal.r.g(baseAd, "baseAd");
            com.vungle.ads.g adListener = e0.this.getAdListener();
            if (adListener != null) {
                adListener.onAdEnd(baseAd);
            }
        }

        @Override // com.vungle.ads.g, com.vungle.ads.i
        public void onAdFailedToLoad(com.vungle.ads.h baseAd, VungleError adError) {
            kotlin.jvm.internal.r.g(baseAd, "baseAd");
            kotlin.jvm.internal.r.g(adError, "adError");
            com.vungle.ads.g adListener = e0.this.getAdListener();
            if (adListener != null) {
                adListener.onAdFailedToLoad(baseAd, adError);
            }
        }

        @Override // com.vungle.ads.g, com.vungle.ads.i
        public void onAdFailedToPlay(com.vungle.ads.h baseAd, VungleError adError) {
            kotlin.jvm.internal.r.g(baseAd, "baseAd");
            kotlin.jvm.internal.r.g(adError, "adError");
            com.vungle.ads.g adListener = e0.this.getAdListener();
            if (adListener != null) {
                adListener.onAdFailedToPlay(baseAd, adError);
            }
        }

        @Override // com.vungle.ads.g, com.vungle.ads.i
        public void onAdImpression(com.vungle.ads.h baseAd) {
            kotlin.jvm.internal.r.g(baseAd, "baseAd");
            com.vungle.ads.g adListener = e0.this.getAdListener();
            if (adListener != null) {
                adListener.onAdImpression(baseAd);
            }
        }

        @Override // com.vungle.ads.g, com.vungle.ads.i
        public void onAdLeftApplication(com.vungle.ads.h baseAd) {
            kotlin.jvm.internal.r.g(baseAd, "baseAd");
            com.vungle.ads.g adListener = e0.this.getAdListener();
            if (adListener != null) {
                adListener.onAdLeftApplication(baseAd);
            }
        }

        @Override // com.vungle.ads.g, com.vungle.ads.i
        public void onAdLoaded(com.vungle.ads.h baseAd) {
            kotlin.jvm.internal.r.g(baseAd, "baseAd");
            e0.this.onBannerAdLoaded(baseAd);
        }

        @Override // com.vungle.ads.g, com.vungle.ads.i
        public void onAdStart(com.vungle.ads.h baseAd) {
            kotlin.jvm.internal.r.g(baseAd, "baseAd");
            com.vungle.ads.g adListener = e0.this.getAdListener();
            if (adListener != null) {
                adListener.onAdStart(baseAd);
            }
        }
    }

    /* compiled from: VungleBannerView.kt */
    /* loaded from: classes2.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* compiled from: VungleBannerView.kt */
    /* loaded from: classes2.dex */
    static final class c extends kotlin.jvm.internal.s implements jk.a<xj.e0> {
        c() {
            super(0);
        }

        @Override // jk.a
        public /* bridge */ /* synthetic */ xj.e0 invoke() {
            invoke2();
            return xj.e0.f54843a;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2() {
            e0.this.finishAdInternal(true);
        }
    }

    /* compiled from: VungleBannerView.kt */
    /* loaded from: classes2.dex */
    static final class d extends kotlin.jvm.internal.s implements jk.a<com.vungle.ads.internal.h> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // jk.a
        public final com.vungle.ads.internal.h invoke() {
            return new com.vungle.ads.internal.h(this.$context);
        }
    }

    /* compiled from: VungleBannerView.kt */
    /* loaded from: classes2.dex */
    public static final class e implements h.b {
        e() {
        }

        @Override // com.vungle.ads.internal.h.b
        public void onImpression(View view) {
            com.vungle.ads.internal.util.o.Companion.d(e0.TAG, "ImpressionTracker checked the banner view become visible.");
            e0.this.isOnImpressionCalled = true;
            e0.this.logViewVisibleOnPlay();
            e0.this.checkHardwareAcceleration();
            com.vungle.ads.internal.presenter.i iVar = e0.this.presenter;
            if (iVar != null) {
                iVar.start();
            }
        }

        @Override // com.vungle.ads.internal.h.b
        public void onViewInvisible(View view) {
            e0.this.logViewInvisibleOnPlay();
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes2.dex */
    public static final class f extends kotlin.jvm.internal.s implements jk.a<com.vungle.ads.internal.executor.a> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.vungle.ads.internal.executor.a] */
        @Override // jk.a
        public final com.vungle.ads.internal.executor.a invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.executor.a.class);
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes2.dex */
    public static final class g extends kotlin.jvm.internal.s implements jk.a<d.b> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.omsdk.d$b, java.lang.Object] */
        @Override // jk.a
        public final d.b invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(d.b.class);
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes2.dex */
    public static final class h extends kotlin.jvm.internal.s implements jk.a<com.vungle.ads.internal.platform.d> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.vungle.ads.internal.platform.d] */
        @Override // jk.a
        public final com.vungle.ads.internal.platform.d invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.platform.d.class);
        }
    }

    /* compiled from: VungleBannerView.kt */
    /* loaded from: classes2.dex */
    public static final class i implements b.a {
        i() {
        }

        @Override // com.vungle.ads.internal.ui.view.b.a
        public void close() {
            e0.this.finishAdInternal(false);
        }
    }

    /* compiled from: VungleBannerView.kt */
    /* loaded from: classes2.dex */
    public static final class j implements b.d {
        j() {
        }

        @Override // com.vungle.ads.internal.ui.view.b.d
        public boolean onTouch(MotionEvent motionEvent) {
            com.vungle.ads.internal.presenter.i iVar = e0.this.presenter;
            if (iVar != null) {
                iVar.onViewTouched(motionEvent);
                return false;
            }
            return false;
        }
    }

    /* compiled from: VungleBannerView.kt */
    /* loaded from: classes2.dex */
    public static final class k extends com.vungle.ads.internal.presenter.a {
        k(com.vungle.ads.internal.presenter.c cVar, com.vungle.ads.internal.model.i iVar) {
            super(cVar, iVar);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(Context context, String placementId, c0 adSize) {
        super(context);
        xj.j a10;
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(placementId, "placementId");
        kotlin.jvm.internal.r.g(adSize, "adSize");
        this.placementId = placementId;
        this.adSize = adSize;
        this.ringerModeReceiver = new com.vungle.ads.internal.util.r();
        com.vungle.ads.internal.a aVar = new com.vungle.ads.internal.a(context, placementId, adSize, new com.vungle.ads.b());
        this.adViewImpl = aVar;
        this.destroyed = new AtomicBoolean(false);
        this.presenterStarted = new AtomicBoolean(false);
        this.isAdDownloaded = new AtomicBoolean(false);
        this.isAdAttachedToWindow = new AtomicBoolean(false);
        this.isInvisibleLogged = new AtomicBoolean(false);
        a10 = xj.l.a(new d(context));
        this.impressionTracker$delegate = a10;
        aVar.setAdListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkHardwareAcceleration() {
        o.a aVar = com.vungle.ads.internal.util.o.Companion;
        aVar.w(TAG, "hardwareAccelerated = " + isHardwareAccelerated());
        if (!isHardwareAccelerated()) {
            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, Sdk$SDKMetric.SDKMetricType.HARDWARE_ACCELERATE_DISABLED, 0L, this.adViewImpl.getLogEntry$vungle_ads_release(), null, 10, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishAdInternal(boolean z10) {
        int i10;
        if (this.destroyed.get()) {
            return;
        }
        this.destroyed.set(true);
        if (z10) {
            i10 = 4;
        } else {
            i10 = 0;
        }
        int i11 = i10 | 2;
        com.vungle.ads.internal.presenter.i iVar = this.presenter;
        if (iVar != null) {
            iVar.stop();
        }
        com.vungle.ads.internal.presenter.i iVar2 = this.presenter;
        if (iVar2 != null) {
            iVar2.detach(i11);
        }
        getImpressionTracker().destroy();
        try {
            ViewParent parent = getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                ((ViewGroup) parent).removeView(this);
            }
            removeAllViews();
        } catch (Exception e10) {
            o.a aVar = com.vungle.ads.internal.util.o.Companion;
            aVar.d(TAG, "Removing webView error: " + e10);
        }
    }

    private final com.vungle.ads.internal.h getImpressionTracker() {
        return (com.vungle.ads.internal.h) this.impressionTracker$delegate.getValue();
    }

    public static /* synthetic */ void load$default(e0 e0Var, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        e0Var.load(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logViewInvisibleOnPlay() {
        if (!this.isInvisibleLogged.getAndSet(true)) {
            o.a aVar = com.vungle.ads.internal.util.o.Companion;
            aVar.d(TAG, "ImpressionTracker checked the banner view invisible on play. " + hashCode());
            AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(new a0(Sdk$SDKMetric.SDKMetricType.AD_VISIBILITY), this.adViewImpl.getLogEntry$vungle_ads_release(), "1");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logViewVisibleOnPlay() {
        String str;
        if (this.isInvisibleLogged.get()) {
            str = com.vungle.ads.internal.e.AD_VISIBILITY_VISIBLE_LATER;
        } else {
            str = "2";
        }
        AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(new a0(Sdk$SDKMetric.SDKMetricType.AD_VISIBILITY), this.adViewImpl.getLogEntry$vungle_ads_release(), str);
        o.a aVar = com.vungle.ads.internal.util.o.Companion;
        aVar.d(TAG, "Log metric AD_VISIBILITY: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onBannerAdLoaded(com.vungle.ads.h hVar) {
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        AnalyticsClient.logMetric$vungle_ads_release$default(analyticsClient, new a0(Sdk$SDKMetric.SDKMetricType.PLAY_AD_API), this.adViewImpl.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
        this.adViewImpl.getAdInternal$vungle_ads_release().getShowToValidationMetric$vungle_ads_release().markStart();
        VungleError canPlayAd = this.adViewImpl.getAdInternal$vungle_ads_release().canPlayAd(true);
        if (canPlayAd != null) {
            if (this.adViewImpl.getAdInternal$vungle_ads_release().isErrorTerminal$vungle_ads_release(canPlayAd.getCode())) {
                this.adViewImpl.getAdInternal$vungle_ads_release().setAdState(AdInternal.AdState.ERROR);
            }
            com.vungle.ads.g gVar = this.adListener;
            if (gVar != null) {
                gVar.onAdFailedToPlay(hVar, canPlayAd);
                return;
            }
            return;
        }
        com.vungle.ads.internal.model.a advertisement = this.adViewImpl.getAdInternal$vungle_ads_release().getAdvertisement();
        com.vungle.ads.internal.model.i placement = this.adViewImpl.getAdInternal$vungle_ads_release().getPlacement();
        if (advertisement != null && placement != null) {
            this.adViewImpl.getAdInternal$vungle_ads_release().cancelDownload$vungle_ads_release();
            try {
                willPresentAdView(advertisement, placement, getAdViewSize());
                this.adViewImpl.getResponseToShowMetric$vungle_ads_release().markEnd();
                AnalyticsClient.logMetric$vungle_ads_release$default(analyticsClient, this.adViewImpl.getResponseToShowMetric$vungle_ads_release(), this.adViewImpl.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
                this.adViewImpl.getShowToCloseMetric$vungle_ads_release().markStart();
                this.adViewImpl.getShowToFailMetric$vungle_ads_release().markStart();
                this.isAdDownloaded.set(true);
                com.vungle.ads.g gVar2 = this.adListener;
                if (gVar2 != null) {
                    gVar2.onAdLoaded(hVar);
                }
                renderAd();
                return;
            } catch (InstantiationException unused) {
                return;
            }
        }
        com.vungle.ads.g gVar3 = this.adListener;
        if (gVar3 != null) {
            gVar3.onAdFailedToPlay(hVar, new AdNotLoadedCantPlay("Ad or Placement is null").setLogEntry$vungle_ads_release(this.adViewImpl.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
        }
    }

    private final void renderAd() {
        ViewParent viewParent;
        if (this.destroyed.get()) {
            com.vungle.ads.internal.util.o.Companion.w(TAG, "renderAd() - destroyed");
        } else if (!this.isAdDownloaded.get()) {
            com.vungle.ads.internal.util.o.Companion.d(TAG, "renderAd() - not ready: not downloaded.");
        } else if (!this.isAdAttachedToWindow.get()) {
            com.vungle.ads.internal.util.o.Companion.d(TAG, "renderAd() - not ready: not attached.");
            logViewInvisibleOnPlay();
        } else {
            if (!this.presenterStarted.getAndSet(true)) {
                this.adViewImpl.getAdInternal$vungle_ads_release().getShowToValidationMetric$vungle_ads_release().markEnd();
                AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, this.adViewImpl.getAdInternal$vungle_ads_release().getShowToValidationMetric$vungle_ads_release(), this.adViewImpl.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
                this.adViewImpl.getAdInternal$vungle_ads_release().getValidationToPresentMetric$vungle_ads_release().markStart();
                com.vungle.ads.internal.presenter.i iVar = this.presenter;
                if (iVar != null) {
                    iVar.prepare();
                }
                getImpressionTracker().addView(this, new e());
            }
            com.vungle.ads.internal.ui.view.b bVar = this.adWidget;
            if (bVar != null) {
                if (bVar != null) {
                    viewParent = bVar.getParent();
                } else {
                    viewParent = null;
                }
                if (!kotlin.jvm.internal.r.b(viewParent, this)) {
                    addView(this.adWidget, this.calculatedPixelWidth, this.calculatedPixelHeight);
                    com.vungle.ads.internal.ui.k kVar = this.imageView;
                    if (kVar != null) {
                        addView(kVar, this.calculatedPixelWidth, this.calculatedPixelHeight);
                        com.vungle.ads.internal.ui.k kVar2 = this.imageView;
                        if (kVar2 != null) {
                            kVar2.bringToFront();
                        }
                    }
                }
            }
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = this.calculatedPixelHeight;
                layoutParams.width = this.calculatedPixelWidth;
                requestLayout();
            }
        }
    }

    private final void setAdVisibility(boolean z10) {
        com.vungle.ads.internal.presenter.i iVar;
        if (this.isOnImpressionCalled && !this.destroyed.get() && (iVar = this.presenter) != null) {
            iVar.setAdVisibility(z10);
        }
    }

    private final void willPresentAdView(com.vungle.ads.internal.model.a aVar, com.vungle.ads.internal.model.i iVar, c0 c0Var) {
        xj.j b10;
        xj.j b11;
        xj.j b12;
        com.vungle.ads.internal.util.y yVar = com.vungle.ads.internal.util.y.INSTANCE;
        Context context = getContext();
        kotlin.jvm.internal.r.f(context, "context");
        this.calculatedPixelHeight = yVar.dpToPixels(context, c0Var.getHeight());
        Context context2 = getContext();
        kotlin.jvm.internal.r.f(context2, "context");
        this.calculatedPixelWidth = yVar.dpToPixels(context2, c0Var.getWidth());
        k kVar = new k(this.adViewImpl.getAdPlayCallback$vungle_ads_release(), this.adViewImpl.getAdInternal$vungle_ads_release().getPlacement());
        try {
            Context context3 = getContext();
            kotlin.jvm.internal.r.f(context3, "context");
            com.vungle.ads.internal.ui.view.b bVar = new com.vungle.ads.internal.ui.view.b(context3);
            this.adWidget = bVar;
            bVar.setCloseDelegate(new i());
            bVar.setOnViewTouchListener(new j());
            ServiceLocator.Companion companion = ServiceLocator.Companion;
            Context context4 = getContext();
            kotlin.jvm.internal.r.f(context4, "context");
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
            b10 = xj.l.b(lazyThreadSafetyMode, new f(context4));
            Context context5 = getContext();
            kotlin.jvm.internal.r.f(context5, "context");
            b11 = xj.l.b(lazyThreadSafetyMode, new g(context5));
            com.vungle.ads.internal.omsdk.d make = m17willPresentAdView$lambda2(b11).make(aVar.omEnabled());
            Context context6 = getContext();
            kotlin.jvm.internal.r.f(context6, "context");
            b12 = xj.l.b(lazyThreadSafetyMode, new h(context6));
            com.vungle.ads.internal.ui.j jVar = new com.vungle.ads.internal.ui.j(aVar, iVar, m16willPresentAdView$lambda1(b10).getOffloadExecutor(), null, m18willPresentAdView$lambda3(b12), 8, null);
            this.ringerModeReceiver.setWebClient(jVar);
            jVar.setWebViewObserver(make);
            com.vungle.ads.internal.presenter.i iVar2 = new com.vungle.ads.internal.presenter.i(bVar, aVar, iVar, jVar, m16willPresentAdView$lambda1(b10).getJobExecutor(), make, this.adViewImpl.getAdInternal$vungle_ads_release().getBidPayload(), m18willPresentAdView$lambda3(b12));
            iVar2.setEventListener(kVar);
            this.presenter = iVar2;
            String watermark$vungle_ads_release = getAdConfig().getWatermark$vungle_ads_release();
            if (watermark$vungle_ads_release != null) {
                Context context7 = getContext();
                kotlin.jvm.internal.r.f(context7, "context");
                this.imageView = new com.vungle.ads.internal.ui.k(context7, watermark$vungle_ads_release);
            }
        } catch (InstantiationException e10) {
            kVar.onError(new AdCantPlayWithoutWebView().setLogEntry$vungle_ads_release(this.adViewImpl.getLogEntry$vungle_ads_release()).logError$vungle_ads_release(), this.placementId);
            throw e10;
        }
    }

    /* renamed from: willPresentAdView$lambda-1  reason: not valid java name */
    private static final com.vungle.ads.internal.executor.a m16willPresentAdView$lambda1(xj.j<? extends com.vungle.ads.internal.executor.a> jVar) {
        return jVar.getValue();
    }

    /* renamed from: willPresentAdView$lambda-2  reason: not valid java name */
    private static final d.b m17willPresentAdView$lambda2(xj.j<d.b> jVar) {
        return jVar.getValue();
    }

    /* renamed from: willPresentAdView$lambda-3  reason: not valid java name */
    private static final com.vungle.ads.internal.platform.d m18willPresentAdView$lambda3(xj.j<? extends com.vungle.ads.internal.platform.d> jVar) {
        return jVar.getValue();
    }

    public final void finishAd() {
        com.vungle.ads.internal.util.w.INSTANCE.runOnUiThread(new c());
    }

    public final com.vungle.ads.b getAdConfig() {
        return this.adViewImpl.getAdConfig();
    }

    public final com.vungle.ads.g getAdListener() {
        return this.adListener;
    }

    public final c0 getAdSize() {
        return this.adSize;
    }

    public final c0 getAdViewSize() {
        return this.adViewImpl.getAdViewSize();
    }

    public final String getCreativeId() {
        return this.adViewImpl.getCreativeId();
    }

    public final String getEventId() {
        return this.adViewImpl.getEventId();
    }

    public final String getPlacementId() {
        return this.placementId;
    }

    public final void load(String str) {
        this.adViewImpl.load(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        o.a aVar = com.vungle.ads.internal.util.o.Companion;
        aVar.d(TAG, "onAttachedToWindow(): " + hashCode());
        this.isAdAttachedToWindow.set(true);
        if (this.adViewImpl.getAdInternal$vungle_ads_release().getPlacement() != null) {
            try {
                if (!this.isReceiverRegistered) {
                    getContext().registerReceiver(this.ringerModeReceiver, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
                    this.isReceiverRegistered = true;
                    aVar.d(TAG, "registerReceiver(): " + this.ringerModeReceiver.hashCode());
                }
            } catch (Exception e10) {
                o.a aVar2 = com.vungle.ads.internal.util.o.Companion;
                aVar2.e(TAG, "registerReceiver error: " + e10.getLocalizedMessage());
            }
        }
        renderAd();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        o.a aVar = com.vungle.ads.internal.util.o.Companion;
        aVar.d(TAG, "onDetachedFromWindow(): " + hashCode());
        this.isAdAttachedToWindow.set(false);
        if (this.adViewImpl.getAdInternal$vungle_ads_release().getPlacement() != null) {
            try {
                if (this.isReceiverRegistered) {
                    getContext().unregisterReceiver(this.ringerModeReceiver);
                    this.isReceiverRegistered = false;
                }
            } catch (Exception e10) {
                o.a aVar2 = com.vungle.ads.internal.util.o.Companion;
                aVar2.e(TAG, "unregisterReceiver error: " + e10.getLocalizedMessage());
            }
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i10) {
        boolean z10;
        super.onWindowVisibilityChanged(i10);
        if (i10 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        setAdVisibility(z10);
    }

    public final void setAdListener(com.vungle.ads.g gVar) {
        this.adListener = gVar;
    }
}

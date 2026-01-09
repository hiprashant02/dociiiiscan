package com.vungle.ads.internal;

import android.content.Context;
import android.content.Intent;
import com.vungle.ads.AdExpiredError;
import com.vungle.ads.AdExpiredOnPlayError;
import com.vungle.ads.AdNotLoadedCantPlay;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.InvalidAdStateError;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.VungleError;
import com.vungle.ads.a0;
import com.vungle.ads.b0;
import com.vungle.ads.c0;
import com.vungle.ads.internal.downloader.Downloader;
import com.vungle.ads.internal.network.f;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.ui.b;
import com.vungle.ads.internal.util.a;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
import xj.e0;
/* compiled from: AdInternal.kt */
/* loaded from: classes5.dex */
public abstract class AdInternal implements com.vungle.ads.internal.load.a {
    private static final String TAG = "AdInternal";
    private static final boolean THROW_ON_ILLEGAL_TRANSITION = false;
    private com.vungle.ads.internal.load.a adLoaderCallback;
    private AdState adState;
    private com.vungle.ads.internal.model.a advertisement;
    private com.vungle.ads.internal.load.d baseAdLoader;
    private com.vungle.ads.internal.model.d bidPayload;
    private final Context context;
    private b0 loadMetric;
    private com.vungle.ads.internal.util.n logEntry;
    private com.vungle.ads.internal.model.i placement;
    private WeakReference<Context> playContext;
    private b0 requestMetric;
    private final b0 showToValidationMetric;
    private final xj.j signalManager$delegate;
    private final b0 validationToPresentMetric;
    private final xj.j vungleApiClient$delegate;
    public static final b Companion = new b(null);
    private static final kotlinx.serialization.json.a json = kotlinx.serialization.json.o.b(null, a.INSTANCE, 1, null);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: AdInternal.kt */
    /* loaded from: classes5.dex */
    public static final class AdState {
        public static final AdState NEW = new d("NEW", 0);
        public static final AdState LOADING = new c("LOADING", 1);
        public static final AdState READY = new f("READY", 2);
        public static final AdState PLAYING = new e("PLAYING", 3);
        public static final AdState FINISHED = new b("FINISHED", 4);
        public static final AdState ERROR = new a("ERROR", 5);
        private static final /* synthetic */ AdState[] $VALUES = $values();

        /* compiled from: AdInternal.kt */
        /* loaded from: classes5.dex */
        static final class a extends AdState {
            a(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.vungle.ads.internal.AdInternal.AdState
            public boolean canTransitionTo(AdState adState) {
                r.g(adState, "adState");
                if (adState == AdState.FINISHED) {
                    return true;
                }
                return false;
            }
        }

        /* compiled from: AdInternal.kt */
        /* loaded from: classes5.dex */
        static final class b extends AdState {
            b(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.vungle.ads.internal.AdInternal.AdState
            public boolean canTransitionTo(AdState adState) {
                r.g(adState, "adState");
                return false;
            }
        }

        /* compiled from: AdInternal.kt */
        /* loaded from: classes5.dex */
        static final class c extends AdState {
            c(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.vungle.ads.internal.AdInternal.AdState
            public boolean canTransitionTo(AdState adState) {
                r.g(adState, "adState");
                if (adState != AdState.READY && adState != AdState.ERROR) {
                    return false;
                }
                return true;
            }
        }

        /* compiled from: AdInternal.kt */
        /* loaded from: classes5.dex */
        static final class d extends AdState {
            d(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.vungle.ads.internal.AdInternal.AdState
            public boolean canTransitionTo(AdState adState) {
                r.g(adState, "adState");
                if (adState != AdState.LOADING && adState != AdState.READY && adState != AdState.ERROR) {
                    return false;
                }
                return true;
            }
        }

        /* compiled from: AdInternal.kt */
        /* loaded from: classes5.dex */
        static final class e extends AdState {
            e(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.vungle.ads.internal.AdInternal.AdState
            public boolean canTransitionTo(AdState adState) {
                r.g(adState, "adState");
                if (adState != AdState.FINISHED && adState != AdState.ERROR) {
                    return false;
                }
                return true;
            }
        }

        /* compiled from: AdInternal.kt */
        /* loaded from: classes5.dex */
        static final class f extends AdState {
            f(String str, int i10) {
                super(str, i10, null);
            }

            @Override // com.vungle.ads.internal.AdInternal.AdState
            public boolean canTransitionTo(AdState adState) {
                r.g(adState, "adState");
                if (adState != AdState.PLAYING && adState != AdState.FINISHED && adState != AdState.ERROR) {
                    return false;
                }
                return true;
            }
        }

        private static final /* synthetic */ AdState[] $values() {
            return new AdState[]{NEW, LOADING, READY, PLAYING, FINISHED, ERROR};
        }

        public /* synthetic */ AdState(String str, int i10, kotlin.jvm.internal.j jVar) {
            this(str, i10);
        }

        public static AdState valueOf(String str) {
            return (AdState) Enum.valueOf(AdState.class, str);
        }

        public static AdState[] values() {
            return (AdState[]) $VALUES.clone();
        }

        public abstract boolean canTransitionTo(AdState adState);

        public final boolean isTerminalState() {
            List m10;
            m10 = yj.r.m(FINISHED, ERROR);
            return m10.contains(this);
        }

        public final AdState transitionTo(AdState adState) {
            r.g(adState, "adState");
            if (this != adState && !canTransitionTo(adState)) {
                String str = "Cannot transition from " + name() + " to " + adState.name();
                if (!AdInternal.THROW_ON_ILLEGAL_TRANSITION) {
                    com.vungle.ads.internal.util.o.Companion.e(AdInternal.TAG, "Illegal state transition", new IllegalStateException(str));
                } else {
                    throw new IllegalStateException(str);
                }
            }
            return adState;
        }

        private AdState(String str, int i10) {
        }
    }

    /* compiled from: AdInternal.kt */
    /* loaded from: classes5.dex */
    static final class a extends s implements jk.l<kotlinx.serialization.json.d, e0> {
        public static final a INSTANCE = new a();

        a() {
            super(1);
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ e0 invoke(kotlinx.serialization.json.d dVar) {
            invoke2(dVar);
            return e0.f54843a;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2(kotlinx.serialization.json.d Json) {
            r.g(Json, "$this$Json");
            Json.f(true);
            Json.d(true);
            Json.e(false);
        }
    }

    /* compiled from: AdInternal.kt */
    /* loaded from: classes5.dex */
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdState.values().length];
            iArr[AdState.NEW.ordinal()] = 1;
            iArr[AdState.LOADING.ordinal()] = 2;
            iArr[AdState.READY.ordinal()] = 3;
            iArr[AdState.PLAYING.ordinal()] = 4;
            iArr[AdState.FINISHED.ordinal()] = 5;
            iArr[AdState.ERROR.ordinal()] = 6;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class d extends s implements jk.a<com.vungle.ads.internal.task.f> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.task.f, java.lang.Object] */
        @Override // jk.a
        public final com.vungle.ads.internal.task.f invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.task.f.class);
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class e extends s implements jk.a<com.vungle.ads.internal.omsdk.c> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.vungle.ads.internal.omsdk.c] */
        @Override // jk.a
        public final com.vungle.ads.internal.omsdk.c invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.omsdk.c.class);
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class f extends s implements jk.a<com.vungle.ads.internal.executor.d> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.vungle.ads.internal.executor.d] */
        @Override // jk.a
        public final com.vungle.ads.internal.executor.d invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.executor.d.class);
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class g extends s implements jk.a<com.vungle.ads.internal.util.p> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.util.p, java.lang.Object] */
        @Override // jk.a
        public final com.vungle.ads.internal.util.p invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.util.p.class);
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class h extends s implements jk.a<Downloader> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.downloader.Downloader, java.lang.Object] */
        @Override // jk.a
        public final Downloader invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(Downloader.class);
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class i extends s implements jk.a<com.vungle.ads.internal.network.h> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.network.h, java.lang.Object] */
        @Override // jk.a
        public final com.vungle.ads.internal.network.h invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.network.h.class);
        }
    }

    /* compiled from: AdInternal.kt */
    /* loaded from: classes5.dex */
    public static final class j extends com.vungle.ads.internal.presenter.c {
        final /* synthetic */ AdInternal this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(com.vungle.ads.internal.presenter.b bVar, AdInternal adInternal) {
            super(bVar);
            this.this$0 = adInternal;
        }

        @Override // com.vungle.ads.internal.presenter.c, com.vungle.ads.internal.presenter.b
        public void onAdEnd(String str) {
            this.this$0.setAdState(AdState.FINISHED);
            super.onAdEnd(str);
        }

        @Override // com.vungle.ads.internal.presenter.c, com.vungle.ads.internal.presenter.b
        public void onAdStart(String str) {
            this.this$0.setAdState(AdState.PLAYING);
            this.this$0.getValidationToPresentMetric$vungle_ads_release().markEnd();
            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, this.this$0.getValidationToPresentMetric$vungle_ads_release(), this.this$0.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
            super.onAdStart(str);
        }

        @Override // com.vungle.ads.internal.presenter.c, com.vungle.ads.internal.presenter.b
        public void onFailure(VungleError error) {
            r.g(error, "error");
            this.this$0.setAdState(AdState.ERROR);
            super.onFailure(error);
        }
    }

    /* compiled from: AdInternal.kt */
    /* loaded from: classes5.dex */
    public static final class k extends com.vungle.ads.internal.presenter.a {
        k(com.vungle.ads.internal.presenter.b bVar, com.vungle.ads.internal.model.i iVar) {
            super(bVar, iVar);
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class l extends s implements jk.a<com.vungle.ads.internal.network.j> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Context context) {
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
    public static final class m extends s implements jk.a<com.vungle.ads.internal.signals.b> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.vungle.ads.internal.signals.b] */
        @Override // jk.a
        public final com.vungle.ads.internal.signals.b invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.signals.b.class);
        }
    }

    public AdInternal(Context context) {
        xj.j b10;
        xj.j b11;
        r.g(context, "context");
        this.context = context;
        this.adState = AdState.NEW;
        ServiceLocator.Companion companion = ServiceLocator.Companion;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        b10 = xj.l.b(lazyThreadSafetyMode, new l(context));
        this.vungleApiClient$delegate = b10;
        this.showToValidationMetric = new b0(Sdk$SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS);
        this.validationToPresentMetric = new b0(Sdk$SDKMetric.SDKMetricType.AD_VALIDATION_TO_PRESENT_DURATION_MS);
        b11 = xj.l.b(lazyThreadSafetyMode, new m(context));
        this.signalManager$delegate = b11;
    }

    /* renamed from: _set_adState_$lambda-1$lambda-0  reason: not valid java name */
    private static final com.vungle.ads.internal.task.f m19_set_adState_$lambda1$lambda0(xj.j<? extends com.vungle.ads.internal.task.f> jVar) {
        return jVar.getValue();
    }

    public static /* synthetic */ VungleError canPlayAd$default(AdInternal adInternal, boolean z10, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return adInternal.canPlayAd(z10);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: canPlayAd");
    }

    private final com.vungle.ads.internal.signals.b getSignalManager() {
        return (com.vungle.ads.internal.signals.b) this.signalManager$delegate.getValue();
    }

    private final com.vungle.ads.internal.network.j getVungleApiClient() {
        return (com.vungle.ads.internal.network.j) this.vungleApiClient$delegate.getValue();
    }

    /* renamed from: loadAd$lambda-2  reason: not valid java name */
    private static final com.vungle.ads.internal.omsdk.c m20loadAd$lambda2(xj.j<com.vungle.ads.internal.omsdk.c> jVar) {
        return jVar.getValue();
    }

    /* renamed from: loadAd$lambda-3  reason: not valid java name */
    private static final com.vungle.ads.internal.executor.d m21loadAd$lambda3(xj.j<com.vungle.ads.internal.executor.d> jVar) {
        return jVar.getValue();
    }

    /* renamed from: loadAd$lambda-4  reason: not valid java name */
    private static final com.vungle.ads.internal.util.p m22loadAd$lambda4(xj.j<com.vungle.ads.internal.util.p> jVar) {
        return jVar.getValue();
    }

    /* renamed from: loadAd$lambda-5  reason: not valid java name */
    private static final Downloader m23loadAd$lambda5(xj.j<? extends Downloader> jVar) {
        return jVar.getValue();
    }

    /* renamed from: onSuccess$lambda-10$lambda-8  reason: not valid java name */
    private static final com.vungle.ads.internal.network.h m24onSuccess$lambda10$lambda8(xj.j<com.vungle.ads.internal.network.h> jVar) {
        return jVar.getValue();
    }

    public void adLoadedAndUpdateConfigure$vungle_ads_release(com.vungle.ads.internal.model.a advertisement) {
        r.g(advertisement, "advertisement");
    }

    public final VungleError canPlayAd(boolean z10) {
        VungleError adExpiredError;
        com.vungle.ads.internal.model.a aVar = this.advertisement;
        if (aVar == null) {
            adExpiredError = new AdNotLoadedCantPlay("adv is null on onPlay=" + z10);
        } else {
            AdState adState = this.adState;
            if (adState == AdState.PLAYING) {
                adExpiredError = new InvalidAdStateError(Sdk$SDKError.Reason.AD_IS_PLAYING, "Current ad is playing");
            } else if (adState != AdState.READY) {
                adExpiredError = new InvalidAdStateError(Sdk$SDKError.Reason.AD_NOT_LOADED, this.adState + " is not READY");
            } else {
                boolean z11 = false;
                if (aVar != null && aVar.hasExpired()) {
                    z11 = true;
                }
                if (z11) {
                    if (z10) {
                        adExpiredError = new AdExpiredOnPlayError();
                    } else {
                        adExpiredError = new AdExpiredError("adv has expired on canPlayAd()");
                    }
                } else {
                    return null;
                }
            }
        }
        if (z10) {
            adExpiredError.setLogEntry$vungle_ads_release(this.logEntry).logErrorNoReturnValue$vungle_ads_release();
        }
        return adExpiredError;
    }

    public final void cancelDownload$vungle_ads_release() {
        com.vungle.ads.internal.load.d dVar = this.baseAdLoader;
        if (dVar != null) {
            dVar.cancel();
        }
    }

    public abstract c0 getAdSizeForAdRequest();

    public final AdState getAdState() {
        return this.adState;
    }

    public final com.vungle.ads.internal.model.a getAdvertisement() {
        return this.advertisement;
    }

    public final com.vungle.ads.internal.model.d getBidPayload() {
        return this.bidPayload;
    }

    public final Context getContext() {
        return this.context;
    }

    public final com.vungle.ads.internal.util.n getLogEntry$vungle_ads_release() {
        return this.logEntry;
    }

    public final com.vungle.ads.internal.model.i getPlacement() {
        return this.placement;
    }

    public final b0 getShowToValidationMetric$vungle_ads_release() {
        return this.showToValidationMetric;
    }

    public final b0 getValidationToPresentMetric$vungle_ads_release() {
        return this.validationToPresentMetric;
    }

    public final boolean isErrorTerminal$vungle_ads_release(int i10) {
        if (this.adState == AdState.READY && i10 == 304) {
            return true;
        }
        return false;
    }

    public abstract boolean isValidAdSize(c0 c0Var);

    public abstract boolean isValidAdTypeForPlacement(com.vungle.ads.internal.model.i iVar);

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0088, code lost:
        if (r2 == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009c, code lost:
        if (r2 == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009e, code lost:
        r29.onFailure(new com.vungle.ads.InvalidWaterfallPlacementError(r27).setLogEntry$vungle_ads_release(r26.logEntry).logError$vungle_ads_release());
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b0, code lost:
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void loadAd(java.lang.String r27, java.lang.String r28, com.vungle.ads.internal.load.a r29) {
        /*
            Method dump skipped, instructions count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.AdInternal.loadAd(java.lang.String, java.lang.String, com.vungle.ads.internal.load.a):void");
    }

    @Override // com.vungle.ads.internal.load.a
    public void onFailure(VungleError error) {
        r.g(error, "error");
        setAdState(AdState.ERROR);
        b0 b0Var = this.loadMetric;
        if (b0Var != null) {
            b0Var.setMetricType(Sdk$SDKMetric.SDKMetricType.AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS);
            b0Var.markEnd();
            AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(b0Var, this.logEntry, String.valueOf(error.getCode()));
        }
        com.vungle.ads.internal.load.a aVar = this.adLoaderCallback;
        if (aVar != null) {
            aVar.onFailure(error);
        }
    }

    @Override // com.vungle.ads.internal.load.a
    public void onSuccess(com.vungle.ads.internal.model.a advertisement) {
        xj.j b10;
        r.g(advertisement, "advertisement");
        this.advertisement = advertisement;
        setAdState(AdState.READY);
        adLoadedAndUpdateConfigure$vungle_ads_release(advertisement);
        com.vungle.ads.internal.load.a aVar = this.adLoaderCallback;
        if (aVar != null) {
            aVar.onSuccess(advertisement);
        }
        b0 b0Var = this.loadMetric;
        if (b0Var != null) {
            if (!advertisement.adLoadOptimizationEnabled()) {
                b0Var.setMetricType(Sdk$SDKMetric.SDKMetricType.AD_LOAD_TO_CALLBACK_DURATION_MS);
            }
            b0Var.markEnd();
            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, b0Var, this.logEntry, (String) null, 4, (Object) null);
        }
        b0 b0Var2 = this.requestMetric;
        if (b0Var2 != null) {
            if (!advertisement.adLoadOptimizationEnabled()) {
                b0Var2.setMetricType(Sdk$SDKMetric.SDKMetricType.AD_REQUEST_TO_CALLBACK_DURATION_MS);
            }
            b0Var2.markEnd();
            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, b0Var2, this.logEntry, (String) null, 4, (Object) null);
            ServiceLocator.Companion companion = ServiceLocator.Companion;
            b10 = xj.l.b(LazyThreadSafetyMode.SYNCHRONIZED, new i(this.context));
            List<String> tpatUrls$default = com.vungle.ads.internal.model.a.getTpatUrls$default(advertisement, com.vungle.ads.internal.e.AD_LOAD_DURATION, String.valueOf(b0Var2.getValue()), null, 4, null);
            if (tpatUrls$default != null) {
                for (String str : tpatUrls$default) {
                    com.vungle.ads.internal.network.h.sendTpat$default(m24onSuccess$lambda10$lambda8(b10), new f.a(str).tpatKey(com.vungle.ads.internal.e.AD_LOAD_DURATION).withLogEntry(this.logEntry).build(), false, 2, null);
                }
            }
        }
    }

    public final void play(Context context, com.vungle.ads.internal.presenter.b adPlayCallback) {
        WeakReference<Context> weakReference;
        r.g(adPlayCallback, "adPlayCallback");
        this.showToValidationMetric.markStart();
        if (context != null) {
            weakReference = new WeakReference<>(context);
        } else {
            weakReference = null;
        }
        this.playContext = weakReference;
        VungleError canPlayAd = canPlayAd(true);
        if (canPlayAd != null) {
            adPlayCallback.onFailure(canPlayAd);
            if (isErrorTerminal$vungle_ads_release(canPlayAd.getCode())) {
                setAdState(AdState.ERROR);
                return;
            }
            return;
        }
        com.vungle.ads.internal.model.a aVar = this.advertisement;
        if (aVar == null) {
            return;
        }
        j jVar = new j(adPlayCallback, this);
        cancelDownload$vungle_ads_release();
        renderAd$vungle_ads_release(jVar, aVar);
    }

    public void renderAd$vungle_ads_release(com.vungle.ads.internal.presenter.b bVar, com.vungle.ads.internal.model.a advertisement) {
        Context context;
        r.g(advertisement, "advertisement");
        b.a aVar = com.vungle.ads.internal.ui.b.Companion;
        aVar.setEventListener$vungle_ads_release(new k(bVar, this.placement));
        aVar.setAdvertisement$vungle_ads_release(advertisement);
        aVar.setBidPayload$vungle_ads_release(this.bidPayload);
        WeakReference<Context> weakReference = this.playContext;
        if (weakReference == null || (context = weakReference.get()) == null) {
            context = this.context;
        }
        r.f(context, "playContext?.get() ?: context");
        com.vungle.ads.internal.model.i iVar = this.placement;
        if (iVar == null) {
            return;
        }
        Intent createIntent = aVar.createIntent(context, iVar.getReferenceId(), advertisement.eventId());
        a.C0494a c0494a = com.vungle.ads.internal.util.a.Companion;
        if (!c0494a.isForeground()) {
            com.vungle.ads.internal.util.o.Companion.d(TAG, "The ad activity is in background on play.");
            createIntent.putExtra(com.vungle.ads.internal.ui.b.AD_INVISIBLE_LOGGED_KEY, true);
            AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(new a0(Sdk$SDKMetric.SDKMetricType.AD_VISIBILITY), this.logEntry, "1");
        }
        this.showToValidationMetric.markEnd();
        AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, this.showToValidationMetric, this.logEntry, (String) null, 4, (Object) null);
        this.validationToPresentMetric.markStart();
        c0494a.startWhenForeground(context, null, createIntent, null);
    }

    public final void setAdState(AdState value) {
        com.vungle.ads.internal.model.a aVar;
        String eventId;
        xj.j b10;
        r.g(value, "value");
        if (value.isTerminalState() && (aVar = this.advertisement) != null && (eventId = aVar.eventId()) != null) {
            ServiceLocator.Companion companion = ServiceLocator.Companion;
            b10 = xj.l.b(LazyThreadSafetyMode.SYNCHRONIZED, new d(this.context));
            m19_set_adState_$lambda1$lambda0(b10).execute(com.vungle.ads.internal.task.a.Companion.makeJobInfo(eventId));
        }
        this.adState = this.adState.transitionTo(value);
    }

    public final void setAdvertisement(com.vungle.ads.internal.model.a aVar) {
        this.advertisement = aVar;
    }

    public final void setBidPayload(com.vungle.ads.internal.model.d dVar) {
        this.bidPayload = dVar;
    }

    public final void setLogEntry$vungle_ads_release(com.vungle.ads.internal.util.n nVar) {
        this.logEntry = nVar;
    }

    public final void setPlacement(com.vungle.ads.internal.model.i iVar) {
        this.placement = iVar;
    }

    /* compiled from: AdInternal.kt */
    /* loaded from: classes5.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
            this();
        }

        private static /* synthetic */ void getJson$annotations() {
        }
    }
}

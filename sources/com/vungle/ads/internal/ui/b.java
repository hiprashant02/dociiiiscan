package com.vungle.ads.internal.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.d3;
import androidx.core.view.g1;
import androidx.core.view.t3;
import androidx.core.view.w4;
import com.ironsource.b9;
import com.vungle.ads.AdCantPlayWithoutWebView;
import com.vungle.ads.AdNotLoadedCantPlay;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.ConcurrentPlaybackUnsupported;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.VungleError;
import com.vungle.ads.a0;
import com.vungle.ads.internal.model.l;
import com.vungle.ads.internal.omsdk.d;
import com.vungle.ads.internal.presenter.n;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.ui.view.b;
import com.vungle.ads.internal.util.a;
import com.vungle.ads.internal.util.o;
import com.vungle.ads.internal.util.r;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.s;
import okhttp3.internal.http2.Http2Connection;
/* compiled from: AdActivity.kt */
/* loaded from: classes5.dex */
public abstract class b extends Activity {
    public static final String AD_INVISIBLE_LOGGED_KEY = "ad_invisible_logged";
    public static final a Companion = new a(null);
    public static final String REQUEST_KEY_EVENT_ID_EXTRA = "request_eventId";
    public static final String REQUEST_KEY_EXTRA = "request";
    private static final String TAG = "AdActivity";
    private static com.vungle.ads.internal.model.a advertisement;
    private static com.vungle.ads.internal.model.d bidPayload;
    private static com.vungle.ads.internal.presenter.a eventListener;
    private static n presenterDelegate;
    private boolean isReceiverRegistered;
    private com.vungle.ads.internal.ui.view.b mraidAdWidget;
    private com.vungle.ads.internal.presenter.i mraidPresenter;
    private l unclosedAd;
    private String placementRefId = "";
    private final r ringerModeReceiver = new r();
    private final C0492b lifeCycleCallback = new C0492b();

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class c extends s implements jk.a<com.vungle.ads.internal.signals.b> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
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
    public static final class d extends s implements jk.a<com.vungle.ads.internal.executor.a> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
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
    /* loaded from: classes5.dex */
    public static final class e extends s implements jk.a<com.vungle.ads.internal.platform.d> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.vungle.ads.internal.platform.d] */
        @Override // jk.a
        public final com.vungle.ads.internal.platform.d invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.platform.d.class);
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes5.dex */
    public static final class f extends s implements jk.a<d.b> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.omsdk.d$b, java.lang.Object] */
        @Override // jk.a
        public final d.b invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(d.b.class);
        }
    }

    /* compiled from: AdActivity.kt */
    /* loaded from: classes5.dex */
    public static final class g implements b.a {
        final /* synthetic */ xj.j<com.vungle.ads.internal.signals.b> $signalManager$delegate;

        g(xj.j<com.vungle.ads.internal.signals.b> jVar) {
            this.$signalManager$delegate = jVar;
        }

        @Override // com.vungle.ads.internal.ui.view.b.a
        public void close() {
            Long l10;
            com.vungle.ads.internal.presenter.i mraidPresenter$vungle_ads_release = b.this.getMraidPresenter$vungle_ads_release();
            com.vungle.ads.internal.util.n nVar = null;
            if (mraidPresenter$vungle_ads_release != null) {
                l10 = mraidPresenter$vungle_ads_release.getViewStatus();
            } else {
                l10 = null;
            }
            if (l10 != null) {
                long longValue = l10.longValue();
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                Sdk$SDKMetric.SDKMetricType sDKMetricType = Sdk$SDKMetric.SDKMetricType.AD_CLOSED_BEFORE_IMPRESSION;
                com.vungle.ads.internal.model.a advertisement$vungle_ads_release = b.Companion.getAdvertisement$vungle_ads_release();
                if (advertisement$vungle_ads_release != null) {
                    nVar = advertisement$vungle_ads_release.getLogEntry$vungle_ads_release();
                }
                AnalyticsClient.logMetric$vungle_ads_release$default(analyticsClient, sDKMetricType, longValue, nVar, null, 8, null);
            }
            l lVar = b.this.unclosedAd;
            if (lVar != null) {
                b.m89onCreate$lambda0(this.$signalManager$delegate).removeUnclosedAd(lVar);
            }
            b.this.finish();
        }
    }

    /* compiled from: AdActivity.kt */
    /* loaded from: classes5.dex */
    public static final class h implements b.d {
        h() {
        }

        @Override // com.vungle.ads.internal.ui.view.b.d
        public boolean onTouch(MotionEvent motionEvent) {
            com.vungle.ads.internal.presenter.i mraidPresenter$vungle_ads_release = b.this.getMraidPresenter$vungle_ads_release();
            if (mraidPresenter$vungle_ads_release != null) {
                mraidPresenter$vungle_ads_release.onViewTouched(motionEvent);
                return false;
            }
            return false;
        }
    }

    /* compiled from: AdActivity.kt */
    /* loaded from: classes5.dex */
    public static final class i implements b.e {
        i() {
        }

        @Override // com.vungle.ads.internal.ui.view.b.e
        public void setOrientation(int i10) {
            b.this.setRequestedOrientation(i10);
        }
    }

    private final void hideSystemUi() {
        w4 a10 = d3.a(getWindow(), getWindow().getDecorView());
        kotlin.jvm.internal.r.f(a10, "getInsetsController(window, window.decorView)");
        a10.e(2);
        a10.a(t3.m.g());
    }

    private final void onConcurrentPlaybackError(String str) {
        com.vungle.ads.internal.util.n nVar;
        ConcurrentPlaybackUnsupported concurrentPlaybackUnsupported = new ConcurrentPlaybackUnsupported("Trying to show " + str + " but " + this.placementRefId + " is already showing");
        com.vungle.ads.internal.model.a aVar = advertisement;
        if (aVar != null) {
            nVar = aVar.getLogEntry$vungle_ads_release();
        } else {
            nVar = null;
        }
        VungleError logError$vungle_ads_release = concurrentPlaybackUnsupported.setLogEntry$vungle_ads_release(nVar).logError$vungle_ads_release();
        com.vungle.ads.internal.presenter.a aVar2 = eventListener;
        if (aVar2 != null) {
            aVar2.onError(logError$vungle_ads_release, str);
        }
        o.a aVar3 = o.Companion;
        aVar3.e(TAG, "onConcurrentPlaybackError: " + logError$vungle_ads_release.getLocalizedMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onCreate$lambda-0  reason: not valid java name */
    public static final com.vungle.ads.internal.signals.b m89onCreate$lambda0(xj.j<com.vungle.ads.internal.signals.b> jVar) {
        return jVar.getValue();
    }

    /* renamed from: onCreate$lambda-4  reason: not valid java name */
    private static final com.vungle.ads.internal.executor.a m90onCreate$lambda4(xj.j<? extends com.vungle.ads.internal.executor.a> jVar) {
        return jVar.getValue();
    }

    /* renamed from: onCreate$lambda-5  reason: not valid java name */
    private static final com.vungle.ads.internal.platform.d m91onCreate$lambda5(xj.j<? extends com.vungle.ads.internal.platform.d> jVar) {
        return jVar.getValue();
    }

    /* renamed from: onCreate$lambda-6  reason: not valid java name */
    private static final d.b m92onCreate$lambda6(xj.j<d.b> jVar) {
        return jVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onCreate$lambda-7  reason: not valid java name */
    public static final t3 m93onCreate$lambda7(View v10, t3 insets) {
        kotlin.jvm.internal.r.g(v10, "v");
        kotlin.jvm.internal.r.g(insets, "insets");
        androidx.core.graphics.c f10 = insets.f(t3.m.g() | t3.m.a());
        kotlin.jvm.internal.r.f(f10, "insets.getInsets(\n      …utout()\n                )");
        if (insets.p(t3.m.f())) {
            v10.setPadding(f10.f4631a, f10.f4632b, f10.f4633c, f10.f4634d);
        }
        return insets;
    }

    public boolean canRotate$vungle_ads_release() {
        return false;
    }

    public final com.vungle.ads.internal.ui.view.b getMraidAdWidget$vungle_ads_release() {
        return this.mraidAdWidget;
    }

    public final com.vungle.ads.internal.presenter.i getMraidPresenter$vungle_ads_release() {
        return this.mraidPresenter;
    }

    public final String getPlacementRefId$vungle_ads_release() {
        return this.placementRefId;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        com.vungle.ads.internal.presenter.i iVar = this.mraidPresenter;
        if (iVar != null) {
            iVar.handleExit();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.r.g(newConfig, "newConfig");
        try {
            super.onConfigurationChanged(newConfig);
            int i10 = newConfig.orientation;
            if (i10 == 2) {
                o.Companion.d(TAG, b9.h.C);
            } else if (i10 == 1) {
                o.Companion.d(TAG, b9.h.D);
            }
            com.vungle.ads.internal.presenter.i iVar = this.mraidPresenter;
            if (iVar != null) {
                iVar.onViewConfigurationChanged();
            }
        } catch (Exception e10) {
            o.a aVar = o.Companion;
            aVar.e(TAG, "onConfigurationChanged: " + e10.getLocalizedMessage());
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        String str;
        xj.j b10;
        xj.j b11;
        xj.j b12;
        xj.j b13;
        String watermark$vungle_ads_release;
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setFlags(Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE, Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE);
        a aVar = Companion;
        Intent intent = getIntent();
        kotlin.jvm.internal.r.f(intent, "intent");
        String placement = aVar.getPlacement(intent);
        if (placement == null) {
            placement = "";
        }
        this.placementRefId = placement;
        com.vungle.ads.internal.model.a aVar2 = advertisement;
        com.vungle.ads.internal.model.i placement2 = com.vungle.ads.internal.d.INSTANCE.getPlacement(placement);
        com.vungle.ads.internal.util.n nVar = null;
        l lVar = null;
        if (placement2 != null && aVar2 != null) {
            getWindow().getDecorView().setBackgroundColor(-16777216);
            try {
                com.vungle.ads.internal.ui.view.b bVar = new com.vungle.ads.internal.ui.view.b(this);
                if (getIntent().getBooleanExtra(AD_INVISIBLE_LOGGED_KEY, false)) {
                    str = com.vungle.ads.internal.e.AD_VISIBILITY_VISIBLE_LATER;
                } else {
                    str = "2";
                }
                AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(new a0(Sdk$SDKMetric.SDKMetricType.AD_VISIBILITY), aVar2.getLogEntry$vungle_ads_release(), str);
                o.a aVar3 = o.Companion;
                aVar3.d(TAG, "Log metric AD_VISIBILITY: " + str);
                ServiceLocator.Companion companion = ServiceLocator.Companion;
                LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
                b10 = xj.l.b(lazyThreadSafetyMode, new c(this));
                Intent intent2 = getIntent();
                kotlin.jvm.internal.r.f(intent2, "intent");
                String eventId = aVar.getEventId(intent2);
                if (eventId != null) {
                    lVar = new l(eventId, (String) null, 2, (kotlin.jvm.internal.j) null);
                }
                this.unclosedAd = lVar;
                if (lVar != null) {
                    m89onCreate$lambda0(b10).recordUnclosedAd(lVar);
                }
                bVar.setCloseDelegate(new g(b10));
                bVar.setOnViewTouchListener(new h());
                bVar.setOrientationDelegate(new i());
                b11 = xj.l.b(lazyThreadSafetyMode, new d(this));
                b12 = xj.l.b(lazyThreadSafetyMode, new e(this));
                j jVar = new j(aVar2, placement2, m90onCreate$lambda4(b11).getOffloadExecutor(), m89onCreate$lambda0(b10), m91onCreate$lambda5(b12));
                b13 = xj.l.b(lazyThreadSafetyMode, new f(this));
                com.vungle.ads.internal.omsdk.d make = m92onCreate$lambda6(b13).make(aVar2.omEnabled());
                com.vungle.ads.internal.executor.i jobExecutor = m90onCreate$lambda4(b11).getJobExecutor();
                jVar.setWebViewObserver(make);
                this.ringerModeReceiver.setWebClient(jVar);
                com.vungle.ads.internal.presenter.i iVar = new com.vungle.ads.internal.presenter.i(bVar, aVar2, placement2, jVar, jobExecutor, make, bidPayload, m91onCreate$lambda5(b12));
                iVar.setEventListener(eventListener);
                iVar.setPresenterDelegate$vungle_ads_release(presenterDelegate);
                iVar.prepare();
                setContentView(bVar, bVar.getLayoutParams());
                g1.D0(bVar, new com.vungle.ads.internal.ui.a());
                com.vungle.ads.b adConfig = aVar2.getAdConfig();
                if (adConfig != null && (watermark$vungle_ads_release = adConfig.getWatermark$vungle_ads_release()) != null) {
                    k kVar = new k(this, watermark$vungle_ads_release);
                    ((FrameLayout) getWindow().getDecorView().findViewById(16908290)).addView(kVar);
                    kVar.bringToFront();
                }
                this.mraidAdWidget = bVar;
                this.mraidPresenter = iVar;
                com.vungle.ads.internal.util.a.Companion.addLifecycleListener(this.lifeCycleCallback);
                return;
            } catch (InstantiationException unused) {
                com.vungle.ads.internal.presenter.a aVar4 = eventListener;
                if (aVar4 != null) {
                    aVar4.onError(new AdCantPlayWithoutWebView().setLogEntry$vungle_ads_release(aVar2.getLogEntry$vungle_ads_release()).logError$vungle_ads_release(), this.placementRefId);
                }
                finish();
                return;
            }
        }
        com.vungle.ads.internal.presenter.a aVar5 = eventListener;
        if (aVar5 != null) {
            AdNotLoadedCantPlay adNotLoadedCantPlay = new AdNotLoadedCantPlay("Can not play fullscreen ad. placement=" + placement2 + " adv=" + aVar2);
            if (aVar2 != null) {
                nVar = aVar2.getLogEntry$vungle_ads_release();
            }
            aVar5.onError(adNotLoadedCantPlay.setLogEntry$vungle_ads_release(nVar).logError$vungle_ads_release(), this.placementRefId);
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        com.vungle.ads.internal.presenter.i iVar = this.mraidPresenter;
        if (iVar != null) {
            iVar.detach(isChangingConfigurations() | 2);
        }
        com.vungle.ads.internal.util.a.Companion.removeLifecycleListener(this.lifeCycleCallback);
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        kotlin.jvm.internal.r.g(intent, "intent");
        super.onNewIntent(intent);
        a aVar = Companion;
        Intent intent2 = getIntent();
        kotlin.jvm.internal.r.f(intent2, "getIntent()");
        String placement = aVar.getPlacement(intent2);
        String placement2 = aVar.getPlacement(intent);
        Intent intent3 = getIntent();
        kotlin.jvm.internal.r.f(intent3, "getIntent()");
        String eventId = aVar.getEventId(intent3);
        String eventId2 = aVar.getEventId(intent);
        if ((placement != null && placement2 != null && !kotlin.jvm.internal.r.b(placement, placement2)) || (eventId != null && eventId2 != null && !kotlin.jvm.internal.r.b(eventId, eventId2))) {
            o.a aVar2 = o.Companion;
            aVar2.d(TAG, "Tried to play another placement " + placement2 + " while playing " + placement);
            onConcurrentPlaybackError(placement2);
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        try {
            if (this.isReceiverRegistered) {
                unregisterReceiver(this.ringerModeReceiver);
                this.isReceiverRegistered = false;
                o.a aVar = o.Companion;
                aVar.d(TAG, "unregisterReceiver(): " + this.ringerModeReceiver.hashCode());
            }
        } catch (Exception e10) {
            o.a aVar2 = o.Companion;
            aVar2.e(TAG, "unregisterReceiver error: " + e10.getLocalizedMessage());
        }
        com.vungle.ads.internal.presenter.i iVar = this.mraidPresenter;
        if (iVar != null) {
            iVar.stop();
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        hideSystemUi();
        try {
            if (!this.isReceiverRegistered) {
                registerReceiver(this.ringerModeReceiver, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
                this.isReceiverRegistered = true;
                o.a aVar = o.Companion;
                aVar.d(TAG, "registerReceiver(): " + this.ringerModeReceiver.hashCode());
            }
        } catch (Exception e10) {
            o.a aVar2 = o.Companion;
            aVar2.e(TAG, "registerReceiver error: " + e10.getLocalizedMessage());
        }
        com.vungle.ads.internal.presenter.i iVar = this.mraidPresenter;
        if (iVar != null) {
            iVar.start();
        }
    }

    public final void setMraidAdWidget$vungle_ads_release(com.vungle.ads.internal.ui.view.b bVar) {
        this.mraidAdWidget = bVar;
    }

    public final void setMraidPresenter$vungle_ads_release(com.vungle.ads.internal.presenter.i iVar) {
        this.mraidPresenter = iVar;
    }

    public final void setPlacementRefId$vungle_ads_release(String str) {
        kotlin.jvm.internal.r.g(str, "<set-?>");
        this.placementRefId = str;
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i10) {
        if (canRotate$vungle_ads_release()) {
            super.setRequestedOrientation(i10);
        }
    }

    /* compiled from: AdActivity.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getEventId(Intent intent) {
            try {
                Bundle extras = intent.getExtras();
                if (extras == null) {
                    return null;
                }
                return extras.getString(b.REQUEST_KEY_EVENT_ID_EXTRA);
            } catch (Exception unused) {
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getPlacement(Intent intent) {
            try {
                Bundle extras = intent.getExtras();
                if (extras == null) {
                    return null;
                }
                return extras.getString(b.REQUEST_KEY_EXTRA);
            } catch (Exception unused) {
                return null;
            }
        }

        public final Intent createIntent(Context context, String placement, String str) {
            kotlin.jvm.internal.r.g(placement, "placement");
            Intent intent = new Intent(context, VungleActivity.class);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            Bundle bundle = new Bundle();
            bundle.putString(b.REQUEST_KEY_EXTRA, placement);
            bundle.putString(b.REQUEST_KEY_EVENT_ID_EXTRA, str);
            intent.putExtras(bundle);
            return intent;
        }

        public final com.vungle.ads.internal.model.a getAdvertisement$vungle_ads_release() {
            return b.advertisement;
        }

        public final com.vungle.ads.internal.model.d getBidPayload$vungle_ads_release() {
            return b.bidPayload;
        }

        public final com.vungle.ads.internal.presenter.a getEventListener$vungle_ads_release() {
            return b.eventListener;
        }

        public final n getPresenterDelegate$vungle_ads_release() {
            return b.presenterDelegate;
        }

        public final void setAdvertisement$vungle_ads_release(com.vungle.ads.internal.model.a aVar) {
            b.advertisement = aVar;
        }

        public final void setBidPayload$vungle_ads_release(com.vungle.ads.internal.model.d dVar) {
            b.bidPayload = dVar;
        }

        public final void setEventListener$vungle_ads_release(com.vungle.ads.internal.presenter.a aVar) {
            b.eventListener = aVar;
        }

        public final void setPresenterDelegate$vungle_ads_release(n nVar) {
            b.presenterDelegate = nVar;
        }

        public static /* synthetic */ void getREQUEST_KEY_EVENT_ID_EXTRA$vungle_ads_release$annotations() {
        }

        public static /* synthetic */ void getREQUEST_KEY_EXTRA$vungle_ads_release$annotations() {
        }
    }

    /* compiled from: AdActivity.kt */
    /* renamed from: com.vungle.ads.internal.ui.b$b  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static final class C0492b extends a.b {
        C0492b() {
        }

        @Override // com.vungle.ads.internal.util.a.b
        public void onBackground() {
            Long l10;
            com.vungle.ads.internal.presenter.i mraidPresenter$vungle_ads_release = b.this.getMraidPresenter$vungle_ads_release();
            com.vungle.ads.internal.util.n nVar = null;
            if (mraidPresenter$vungle_ads_release != null) {
                l10 = mraidPresenter$vungle_ads_release.getViewStatus();
            } else {
                l10 = null;
            }
            o.Companion.d(b.TAG, "App is in background, status: " + l10);
            if (l10 != null) {
                long longValue = l10.longValue();
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                Sdk$SDKMetric.SDKMetricType sDKMetricType = Sdk$SDKMetric.SDKMetricType.AD_BACKGROUND_BEFORE_IMPRESSION;
                com.vungle.ads.internal.model.a advertisement$vungle_ads_release = b.Companion.getAdvertisement$vungle_ads_release();
                if (advertisement$vungle_ads_release != null) {
                    nVar = advertisement$vungle_ads_release.getLogEntry$vungle_ads_release();
                }
                AnalyticsClient.logMetric$vungle_ads_release$default(analyticsClient, sDKMetricType, longValue, nVar, null, 8, null);
            }
        }

        @Override // com.vungle.ads.internal.util.a.b
        public void onForeground() {
        }
    }

    public static /* synthetic */ void getMraidAdWidget$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getMraidPresenter$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getPlacementRefId$vungle_ads_release$annotations() {
    }
}

package com.vungle.ads;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.internal.AdInternal;
import com.vungle.ads.internal.h;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.util.o;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.LazyThreadSafetyMode;
/* compiled from: NativeAd.kt */
/* loaded from: classes2.dex */
public final class u extends com.vungle.ads.h {
    public static final int BOTTOM_LEFT = 2;
    public static final int BOTTOM_RIGHT = 3;
    public static final a Companion = new a(null);
    private static final String TAG = "NativeAd";
    public static final int TOP_LEFT = 0;
    public static final int TOP_RIGHT = 1;
    private com.vungle.ads.internal.ui.view.c adContentView;
    private ImageView adIconView;
    private int adOptionsPosition;
    private w adOptionsView;
    private final b adPlayCallback;
    private FrameLayout adRootView;
    private float aspectRatio;
    private Collection<? extends View> clickableViews;
    private final xj.j executors$delegate;
    private final xj.j imageLoader$delegate;
    private final xj.j impressionTracker$delegate;
    private final AtomicBoolean isInvisibleLogged;
    private Map<String, String> nativeAdAssetMap;
    private com.vungle.ads.internal.presenter.l presenter;

    /* compiled from: NativeAd.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* compiled from: NativeAd.kt */
    /* loaded from: classes2.dex */
    public static final class c extends kotlin.jvm.internal.s implements jk.p<Integer, Integer, xj.e0> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c() {
            super(2);
            u.this = r1;
        }

        @Override // jk.p
        public /* bridge */ /* synthetic */ xj.e0 invoke(Integer num, Integer num2) {
            invoke(num.intValue(), num2.intValue());
            return xj.e0.f54843a;
        }

        public final void invoke(int i10, int i11) {
            u.this.aspectRatio = i10 / i11;
        }
    }

    /* compiled from: NativeAd.kt */
    /* loaded from: classes2.dex */
    public static final class d extends kotlin.jvm.internal.s implements jk.l<Bitmap, xj.e0> {
        final /* synthetic */ ImageView $imageView;

        /* compiled from: NativeAd.kt */
        /* loaded from: classes2.dex */
        public static final class a extends kotlin.jvm.internal.s implements jk.a<xj.e0> {
            final /* synthetic */ ImageView $imageView;
            final /* synthetic */ Bitmap $it;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(ImageView imageView, Bitmap bitmap) {
                super(0);
                this.$imageView = imageView;
                this.$it = bitmap;
            }

            @Override // jk.a
            public /* bridge */ /* synthetic */ xj.e0 invoke() {
                invoke2();
                return xj.e0.f54843a;
            }

            /* renamed from: invoke */
            public final void invoke2() {
                this.$imageView.setImageBitmap(this.$it);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(ImageView imageView) {
            super(1);
            this.$imageView = imageView;
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ xj.e0 invoke(Bitmap bitmap) {
            invoke2(bitmap);
            return xj.e0.f54843a;
        }

        /* renamed from: invoke */
        public final void invoke2(Bitmap it2) {
            kotlin.jvm.internal.r.g(it2, "it");
            ImageView imageView = this.$imageView;
            if (imageView != null) {
                com.vungle.ads.internal.util.w.INSTANCE.runOnUiThread(new a(imageView, it2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NativeAd.kt */
    /* loaded from: classes2.dex */
    public static final class e extends kotlin.jvm.internal.s implements jk.a<com.vungle.ads.internal.util.k> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e() {
            super(0);
            u.this = r1;
        }

        @Override // jk.a
        public final com.vungle.ads.internal.util.k invoke() {
            com.vungle.ads.internal.util.k aVar = com.vungle.ads.internal.util.k.Companion.getInstance();
            aVar.init(u.this.getExecutors().getIoExecutor());
            return aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NativeAd.kt */
    /* loaded from: classes2.dex */
    public static final class f extends kotlin.jvm.internal.s implements jk.a<com.vungle.ads.internal.h> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Context context) {
            super(0);
            this.$context = context;
        }

        @Override // jk.a
        public final com.vungle.ads.internal.h invoke() {
            return new com.vungle.ads.internal.h(this.$context);
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes2.dex */
    public static final class g extends kotlin.jvm.internal.s implements jk.a<com.vungle.ads.internal.platform.d> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.vungle.ads.internal.platform.d] */
        @Override // jk.a
        public final com.vungle.ads.internal.platform.d invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.platform.d.class);
        }
    }

    /* compiled from: NativeAd.kt */
    /* loaded from: classes2.dex */
    public static final class h implements h.b {
        h() {
            u.this = r1;
        }

        @Override // com.vungle.ads.internal.h.b
        public void onImpression(View view) {
            com.vungle.ads.internal.util.o.Companion.d(u.TAG, "ImpressionTracker checked the native ad view become visible.");
            com.vungle.ads.internal.presenter.l lVar = u.this.presenter;
            if (lVar != null) {
                com.vungle.ads.internal.presenter.l.processCommand$default(lVar, "videoViewed", null, 2, null);
            }
            com.vungle.ads.internal.presenter.l lVar2 = u.this.presenter;
            if (lVar2 != null) {
                lVar2.processCommand("tpat", com.vungle.ads.internal.e.CHECKPOINT_0);
            }
            com.vungle.ads.internal.presenter.l lVar3 = u.this.presenter;
            if (lVar3 != null) {
                lVar3.onImpression();
            }
            u.this.logViewVisibleOnPlay();
        }

        @Override // com.vungle.ads.internal.h.b
        public void onViewInvisible(View view) {
            if (!u.this.isInvisibleLogged.getAndSet(true)) {
                com.vungle.ads.internal.util.o.Companion.d(u.TAG, "ImpressionTracker checked the native ad view invisible on play.");
                AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(new a0(Sdk$SDKMetric.SDKMetricType.AD_VISIBILITY), u.this.getLogEntry$vungle_ads_release(), "1");
            }
        }
    }

    /* compiled from: ServiceLocator.kt */
    /* loaded from: classes2.dex */
    public static final class i extends kotlin.jvm.internal.s implements jk.a<com.vungle.ads.internal.executor.a> {
        final /* synthetic */ Context $context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Context context) {
            super(0);
            this.$context = context;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.vungle.ads.internal.executor.a] */
        @Override // jk.a
        public final com.vungle.ads.internal.executor.a invoke() {
            return ServiceLocator.Companion.getInstance(this.$context).getService(com.vungle.ads.internal.executor.a.class);
        }
    }

    private u(Context context, String str, com.vungle.ads.b bVar) {
        super(context, str, bVar);
        xj.j a10;
        xj.j b10;
        xj.j a11;
        a10 = xj.l.a(new e());
        this.imageLoader$delegate = a10;
        ServiceLocator.Companion companion = ServiceLocator.Companion;
        b10 = xj.l.b(LazyThreadSafetyMode.SYNCHRONIZED, new i(context));
        this.executors$delegate = b10;
        a11 = xj.l.a(new f(context));
        this.impressionTracker$delegate = a11;
        this.isInvisibleLogged = new AtomicBoolean(false);
        this.adOptionsPosition = 1;
        this.adOptionsView = new w(context);
        this.adPlayCallback = new b();
    }

    private final void createMediaAspectRatio() {
        getImageLoader().getImageSize(getMainImagePath(), new c());
    }

    private final void displayImage(String str, ImageView imageView) {
        getImageLoader().displayImage(str, new d(imageView));
    }

    public final com.vungle.ads.internal.executor.a getExecutors() {
        return (com.vungle.ads.internal.executor.a) this.executors$delegate.getValue();
    }

    private final com.vungle.ads.internal.util.k getImageLoader() {
        return (com.vungle.ads.internal.util.k) this.imageLoader$delegate.getValue();
    }

    private final com.vungle.ads.internal.h getImpressionTracker() {
        return (com.vungle.ads.internal.h) this.impressionTracker$delegate.getValue();
    }

    private final String getMainImagePath() {
        String str;
        Map<String, String> map = this.nativeAdAssetMap;
        if (map == null || (str = map.get(com.vungle.ads.internal.j.TOKEN_MAIN_IMAGE)) == null) {
            return "";
        }
        return str;
    }

    public final void logViewVisibleOnPlay() {
        String str;
        if (this.isInvisibleLogged.get()) {
            str = com.vungle.ads.internal.e.AD_VISIBILITY_VISIBLE_LATER;
        } else {
            str = "2";
        }
        AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(new a0(Sdk$SDKMetric.SDKMetricType.AD_VISIBILITY), getLogEntry$vungle_ads_release(), str);
        o.a aVar = com.vungle.ads.internal.util.o.Companion;
        aVar.d(TAG, "Log metric AD_VISIBILITY: " + str);
    }

    /* renamed from: registerViewForInteraction$lambda-1 */
    private static final com.vungle.ads.internal.platform.d m104registerViewForInteraction$lambda1(xj.j<? extends com.vungle.ads.internal.platform.d> jVar) {
        return jVar.getValue();
    }

    /* renamed from: registerViewForInteraction$lambda-2 */
    public static final void m105registerViewForInteraction$lambda2(u this$0, View view) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        com.vungle.ads.internal.presenter.l lVar = this$0.presenter;
        if (lVar != null) {
            lVar.processCommand("openPrivacy", this$0.getPrivacyUrl$vungle_ads_release());
        }
    }

    /* renamed from: registerViewForInteraction$lambda-4$lambda-3 */
    public static final void m106registerViewForInteraction$lambda4$lambda3(u this$0, View view) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        com.vungle.ads.internal.presenter.l lVar = this$0.presenter;
        if (lVar != null) {
            lVar.processCommand(com.vungle.ads.internal.presenter.l.DOWNLOAD, this$0.getCtaUrl$vungle_ads_release());
        }
    }

    public final String getAdBodyText() {
        String str;
        Map<String, String> map = this.nativeAdAssetMap;
        if (map == null || (str = map.get(com.vungle.ads.internal.j.TOKEN_APP_DESCRIPTION)) == null) {
            return "";
        }
        return str;
    }

    public final String getAdCallToActionText() {
        String str;
        Map<String, String> map = this.nativeAdAssetMap;
        if (map == null || (str = map.get(com.vungle.ads.internal.j.TOKEN_CTA_BUTTON_TEXT)) == null) {
            return "";
        }
        return str;
    }

    public final int getAdOptionsPosition() {
        return this.adOptionsPosition;
    }

    public final String getAdSponsoredText() {
        String str;
        Map<String, String> map = this.nativeAdAssetMap;
        if (map == null || (str = map.get(com.vungle.ads.internal.j.TOKEN_SPONSORED_BY)) == null) {
            return "";
        }
        return str;
    }

    public final Double getAdStarRating() {
        Map<String, String> map = this.nativeAdAssetMap;
        String str = (map == null || (str = map.get(com.vungle.ads.internal.j.TOKEN_APP_RATING_VALUE)) == null) ? "" : "";
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Double.valueOf(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public final String getAdTitle() {
        String str;
        Map<String, String> map = this.nativeAdAssetMap;
        if (map == null || (str = map.get(com.vungle.ads.internal.j.TOKEN_APP_NAME)) == null) {
            return "";
        }
        return str;
    }

    public final String getAppIcon() {
        String str;
        Map<String, String> map = this.nativeAdAssetMap;
        if (map == null || (str = map.get(com.vungle.ads.internal.j.TOKEN_APP_ICON)) == null) {
            return "";
        }
        return str;
    }

    public final String getCtaUrl$vungle_ads_release() {
        String str;
        Map<String, String> map = this.nativeAdAssetMap;
        if (map == null || (str = map.get(com.vungle.ads.internal.j.TOKEN_CTA_BUTTON_URL)) == null) {
            return "";
        }
        return str;
    }

    public final float getMediaAspectRatio() {
        return this.aspectRatio;
    }

    public final String getPrivacyIconUrl$vungle_ads_release() {
        String str;
        Map<String, String> map = this.nativeAdAssetMap;
        if (map == null || (str = map.get(com.vungle.ads.internal.j.TOKEN_VUNGLE_PRIVACY_ICON_URL)) == null) {
            return "";
        }
        return str;
    }

    public final String getPrivacyUrl$vungle_ads_release() {
        String str;
        Map<String, String> map = this.nativeAdAssetMap;
        if (map == null || (str = map.get(com.vungle.ads.internal.j.TOKEN_VUNGLE_PRIVACY_URL)) == null) {
            return "";
        }
        return str;
    }

    public final boolean hasCallToAction() {
        if (getCtaUrl$vungle_ads_release().length() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.vungle.ads.h
    public void onAdLoaded$vungle_ads_release(com.vungle.ads.internal.model.a advertisement) {
        kotlin.jvm.internal.r.g(advertisement, "advertisement");
        super.onAdLoaded$vungle_ads_release(advertisement);
        this.nativeAdAssetMap = advertisement.getMRAIDArgsInMap();
        createMediaAspectRatio();
    }

    public final void performCTA() {
        com.vungle.ads.internal.presenter.l lVar = this.presenter;
        if (lVar != null) {
            lVar.processCommand(com.vungle.ads.internal.presenter.l.DOWNLOAD, getCtaUrl$vungle_ads_release());
        }
    }

    public final void registerViewForInteraction(FrameLayout rootView, com.vungle.ads.internal.ui.view.c mediaView, ImageView imageView, Collection<? extends View> collection) {
        xj.j b10;
        ImageView imageView2;
        List d10;
        kotlin.jvm.internal.r.g(rootView, "rootView");
        kotlin.jvm.internal.r.g(mediaView, "mediaView");
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        AnalyticsClient.logMetric$vungle_ads_release$default(analyticsClient, new a0(Sdk$SDKMetric.SDKMetricType.PLAY_AD_API), getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
        getResponseToShowMetric$vungle_ads_release().markEnd();
        AnalyticsClient.logMetric$vungle_ads_release$default(analyticsClient, getResponseToShowMetric$vungle_ads_release(), getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
        getAdInternal$vungle_ads_release().getShowToValidationMetric$vungle_ads_release().markStart();
        getShowToFailMetric$vungle_ads_release().markStart();
        getShowToCloseMetric$vungle_ads_release().markStart();
        VungleError canPlayAd = getAdInternal$vungle_ads_release().canPlayAd(true);
        if (canPlayAd != null) {
            if (getAdInternal$vungle_ads_release().isErrorTerminal$vungle_ads_release(canPlayAd.getCode())) {
                getAdInternal$vungle_ads_release().setAdState(AdInternal.AdState.ERROR);
                Map<String, String> map = this.nativeAdAssetMap;
                if (map != null) {
                    map.clear();
                }
            }
            com.vungle.ads.i adListener = getAdListener();
            if (adListener != null) {
                adListener.onAdFailedToPlay(this, canPlayAd);
                return;
            }
            return;
        }
        this.adRootView = rootView;
        this.adContentView = mediaView;
        this.adIconView = imageView;
        this.clickableViews = collection;
        ServiceLocator.Companion companion = ServiceLocator.Companion;
        b10 = xj.l.b(LazyThreadSafetyMode.SYNCHRONIZED, new g(getContext()));
        Context context = getContext();
        AdInternal adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        kotlin.jvm.internal.r.e(adInternal$vungle_ads_release, "null cannot be cast to non-null type com.vungle.ads.internal.presenter.NativePresenterDelegate");
        this.presenter = new com.vungle.ads.internal.presenter.l(context, (com.vungle.ads.internal.presenter.m) adInternal$vungle_ads_release, getAdInternal$vungle_ads_release().getAdvertisement(), m104registerViewForInteraction$lambda1(b10));
        Map<String, String> map2 = this.nativeAdAssetMap;
        String str = (map2 == null || (str = map2.get(com.vungle.ads.internal.j.TOKEN_OM_SDK_DATA)) == null) ? "" : "";
        com.vungle.ads.internal.presenter.l lVar = this.presenter;
        if (lVar != null) {
            lVar.initOMTracker(str);
        }
        com.vungle.ads.internal.presenter.l lVar2 = this.presenter;
        if (lVar2 != null) {
            lVar2.startTracking(rootView);
        }
        com.vungle.ads.internal.presenter.l lVar3 = this.presenter;
        if (lVar3 != null) {
            lVar3.setEventListener(new com.vungle.ads.internal.presenter.a(this.adPlayCallback, getAdInternal$vungle_ads_release().getPlacement()));
        }
        w wVar = this.adOptionsView;
        if (wVar != null) {
            wVar.setOnClickListener(new s(this));
        }
        if (collection == null) {
            d10 = yj.q.d(mediaView);
            collection = d10;
        }
        for (View view : collection) {
            view.setOnClickListener(new t(this));
        }
        w wVar2 = this.adOptionsView;
        if (wVar2 != null) {
            wVar2.renderTo(rootView, this.adOptionsPosition);
        }
        getImpressionTracker().addView(rootView, new h());
        displayImage(getMainImagePath(), mediaView.getMainImage$vungle_ads_release());
        displayImage(getAppIcon(), imageView);
        String privacyIconUrl$vungle_ads_release = getPrivacyIconUrl$vungle_ads_release();
        w wVar3 = this.adOptionsView;
        if (wVar3 != null) {
            imageView2 = wVar3.getPrivacyIcon$vungle_ads_release();
        } else {
            imageView2 = null;
        }
        displayImage(privacyIconUrl$vungle_ads_release, imageView2);
        String watermark$vungle_ads_release = getAdConfig().getWatermark$vungle_ads_release();
        if (watermark$vungle_ads_release != null) {
            Context context2 = rootView.getContext();
            kotlin.jvm.internal.r.f(context2, "rootView.context");
            com.vungle.ads.internal.ui.k kVar = new com.vungle.ads.internal.ui.k(context2, watermark$vungle_ads_release);
            rootView.addView(kVar);
            kVar.bringToFront();
        }
        getAdInternal$vungle_ads_release().getShowToValidationMetric$vungle_ads_release().markEnd();
        AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, getAdInternal$vungle_ads_release().getShowToValidationMetric$vungle_ads_release(), getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
        getAdInternal$vungle_ads_release().getValidationToPresentMetric$vungle_ads_release().markStart();
        com.vungle.ads.internal.presenter.l lVar4 = this.presenter;
        if (lVar4 != null) {
            lVar4.prepare();
        }
    }

    public final void setAdOptionsPosition(int i10) {
        this.adOptionsPosition = i10;
    }

    public final void unregisterView() {
        Drawable drawable;
        if (getAdInternal$vungle_ads_release().getAdState() == AdInternal.AdState.FINISHED) {
            return;
        }
        Collection<? extends View> collection = this.clickableViews;
        if (collection != null) {
            for (View view : collection) {
                view.setOnClickListener(null);
            }
        }
        this.clickableViews = null;
        Map<String, String> map = this.nativeAdAssetMap;
        if (map != null) {
            map.clear();
        }
        getImpressionTracker().destroy();
        com.vungle.ads.internal.ui.view.c cVar = this.adContentView;
        if (cVar != null) {
            cVar.destroy();
        }
        this.adContentView = null;
        w wVar = this.adOptionsView;
        if (wVar != null) {
            wVar.destroy();
        }
        this.adOptionsView = null;
        try {
            ImageView imageView = this.adIconView;
            if (imageView != null) {
                drawable = imageView.getDrawable();
            } else {
                drawable = null;
            }
            if (drawable instanceof BitmapDrawable) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
        } catch (Exception e10) {
            com.vungle.ads.internal.util.o.Companion.w(TAG, "error msg: " + e10.getLocalizedMessage());
        }
        ImageView imageView2 = this.adIconView;
        if (imageView2 != null) {
            imageView2.setImageDrawable(null);
        }
        this.adIconView = null;
        com.vungle.ads.internal.presenter.l lVar = this.presenter;
        if (lVar != null) {
            lVar.detach();
        }
    }

    @Override // com.vungle.ads.h
    public com.vungle.ads.internal.j constructAdInternal$vungle_ads_release(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        return new com.vungle.ads.internal.j(context);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u(Context context, String placementId) {
        this(context, placementId, new com.vungle.ads.b());
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(placementId, "placementId");
    }

    public static /* synthetic */ void getAdOptionsPosition$annotations() {
    }

    /* compiled from: NativeAd.kt */
    /* loaded from: classes2.dex */
    public static final class b implements com.vungle.ads.internal.presenter.b {

        /* compiled from: NativeAd.kt */
        /* loaded from: classes2.dex */
        static final class a extends kotlin.jvm.internal.s implements jk.a<xj.e0> {
            final /* synthetic */ u this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(u uVar) {
                super(0);
                this.this$0 = uVar;
            }

            @Override // jk.a
            public /* bridge */ /* synthetic */ xj.e0 invoke() {
                invoke2();
                return xj.e0.f54843a;
            }

            /* renamed from: invoke */
            public final void invoke2() {
                com.vungle.ads.i adListener = this.this$0.getAdListener();
                if (adListener != null) {
                    adListener.onAdClicked(this.this$0);
                }
            }
        }

        /* compiled from: NativeAd.kt */
        /* renamed from: com.vungle.ads.u$b$b */
        /* loaded from: classes2.dex */
        static final class C0496b extends kotlin.jvm.internal.s implements jk.a<xj.e0> {
            final /* synthetic */ u this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0496b(u uVar) {
                super(0);
                this.this$0 = uVar;
            }

            @Override // jk.a
            public /* bridge */ /* synthetic */ xj.e0 invoke() {
                invoke2();
                return xj.e0.f54843a;
            }

            /* renamed from: invoke */
            public final void invoke2() {
                com.vungle.ads.i adListener = this.this$0.getAdListener();
                if (adListener != null) {
                    adListener.onAdEnd(this.this$0);
                }
            }
        }

        /* compiled from: NativeAd.kt */
        /* loaded from: classes2.dex */
        static final class c extends kotlin.jvm.internal.s implements jk.a<xj.e0> {
            final /* synthetic */ u this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(u uVar) {
                super(0);
                this.this$0 = uVar;
            }

            @Override // jk.a
            public /* bridge */ /* synthetic */ xj.e0 invoke() {
                invoke2();
                return xj.e0.f54843a;
            }

            /* renamed from: invoke */
            public final void invoke2() {
                com.vungle.ads.i adListener = this.this$0.getAdListener();
                if (adListener != null) {
                    adListener.onAdImpression(this.this$0);
                }
            }
        }

        /* compiled from: NativeAd.kt */
        /* loaded from: classes2.dex */
        static final class d extends kotlin.jvm.internal.s implements jk.a<xj.e0> {
            final /* synthetic */ u this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(u uVar) {
                super(0);
                this.this$0 = uVar;
            }

            @Override // jk.a
            public /* bridge */ /* synthetic */ xj.e0 invoke() {
                invoke2();
                return xj.e0.f54843a;
            }

            /* renamed from: invoke */
            public final void invoke2() {
                com.vungle.ads.i adListener = this.this$0.getAdListener();
                if (adListener != null) {
                    adListener.onAdLeftApplication(this.this$0);
                }
            }
        }

        /* compiled from: NativeAd.kt */
        /* loaded from: classes2.dex */
        static final class e extends kotlin.jvm.internal.s implements jk.a<xj.e0> {
            final /* synthetic */ u this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            e(u uVar) {
                super(0);
                this.this$0 = uVar;
            }

            @Override // jk.a
            public /* bridge */ /* synthetic */ xj.e0 invoke() {
                invoke2();
                return xj.e0.f54843a;
            }

            /* renamed from: invoke */
            public final void invoke2() {
                com.vungle.ads.i adListener = this.this$0.getAdListener();
                if (adListener != null) {
                    adListener.onAdStart(this.this$0);
                }
            }
        }

        /* compiled from: NativeAd.kt */
        /* loaded from: classes2.dex */
        static final class f extends kotlin.jvm.internal.s implements jk.a<xj.e0> {
            final /* synthetic */ VungleError $error;
            final /* synthetic */ u this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            f(u uVar, VungleError vungleError) {
                super(0);
                this.this$0 = uVar;
                this.$error = vungleError;
            }

            @Override // jk.a
            public /* bridge */ /* synthetic */ xj.e0 invoke() {
                invoke2();
                return xj.e0.f54843a;
            }

            /* renamed from: invoke */
            public final void invoke2() {
                com.vungle.ads.i adListener = this.this$0.getAdListener();
                if (adListener != null) {
                    adListener.onAdFailedToPlay(this.this$0, this.$error);
                }
            }
        }

        b() {
            u.this = r1;
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdClick(String str) {
            com.vungle.ads.internal.util.w.INSTANCE.runOnUiThread(new a(u.this));
            u.this.getDisplayToClickMetric$vungle_ads_release().markEnd();
            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, u.this.getDisplayToClickMetric$vungle_ads_release(), u.this.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdEnd(String str) {
            u.this.getAdInternal$vungle_ads_release().setAdState(AdInternal.AdState.FINISHED);
            com.vungle.ads.internal.util.w.INSTANCE.runOnUiThread(new C0496b(u.this));
            u.this.getShowToCloseMetric$vungle_ads_release().markEnd();
            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, u.this.getShowToCloseMetric$vungle_ads_release(), u.this.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdImpression(String str) {
            com.vungle.ads.internal.util.w.INSTANCE.runOnUiThread(new c(u.this));
            u.this.getPresentToDisplayMetric$vungle_ads_release().markEnd();
            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, u.this.getPresentToDisplayMetric$vungle_ads_release(), u.this.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
            u.this.getDisplayToClickMetric$vungle_ads_release().markStart();
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdLeftApplication(String str) {
            com.vungle.ads.internal.util.w.INSTANCE.runOnUiThread(new d(u.this));
            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, u.this.getLeaveApplicationMetric$vungle_ads_release(), u.this.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdStart(String str) {
            u.this.getAdInternal$vungle_ads_release().setAdState(AdInternal.AdState.PLAYING);
            u.this.getSignalManager$vungle_ads_release().increaseSessionDepthCounter();
            u.this.getAdInternal$vungle_ads_release().getValidationToPresentMetric$vungle_ads_release().markEnd();
            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, u.this.getAdInternal$vungle_ads_release().getValidationToPresentMetric$vungle_ads_release(), u.this.getLogEntry$vungle_ads_release(), (String) null, 4, (Object) null);
            u.this.getPresentToDisplayMetric$vungle_ads_release().markStart();
            com.vungle.ads.internal.util.w.INSTANCE.runOnUiThread(new e(u.this));
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onFailure(VungleError error) {
            kotlin.jvm.internal.r.g(error, "error");
            u.this.getAdInternal$vungle_ads_release().setAdState(AdInternal.AdState.ERROR);
            com.vungle.ads.internal.util.w.INSTANCE.runOnUiThread(new f(u.this, error));
            u.this.getShowToFailMetric$vungle_ads_release().markEnd();
            AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(u.this.getShowToFailMetric$vungle_ads_release(), u.this.getLogEntry$vungle_ads_release(), String.valueOf(error.getCode()));
        }

        @Override // com.vungle.ads.internal.presenter.b
        public void onAdRewarded(String str) {
        }
    }
}

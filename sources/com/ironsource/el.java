package com.ironsource;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.sdk.mediation.R;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.LevelPlayAdSize;
import com.unity3d.mediation.banner.LevelPlayBannerAdViewListener;
import java.util.UUID;
/* loaded from: classes4.dex */
public final class el extends cl implements w5 {

    /* renamed from: d */
    private final UUID f24160d;

    /* renamed from: e */
    private final w6 f24161e;

    /* renamed from: f */
    private final gi f24162f;

    /* renamed from: g */
    private LevelPlayAdSize f24163g;

    /* renamed from: h */
    private LevelPlayBannerAdViewListener f24164h;

    /* renamed from: i */
    private String f24165i;

    /* renamed from: j */
    private v5 f24166j;

    /* renamed from: k */
    private Boolean f24167k;

    /* renamed from: l */
    private Placement f24168l;

    /* loaded from: classes4.dex */
    public static final class a extends ir {

        /* renamed from: a */
        final /* synthetic */ String f24169a;

        /* renamed from: b */
        final /* synthetic */ String f24170b;

        /* renamed from: c */
        final /* synthetic */ el f24171c;

        a(String str, String str2, el elVar) {
            this.f24169a = str;
            this.f24170b = str2;
            this.f24171c = elVar;
        }

        @Override // com.ironsource.ir
        public void a() {
            String str = this.f24169a;
            if (str != null) {
                this.f24171c.a(str);
            }
            String str2 = this.f24170b;
            if (str2 != null) {
                this.f24171c.f24163g = LevelPlayAdSize.Companion.createAdSize$mediationsdk_release(str2);
            }
        }

        @Override // com.ironsource.ir
        public void a(Throwable t10) {
            kotlin.jvm.internal.r.g(t10, "t");
            if (t10 instanceof IllegalArgumentException) {
                throw t10;
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public el(java.util.UUID r5, com.ironsource.w6 r6, android.util.AttributeSet r7) {
        /*
            r4 = this;
            java.lang.String r0 = "adId"
            kotlin.jvm.internal.r.g(r5, r0)
            java.lang.String r0 = "bannerContainer"
            kotlin.jvm.internal.r.g(r6, r0)
            com.ironsource.o1 r0 = new com.ironsource.o1
            com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.BANNER
            com.ironsource.e2$b r2 = com.ironsource.e2.b.MEDIATION
            r0.<init>(r1, r2)
            r4.<init>(r0)
            r4.f24160d = r5
            r4.f24161e = r6
            com.ironsource.nm$b r0 = com.ironsource.nm.f26352r
            com.ironsource.yf r0 = r0.d()
            com.ironsource.gi r0 = r0.o()
            r4.f24162f = r0
            com.unity3d.mediation.LevelPlayAdSize r0 = com.unity3d.mediation.LevelPlayAdSize.BANNER
            r4.f24163g = r0
            java.lang.String r0 = ""
            r4.f24165i = r0
            com.ironsource.o1 r0 = r4.a()
            com.ironsource.ac r0 = r0.e()
            com.ironsource.o r2 = new com.ironsource.o
            java.lang.String r3 = r4.b()
            r2.<init>(r1, r5, r3)
            r0.a(r2)
            if (r7 == 0) goto L50
            android.content.Context r5 = r6.getContext()
            java.lang.String r6 = "bannerContainer.context"
            kotlin.jvm.internal.r.f(r5, r6)
            r4.a(r5, r7)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.el.<init>(java.util.UUID, com.ironsource.w6, android.util.AttributeSet):void");
    }

    private final void a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.LevelPlayBannerAdView);
        kotlin.jvm.internal.r.f(obtainStyledAttributes, "context.obtainStyledAttr…le.LevelPlayBannerAdView)");
        a().d(new a(obtainStyledAttributes.getString(R.styleable.LevelPlayBannerAdView_adUnitId), obtainStyledAttributes.getString(R.styleable.LevelPlayBannerAdView_adSize), this));
        obtainStyledAttributes.recycle();
    }

    public static final void b(el this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.f24161e.removeAllViews();
        ViewParent parent = this$0.f24161e.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this$0.f24161e);
        }
    }

    public static final void c(el this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        if (this$0.c()) {
            IronLog.INTERNAL.warning(o1.a(this$0.a(), "Banner load already called", (String) null, 2, (Object) null));
            return;
        }
        this$0.a(true);
        if (this$0.d()) {
            v5 e10 = this$0.e();
            Boolean bool = this$0.f24167k;
            if (bool != null) {
                if (bool.booleanValue()) {
                    e10.q();
                } else {
                    e10.p();
                }
            }
            e10.l();
            this$0.f24166j = e10;
        }
    }

    public static final void d(el this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.a().e().f().b();
        v5 v5Var = this$0.f24166j;
        if (v5Var != null) {
            v5Var.p();
        }
    }

    private final v5 e() {
        Placement placement;
        this.f24168l = a().a(this.f24165i);
        Context context = this.f24161e.getContext();
        if (context instanceof Activity) {
            ContextProvider.getInstance().updateActivity((Activity) context);
        }
        UUID uuid = this.f24160d;
        String b10 = b();
        Placement placement2 = this.f24168l;
        Placement placement3 = null;
        if (placement2 == null) {
            kotlin.jvm.internal.r.x("bannerPlacement");
            placement = null;
        } else {
            placement = placement2;
        }
        j6 j6Var = new j6(uuid, b10, placement, this.f24163g, null, null, this.f24162f.a(), 48, null);
        a(j6Var);
        ISBannerSize a10 = a().a(j6Var.g());
        ac e10 = a().e();
        o1 a11 = a();
        Placement placement4 = this.f24168l;
        if (placement4 == null) {
            kotlin.jvm.internal.r.x("bannerPlacement");
        } else {
            placement3 = placement4;
        }
        e10.a(new y6(a11, a10, placement3.getPlacementName()));
        return new v5(this, a(), j6Var, this.f24161e);
    }

    public /* synthetic */ el(UUID uuid, w6 w6Var, AttributeSet attributeSet, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? mf.f26096a.a() : uuid, w6Var, attributeSet);
    }

    public static final void a(el this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        if (!this$0.c()) {
            IronLog.INTERNAL.warning(o1.a(this$0.a(), "Banner not loaded", (String) null, 2, (Object) null));
        } else if (this$0.f24166j == null) {
            IronLog.INTERNAL.warning(o1.a(this$0.a(), "Banner already destroyed", (String) null, 2, (Object) null));
        } else {
            wl.a(this$0.a(), new px(this$0), 0L, 2, (Object) null);
            v5 v5Var = this$0.f24166j;
            if (v5Var != null) {
                v5Var.k();
            }
            this$0.f24166j = null;
            this$0.f24167k = null;
            this$0.f24164h = null;
        }
    }

    public static final void b(el this$0, LevelPlayAdSize adSize) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(adSize, "$adSize");
        if (this$0.c()) {
            return;
        }
        this$0.f24163g = adSize;
    }

    public static final void e(el this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.a().e().f().c();
        v5 v5Var = this$0.f24166j;
        if (v5Var != null) {
            v5Var.q();
        }
    }

    @Override // com.ironsource.w5
    public void c(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        b(new ux(adInfo, this));
    }

    @Override // com.ironsource.w5
    public void d(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        b(new kx(adInfo, this));
    }

    public final void f() {
        IronLog.API.info("LevelPlayBannerAdView.destroyBanner()");
        a(new wx(this));
    }

    public final UUID g() {
        return this.f24160d;
    }

    public final LevelPlayAdSize h() {
        return this.f24163g;
    }

    public final LevelPlayBannerAdViewListener i() {
        return this.f24164h;
    }

    public final String j() {
        return this.f24165i;
    }

    public final void k() {
        IronLog.API.info("LevelPlayBannerAdView.loadAd()");
        a(new rx(this));
    }

    public final void l() {
        xj.e0 e0Var;
        IronLog.API.info("LevelPlayBannerAdView.pauseAutoRefresh()");
        if (this.f24166j != null) {
            a(new mx(this));
            e0Var = xj.e0.f54843a;
        } else {
            e0Var = null;
        }
        if (e0Var == null) {
            this.f24167k = Boolean.FALSE;
        }
    }

    public final void m() {
        xj.e0 e0Var;
        IronLog.API.info("LevelPlayBannerAdView.resumeAutoRefresh()");
        if (this.f24166j != null) {
            a(new tx(this));
            e0Var = xj.e0.f54843a;
        } else {
            e0Var = null;
        }
        if (e0Var == null) {
            this.f24167k = Boolean.TRUE;
        }
    }

    public static final void b(LevelPlayAdInfo adInfo, el this$0) {
        kotlin.jvm.internal.r.g(adInfo, "$adInfo");
        kotlin.jvm.internal.r.g(this$0, "this$0");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("LevelPlayBannerAdViewListener.onBannerAdDisplayed() adInfo: " + adInfo);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this$0.f24164h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdDisplayed(adInfo);
        }
    }

    public static final void c(LevelPlayAdInfo adInfo, el this$0) {
        kotlin.jvm.internal.r.g(adInfo, "$adInfo");
        kotlin.jvm.internal.r.g(this$0, "this$0");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("LevelPlayBannerAdViewListener.onBannerAdLeftApplication() adInfo: " + adInfo);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this$0.f24164h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdLeftApplication(adInfo);
        }
    }

    public static final void d(LevelPlayAdInfo adInfo, el this$0) {
        kotlin.jvm.internal.r.g(adInfo, "$adInfo");
        kotlin.jvm.internal.r.g(this$0, "this$0");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("LevelPlayBannerAdViewListener.onBannerAdScreenDismissed() adInfo: " + adInfo);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this$0.f24164h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdCollapsed(adInfo);
        }
    }

    @Override // com.ironsource.w5
    public void e(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        b(new lx(adInfo, this));
    }

    @Override // com.ironsource.w5
    public void g(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        b(new jx(adInfo, this));
    }

    public static final void a(el this$0, LevelPlayBannerAdViewListener levelPlayBannerAdViewListener) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.f24164h = levelPlayBannerAdViewListener;
    }

    public static final void e(LevelPlayAdInfo adInfo, el this$0) {
        kotlin.jvm.internal.r.g(adInfo, "$adInfo");
        kotlin.jvm.internal.r.g(this$0, "this$0");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("LevelPlayBannerAdViewListener.onBannerAdScreenPresented() adInfo: " + adInfo);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this$0.f24164h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdExpanded(adInfo);
        }
    }

    public final void b(String placementName) {
        kotlin.jvm.internal.r.g(placementName, "placementName");
        IronLog ironLog = IronLog.API;
        ironLog.info("LevelPlayBannerAdView.setPlacementName() placementName: " + placementName);
        a(new nx(this, placementName));
    }

    @Override // com.ironsource.cl
    public boolean d() {
        LevelPlayAdError levelPlayAdError;
        if (b().length() == 0) {
            String uuid = this.f24160d.toString();
            kotlin.jvm.internal.r.f(uuid, "adId.toString()");
            levelPlayAdError = new LevelPlayAdError(uuid, b(), LevelPlayAdError.ERROR_CODE_NO_AD_UNIT_ID_SPECIFIED, "Ad unit ID should be specified");
        } else if (a().g()) {
            fl a10 = nm.f26352r.d().t().a();
            if (a10 != null && a10.a(b(), LevelPlay.AdFormat.BANNER)) {
                return true;
            }
            LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this.f24164h;
            if (levelPlayBannerAdViewListener != null) {
                String uuid2 = this.f24160d.toString();
                kotlin.jvm.internal.r.f(uuid2, "adId.toString()");
                levelPlayBannerAdViewListener.onAdLoadFailed(new LevelPlayAdError(uuid2, b(), LevelPlayAdError.ERROR_CODE_INVALID_AD_UNIT_ID, "Invalid ad unit id"));
            }
            return false;
        } else {
            String uuid3 = this.f24160d.toString();
            kotlin.jvm.internal.r.f(uuid3, "adId.toString()");
            levelPlayAdError = new LevelPlayAdError(uuid3, b(), LevelPlayAdError.ERROR_CODE_LOAD_BEFORE_INIT_SUCCESS_CALLBACK, "load must be called after init success callback");
        }
        a(levelPlayAdError);
        return false;
    }

    public static final void a(el this$0, String placementName) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(placementName, "$placementName");
        if (this$0.c()) {
            return;
        }
        this$0.f24165i = placementName;
    }

    @Override // com.ironsource.w5
    public void a(LevelPlayAdError levelPlayAdError) {
        if (levelPlayAdError != null) {
            b(new yx(levelPlayAdError, this));
        }
    }

    public static final void a(LevelPlayAdError it2, el this$0) {
        kotlin.jvm.internal.r.g(it2, "$it");
        kotlin.jvm.internal.r.g(this$0, "this$0");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("LevelPlayBannerAdViewListener.onBannerAdLoadFailed() error: " + it2);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this$0.f24164h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdLoadFailed(it2);
        }
    }

    @Override // com.ironsource.w5
    public void a(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        b(new sx(adInfo, this));
    }

    public static final void a(LevelPlayAdInfo adInfo, el this$0) {
        kotlin.jvm.internal.r.g(adInfo, "$adInfo");
        kotlin.jvm.internal.r.g(this$0, "this$0");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("LevelPlayBannerAdViewListener.onBannerAdClicked() adInfo: " + adInfo);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this$0.f24164h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdClicked(adInfo);
        }
    }

    @Override // com.ironsource.w5
    public void a(LevelPlayAdInfo adInfo, LevelPlayAdError levelPlayAdError) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        if (levelPlayAdError != null) {
            b(new vx(adInfo, levelPlayAdError, this));
        }
    }

    public static final void a(LevelPlayAdInfo adInfo, LevelPlayAdError it2, el this$0) {
        kotlin.jvm.internal.r.g(adInfo, "$adInfo");
        kotlin.jvm.internal.r.g(it2, "$it");
        kotlin.jvm.internal.r.g(this$0, "this$0");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("LevelPlayBannerAdViewListener.onBannerAdDisplayFailed() adInfo " + adInfo + " error: " + it2);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this$0.f24164h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdDisplayFailed(adInfo, it2);
        }
    }

    @Override // com.ironsource.w5
    public void a(LevelPlayAdInfo adInfo, boolean z10) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        b(new xx(z10, adInfo, this));
    }

    public final void a(LevelPlayAdSize adSize) {
        kotlin.jvm.internal.r.g(adSize, "adSize");
        IronLog ironLog = IronLog.API;
        ironLog.info("LevelPlayBannerAdView.setBannerAdSize() adSize: " + adSize);
        a(new qx(this, adSize));
    }

    public final void a(LevelPlayBannerAdViewListener levelPlayBannerAdViewListener) {
        IronLog.API.info("LevelPlayBannerAdView.setBannerListener()");
        a(new ox(this, levelPlayBannerAdViewListener));
    }

    public static final void a(boolean z10, LevelPlayAdInfo adInfo, el this$0) {
        kotlin.jvm.internal.r.g(adInfo, "$adInfo");
        kotlin.jvm.internal.r.g(this$0, "this$0");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("LevelPlayBannerAdViewListener.onBannerAdLoaded() isReload: " + z10 + " adInfo: " + adInfo);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this$0.f24164h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdLoaded(adInfo);
        }
    }
}

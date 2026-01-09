package com.ironsource;

import android.webkit.JavascriptInterface;
import com.ironsource.mediationsdk.IronSource;
import java.util.List;
/* loaded from: classes4.dex */
public final class du {

    /* renamed from: a  reason: collision with root package name */
    private final zt f24033a;

    /* renamed from: b  reason: collision with root package name */
    private final eu f24034b;

    /* renamed from: c  reason: collision with root package name */
    private final hi f24035c;

    public du(zt adsManager, hi uiLifeCycleListener, eu javaScriptEvaluator) {
        kotlin.jvm.internal.r.g(adsManager, "adsManager");
        kotlin.jvm.internal.r.g(uiLifeCycleListener, "uiLifeCycleListener");
        kotlin.jvm.internal.r.g(javaScriptEvaluator, "javaScriptEvaluator");
        this.f24033a = adsManager;
        this.f24034b = javaScriptEvaluator;
        this.f24035c = uiLifeCycleListener;
    }

    private final void a(String str, IronSource.AD_UNIT ad_unit, List<? extends Object> list) {
        this.f24034b.a(str, ad_unit, list);
    }

    @JavascriptInterface
    public final void addBannerAdToScreen(double d10) {
        this.f24033a.a().a(d10);
    }

    @JavascriptInterface
    public final void closeTestSuite() {
        destroyBannerAd();
        this.f24035c.onClosed();
    }

    @JavascriptInterface
    public final void destroyBannerAd() {
        this.f24033a.a().b();
    }

    @JavascriptInterface
    public final void isInterstitialReady() {
        a("isInterstitialReady", IronSource.AD_UNIT.INTERSTITIAL, ru.f26952a.a(Boolean.valueOf(this.f24033a.b().e())));
    }

    @JavascriptInterface
    public final void isRewardedVideoReady() {
        a("isRewardedVideoReady", IronSource.AD_UNIT.REWARDED_VIDEO, ru.f26952a.a(Boolean.valueOf(this.f24033a.c().a())));
    }

    @JavascriptInterface
    public final void loadBannerAd(String str, String adNetwork, boolean z10, boolean z11, String description, int i10, int i11) {
        kotlin.jvm.internal.r.g(adNetwork, "adNetwork");
        kotlin.jvm.internal.r.g(description, "description");
        this.f24033a.a().a(new fu(adNetwork, z10, Boolean.valueOf(z11), str), description, i10, i11);
    }

    @JavascriptInterface
    public final void loadInterstitialAd(String str, String adNetwork, boolean z10, boolean z11) {
        kotlin.jvm.internal.r.g(adNetwork, "adNetwork");
        this.f24033a.b().a(new fu(adNetwork, z10, Boolean.valueOf(z11), str));
    }

    @JavascriptInterface
    public final void loadRewardedVideoAd(String str, String adNetwork, boolean z10, boolean z11) {
        kotlin.jvm.internal.r.g(adNetwork, "adNetwork");
        this.f24033a.c().b(new fu(adNetwork, z10, Boolean.valueOf(z11), str));
    }

    @JavascriptInterface
    public final void onDataLoaded() {
        this.f24035c.onUIReady();
    }

    @JavascriptInterface
    public final void showInterstitialAd() {
        this.f24033a.b().c();
    }

    @JavascriptInterface
    public final void showRewardedVideoAd() {
        this.f24033a.c().d();
    }

    @JavascriptInterface
    public final void loadBannerAd(String adNetwork, boolean z10, boolean z11, String description, int i10, int i11) {
        kotlin.jvm.internal.r.g(adNetwork, "adNetwork");
        kotlin.jvm.internal.r.g(description, "description");
        loadBannerAd(null, adNetwork, z10, z11, description, i10, i11);
    }

    @JavascriptInterface
    public final void loadInterstitialAd(String adNetwork, boolean z10, boolean z11) {
        kotlin.jvm.internal.r.g(adNetwork, "adNetwork");
        loadInterstitialAd(null, adNetwork, z10, z11);
    }

    @JavascriptInterface
    public final void loadRewardedVideoAd(String adNetwork, boolean z10, boolean z11) {
        kotlin.jvm.internal.r.g(adNetwork, "adNetwork");
        loadRewardedVideoAd(null, adNetwork, z10, z11);
    }
}

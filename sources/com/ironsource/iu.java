package com.ironsource;

import android.content.Context;
import android.os.Handler;
import com.ironsource.gi;
import com.ironsource.mediationsdk.testSuite.TestSuiteActivity;
import com.ironsource.zt;
import com.unity3d.mediation.banner.LevelPlayBannerAdView;
import com.unity3d.mediation.interstitial.LevelPlayInterstitialAd;
import com.unity3d.mediation.rewarded.LevelPlayRewardedAd;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes4.dex */
public final class iu implements zt.c, zt.d, zt.b {

    /* renamed from: a */
    private final gi.a f24850a;

    /* renamed from: b */
    private final WeakReference<TestSuiteActivity> f24851b;

    /* renamed from: c */
    private final Handler f24852c;

    /* renamed from: d */
    private final AtomicReference<LevelPlayBannerAdView> f24853d;

    /* renamed from: e */
    private final AtomicReference<LevelPlayInterstitialAd> f24854e;

    /* renamed from: f */
    private final AtomicReference<LevelPlayRewardedAd> f24855f;

    public iu(TestSuiteActivity activity, Handler handler) {
        kotlin.jvm.internal.r.g(activity, "activity");
        kotlin.jvm.internal.r.g(handler, "handler");
        this.f24850a = nm.f26352r.a().s();
        this.f24851b = new WeakReference<>(activity);
        this.f24852c = handler;
        this.f24853d = new AtomicReference<>();
        this.f24854e = new AtomicReference<>();
        this.f24855f = new AtomicReference<>();
    }

    private final TestSuiteActivity f() {
        return this.f24851b.get();
    }

    @Override // com.ironsource.zt.b
    public void a(double d10) {
        LevelPlayBannerAdView levelPlayBannerAdView;
        TestSuiteActivity f10 = f();
        if (f10 == null || (levelPlayBannerAdView = this.f24853d.get()) == null || levelPlayBannerAdView.getParent() != null) {
            return;
        }
        this.f24852c.post(new iz(f10, levelPlayBannerAdView));
    }

    @Override // com.ironsource.zt.b
    public void b() {
        LevelPlayBannerAdView andSet;
        TestSuiteActivity f10 = f();
        if (f10 == null || (andSet = this.f24853d.getAndSet(null)) == null) {
            return;
        }
        andSet.destroy();
        this.f24852c.post(new hz(f10, andSet));
    }

    @Override // com.ironsource.zt.c
    public boolean e() {
        LevelPlayInterstitialAd levelPlayInterstitialAd = this.f24854e.get();
        if (levelPlayInterstitialAd != null) {
            return levelPlayInterstitialAd.isAdReady();
        }
        return false;
    }

    @Override // com.ironsource.zt.c
    public void a(fu loadAdConfig) {
        kotlin.jvm.internal.r.g(loadAdConfig, "loadAdConfig");
        this.f24850a.a(loadAdConfig);
        AtomicReference<LevelPlayInterstitialAd> atomicReference = this.f24854e;
        String a10 = loadAdConfig.a();
        if (a10 == null) {
            a10 = "";
        }
        LevelPlayInterstitialAd levelPlayInterstitialAd = new LevelPlayInterstitialAd(a10);
        levelPlayInterstitialAd.setListener(new ku());
        levelPlayInterstitialAd.loadAd();
        atomicReference.set(levelPlayInterstitialAd);
    }

    @Override // com.ironsource.zt.d
    public void b(fu loadAdConfig) {
        kotlin.jvm.internal.r.g(loadAdConfig, "loadAdConfig");
        this.f24850a.a(loadAdConfig);
        AtomicReference<LevelPlayRewardedAd> atomicReference = this.f24855f;
        String a10 = loadAdConfig.a();
        if (a10 == null) {
            a10 = "";
        }
        LevelPlayRewardedAd levelPlayRewardedAd = new LevelPlayRewardedAd(a10);
        levelPlayRewardedAd.setListener(new lu());
        levelPlayRewardedAd.loadAd();
        atomicReference.set(levelPlayRewardedAd);
    }

    @Override // com.ironsource.zt.c
    public void c() {
        TestSuiteActivity f10 = f();
        if (f10 != null) {
            LevelPlayInterstitialAd levelPlayInterstitialAd = this.f24854e.get();
            kotlin.jvm.internal.r.f(levelPlayInterstitialAd, "interstitialAdRef.get()");
            LevelPlayInterstitialAd.showAd$default(levelPlayInterstitialAd, f10, null, 2, null);
        }
    }

    @Override // com.ironsource.zt.d
    public void d() {
        TestSuiteActivity f10 = f();
        if (f10 != null) {
            LevelPlayRewardedAd levelPlayRewardedAd = this.f24855f.get();
            kotlin.jvm.internal.r.f(levelPlayRewardedAd, "rewardedAdRef.get()");
            LevelPlayRewardedAd.showAd$default(levelPlayRewardedAd, f10, null, 2, null);
        }
    }

    public static final void b(TestSuiteActivity testSuiteActivity, LevelPlayBannerAdView it2) {
        kotlin.jvm.internal.r.g(testSuiteActivity, "$testSuiteActivity");
        kotlin.jvm.internal.r.g(it2, "$it");
        testSuiteActivity.getContainer().removeView(it2);
    }

    @Override // com.ironsource.zt.b
    public void a(fu loadAdConfig, String description, int i10, int i11) {
        kotlin.jvm.internal.r.g(loadAdConfig, "loadAdConfig");
        kotlin.jvm.internal.r.g(description, "description");
        b();
        TestSuiteActivity f10 = f();
        if (f10 != null) {
            this.f24850a.a(loadAdConfig);
            AtomicReference<LevelPlayBannerAdView> atomicReference = this.f24853d;
            String a10 = loadAdConfig.a();
            if (a10 == null) {
                a10 = "";
            }
            LevelPlayBannerAdView levelPlayBannerAdView = new LevelPlayBannerAdView(f10, a10);
            levelPlayBannerAdView.setAdSize(mu.f26240a.b(description, i10, i11));
            levelPlayBannerAdView.setBannerListener(new ju());
            levelPlayBannerAdView.pauseAutoRefresh();
            levelPlayBannerAdView.loadAd();
            atomicReference.set(levelPlayBannerAdView);
        }
    }

    public static final void a(TestSuiteActivity testSuiteActivity, LevelPlayBannerAdView banner) {
        kotlin.jvm.internal.r.g(testSuiteActivity, "$testSuiteActivity");
        kotlin.jvm.internal.r.g(banner, "$banner");
        testSuiteActivity.getContainer().addView(banner, ru.f26952a.a((Context) testSuiteActivity));
    }

    @Override // com.ironsource.zt.d
    public boolean a() {
        LevelPlayRewardedAd levelPlayRewardedAd = this.f24855f.get();
        if (levelPlayRewardedAd != null) {
            return levelPlayRewardedAd.isAdReady();
        }
        return false;
    }
}

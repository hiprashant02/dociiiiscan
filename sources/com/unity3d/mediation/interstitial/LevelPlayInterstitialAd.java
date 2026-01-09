package com.unity3d.mediation.interstitial;

import android.app.Activity;
import com.ironsource.e2;
import com.ironsource.ed;
import com.ironsource.hl;
import com.ironsource.jl;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mf;
import com.ironsource.nm;
import com.ironsource.o1;
import com.ironsource.q9;
import com.unity3d.mediation.LevelPlay;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class LevelPlayInterstitialAd {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    private final String f40977a;

    /* renamed from: b  reason: collision with root package name */
    private final jl f40978b;

    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(j jVar) {
            this();
        }

        public final boolean isPlacementCapped(String placementName) {
            r.g(placementName, "placementName");
            return hl.f24673m.a(placementName, LevelPlay.AdFormat.INTERSTITIAL);
        }
    }

    /* loaded from: classes4.dex */
    public static final class Config {

        /* renamed from: a  reason: collision with root package name */
        private final Double f40979a;

        /* loaded from: classes4.dex */
        public static final class Builder {

            /* renamed from: a  reason: collision with root package name */
            private Double f40980a;

            public final Config build() {
                return new Config(this.f40980a, null);
            }

            public final Builder setBidFloor(double d10) {
                this.f40980a = Double.valueOf(d10);
                return this;
            }
        }

        private Config(Double d10) {
            this.f40979a = d10;
        }

        public final Double getBidFloor() {
            return this.f40979a;
        }

        public /* synthetic */ Config(Double d10, j jVar) {
            this(d10);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LevelPlayInterstitialAd(String adUnitId) {
        this(adUnitId, new hl.b(new o1(IronSource.AD_UNIT.INTERSTITIAL, e2.b.MEDIATION), new ed(), nm.f26352r.d(), new q9.a(), mf.f26096a));
        r.g(adUnitId, "adUnitId");
        IronLog ironLog = IronLog.API;
        ironLog.info("adUnitId: " + adUnitId);
    }

    public static final boolean isPlacementCapped(String str) {
        return Companion.isPlacementCapped(str);
    }

    public static /* synthetic */ void showAd$default(LevelPlayInterstitialAd levelPlayInterstitialAd, Activity activity, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        levelPlayInterstitialAd.showAd(activity, str);
    }

    public final String getAdId() {
        return this.f40978b.b();
    }

    public final String getAdUnitId() {
        return this.f40977a;
    }

    public final boolean isAdReady() {
        return this.f40978b.c();
    }

    public final void loadAd() {
        this.f40978b.d();
    }

    public final void setListener(LevelPlayInterstitialAdListener levelPlayInterstitialAdListener) {
        this.f40978b.a(levelPlayInterstitialAdListener);
    }

    public final void showAd(Activity activity) {
        r.g(activity, "activity");
        showAd$default(this, activity, null, 2, null);
    }

    public LevelPlayInterstitialAd(String adUnitId, hl.b payload) {
        r.g(adUnitId, "adUnitId");
        r.g(payload, "payload");
        this.f40977a = adUnitId;
        this.f40978b = new jl(adUnitId, payload.b(), payload.a(), payload.e(), payload.c(), payload.d());
    }

    public final void showAd(Activity activity, String str) {
        r.g(activity, "activity");
        this.f40978b.a(activity, str);
    }
}

package com.unity3d.mediation.banner;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.ironsource.el;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mf;
import com.ironsource.w6;
import com.unity3d.mediation.LevelPlayAdSize;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class LevelPlayBannerAdView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private final el f40970a;

    /* loaded from: classes4.dex */
    public static final class Config {

        /* renamed from: a  reason: collision with root package name */
        private final LevelPlayAdSize f40971a;

        /* renamed from: b  reason: collision with root package name */
        private final Double f40972b;

        /* renamed from: c  reason: collision with root package name */
        private final String f40973c;

        /* loaded from: classes4.dex */
        public static final class Builder {

            /* renamed from: a  reason: collision with root package name */
            private LevelPlayAdSize f40974a;

            /* renamed from: b  reason: collision with root package name */
            private Double f40975b;

            /* renamed from: c  reason: collision with root package name */
            private String f40976c;

            public final Config build() {
                return new Config(this.f40974a, this.f40975b, this.f40976c, null);
            }

            public final Builder setAdSize(LevelPlayAdSize adSize) {
                r.g(adSize, "adSize");
                this.f40974a = adSize;
                return this;
            }

            public final Builder setBidFloor(double d10) {
                this.f40975b = Double.valueOf(d10);
                return this;
            }

            public final Builder setPlacementName(String placementName) {
                r.g(placementName, "placementName");
                this.f40976c = placementName;
                return this;
            }
        }

        private Config(LevelPlayAdSize levelPlayAdSize, Double d10, String str) {
            this.f40971a = levelPlayAdSize;
            this.f40972b = d10;
            this.f40973c = str;
        }

        public final LevelPlayAdSize getAdSize() {
            return this.f40971a;
        }

        public final Double getBidFloor() {
            return this.f40972b;
        }

        public final String getPlacementName() {
            return this.f40973c;
        }

        public /* synthetic */ Config(LevelPlayAdSize levelPlayAdSize, Double d10, String str, j jVar) {
            this(levelPlayAdSize, d10, str);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LevelPlayBannerAdView(Context context) {
        this(context, null, 0, 6, null);
        r.g(context, "context");
    }

    private final w6 a(Context context) {
        w6 w6Var = new w6(context);
        w6Var.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return w6Var;
    }

    public final void destroy() {
        this.f40970a.f();
    }

    public final String getAdId() {
        String uuid = this.f40970a.g().toString();
        r.f(uuid, "bannerViewInternal.adId.toString()");
        return uuid;
    }

    public final LevelPlayAdSize getAdSize() {
        return this.f40970a.h();
    }

    public final String getAdUnitId() {
        return this.f40970a.b();
    }

    public final LevelPlayBannerAdViewListener getBannerListener() {
        return this.f40970a.i();
    }

    public final String getPlacementName() {
        return this.f40970a.j();
    }

    public final void loadAd() {
        this.f40970a.k();
    }

    public final void pauseAutoRefresh() {
        this.f40970a.l();
    }

    public final void resumeAutoRefresh() {
        this.f40970a.m();
    }

    public final void setAdSize(LevelPlayAdSize adSize) {
        r.g(adSize, "adSize");
        this.f40970a.a(adSize);
    }

    public final void setBannerListener(LevelPlayBannerAdViewListener levelPlayBannerAdViewListener) {
        this.f40970a.a(levelPlayBannerAdViewListener);
    }

    public final void setPlacementName(String str) {
        el elVar = this.f40970a;
        if (str == null) {
            str = "";
        }
        elVar.b(str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LevelPlayBannerAdView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        r.g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LevelPlayBannerAdView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        r.g(context, "context");
        w6 a10 = a(context);
        addView(a10);
        this.f40970a = new el(mf.f26096a.a(), a10, attributeSet);
    }

    public /* synthetic */ LevelPlayBannerAdView(Context context, AttributeSet attributeSet, int i10, int i11, j jVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LevelPlayBannerAdView(Context context, String adUnitId) {
        this(context, null, 0, 6, null);
        r.g(context, "context");
        r.g(adUnitId, "adUnitId");
        IronLog ironLog = IronLog.API;
        ironLog.info("adUnitId: " + adUnitId + " context: " + context.getClass().getSimpleName());
        this.f40970a.a(adUnitId);
    }
}

package com.ironsource;

import android.app.Activity;
import com.ironsource.gd;
import com.ironsource.j1;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
/* loaded from: classes4.dex */
public final class kd implements od {

    /* renamed from: a */
    private final hl f25039a;

    /* renamed from: b */
    private LevelPlayAdInfo f25040b;

    /* renamed from: c */
    private final q9 f25041c;

    /* renamed from: d */
    private final long f25042d;

    public kd(hl adInternal, LevelPlayAdInfo adInfo, q9 currentTimeProvider) {
        kotlin.jvm.internal.r.g(adInternal, "adInternal");
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        kotlin.jvm.internal.r.g(currentTimeProvider, "currentTimeProvider");
        this.f25039a = adInternal;
        this.f25040b = adInfo;
        this.f25041c = currentTimeProvider;
        this.f25042d = currentTimeProvider.a();
    }

    private final long e() {
        return this.f25041c.a() - this.f25042d;
    }

    @Override // com.ironsource.od
    public void a() {
        IronLog.INTERNAL.verbose(o1.a(this.f25039a.g(), "onAdExpired", (String) null, 2, (Object) null));
        this.f25039a.a(gd.a.Expired);
    }

    @Override // com.ironsource.od
    public LevelPlayAdInfo c() {
        return this.f25040b;
    }

    @Override // com.ironsource.od
    public j1 d() {
        l8 a10 = this.f25039a.m().u().a(this.f25039a.i());
        if (a10.d()) {
            return j1.a.f24871c.a(a10.e());
        }
        return j1.b.f24874a;
    }

    @Override // com.ironsource.od
    public void loadAd() {
        this.f25039a.g().e().h().a(Long.valueOf(e()));
        this.f25039a.a(this.f25040b);
    }

    @Override // com.ironsource.od
    public void onAdClicked() {
        this.f25039a.a("onAdClicked on loaded state");
    }

    @Override // com.ironsource.od
    public void onAdClosed() {
        this.f25039a.a("onAdClosed on loaded state");
    }

    @Override // com.ironsource.od
    public void onAdInfoChanged(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        o1 g10 = this.f25039a.g();
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(o1.a(g10, "onAdInfoChanged adInfo: " + adInfo, (String) null, 2, (Object) null));
        g10.e().h().a(this.f25040b, adInfo);
        this.f25040b = adInfo;
        g10.e(new jz(this, adInfo));
    }

    @Override // com.ironsource.od
    public void onAdLoadFailed(LevelPlayAdError error) {
        kotlin.jvm.internal.r.g(error, "error");
        hl hlVar = this.f25039a;
        hlVar.a("onAdLoadFailed on loaded state with error: " + error.getErrorMessage());
    }

    @Override // com.ironsource.od
    public void onAdLoaded(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        this.f25039a.a("onAdLoaded on loaded state");
    }

    @Override // com.ironsource.od
    public void a(Activity activity, String str) {
        kotlin.jvm.internal.r.g(activity, "activity");
        Placement a10 = this.f25039a.g().a(this.f25039a.e(), str);
        LevelPlayAdInfo levelPlayAdInfo = new LevelPlayAdInfo(this.f25040b, str);
        this.f25040b = levelPlayAdInfo;
        hl hlVar = this.f25039a;
        hlVar.a(new md(hlVar, levelPlayAdInfo));
        this.f25039a.d().a(activity, a10);
    }

    @Override // com.ironsource.od
    public void b() {
        this.f25039a.a("onAdDisplayed on loaded state");
    }

    public static final void a(kd this$0, LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(adInfo, "$adInfo");
        il l10 = this$0.f25039a.l();
        if (l10 != null) {
            l10.onAdInfoChanged(adInfo);
        }
    }

    @Override // com.ironsource.od
    public void a(LevelPlayAdError error) {
        kotlin.jvm.internal.r.g(error, "error");
        hl hlVar = this.f25039a;
        hlVar.a("onAdDisplayFailed on loaded state with error: " + error.getErrorMessage());
    }
}

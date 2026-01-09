package com.ironsource;

import android.app.Activity;
import com.ironsource.gd;
import com.ironsource.j1;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
/* loaded from: classes4.dex */
public final class md implements od {

    /* renamed from: a */
    private final hl f25342a;

    /* renamed from: b */
    private final LevelPlayAdInfo f25343b;

    public md(hl adInternal, LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInternal, "adInternal");
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        this.f25342a = adInternal;
        this.f25343b = adInfo;
    }

    private final od a(LevelPlayAdError levelPlayAdError, LevelPlayAdInfo levelPlayAdInfo) {
        if (cb.f23827a.a(ru.f26952a.a(levelPlayAdError))) {
            hl hlVar = this.f25342a;
            return new kd(hlVar, levelPlayAdInfo, hlVar.j());
        }
        return new gd(this.f25342a, gd.a.ShowFailed);
    }

    @Override // com.ironsource.od
    public LevelPlayAdInfo c() {
        return this.f25343b;
    }

    @Override // com.ironsource.od
    public j1 d() {
        return new j1.a("ad is showing");
    }

    @Override // com.ironsource.od
    public void loadAd() {
        String uuid = this.f25342a.f().toString();
        kotlin.jvm.internal.r.f(uuid, "adInternal.adId.toString()");
        hl.a(this.f25342a, new LevelPlayAdError(uuid, this.f25342a.i(), LevelPlayAdError.ERROR_CODE_LOAD_WHILE_SHOW, "Load is called while ad is showing"), 0L, 2, null);
    }

    @Override // com.ironsource.od
    public void onAdClicked() {
        this.f25342a.a("onAdClicked on showing state");
    }

    @Override // com.ironsource.od
    public void onAdClosed() {
        this.f25342a.a("onAdClosed on showing state");
    }

    @Override // com.ironsource.od
    public void onAdInfoChanged(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        this.f25342a.a("onAdInfoChanged on showing state");
    }

    @Override // com.ironsource.od
    public void onAdLoadFailed(LevelPlayAdError error) {
        kotlin.jvm.internal.r.g(error, "error");
        hl hlVar = this.f25342a;
        hlVar.a("onAdLoadFailed on showing state with error: " + error.getErrorMessage());
    }

    @Override // com.ironsource.od
    public void onAdLoaded(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        this.f25342a.a("onAdLoaded on showing state");
    }

    @Override // com.ironsource.od
    public void a() {
        this.f25342a.a("onAdExpired on showing state");
    }

    @Override // com.ironsource.od
    public void b() {
        o1 g10 = this.f25342a.g();
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(o1.a(g10, "onAdDisplayed adInfo: " + this.f25343b, (String) null, 2, (Object) null));
        g10.e().h().e();
        hl hlVar = this.f25342a;
        hlVar.a(new nd(hlVar, this.f25343b));
        g10.e(new mz(this));
    }

    @Override // com.ironsource.od
    public void a(Activity activity, String str) {
        kotlin.jvm.internal.r.g(activity, "activity");
        String uuid = this.f25342a.f().toString();
        kotlin.jvm.internal.r.f(uuid, "adInternal.adId.toString()");
        this.f25342a.a(new LevelPlayAdError(uuid, this.f25342a.i(), LevelPlayAdError.ERROR_CODE_SHOW_WHILE_SHOW, "Ad is already showing"), this.f25343b);
    }

    public static final void a(md this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        il l10 = this$0.f25342a.l();
        if (l10 != null) {
            l10.onAdDisplayed(this$0.f25343b);
        }
    }

    @Override // com.ironsource.od
    public void a(LevelPlayAdError error) {
        kotlin.jvm.internal.r.g(error, "error");
        this.f25342a.a(a(error, this.f25343b));
        this.f25342a.a(error, this.f25343b);
    }
}

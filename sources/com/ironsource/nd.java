package com.ironsource;

import android.app.Activity;
import com.ironsource.gd;
import com.ironsource.j1;
import com.ironsource.mediationsdk.logger.IronLog;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
/* loaded from: classes4.dex */
public final class nd implements od {

    /* renamed from: a */
    private final hl f26328a;

    /* renamed from: b */
    private final LevelPlayAdInfo f26329b;

    public nd(hl adInternal, LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInternal, "adInternal");
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        this.f26328a = adInternal;
        this.f26329b = adInfo;
    }

    @Override // com.ironsource.od
    public void a() {
        this.f26328a.a("onAdExpired on shown state");
    }

    @Override // com.ironsource.od
    public void b() {
        this.f26328a.a("onAdDisplayed on shown state");
    }

    @Override // com.ironsource.od
    public LevelPlayAdInfo c() {
        return this.f26329b;
    }

    @Override // com.ironsource.od
    public void loadAd() {
        String uuid = this.f26328a.f().toString();
        kotlin.jvm.internal.r.f(uuid, "adInternal.adId.toString()");
        hl.a(this.f26328a, new LevelPlayAdError(uuid, this.f26328a.i(), LevelPlayAdError.ERROR_CODE_LOAD_WHILE_SHOW, "Load is called while ad is shown"), 0L, 2, null);
    }

    @Override // com.ironsource.od
    public void onAdClicked() {
        IronLog ironLog = IronLog.INTERNAL;
        o1 g10 = this.f26328a.g();
        ironLog.verbose(o1.a(g10, "onAdClicked adInfo: " + this.f26329b, (String) null, 2, (Object) null));
        this.f26328a.g().e(new nz(this));
    }

    @Override // com.ironsource.od
    public void onAdClosed() {
        IronLog ironLog = IronLog.INTERNAL;
        o1 g10 = this.f26328a.g();
        ironLog.verbose(o1.a(g10, "onAdClosed adInfo: " + this.f26329b, (String) null, 2, (Object) null));
        this.f26328a.g().d(new oz(this));
        this.f26328a.g().e(new pz(this));
    }

    @Override // com.ironsource.od
    public void onAdInfoChanged(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        this.f26328a.a("onAdInfoChanged on shown state");
    }

    @Override // com.ironsource.od
    public void onAdLoadFailed(LevelPlayAdError error) {
        kotlin.jvm.internal.r.g(error, "error");
        hl hlVar = this.f26328a;
        hlVar.a("onAdLoadFailed on shown state with error: " + error.getErrorMessage());
    }

    @Override // com.ironsource.od
    public void onAdLoaded(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        this.f26328a.a("onAdLoaded on shown state");
    }

    public static final void b(nd this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.f26328a.a(gd.a.Closed);
    }

    public static final void c(nd this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        il l10 = this$0.f26328a.l();
        if (l10 != null) {
            l10.onAdClosed(this$0.f26329b);
        }
    }

    @Override // com.ironsource.od
    public void a(Activity activity, String str) {
        kotlin.jvm.internal.r.g(activity, "activity");
        String uuid = this.f26328a.f().toString();
        kotlin.jvm.internal.r.f(uuid, "adInternal.adId.toString()");
        this.f26328a.a(new LevelPlayAdError(uuid, this.f26328a.i(), LevelPlayAdError.ERROR_CODE_SHOW_WHILE_SHOW, "Ad is already shown"), this.f26329b);
    }

    @Override // com.ironsource.od
    public j1 d() {
        return new j1.a("ad is shown");
    }

    public static final void a(nd this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        il l10 = this$0.f26328a.l();
        if (l10 != null) {
            l10.onAdClicked(this$0.f26329b);
        }
    }

    @Override // com.ironsource.od
    public void a(LevelPlayAdError error) {
        kotlin.jvm.internal.r.g(error, "error");
        hl hlVar = this.f26328a;
        hlVar.a("onAdDisplayFailed on shown state with error: " + error.getErrorMessage());
    }
}

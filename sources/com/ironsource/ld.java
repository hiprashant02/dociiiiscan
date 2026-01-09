package com.ironsource;

import android.app.Activity;
import com.ironsource.gd;
import com.ironsource.j1;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
/* loaded from: classes4.dex */
public final class ld implements od {

    /* renamed from: a  reason: collision with root package name */
    private final hl f25133a;

    /* renamed from: b  reason: collision with root package name */
    private final q9 f25134b;

    /* renamed from: c  reason: collision with root package name */
    private final long f25135c;

    /* renamed from: d  reason: collision with root package name */
    private final LevelPlayAdInfo f25136d;

    public ld(hl adInternal, q9 currentTimeProvider) {
        kotlin.jvm.internal.r.g(adInternal, "adInternal");
        kotlin.jvm.internal.r.g(currentTimeProvider, "currentTimeProvider");
        this.f25133a = adInternal;
        this.f25134b = currentTimeProvider;
        this.f25135c = currentTimeProvider.a();
        String uuid = adInternal.f().toString();
        kotlin.jvm.internal.r.f(uuid, "adInternal.adId.toString()");
        this.f25136d = new LevelPlayAdInfo(uuid, adInternal.i(), adInternal.e().toString(), null, null, null, null, 120, null);
    }

    @Override // com.ironsource.od
    public void a() {
        this.f25133a.a("onAdExpired on loading state");
    }

    @Override // com.ironsource.od
    public void b() {
        this.f25133a.a("onAdDisplayed on loading state");
    }

    @Override // com.ironsource.od
    public LevelPlayAdInfo c() {
        return this.f25136d;
    }

    @Override // com.ironsource.od
    public j1 d() {
        return new j1.a("Ad is loading");
    }

    @Override // com.ironsource.od
    public void loadAd() {
        String uuid = this.f25133a.f().toString();
        kotlin.jvm.internal.r.f(uuid, "adInternal.adId.toString()");
        this.f25133a.a(new LevelPlayAdError(uuid, this.f25133a.i(), LevelPlayAdError.ERROR_CODE_LOAD_FAILED_ALREADY_CALLED, "Load is already called"), this.f25134b.a() - this.f25135c);
    }

    @Override // com.ironsource.od
    public void onAdClicked() {
        this.f25133a.a("onAdClicked on loading state");
    }

    @Override // com.ironsource.od
    public void onAdClosed() {
        this.f25133a.a("onAdClosed on loading state");
    }

    @Override // com.ironsource.od
    public void onAdInfoChanged(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        this.f25133a.a("onAdInfoChanged on loading state");
    }

    @Override // com.ironsource.od
    public void onAdLoadFailed(LevelPlayAdError error) {
        kotlin.jvm.internal.r.g(error, "error");
        this.f25133a.a(error, this.f25134b.a() - this.f25135c);
        this.f25133a.a(gd.a.LoadFailed);
    }

    @Override // com.ironsource.od
    public void onAdLoaded(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        hl hlVar = this.f25133a;
        hlVar.a(new kd(hlVar, adInfo, this.f25134b));
        this.f25133a.a(adInfo);
    }

    @Override // com.ironsource.od
    public void a(Activity activity, String str) {
        kotlin.jvm.internal.r.g(activity, "activity");
        String uuid = this.f25133a.f().toString();
        kotlin.jvm.internal.r.f(uuid, "adInternal.adId.toString()");
        this.f25133a.a(new LevelPlayAdError(uuid, this.f25133a.i(), LevelPlayAdError.ERROR_CODE_SHOW_BEFORE_LOAD_SUCCESS_CALLBACK, "Show is called while loading ad"), this.f25136d);
    }

    @Override // com.ironsource.od
    public void a(LevelPlayAdError error) {
        kotlin.jvm.internal.r.g(error, "error");
        hl hlVar = this.f25133a;
        hlVar.a("onAdDisplayFailed on loading state with error: " + error.getErrorMessage());
    }
}

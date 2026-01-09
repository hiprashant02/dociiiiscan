package com.ironsource;

import android.app.Activity;
import com.ironsource.j1;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
/* loaded from: classes4.dex */
public final class gd implements od {

    /* renamed from: a  reason: collision with root package name */
    private final hl f24490a;

    /* renamed from: b  reason: collision with root package name */
    private final a f24491b;

    /* renamed from: c  reason: collision with root package name */
    private final LevelPlayAdInfo f24492c;

    /* loaded from: classes4.dex */
    public enum a {
        Created,
        Closed,
        Expired,
        ShowFailed,
        LoadFailed
    }

    public gd(hl adInternal, a status) {
        kotlin.jvm.internal.r.g(adInternal, "adInternal");
        kotlin.jvm.internal.r.g(status, "status");
        this.f24490a = adInternal;
        this.f24491b = status;
        String uuid = adInternal.f().toString();
        kotlin.jvm.internal.r.f(uuid, "adInternal.adId.toString()");
        this.f24492c = new LevelPlayAdInfo(uuid, adInternal.i(), adInternal.e().toString(), null, null, null, null, 120, null);
    }

    private final boolean e() {
        boolean z10;
        boolean z11;
        hl hlVar;
        LevelPlayAdError levelPlayAdError;
        if (this.f24490a.i().length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            hlVar = this.f24490a;
            String uuid = this.f24490a.f().toString();
            kotlin.jvm.internal.r.f(uuid, "adInternal.adId.toString()");
            levelPlayAdError = new LevelPlayAdError(uuid, this.f24490a.i(), LevelPlayAdError.ERROR_CODE_NO_AD_UNIT_ID_SPECIFIED, "Ad unit ID should be specified");
        } else if (!this.f24490a.g().g()) {
            hlVar = this.f24490a;
            String uuid2 = this.f24490a.f().toString();
            kotlin.jvm.internal.r.f(uuid2, "adInternal.adId.toString()");
            levelPlayAdError = new LevelPlayAdError(uuid2, this.f24490a.i(), LevelPlayAdError.ERROR_CODE_LOAD_BEFORE_INIT_SUCCESS_CALLBACK, "Load must be called after init success callback");
        } else {
            fl a10 = this.f24490a.m().t().a();
            if (a10 != null && a10.a(this.f24490a.i(), this.f24490a.e())) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                return true;
            }
            hlVar = this.f24490a;
            String uuid3 = this.f24490a.f().toString();
            kotlin.jvm.internal.r.f(uuid3, "adInternal.adId.toString()");
            levelPlayAdError = new LevelPlayAdError(uuid3, this.f24490a.i(), LevelPlayAdError.ERROR_CODE_INVALID_AD_UNIT_ID, "Invalid ad unit id");
        }
        hl.a(hlVar, levelPlayAdError, 0L, 2, null);
        return false;
    }

    @Override // com.ironsource.od
    public void a() {
        hl hlVar = this.f24490a;
        hlVar.a("onAdExpired on " + this.f24491b + " state");
    }

    @Override // com.ironsource.od
    public void b() {
        hl hlVar = this.f24490a;
        hlVar.a("onAdDisplayed on " + this.f24491b + " state");
    }

    @Override // com.ironsource.od
    public LevelPlayAdInfo c() {
        return this.f24492c;
    }

    @Override // com.ironsource.od
    public j1 d() {
        String str;
        if (this.f24491b == a.Expired) {
            str = "ad is invalid due to loading time";
        } else {
            str = "load ad was not called";
        }
        return new j1.a(str);
    }

    @Override // com.ironsource.od
    public void loadAd() {
        if (!e()) {
            return;
        }
        this.f24490a.p();
    }

    @Override // com.ironsource.od
    public void onAdClicked() {
        hl hlVar = this.f24490a;
        hlVar.a("onAdClicked on " + this.f24491b + " state");
    }

    @Override // com.ironsource.od
    public void onAdClosed() {
        hl hlVar = this.f24490a;
        hlVar.a("onAdClosed on " + this.f24491b + " state");
    }

    @Override // com.ironsource.od
    public void onAdInfoChanged(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        hl hlVar = this.f24490a;
        hlVar.a("onAdInfoChanged on " + this.f24491b + " state");
    }

    @Override // com.ironsource.od
    public void onAdLoadFailed(LevelPlayAdError error) {
        kotlin.jvm.internal.r.g(error, "error");
        hl hlVar = this.f24490a;
        hlVar.a("onAdLoadFailed on " + this.f24491b + " state with error: " + error.getErrorMessage());
    }

    @Override // com.ironsource.od
    public void onAdLoaded(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        hl hlVar = this.f24490a;
        hlVar.a("onAdLoaded on " + this.f24491b + " state");
    }

    public /* synthetic */ gd(hl hlVar, a aVar, int i10, kotlin.jvm.internal.j jVar) {
        this(hlVar, (i10 & 2) != 0 ? a.Created : aVar);
    }

    @Override // com.ironsource.od
    public void a(Activity activity, String str) {
        kotlin.jvm.internal.r.g(activity, "activity");
        String str2 = this.f24491b == a.Expired ? "Show called on expired ad" : "Show called before load success";
        String uuid = this.f24490a.f().toString();
        kotlin.jvm.internal.r.f(uuid, "adInternal.adId.toString()");
        this.f24490a.a(new LevelPlayAdError(uuid, this.f24490a.i(), LevelPlayAdError.ERROR_CODE_SHOW_BEFORE_LOAD_SUCCESS_CALLBACK, str2), this.f24492c);
    }

    @Override // com.ironsource.od
    public void a(LevelPlayAdError error) {
        kotlin.jvm.internal.r.g(error, "error");
        hl hlVar = this.f24490a;
        hlVar.a("onAdDisplayFailed on " + this.f24491b + " state with error: " + error.getErrorMessage());
    }
}

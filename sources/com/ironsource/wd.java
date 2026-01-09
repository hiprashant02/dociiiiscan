package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
/* loaded from: classes4.dex */
public final class wd implements be {

    /* renamed from: a  reason: collision with root package name */
    private final vd f28243a;

    /* renamed from: b  reason: collision with root package name */
    private final pd f28244b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f28245c;

    public wd(vd strategy, pd pdVar, boolean z10) {
        kotlin.jvm.internal.r.g(strategy, "strategy");
        this.f28243a = strategy;
        this.f28244b = pdVar;
        this.f28245c = z10;
    }

    @Override // com.ironsource.be
    public void a() {
        this.f28243a.a(this.f28245c ? "ad expired on expired ad" : "ad expired before load called");
    }

    @Override // com.ironsource.be
    public void b() {
        this.f28243a.a(this.f28245c ? "show success on expired ad" : "show success before load called");
    }

    @Override // com.ironsource.be
    public void loadAd() {
        pd a10 = this.f28243a.d().a(true, this.f28243a.e());
        vd vdVar = this.f28243a;
        vdVar.a(new ae(vdVar, a10));
        a10.a(this.f28243a);
    }

    public /* synthetic */ wd(vd vdVar, pd pdVar, boolean z10, int i10, kotlin.jvm.internal.j jVar) {
        this(vdVar, pdVar, (i10 & 4) != 0 ? false : z10);
    }

    @Override // com.ironsource.be
    public void a(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
        this.f28243a.f().b(new IronSourceError(LevelPlayAdError.ERROR_CODE_SHOW_BEFORE_LOAD_SUCCESS_CALLBACK, this.f28245c ? "Show called on expired ad" : "Show called before load success"));
    }

    @Override // com.ironsource.be
    public void b(IronSourceError ironSourceError) {
        this.f28243a.a(this.f28245c ? "show failed on expired ad" : "show failed before load called");
    }

    @Override // com.ironsource.be
    public void a(IronSourceError ironSourceError) {
        this.f28243a.a(this.f28245c ? "load failed on expired ad" : "load failed before load called");
    }

    @Override // com.ironsource.be
    public void b(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        this.f28243a.a(this.f28245c ? "load success on expired ad" : "load success before load called");
    }

    @Override // com.ironsource.be
    public void a(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        this.f28243a.a(this.f28245c ? "load with better ad on expired ad" : "load success with better ad before load success");
    }
}

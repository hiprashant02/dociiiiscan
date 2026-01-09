package com.ironsource;

import android.app.Activity;
import com.ironsource.e2;
import com.ironsource.environment.ContextProvider;
import com.ironsource.gd;
import com.ironsource.j1;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.o1;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import java.util.UUID;
/* loaded from: classes4.dex */
public final class hl implements fd {

    /* renamed from: m */
    public static final a f24673m = new a(null);

    /* renamed from: n */
    public static final String f24674n = "Fullscreen Ad Internal";

    /* renamed from: a */
    private final LevelPlay.AdFormat f24675a;

    /* renamed from: b */
    private final String f24676b;

    /* renamed from: c */
    private final o1 f24677c;

    /* renamed from: d */
    private final ed f24678d;

    /* renamed from: e */
    private final x1 f24679e;

    /* renamed from: f */
    private final yf f24680f;

    /* renamed from: g */
    private final q9 f24681g;

    /* renamed from: h */
    private final xj.j f24682h;

    /* renamed from: i */
    private il f24683i;

    /* renamed from: j */
    private final UUID f24684j;

    /* renamed from: k */
    private od f24685k;

    /* renamed from: l */
    private ib f24686l;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final boolean a(String placementName, LevelPlay.AdFormat adFormat) {
            kotlin.jvm.internal.r.g(placementName, "placementName");
            kotlin.jvm.internal.r.g(adFormat, "adFormat");
            o1 a10 = o1.a.a(com.unity3d.mediation.a.a(adFormat), e2.b.MEDIATION);
            if (!a10.g()) {
                a10.e().a().a(placementName, "SDK is not initialized", false);
                return false;
            }
            l8 a11 = nm.f26352r.d().y().a(placementName, adFormat);
            boolean d10 = a11.d();
            a10.e().a().a(placementName, a11.e(), d10);
            return d10;
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {

        /* renamed from: a */
        private final o1 f24687a;

        /* renamed from: b */
        private final ed f24688b;

        /* renamed from: c */
        private final yf f24689c;

        /* renamed from: d */
        private final q9 f24690d;

        /* renamed from: e */
        private final mf f24691e;

        public b(o1 adTools, ed adControllerFactory, yf provider, q9 currentTimeProvider, mf idFactory) {
            kotlin.jvm.internal.r.g(adTools, "adTools");
            kotlin.jvm.internal.r.g(adControllerFactory, "adControllerFactory");
            kotlin.jvm.internal.r.g(provider, "provider");
            kotlin.jvm.internal.r.g(currentTimeProvider, "currentTimeProvider");
            kotlin.jvm.internal.r.g(idFactory, "idFactory");
            this.f24687a = adTools;
            this.f24688b = adControllerFactory;
            this.f24689c = provider;
            this.f24690d = currentTimeProvider;
            this.f24691e = idFactory;
        }

        public final ed a() {
            return this.f24688b;
        }

        public final o1 b() {
            return this.f24687a;
        }

        public final q9 c() {
            return this.f24690d;
        }

        public final mf d() {
            return this.f24691e;
        }

        public final yf e() {
            return this.f24689c;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public static final class c extends kotlin.jvm.internal.s implements jk.a<dd> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c() {
            super(0);
            hl.this = r1;
        }

        @Override // jk.a
        /* renamed from: a */
        public final dd invoke() {
            return hl.this.c();
        }
    }

    /* loaded from: classes4.dex */
    public static final class d implements qd {

        /* renamed from: b */
        final /* synthetic */ f1 f24694b;

        d(f1 f1Var) {
            hl.this = r1;
            this.f24694b = f1Var;
        }

        @Override // com.ironsource.qd
        public pd a(boolean z10, sd listener) {
            kotlin.jvm.internal.r.g(listener, "listener");
            w1 a10 = hl.this.h().a(z10, this.f24694b);
            return new pd(nm.f26352r.c(), new w2(hl.this.g(), a10, e2.b.MEDIATION), a10, listener, null, null, null, null, 240, null);
        }
    }

    public hl(LevelPlay.AdFormat adFormat, String adUnitId, o1 adTools, ed fullscreenAdControllerFactory, x1 adUnitDataFactory, yf mediationServicesProvider, q9 currentTimeProvider, mf idFactory) {
        xj.j a10;
        kotlin.jvm.internal.r.g(adFormat, "adFormat");
        kotlin.jvm.internal.r.g(adUnitId, "adUnitId");
        kotlin.jvm.internal.r.g(adTools, "adTools");
        kotlin.jvm.internal.r.g(fullscreenAdControllerFactory, "fullscreenAdControllerFactory");
        kotlin.jvm.internal.r.g(adUnitDataFactory, "adUnitDataFactory");
        kotlin.jvm.internal.r.g(mediationServicesProvider, "mediationServicesProvider");
        kotlin.jvm.internal.r.g(currentTimeProvider, "currentTimeProvider");
        kotlin.jvm.internal.r.g(idFactory, "idFactory");
        this.f24675a = adFormat;
        this.f24676b = adUnitId;
        this.f24677c = adTools;
        this.f24678d = fullscreenAdControllerFactory;
        this.f24679e = adUnitDataFactory;
        this.f24680f = mediationServicesProvider;
        this.f24681g = currentTimeProvider;
        a10 = xj.l.a(new c());
        this.f24682h = a10;
        UUID a11 = idFactory.a();
        this.f24684j = a11;
        this.f24685k = new gd(this, null, 2, null);
        adTools.e().a(new o(com.unity3d.mediation.a.a(adFormat), a11, adUnitId));
    }

    public final dd c() {
        f1 f1Var = new f1(com.unity3d.mediation.a.a(this.f24675a), this.f24684j, this.f24676b, null, this.f24680f.o().a(), 8, null);
        d dVar = new d(f1Var);
        ac e10 = this.f24677c.e();
        o1 o1Var = this.f24677c;
        e10.a(new c2(o1Var, f1Var, o1Var.b(this.f24675a, this.f24676b).b().b()));
        return this.f24678d.a(this, this.f24677c, f1Var, dVar);
    }

    @Override // com.ironsource.fd
    public void b() {
        this.f24677c.d(new zy(this));
    }

    @Override // com.ironsource.fd
    public void onAdClicked() {
        this.f24677c.d(new sy(this));
    }

    @Override // com.ironsource.fd
    public void onAdClosed() {
        this.f24677c.d(new xy(this));
    }

    @Override // com.ironsource.fd
    public void onAdInfoChanged(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        this.f24677c.d(new ez(this, adInfo));
    }

    @Override // com.ironsource.fd
    public void onAdLoadFailed(LevelPlayAdError error) {
        kotlin.jvm.internal.r.g(error, "error");
        this.f24677c.d(new cz(this, error));
    }

    @Override // com.ironsource.fd
    public void onAdLoaded(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        this.f24677c.d(new ry(this, adInfo));
    }

    public /* synthetic */ hl(LevelPlay.AdFormat adFormat, String str, o1 o1Var, ed edVar, x1 x1Var, yf yfVar, q9 q9Var, mf mfVar, int i10, kotlin.jvm.internal.j jVar) {
        this(adFormat, str, o1Var, edVar, x1Var, (i10 & 32) != 0 ? nm.f26352r.d() : yfVar, q9Var, mfVar);
    }

    public static final void b(hl this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.f24677c.e().f().a();
        this$0.f24685k.loadAd();
    }

    public static final void c(hl this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.f24685k.onAdClicked();
    }

    @Override // com.ironsource.fd
    public void a() {
        this.f24677c.d(new bz(this));
    }

    public final dd d() {
        return (dd) this.f24682h.getValue();
    }

    public final LevelPlay.AdFormat e() {
        return this.f24675a;
    }

    public final UUID f() {
        return this.f24684j;
    }

    public final o1 g() {
        return this.f24677c;
    }

    public final x1 h() {
        return this.f24679e;
    }

    public final String i() {
        return this.f24676b;
    }

    public final q9 j() {
        return this.f24681g;
    }

    public final ed k() {
        return this.f24678d;
    }

    public final il l() {
        return this.f24683i;
    }

    public final yf m() {
        return this.f24680f;
    }

    public final boolean n() {
        j1 d10 = this.f24685k.d();
        this.f24677c.e().e().a(Boolean.valueOf(d10.a()), d10 instanceof j1.a ? ((j1.a) d10).c() : null);
        return d10.a();
    }

    public final void o() {
        this.f24686l = new ib();
        this.f24677c.d(new vy(this));
    }

    public final void p() {
        a(new ld(this, this.f24681g));
        d().i();
    }

    public static final void a(Activity activity, hl this$0, String str) {
        kotlin.jvm.internal.r.g(activity, "$activity");
        kotlin.jvm.internal.r.g(this$0, "this$0");
        ContextProvider.getInstance().updateActivity(activity);
        this$0.f24677c.e().h().d();
        this$0.f24685k.a(activity, str);
    }

    public static final void b(hl this$0, LevelPlayAdError error) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(error, "$error");
        this$0.f24685k.a(error);
    }

    public static final void c(hl this$0, LevelPlayAdError error) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(error, "$error");
        this$0.f24685k.onAdLoadFailed(error);
    }

    public static final void d(hl this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.f24685k.onAdClosed();
    }

    public static final void e(hl this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.f24685k.b();
    }

    public static final void f(hl this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.f24685k.a();
    }

    public static final void b(hl this$0, LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(adInfo, "$adInfo");
        this$0.f24685k.onAdInfoChanged(adInfo);
    }

    public static final void c(hl this$0, LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(adInfo, "$adInfo");
        this$0.f24685k.onAdLoaded(adInfo);
    }

    public final void a(Activity activity, String str) {
        kotlin.jvm.internal.r.g(activity, "activity");
        this.f24677c.d(new dz(activity, this, str));
    }

    public final void a(gd.a status) {
        kotlin.jvm.internal.r.g(status, "status");
        this.f24685k = new gd(this, status);
    }

    public static final void a(hl this$0, long j10) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.f24677c.e().f().a(j10);
    }

    public static final void a(hl this$0, long j10, LevelPlayAdError levelPlayAdError) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.f24677c.e().f().a(j10, levelPlayAdError != null ? levelPlayAdError.getErrorCode() : 0, (levelPlayAdError == null || (r4 = levelPlayAdError.getErrorMessage()) == null) ? "" : "");
    }

    public static final void a(hl this$0, LevelPlayAdError error) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(error, "$error");
        this$0.f24677c.e().h().a(error);
    }

    public static /* synthetic */ void a(hl hlVar, LevelPlayAdError levelPlayAdError, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        hlVar.a(levelPlayAdError, j10);
    }

    public static final void a(hl this$0, LevelPlayAdError error, LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(error, "$error");
        kotlin.jvm.internal.r.g(adInfo, "$adInfo");
        il ilVar = this$0.f24683i;
        if (ilVar != null) {
            ilVar.onAdDisplayFailed(error, adInfo);
        }
    }

    public static final void a(hl this$0, LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(adInfo, "$adInfo");
        il ilVar = this$0.f24683i;
        if (ilVar != null) {
            ilVar.onAdLoaded(adInfo);
        }
    }

    public static final void a(hl this$0, LevelPlayReward reward) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(reward, "$reward");
        il ilVar = this$0.f24683i;
        if (ilVar != null) {
            ilVar.onAdRewarded(reward, this$0.f24685k.c());
        }
    }

    public final void a(il ilVar) {
        this.f24683i = ilVar;
    }

    public final void a(od state) {
        kotlin.jvm.internal.r.g(state, "state");
        this.f24685k = state;
    }

    @Override // com.ironsource.fd
    public void a(LevelPlayAdError error) {
        kotlin.jvm.internal.r.g(error, "error");
        this.f24677c.d(new az(this, error));
    }

    public final void a(LevelPlayAdError levelPlayAdError, long j10) {
        IronLog ironLog = IronLog.INTERNAL;
        o1 o1Var = this.f24677c;
        ironLog.verbose(o1.a(o1Var, "onAdLoadFailed error: " + levelPlayAdError, (String) null, 2, (Object) null));
        this.f24677c.d(new qy(this, j10, levelPlayAdError));
        this.f24677c.e(new yy(levelPlayAdError, this));
    }

    public static final void a(LevelPlayAdError levelPlayAdError, hl this$0) {
        il ilVar;
        kotlin.jvm.internal.r.g(this$0, "this$0");
        if (levelPlayAdError == null || (ilVar = this$0.f24683i) == null) {
            return;
        }
        ilVar.onAdLoadFailed(levelPlayAdError);
    }

    public final void a(LevelPlayAdError error, LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(error, "error");
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        IronLog ironLog = IronLog.INTERNAL;
        o1 o1Var = this.f24677c;
        ironLog.verbose(o1.a(o1Var, "onAdDisplayFailed error: " + error + ", adInfo: " + adInfo, (String) null, 2, (Object) null));
        this.f24677c.d(new ty(this, error));
        this.f24677c.e(new uy(this, error, adInfo));
    }

    public final void a(LevelPlayAdInfo adInfo) {
        kotlin.jvm.internal.r.g(adInfo, "adInfo");
        IronLog ironLog = IronLog.INTERNAL;
        o1 o1Var = this.f24677c;
        ironLog.verbose(o1.a(o1Var, "onAdLoaded adInfo: " + adInfo, (String) null, 2, (Object) null));
        this.f24677c.d(new fz(this, ib.a(this.f24686l)));
        this.f24677c.e(new gz(this, adInfo));
    }

    @Override // com.ironsource.fd
    public void a(LevelPlayReward reward) {
        kotlin.jvm.internal.r.g(reward, "reward");
        IronLog ironLog = IronLog.INTERNAL;
        o1 o1Var = this.f24677c;
        ironLog.verbose(o1.a(o1Var, "onAdRewarded adInfo: " + this.f24685k.c() + " reward: " + reward, (String) null, 2, (Object) null));
        this.f24677c.e(new wy(this, reward));
    }

    public final void a(String message) {
        kotlin.jvm.internal.r.g(message, "message");
        gv h10 = this.f24677c.e().h();
        h10.f("Fullscreen Ad Internal - " + message);
    }
}

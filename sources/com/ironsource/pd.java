package com.ironsource;

import android.app.Activity;
import com.ironsource.e2;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.q9;
import com.ironsource.sl;
import com.ironsource.vt;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import kotlin.time.DurationUnit;
import rk.a;
/* loaded from: classes4.dex */
public final class pd implements id {

    /* renamed from: a */
    private final nm f26634a;

    /* renamed from: b */
    private final w2 f26635b;

    /* renamed from: c */
    private final w1 f26636c;

    /* renamed from: d */
    private final sd f26637d;

    /* renamed from: e */
    private final jk.q<b0, h0, id, hd> f26638e;

    /* renamed from: f */
    private final vt f26639f;

    /* renamed from: g */
    private final q9 f26640g;

    /* renamed from: h */
    private a f26641h;

    /* renamed from: i */
    private y1 f26642i;

    /* renamed from: j */
    private final zv f26643j;

    /* renamed from: k */
    private vt.a f26644k;

    /* renamed from: l */
    private Long f26645l;

    /* loaded from: classes4.dex */
    public interface a {
        void a();

        void a(IronSourceError ironSourceError);

        void a(LevelPlayAdInfo levelPlayAdInfo);

        void b(LevelPlayAdInfo levelPlayAdInfo);
    }

    /* loaded from: classes4.dex */
    public static final class b implements gw {
        b() {
            pd.this = r1;
        }

        @Override // com.ironsource.gw
        public void a(int i10, String errorReason) {
            Long l10;
            kotlin.jvm.internal.r.g(errorReason, "errorReason");
            Long l11 = pd.this.f26645l;
            if (l11 != null) {
                l10 = Long.valueOf(pd.this.f26640g.a() - l11.longValue());
            } else {
                l10 = null;
            }
            pd.this.f26635b.e().e().a(l10 != null ? l10.longValue() : 0L, i10, errorReason, pd.this.f26636c.u());
            a aVar = pd.this.f26641h;
            if (aVar != null) {
                aVar.a(new IronSourceError(i10, errorReason));
            }
        }

        @Override // com.ironsource.gw
        public void b(a0 instance) {
            Long l10;
            long j10;
            kotlin.jvm.internal.r.g(instance, "instance");
            Long l11 = pd.this.f26645l;
            if (l11 != null) {
                pd pdVar = pd.this;
                l10 = Long.valueOf(pdVar.f26640g.a() - l11.longValue());
            } else {
                l10 = null;
            }
            am e10 = pd.this.f26635b.e().e();
            if (l10 != null) {
                j10 = l10.longValue();
            } else {
                j10 = 0;
            }
            e10.a(j10, pd.this.f26636c.u());
            pd.this.e();
            a aVar = pd.this.f26641h;
            if (aVar != null) {
                aVar.b(instance.e());
            }
        }

        @Override // com.ironsource.gw
        public void a(a0 instance) {
            kotlin.jvm.internal.r.g(instance, "instance");
            pd.this.f26635b.e().a().e(pd.this.c());
            pd.this.e();
            a aVar = pd.this.f26641h;
            if (aVar != null) {
                aVar.a(instance.e());
            }
        }
    }

    /* loaded from: classes4.dex */
    public /* synthetic */ class c extends kotlin.jvm.internal.o implements jk.q<b0, h0, id, hd> {
        c(Object obj) {
            super(3, obj, pd.class, "createAdInstance", "createAdInstance(Lcom/unity3d/mediation/internal/ads/controllers/adunits/adinstances/AdInstanceData;Lcom/unity3d/mediation/internal/ads/controllers/adunits/adinstances/AdInstancePayload;Lcom/unity3d/mediation/internal/ads/controllers/adunits/adinstances/listeners/FullscreenAdInstanceListener;)Lcom/unity3d/mediation/internal/ads/controllers/adunits/adinstances/FullscreenAdInstance;", 0);
        }

        @Override // jk.q
        /* renamed from: a */
        public final hd invoke(b0 p02, h0 p12, id p22) {
            kotlin.jvm.internal.r.g(p02, "p0");
            kotlin.jvm.internal.r.g(p12, "p1");
            kotlin.jvm.internal.r.g(p22, "p2");
            return ((pd) this.receiver).a(p02, p12, p22);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public pd(nm mediationServices, w2 adUnitTools, w1 adUnitData, sd fullscreenListener, aw awVar, jk.q<? super b0, ? super h0, ? super id, hd> qVar, vt taskScheduler, q9 currentTimeProvider) {
        kotlin.jvm.internal.r.g(mediationServices, "mediationServices");
        kotlin.jvm.internal.r.g(adUnitTools, "adUnitTools");
        kotlin.jvm.internal.r.g(adUnitData, "adUnitData");
        kotlin.jvm.internal.r.g(fullscreenListener, "fullscreenListener");
        kotlin.jvm.internal.r.g(taskScheduler, "taskScheduler");
        kotlin.jvm.internal.r.g(currentTimeProvider, "currentTimeProvider");
        this.f26634a = mediationServices;
        this.f26635b = adUnitTools;
        this.f26636c = adUnitData;
        this.f26637d = fullscreenListener;
        this.f26638e = qVar;
        this.f26639f = taskScheduler;
        this.f26640g = currentTimeProvider;
        this.f26643j = a(awVar);
    }

    public static final a0 a(pd this$0, b0 instanceData, h0 adInstancePayload) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(instanceData, "instanceData");
        kotlin.jvm.internal.r.g(adInstancePayload, "adInstancePayload");
        jk.q qVar = this$0.f26638e;
        if (qVar == null) {
            qVar = new c(this$0);
        }
        return (a0) qVar.invoke(instanceData, adInstancePayload, this$0);
    }

    public final String c() {
        return this.f26636c.l();
    }

    public static final void h(pd this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        a aVar = this$0.f26641h;
        if (aVar != null) {
            aVar.a();
        }
        this$0.f26643j.b();
    }

    public /* synthetic */ pd(nm nmVar, w2 w2Var, w1 w1Var, sd sdVar, aw awVar, jk.q qVar, vt vtVar, q9 q9Var, int i10, kotlin.jvm.internal.j jVar) {
        this(nmVar, w2Var, w1Var, sdVar, (i10 & 16) != 0 ? null : awVar, (i10 & 32) != 0 ? null : qVar, (i10 & 64) != 0 ? new me(ne.a(w2Var.a())) : vtVar, (i10 & 128) != 0 ? new q9.a() : q9Var);
    }

    private final gw a() {
        return new b();
    }

    private final sl<xj.e0> d() {
        if (this.f26643j.c()) {
            if (this.f26634a.y().a(c(), b()).d()) {
                return new sl.a(new IronSourceError(IronSourceError.ERROR_PLACEMENT_CAPPED, "placement " + c() + " is capped"));
            } else if (this.f26634a.u().a(this.f26636c.b().c()).d()) {
                return new sl.a(new IronSourceError(IronSourceError.ERROR_AD_UNIT_CAPPED, "adUnitId " + this.f26636c.b().c() + " is capped"));
            } else {
                return new sl.b(xj.e0.f54843a);
            }
        }
        return new sl.a(new IronSourceError(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "show called while ad unit is not ready to show"));
    }

    public final void e() {
        vt.a aVar = this.f26644k;
        if (aVar != null) {
            aVar.a();
        }
        long b10 = this.f26635b.b(b());
        vt vtVar = this.f26639f;
        c00 c00Var = new c00(this);
        a.C0692a c0692a = rk.a.f51954b;
        this.f26644k = vtVar.a(c00Var, rk.c.s(b10, DurationUnit.MILLISECONDS));
    }

    private final void f() {
        String c10 = c();
        if (c10.length() > 0) {
            this.f26634a.a().b(c10, b());
            l8 a10 = this.f26634a.y().a(c10, b());
            if (a10.d()) {
                this.f26635b.e().a().b(c10, a10.e());
            }
        }
    }

    public final hd a(b0 b0Var, h0 h0Var, id idVar) {
        return new hd(new w2(this.f26635b, e2.b.PROVIDER), b0Var, h0Var, idVar);
    }

    private final LevelPlay.AdFormat b() {
        return this.f26636c.b().d();
    }

    @Override // com.ironsource.e0
    public void b(a0 instance) {
        kotlin.jvm.internal.r.g(instance, "instance");
        this.f26643j.b(instance);
        this.f26635b.e().a().g(c());
        this.f26634a.e().b(com.unity3d.mediation.a.a(b()));
    }

    @Override // com.ironsource.id
    public void b(hd fullscreenInstance) {
        kotlin.jvm.internal.r.g(fullscreenInstance, "fullscreenInstance");
        this.f26635b.e().a().b(c());
        this.f26637d.onClosed();
    }

    private final zv a(aw awVar) {
        gw a10 = a();
        return awVar != null ? awVar.a(a10) : new zv(this.f26635b, this.f26636c, a10);
    }

    public final void a(Activity activity, y1 displayListener) {
        kotlin.jvm.internal.r.g(activity, "activity");
        kotlin.jvm.internal.r.g(displayListener, "displayListener");
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(o1.a(this.f26635b, (String) null, (String) null, 3, (Object) null));
        this.f26642i = displayListener;
        this.f26635b.e().a().a(activity, c());
        sl<xj.e0> d10 = d();
        if (d10 instanceof sl.a) {
            IronSourceError b10 = ((sl.a) d10).b();
            ironLog.verbose(o1.a(this.f26635b, b10.getErrorMessage(), (String) null, 2, (Object) null));
            this.f26635b.e().a().a(c(), b10.getErrorCode(), b10.getErrorMessage(), "");
            displayListener.b(b10);
            return;
        }
        vt.a aVar = this.f26644k;
        if (aVar != null) {
            aVar.a();
        }
        this.f26643j.a(new jd(activity));
    }

    @Override // com.ironsource.e0
    public void a(a0 instance) {
        kotlin.jvm.internal.r.g(instance, "instance");
        this.f26635b.e().a().a(c());
        this.f26637d.c();
    }

    @Override // com.ironsource.id
    public void a(hd fullscreenInstance) {
        kotlin.jvm.internal.r.g(fullscreenInstance, "fullscreenInstance");
        this.f26635b.e().a().l(c());
        y1 y1Var = this.f26642i;
        if (y1Var != null) {
            y1Var.b();
        }
        f();
        this.f26634a.w().b(this.f26636c.b().c());
    }

    @Override // com.ironsource.id
    public void a(hd fullscreenInstance, IronSourceError error) {
        kotlin.jvm.internal.r.g(fullscreenInstance, "fullscreenInstance");
        kotlin.jvm.internal.r.g(error, "error");
        IronLog.INTERNAL.verbose(o1.a(this.f26635b, error.toString(), (String) null, 2, (Object) null));
        this.f26635b.e().a().a(c(), error.getErrorCode(), error.getErrorMessage(), "");
        y1 y1Var = this.f26642i;
        if (y1Var != null) {
            y1Var.b(error);
        }
    }

    @Override // com.ironsource.id
    public void a(hd fullscreenInstance, LevelPlayReward reward) {
        kotlin.jvm.internal.r.g(fullscreenInstance, "fullscreenInstance");
        kotlin.jvm.internal.r.g(reward, "reward");
        IronLog.INTERNAL.verbose(o1.a(this.f26635b, fullscreenInstance.p(), (String) null, 2, (Object) null));
        this.f26637d.a(reward);
    }

    public final void a(a loadListener) {
        kotlin.jvm.internal.r.g(loadListener, "loadListener");
        IronLog.INTERNAL.verbose(o1.a(this.f26635b, (String) null, (String) null, 3, (Object) null));
        this.f26641h = loadListener;
        this.f26645l = Long.valueOf(this.f26640g.a());
        this.f26635b.a(new r1(this.f26636c.b()));
        d00 d00Var = new d00(this);
        this.f26635b.e().e().a(this.f26636c.u());
        this.f26643j.a(d00Var);
    }
}

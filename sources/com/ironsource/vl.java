package com.ironsource;

import android.content.Context;
import com.ironsource.ag;
import com.ironsource.e2;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.lj;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.nm;
import com.ironsource.tq;
import com.ironsource.xh;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayConfiguration;
import com.unity3d.mediation.LevelPlayInitError;
import com.unity3d.mediation.LevelPlayInitListener;
import com.unity3d.mediation.LevelPlayInitRequest;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes4.dex */
public final class vl {

    /* renamed from: a */
    public static final vl f28126a = new vl();

    /* renamed from: b */
    private static final wl f28127b = new wl();

    /* renamed from: c */
    private static final boolean f28128c = false;

    /* loaded from: classes4.dex */
    public static final class a implements rr {

        /* renamed from: a */
        final /* synthetic */ LevelPlayInitRequest f28129a;

        /* renamed from: b */
        final /* synthetic */ Context f28130b;

        /* renamed from: c */
        final /* synthetic */ ib f28131c;

        /* renamed from: d */
        final /* synthetic */ LevelPlayInitListener f28132d;

        a(LevelPlayInitRequest levelPlayInitRequest, Context context, ib ibVar, LevelPlayInitListener levelPlayInitListener) {
            this.f28129a = levelPlayInitRequest;
            this.f28130b = context;
            this.f28131c = ibVar;
            this.f28132d = levelPlayInitListener;
        }

        @Override // com.ironsource.rr
        public void a(lr sdkConfig) {
            kotlin.jvm.internal.r.g(sdkConfig, "sdkConfig");
            vl.f28127b.a(new k10(this.f28129a, sdkConfig, this.f28130b, this.f28131c, this.f28132d));
        }

        @Override // com.ironsource.rr
        public void a(nr error) {
            kotlin.jvm.internal.r.g(error, "error");
            vl.f28127b.a(new j10(this.f28132d, this.f28131c, error));
        }

        public static final void a(LevelPlayInitListener levelPlayInitListener, ib initDuration, nr error) {
            kotlin.jvm.internal.r.g(initDuration, "$initDuration");
            kotlin.jvm.internal.r.g(error, "$error");
            vl.f28126a.a(levelPlayInitListener, initDuration, error);
        }

        public static final void a(LevelPlayInitRequest initRequest, lr sdkConfig, Context context, ib initDuration, LevelPlayInitListener levelPlayInitListener) {
            kotlin.jvm.internal.r.g(initRequest, "$initRequest");
            kotlin.jvm.internal.r.g(sdkConfig, "$sdkConfig");
            kotlin.jvm.internal.r.g(context, "$context");
            kotlin.jvm.internal.r.g(initDuration, "$initDuration");
            vl.f28126a.a(initRequest, sdkConfig, context, initDuration, levelPlayInitListener);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements rr {

        /* renamed from: a */
        final /* synthetic */ LevelPlayInitRequest f28133a;

        /* renamed from: b */
        final /* synthetic */ Context f28134b;

        /* renamed from: c */
        final /* synthetic */ ib f28135c;

        /* renamed from: d */
        final /* synthetic */ LevelPlayInitListener f28136d;

        b(LevelPlayInitRequest levelPlayInitRequest, Context context, ib ibVar, LevelPlayInitListener levelPlayInitListener) {
            this.f28133a = levelPlayInitRequest;
            this.f28134b = context;
            this.f28135c = ibVar;
            this.f28136d = levelPlayInitListener;
        }

        @Override // com.ironsource.rr
        public void a(lr sdkConfig) {
            kotlin.jvm.internal.r.g(sdkConfig, "sdkConfig");
            vl.f28127b.a(new m10(this.f28133a, sdkConfig, this.f28134b, this.f28135c, this.f28136d));
        }

        @Override // com.ironsource.rr
        public void a(nr error) {
            kotlin.jvm.internal.r.g(error, "error");
            vl.f28127b.a(new l10(this.f28136d, this.f28135c, error));
        }

        public static final void a(LevelPlayInitListener levelPlayInitListener, ib initDuration, nr error) {
            kotlin.jvm.internal.r.g(initDuration, "$initDuration");
            kotlin.jvm.internal.r.g(error, "$error");
            vl.f28126a.a(levelPlayInitListener, initDuration, error);
        }

        public static final void a(LevelPlayInitRequest initRequest, lr sdkConfig, Context context, ib initDuration, LevelPlayInitListener levelPlayInitListener) {
            kotlin.jvm.internal.r.g(initRequest, "$initRequest");
            kotlin.jvm.internal.r.g(sdkConfig, "$sdkConfig");
            kotlin.jvm.internal.r.g(context, "$context");
            kotlin.jvm.internal.r.g(initDuration, "$initDuration");
            vl.f28126a.a(initRequest, sdkConfig, context, initDuration, levelPlayInitListener);
        }
    }

    /* loaded from: classes4.dex */
    public static final class c extends kotlin.jvm.internal.s implements jk.a<xj.e0> {

        /* renamed from: a */
        final /* synthetic */ fl f28137a;

        /* renamed from: b */
        final /* synthetic */ ib f28138b;

        /* renamed from: c */
        final /* synthetic */ long f28139c;

        /* renamed from: d */
        final /* synthetic */ LevelPlayInitListener f28140d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(fl flVar, ib ibVar, long j10, LevelPlayInitListener levelPlayInitListener) {
            super(0);
            this.f28137a = flVar;
            this.f28138b = ibVar;
            this.f28139c = j10;
            this.f28140d = levelPlayInitListener;
        }

        public final void a() {
            vl.f28126a.a(this.f28137a, this.f28138b, this.f28139c, this.f28140d);
        }

        @Override // jk.a
        public /* bridge */ /* synthetic */ xj.e0 invoke() {
            a();
            return xj.e0.f54843a;
        }
    }

    private vl() {
    }

    private final void a(long j10, jk.a<xj.e0> aVar) {
        if (nm.f26352r.d().t().c() || j10 <= 0) {
            aVar.invoke();
        } else {
            f28127b.a(aVar, j10);
        }
    }

    public static final void b(Context context, LevelPlayInitRequest initRequest, LevelPlayInitListener levelPlayInitListener) {
        kotlin.jvm.internal.r.g(context, "$context");
        kotlin.jvm.internal.r.g(initRequest, "$initRequest");
        f28126a.c(context, initRequest, levelPlayInitListener);
    }

    private final void c(Context context, LevelPlayInitRequest levelPlayInitRequest, LevelPlayInitListener levelPlayInitListener) {
        List M;
        IronLog ironLog = IronLog.API;
        ironLog.info("LevelPlay.init() appkey: " + levelPlayInitRequest.getAppKey() + ", userId: " + levelPlayInitRequest.getUserId() + ", legacyAdFormats: " + levelPlayInitRequest.getLegacyAdFormats() + ", context: " + context.getClass().getSimpleName());
        ib ibVar = new ib();
        wl wlVar = f28127b;
        LevelPlay.AdFormat[] adFormatArr = (LevelPlay.AdFormat[]) levelPlayInitRequest.getLegacyAdFormats().toArray(new LevelPlay.AdFormat[0]);
        M = yj.n.M(wlVar.a((LevelPlay.AdFormat[]) Arrays.copyOf(adFormatArr, adFormatArr.length)));
        sr srVar = new sr(levelPlayInitRequest.getAppKey(), levelPlayInitRequest.getUserId(), M);
        srVar.e().isEmpty();
        zr.f28689a.a(context, srVar, new a(levelPlayInitRequest, context, ibVar, levelPlayInitListener));
    }

    public final void a(Context context, LevelPlayInitRequest initRequest, LevelPlayInitListener levelPlayInitListener) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(initRequest, "initRequest");
        f28127b.d(new g10(context, initRequest, levelPlayInitListener));
    }

    public final void a(fl flVar, ib ibVar, long j10, LevelPlayInitListener levelPlayInitListener) {
        nm.f26352r.a().D().d();
        long a10 = ib.a(ibVar);
        wl wlVar = f28127b;
        wlVar.a(a10, flVar.f(), j10);
        wlVar.e(new i10(levelPlayInitListener, flVar));
    }

    public static final void a(nr error, LevelPlayInitListener levelPlayInitListener) {
        kotlin.jvm.internal.r.g(error, "$error");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("LevelPlayInitListener.LevelPlayInitError() error: " + error);
        if (levelPlayInitListener != null) {
            levelPlayInitListener.onInitFailed(new LevelPlayInitError(error));
        }
    }

    public static /* synthetic */ void a(vl vlVar, Context context, LevelPlayInitRequest levelPlayInitRequest, LevelPlayInitListener levelPlayInitListener, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            levelPlayInitListener = null;
        }
        vlVar.a(context, levelPlayInitRequest, levelPlayInitListener);
    }

    public static final void a(LevelPlayInitListener levelPlayInitListener, fl levelPlayConfig) {
        kotlin.jvm.internal.r.g(levelPlayConfig, "$levelPlayConfig");
        IronLog.CALLBACK.info("LevelPlayInitListener.onInitSuccess()");
        if (levelPlayInitListener != null) {
            levelPlayInitListener.onInitSuccess(new LevelPlayConfiguration(levelPlayConfig.j()));
        }
    }

    public final void a(LevelPlayInitListener levelPlayInitListener, ib ibVar, nr nrVar) {
        long a10 = ib.a(ibVar);
        wl wlVar = f28127b;
        wlVar.a(nrVar, a10);
        wlVar.e(new h10(nrVar, levelPlayInitListener));
    }

    private final void a(LevelPlayInitRequest levelPlayInitRequest, fl flVar) {
        LevelPlay.AdFormat adFormat = LevelPlay.AdFormat.REWARDED;
        if (a(levelPlayInitRequest, adFormat) && flVar.d().c().f() != null) {
            tq.a aVar = tq.f27832z;
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
            tq a10 = aVar.a(new f1(ad_unit, mf.f26096a.a(), "", null, null, 24, null), flVar, true);
            List<ao> c10 = flVar.c(adFormat);
            e2.b bVar = e2.b.MEDIATION;
            new yp(new w2(new o1(ad_unit, bVar), a10, bVar), adFormat, c10, a10).a();
        }
        LevelPlay.AdFormat adFormat2 = LevelPlay.AdFormat.INTERSTITIAL;
        if (a(levelPlayInitRequest, adFormat2) && flVar.d().c().d() != null) {
            lj.a aVar2 = lj.f25189z;
            IronSource.AD_UNIT ad_unit2 = IronSource.AD_UNIT.INTERSTITIAL;
            lj a11 = aVar2.a(new f1(ad_unit2, mf.f26096a.a(), "", null, null, 24, null), flVar, true);
            List<ao> c11 = flVar.c(adFormat2);
            e2.b bVar2 = e2.b.MEDIATION;
            new yp(new w2(new o1(ad_unit2, bVar2), a11, bVar2), adFormat2, c11, a11).a();
        }
        LevelPlay.AdFormat adFormat3 = LevelPlay.AdFormat.BANNER;
        if (!a(levelPlayInitRequest, adFormat3) || flVar.d().c().c() == null) {
            return;
        }
        m6 a12 = m6.f25307z.a(new j6(), flVar, true);
        List<ao> c12 = flVar.c(adFormat3);
        IronSource.AD_UNIT ad_unit3 = IronSource.AD_UNIT.BANNER;
        e2.b bVar3 = e2.b.MEDIATION;
        new yp(new w2(new o1(ad_unit3, bVar3), a12, bVar3), adFormat3, c12, a12).a();
    }

    public final void a(LevelPlayInitRequest levelPlayInitRequest, lr lrVar, Context context, ib ibVar, LevelPlayInitListener levelPlayInitListener) {
        nm.b bVar = nm.f26352r;
        xh.a D = bVar.a().D();
        fl flVar = new fl(lrVar);
        if (flVar.k()) {
            f28127b.a(context);
        }
        ag.a a10 = bVar.a().a();
        wl wlVar = f28127b;
        flVar.b(wlVar).a(a10);
        flVar.a(wlVar).a(bVar.a().w());
        flVar.c(wlVar).a(bVar.a().A());
        vl vlVar = f28126a;
        vlVar.a(levelPlayInitRequest, flVar);
        long b10 = bVar.d().d().b();
        vlVar.a(b10, new c(flVar, ibVar, b10, levelPlayInitListener));
        D.a(flVar);
        if (lrVar.a().e()) {
            new fq(null, null, null, IronSourceThreadManager.INSTANCE.getThreadPoolExecutor(), 7, null).c(context);
        }
    }

    private final boolean a(LevelPlayInitRequest levelPlayInitRequest, LevelPlay.AdFormat adFormat) {
        return !levelPlayInitRequest.getLegacyAdFormats().contains(adFormat);
    }
}

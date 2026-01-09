package com.ironsource;

import android.app.Activity;
import com.ironsource.bi;
import com.ironsource.j3;
import com.ironsource.m3;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.unity3d.ironsourceads.rewarded.RewardedAdInfo;
import java.util.Map;
/* loaded from: classes4.dex */
public final class nq implements cd {

    /* renamed from: a */
    private sj f26392a;

    /* renamed from: b */
    private a1 f26393b;

    /* renamed from: c */
    private x4 f26394c;

    /* renamed from: d */
    private q3 f26395d;

    /* renamed from: e */
    private nn f26396e;

    /* renamed from: f */
    private vu f26397f;

    /* renamed from: g */
    private bi f26398g;

    /* renamed from: h */
    private bi.a f26399h;

    /* renamed from: i */
    private final Map<String, nq> f26400i;

    /* renamed from: j */
    private RewardedAdInfo f26401j;

    /* renamed from: k */
    private oq f26402k;

    public nq(sj adInstance, a1 adNetworkShow, x4 auctionDataReporter, q3 analytics, nn networkDestroyAPI, vu threadManager, bi sessionDepthService, bi.a sessionDepthServiceEditor, Map<String, nq> retainer) {
        kotlin.jvm.internal.r.g(adInstance, "adInstance");
        kotlin.jvm.internal.r.g(adNetworkShow, "adNetworkShow");
        kotlin.jvm.internal.r.g(auctionDataReporter, "auctionDataReporter");
        kotlin.jvm.internal.r.g(analytics, "analytics");
        kotlin.jvm.internal.r.g(networkDestroyAPI, "networkDestroyAPI");
        kotlin.jvm.internal.r.g(threadManager, "threadManager");
        kotlin.jvm.internal.r.g(sessionDepthService, "sessionDepthService");
        kotlin.jvm.internal.r.g(sessionDepthServiceEditor, "sessionDepthServiceEditor");
        kotlin.jvm.internal.r.g(retainer, "retainer");
        this.f26392a = adInstance;
        this.f26393b = adNetworkShow;
        this.f26394c = auctionDataReporter;
        this.f26395d = analytics;
        this.f26396e = networkDestroyAPI;
        this.f26397f = threadManager;
        this.f26398g = sessionDepthService;
        this.f26399h = sessionDepthServiceEditor;
        this.f26400i = retainer;
        String f10 = adInstance.f();
        kotlin.jvm.internal.r.f(f10, "adInstance.instanceId");
        String e10 = this.f26392a.e();
        kotlin.jvm.internal.r.f(e10, "adInstance.id");
        this.f26401j = new RewardedAdInfo(f10, e10);
        ad adVar = new ad();
        this.f26392a.a(adVar);
        adVar.a(this);
    }

    public static final void d(nq this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        oq oqVar = this$0.f26402k;
        if (oqVar != null) {
            oqVar.onUserEarnedReward();
        }
    }

    public static final void e(nq this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        oq oqVar = this$0.f26402k;
        if (oqVar != null) {
            oqVar.onRewardedAdShown();
        }
    }

    public final void a() {
        vu.a(this.f26397f, new vz(this), 0L, 2, null);
    }

    public final RewardedAdInfo b() {
        return this.f26401j;
    }

    public final oq c() {
        return this.f26402k;
    }

    protected final void finalize() {
        a();
    }

    @Override // com.ironsource.cd
    public void onAdInstanceDidBecomeVisible() {
        j3.a.f24880a.f(new n3[0]).a(this.f26395d);
    }

    @Override // com.ironsource.cd
    public void onAdInstanceDidClick() {
        j3.a.f24880a.a().a(this.f26395d);
        this.f26397f.a(new sz(this));
    }

    @Override // com.ironsource.cd
    public void onAdInstanceDidDismiss() {
        this.f26400i.remove(this.f26401j.getAdId());
        j3.a.f24880a.a(new n3[0]).a(this.f26395d);
        this.f26397f.a(new rz(this));
    }

    @Override // com.ironsource.cd
    public void onAdInstanceDidReward(String str, int i10) {
        m3.u uVar = new m3.u("Virtual Item");
        m3.t tVar = new m3.t(1);
        m3.q qVar = new m3.q("DefaultRewardedVideo");
        String transId = IronSourceUtils.getTransId(System.currentTimeMillis(), this.f26392a.g());
        kotlin.jvm.internal.r.f(transId, "getTransId(System.curren…illis(), adInstance.name)");
        j3.a.f24880a.c(uVar, tVar, qVar, new m3.y(transId)).a(this.f26395d);
        this.f26397f.a(new qz(this));
    }

    @Override // com.ironsource.cd
    public void onAdInstanceDidShow() {
        bi biVar = this.f26398g;
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
        j3.a.f24880a.b(new m3.w(biVar.a(ad_unit))).a(this.f26395d);
        this.f26399h.b(ad_unit);
        this.f26394c.c("onAdInstanceDidShow");
        this.f26397f.a(new uz(this));
    }

    public /* synthetic */ nq(sj sjVar, a1 a1Var, x4 x4Var, q3 q3Var, nn nnVar, vu vuVar, bi biVar, bi.a aVar, Map map, int i10, kotlin.jvm.internal.j jVar) {
        this(sjVar, a1Var, x4Var, q3Var, (i10 & 16) != 0 ? new on() : nnVar, (i10 & 32) != 0 ? ig.f24794a : vuVar, (i10 & 64) != 0 ? nm.f26352r.d().k() : biVar, (i10 & 128) != 0 ? nm.f26352r.a().e() : aVar, map);
    }

    public static final void b(nq this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        oq oqVar = this$0.f26402k;
        if (oqVar != null) {
            oqVar.onRewardedAdClicked();
        }
    }

    public static final void c(nq this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        oq oqVar = this$0.f26402k;
        if (oqVar != null) {
            oqVar.onRewardedAdDismissed();
        }
    }

    public final void a(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
        this.f26400i.put(this.f26401j.getAdId(), this);
        if (!this.f26393b.a(this.f26392a)) {
            a(wb.f28234a.t());
            return;
        }
        j3.a.f24880a.d(new n3[0]).a(this.f26395d);
        this.f26393b.a(activity, this.f26392a);
    }

    public final boolean d() {
        boolean a10 = this.f26393b.a(this.f26392a);
        j3.a.f24880a.a(a10).a(this.f26395d);
        return a10;
    }

    private final void a(IronSourceError ironSourceError) {
        this.f26400i.remove(this.f26401j.getAdId());
        j3.a.f24880a.a(new m3.j(ironSourceError.getErrorCode()), new m3.k(ironSourceError.getErrorMessage())).a(this.f26395d);
        this.f26397f.a(new tz(this, ironSourceError));
    }

    public static final void a(nq this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        j3.d.f24903a.b().a(this$0.f26395d);
        this$0.f26396e.a(this$0.f26392a);
    }

    public static final void a(nq this$0, IronSourceError error) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(error, "$error");
        oq oqVar = this$0.f26402k;
        if (oqVar != null) {
            oqVar.onRewardedAdFailedToShow(error);
        }
    }

    public final void a(oq oqVar) {
        this.f26402k = oqVar;
    }

    public final void a(RewardedAdInfo rewardedAdInfo) {
        kotlin.jvm.internal.r.g(rewardedAdInfo, "<set-?>");
        this.f26401j = rewardedAdInfo;
    }

    @Override // com.ironsource.cd
    public void a(String str) {
        a(wb.f28234a.c(new IronSourceError(0, str)));
    }
}

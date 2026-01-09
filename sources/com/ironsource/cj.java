package com.ironsource;

import android.app.Activity;
import com.ironsource.bi;
import com.ironsource.j3;
import com.ironsource.m3;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.interstitial.InterstitialAdInfo;
import java.util.Map;
/* loaded from: classes4.dex */
public final class cj implements cd {

    /* renamed from: a */
    private sj f23867a;

    /* renamed from: b */
    private a1 f23868b;

    /* renamed from: c */
    private x4 f23869c;

    /* renamed from: d */
    private q3 f23870d;

    /* renamed from: e */
    private nn f23871e;

    /* renamed from: f */
    private vu f23872f;

    /* renamed from: g */
    private bi f23873g;

    /* renamed from: h */
    private bi.a f23874h;

    /* renamed from: i */
    private final Map<String, cj> f23875i;

    /* renamed from: j */
    private InterstitialAdInfo f23876j;

    /* renamed from: k */
    private dj f23877k;

    public cj(sj adInstance, a1 adNetworkShow, x4 auctionDataReporter, q3 analytics, nn networkDestroyAPI, vu threadManager, bi sessionDepthService, bi.a sessionDepthServiceEditor, Map<String, cj> retainer) {
        kotlin.jvm.internal.r.g(adInstance, "adInstance");
        kotlin.jvm.internal.r.g(adNetworkShow, "adNetworkShow");
        kotlin.jvm.internal.r.g(auctionDataReporter, "auctionDataReporter");
        kotlin.jvm.internal.r.g(analytics, "analytics");
        kotlin.jvm.internal.r.g(networkDestroyAPI, "networkDestroyAPI");
        kotlin.jvm.internal.r.g(threadManager, "threadManager");
        kotlin.jvm.internal.r.g(sessionDepthService, "sessionDepthService");
        kotlin.jvm.internal.r.g(sessionDepthServiceEditor, "sessionDepthServiceEditor");
        kotlin.jvm.internal.r.g(retainer, "retainer");
        this.f23867a = adInstance;
        this.f23868b = adNetworkShow;
        this.f23869c = auctionDataReporter;
        this.f23870d = analytics;
        this.f23871e = networkDestroyAPI;
        this.f23872f = threadManager;
        this.f23873g = sessionDepthService;
        this.f23874h = sessionDepthServiceEditor;
        this.f23875i = retainer;
        String f10 = adInstance.f();
        kotlin.jvm.internal.r.f(f10, "adInstance.instanceId");
        String e10 = this.f23867a.e();
        kotlin.jvm.internal.r.f(e10, "adInstance.id");
        this.f23876j = new InterstitialAdInfo(f10, e10);
        ad adVar = new ad();
        this.f23867a.a(adVar);
        adVar.a(this);
    }

    public static final void d(cj this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        dj djVar = this$0.f23877k;
        if (djVar != null) {
            djVar.onAdInstanceDidShow();
        }
    }

    public final void a() {
        vu.a(this.f23872f, new ax(this), 0L, 2, null);
    }

    public final InterstitialAdInfo b() {
        return this.f23876j;
    }

    public final dj c() {
        return this.f23877k;
    }

    protected final void finalize() {
        a();
    }

    @Override // com.ironsource.cd
    public void onAdInstanceDidBecomeVisible() {
        j3.a.f24880a.f(new n3[0]).a(this.f23870d);
    }

    @Override // com.ironsource.cd
    public void onAdInstanceDidClick() {
        j3.a.f24880a.a().a(this.f23870d);
        this.f23872f.a(new bx(this));
    }

    @Override // com.ironsource.cd
    public void onAdInstanceDidDismiss() {
        this.f23875i.remove(this.f23876j.getAdId());
        j3.a.f24880a.a(new n3[0]).a(this.f23870d);
        this.f23872f.a(new dx(this));
    }

    @Override // com.ironsource.cd
    public void onAdInstanceDidShow() {
        bi biVar = this.f23873g;
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
        j3.a.f24880a.b(new m3.w(biVar.a(ad_unit))).a(this.f23870d);
        this.f23874h.b(ad_unit);
        this.f23869c.c("onAdInstanceDidShow");
        this.f23872f.a(new zw(this));
    }

    public /* synthetic */ cj(sj sjVar, a1 a1Var, x4 x4Var, q3 q3Var, nn nnVar, vu vuVar, bi biVar, bi.a aVar, Map map, int i10, kotlin.jvm.internal.j jVar) {
        this(sjVar, a1Var, x4Var, q3Var, (i10 & 16) != 0 ? new on() : nnVar, (i10 & 32) != 0 ? ig.f24794a : vuVar, (i10 & 64) != 0 ? nm.f26352r.d().k() : biVar, (i10 & 128) != 0 ? nm.f26352r.a().e() : aVar, map);
    }

    public static final void b(cj this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        dj djVar = this$0.f23877k;
        if (djVar != null) {
            djVar.onAdInstanceDidClick();
        }
    }

    public static final void c(cj this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        dj djVar = this$0.f23877k;
        if (djVar != null) {
            djVar.onAdInstanceDidDismiss();
        }
    }

    public final void a(Activity activity) {
        kotlin.jvm.internal.r.g(activity, "activity");
        this.f23875i.put(this.f23876j.getAdId(), this);
        if (!this.f23868b.a(this.f23867a)) {
            a(wb.f28234a.t());
            return;
        }
        j3.a.f24880a.d(new n3[0]).a(this.f23870d);
        this.f23868b.a(activity, this.f23867a);
    }

    public final boolean d() {
        boolean a10 = this.f23868b.a(this.f23867a);
        j3.a.f24880a.a(a10).a(this.f23870d);
        return a10;
    }

    public static final void a(cj this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        j3.d.f24903a.b().a(this$0.f23870d);
        this$0.f23871e.a(this$0.f23867a);
    }

    public static final void a(cj this$0, IronSourceError error) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(error, "$error");
        dj djVar = this$0.f23877k;
        if (djVar != null) {
            djVar.onAdInstanceDidFailedToShow(error);
        }
    }

    public final void a(dj djVar) {
        this.f23877k = djVar;
    }

    private final void a(IronSourceError ironSourceError) {
        this.f23875i.remove(this.f23876j.getAdId());
        j3.a.f24880a.a(new m3.j(ironSourceError.getErrorCode()), new m3.k(ironSourceError.getErrorMessage())).a(this.f23870d);
        this.f23872f.a(new cx(this, ironSourceError));
    }

    public final void a(InterstitialAdInfo interstitialAdInfo) {
        kotlin.jvm.internal.r.g(interstitialAdInfo, "<set-?>");
        this.f23876j = interstitialAdInfo;
    }

    @Override // com.ironsource.cd
    public void a(String str) {
        a(wb.f28234a.c(new IronSourceError(0, str)));
    }

    @Override // com.ironsource.cd
    public void onAdInstanceDidReward(String str, int i10) {
    }
}

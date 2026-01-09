package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.sdk.utils.SDKUtils;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftAuthorizationErrorResponse;
import com.unity3d.ironsourceads.rewarded.RewardedAdLoaderListener;
import com.unity3d.ironsourceads.rewarded.RewardedAdRequest;
/* loaded from: classes4.dex */
public final class sq implements fm {

    /* renamed from: a  reason: collision with root package name */
    private final RewardedAdRequest f27643a;

    /* renamed from: b  reason: collision with root package name */
    private final RewardedAdLoaderListener f27644b;

    /* renamed from: c  reason: collision with root package name */
    private final e3 f27645c;

    /* renamed from: d  reason: collision with root package name */
    private final p3 f27646d;

    public sq(RewardedAdRequest adRequest, RewardedAdLoaderListener publisherListener, e3 adapterConfigProvider, p3 analyticsFactory) {
        kotlin.jvm.internal.r.g(adRequest, "adRequest");
        kotlin.jvm.internal.r.g(publisherListener, "publisherListener");
        kotlin.jvm.internal.r.g(adapterConfigProvider, "adapterConfigProvider");
        kotlin.jvm.internal.r.g(analyticsFactory, "analyticsFactory");
        this.f27643a = adRequest;
        this.f27644b = publisherListener;
        this.f27645c = adapterConfigProvider;
        this.f27646d = analyticsFactory;
    }

    @Override // com.ironsource.fm
    public cm a() {
        IronSourceError d10;
        String instanceId = this.f27643a.getInstanceId();
        String sDKVersion = SDKUtils.getSDKVersion();
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.REWARDED_VIDEO;
        kotlin.jvm.internal.r.f(sDKVersion, "getSDKVersion()");
        q3 a10 = this.f27646d.a(new k3(sDKVersion, instanceId, ad_unit, false, false, false, 56, null));
        try {
            dm a11 = new em(this.f27643a.getAdm(), this.f27643a.getProviderName$mediationsdk_release(), this.f27645c, ln.f25202e.a().c().get()).a();
            new qq(a11).a();
            xn xnVar = new xn();
            k5 k5Var = new k5(this.f27643a.getAdm(), this.f27643a.getProviderName$mediationsdk_release());
            RewardedAdRequest rewardedAdRequest = this.f27643a;
            kotlin.jvm.internal.r.d(a11);
            ig igVar = ig.f24794a;
            return new pq(rewardedAdRequest, a11, new rq(igVar, this.f27644b), k5Var, xnVar, a10, new kq(a10, igVar.c()), null, null, 384, null);
        } catch (Exception e10) {
            o9.d().a(e10);
            if (e10 instanceof pr) {
                d10 = ((pr) e10).a();
            } else {
                wb wbVar = wb.f28234a;
                String message = e10.getMessage();
                if (message == null) {
                    message = MicrosoftAuthorizationErrorResponse.UNKNOWN_ERROR;
                }
                d10 = wbVar.d(message);
            }
            return new yb(this.f27643a, new rq(ig.f24794a, this.f27644b), a10, d10);
        }
    }

    public /* synthetic */ sq(RewardedAdRequest rewardedAdRequest, RewardedAdLoaderListener rewardedAdLoaderListener, e3 e3Var, p3 p3Var, int i10, kotlin.jvm.internal.j jVar) {
        this(rewardedAdRequest, rewardedAdLoaderListener, e3Var, (i10 & 8) != 0 ? new o3(IronSource.AD_UNIT.REWARDED_VIDEO) : p3Var);
    }
}

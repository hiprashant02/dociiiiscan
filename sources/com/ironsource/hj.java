package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.sdk.utils.SDKUtils;
import com.unity3d.ironsourceads.interstitial.InterstitialAdLoaderListener;
import com.unity3d.ironsourceads.interstitial.InterstitialAdRequest;
/* loaded from: classes4.dex */
public final class hj implements fm {

    /* renamed from: a  reason: collision with root package name */
    private final InterstitialAdRequest f24667a;

    /* renamed from: b  reason: collision with root package name */
    private final InterstitialAdLoaderListener f24668b;

    /* renamed from: c  reason: collision with root package name */
    private final e3 f24669c;

    /* renamed from: d  reason: collision with root package name */
    private final p3 f24670d;

    public hj(InterstitialAdRequest adRequest, InterstitialAdLoaderListener publisherListener, e3 adapterConfigProvider, p3 analyticsFactory) {
        kotlin.jvm.internal.r.g(adRequest, "adRequest");
        kotlin.jvm.internal.r.g(publisherListener, "publisherListener");
        kotlin.jvm.internal.r.g(adapterConfigProvider, "adapterConfigProvider");
        kotlin.jvm.internal.r.g(analyticsFactory, "analyticsFactory");
        this.f24667a = adRequest;
        this.f24668b = publisherListener;
        this.f24669c = adapterConfigProvider;
        this.f24670d = analyticsFactory;
    }

    @Override // com.ironsource.fm
    public cm a() {
        IronSourceError b10;
        String instanceId = this.f24667a.getInstanceId();
        String sDKVersion = SDKUtils.getSDKVersion();
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.INTERSTITIAL;
        kotlin.jvm.internal.r.f(sDKVersion, "getSDKVersion()");
        q3 a10 = this.f24670d.a(new k3(sDKVersion, instanceId, ad_unit, false, false, false, 56, null));
        try {
            dm a11 = new em(this.f24667a.getAdm(), this.f24667a.getProviderName$mediationsdk_release(), this.f24669c, ln.f25202e.a().c().get()).a();
            new fj(a11).a();
            xn xnVar = new xn();
            k5 k5Var = new k5(this.f24667a.getAdm(), this.f24667a.getProviderName$mediationsdk_release());
            InterstitialAdRequest interstitialAdRequest = this.f24667a;
            kotlin.jvm.internal.r.d(a11);
            ig igVar = ig.f24794a;
            return new ej(interstitialAdRequest, a11, new gj(igVar, this.f24668b), k5Var, xnVar, a10, new aj(a10, igVar.c()), null, null, 384, null);
        } catch (Exception e10) {
            o9.d().a(e10);
            if (e10 instanceof pr) {
                b10 = ((pr) e10).a();
            } else {
                wb wbVar = wb.f28234a;
                String message = e10.getMessage();
                if (message == null) {
                    message = "unknown error";
                }
                b10 = wbVar.b(message);
            }
            return new xb(this.f24667a, new gj(ig.f24794a, this.f24668b), a10, b10);
        }
    }

    public /* synthetic */ hj(InterstitialAdRequest interstitialAdRequest, InterstitialAdLoaderListener interstitialAdLoaderListener, e3 e3Var, p3 p3Var, int i10, kotlin.jvm.internal.j jVar) {
        this(interstitialAdRequest, interstitialAdLoaderListener, e3Var, (i10 & 8) != 0 ? new o3(IronSource.AD_UNIT.INTERSTITIAL) : p3Var);
    }
}

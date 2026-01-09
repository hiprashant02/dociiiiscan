package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.sdk.utils.SDKUtils;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftAuthorizationErrorResponse;
import com.unity3d.ironsourceads.AdSize;
import com.unity3d.ironsourceads.banner.BannerAdLoaderListener;
import com.unity3d.ironsourceads.banner.BannerAdRequest;
/* loaded from: classes4.dex */
public final class f7 implements fm {

    /* renamed from: a  reason: collision with root package name */
    private final BannerAdRequest f24331a;

    /* renamed from: b  reason: collision with root package name */
    private final BannerAdLoaderListener f24332b;

    /* renamed from: c  reason: collision with root package name */
    private final e3 f24333c;

    /* renamed from: d  reason: collision with root package name */
    private final p3 f24334d;

    public f7(BannerAdRequest adRequest, BannerAdLoaderListener publisherListener, e3 adapterConfigProvider, p3 analyticsFactory) {
        kotlin.jvm.internal.r.g(adRequest, "adRequest");
        kotlin.jvm.internal.r.g(publisherListener, "publisherListener");
        kotlin.jvm.internal.r.g(adapterConfigProvider, "adapterConfigProvider");
        kotlin.jvm.internal.r.g(analyticsFactory, "analyticsFactory");
        this.f24331a = adRequest;
        this.f24332b = publisherListener;
        this.f24333c = adapterConfigProvider;
        this.f24334d = analyticsFactory;
    }

    @Override // com.ironsource.fm
    public cm a() {
        IronSourceError a10;
        String instanceId = this.f24331a.getInstanceId();
        String sDKVersion = SDKUtils.getSDKVersion();
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        kotlin.jvm.internal.r.f(sDKVersion, "getSDKVersion()");
        q3 a11 = this.f24334d.a(new k3(sDKVersion, instanceId, ad_unit, false, false, false, 56, null));
        try {
            dm a12 = new em(this.f24331a.getAdm(), this.f24331a.getProviderName$mediationsdk_release(), this.f24333c, ln.f25202e.a().c().get()).a();
            new d7(a12, this.f24331a.getSize()).a();
            xn xnVar = new xn();
            k5 k5Var = new k5(this.f24331a.getAdm(), this.f24331a.getProviderName$mediationsdk_release());
            BannerAdRequest bannerAdRequest = this.f24331a;
            AdSize size = bannerAdRequest.getSize();
            kotlin.jvm.internal.r.d(a12);
            ig igVar = ig.f24794a;
            return new c7(bannerAdRequest, size, k5Var, a12, xnVar, a11, new e7(igVar, this.f24332b), new e6(a11, igVar.c()), null, null, 768, null);
        } catch (Exception e10) {
            o9.d().a(e10);
            if (e10 instanceof pr) {
                a10 = ((pr) e10).a();
            } else {
                wb wbVar = wb.f28234a;
                String message = e10.getMessage();
                if (message == null) {
                    message = MicrosoftAuthorizationErrorResponse.UNKNOWN_ERROR;
                }
                a10 = wbVar.a(message);
            }
            return new vb(a10, new e7(ig.f24794a, this.f24332b), a11);
        }
    }

    public /* synthetic */ f7(BannerAdRequest bannerAdRequest, BannerAdLoaderListener bannerAdLoaderListener, e3 e3Var, p3 p3Var, int i10, kotlin.jvm.internal.j jVar) {
        this(bannerAdRequest, bannerAdLoaderListener, e3Var, (i10 & 8) != 0 ? new o3(IronSource.AD_UNIT.BANNER) : p3Var);
    }
}

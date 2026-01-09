package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Map;
/* loaded from: classes4.dex */
public final class z0 implements y0 {

    /* renamed from: a  reason: collision with root package name */
    private final wn f28588a;

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f28589a = new a();

        /* renamed from: b  reason: collision with root package name */
        public static final int f28590b = 1000;

        private a() {
        }
    }

    public z0(wn networkLoadApi) {
        kotlin.jvm.internal.r.g(networkLoadApi, "networkLoadApi");
        this.f28588a = networkLoadApi;
    }

    @Override // com.ironsource.y0
    public String a() {
        return this.f28588a.a();
    }

    @Override // com.ironsource.y0
    public void a(sj adInstance, Map<String, String> loadParams) {
        kotlin.jvm.internal.r.g(adInstance, "adInstance");
        kotlin.jvm.internal.r.g(loadParams, "loadParams");
        try {
            this.f28588a.a(adInstance, new yn(null, false, 3, null));
        } catch (Exception e10) {
            o9.d().a(e10);
            IronLog ironLog = IronLog.ADAPTER_API;
            ironLog.verbose("load ad with identifier: " + adInstance.e() + " failed. error: " + e10.getMessage());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("1000: loadAd failed: ");
            sb2.append(e10.getMessage());
            String sb3 = sb2.toString();
            jo b10 = adInstance.b();
            if (b10 instanceof ad) {
                jo b11 = adInstance.b();
                kotlin.jvm.internal.r.e(b11, "null cannot be cast to non-null type com.unity3d.ironsourceads.internal.FullScreenAdInstanceListenerWrapper");
                ((ad) b11).onInterstitialLoadFailed(sb3);
            } else if (b10 instanceof lo) {
                jo b12 = adInstance.b();
                kotlin.jvm.internal.r.e(b12, "null cannot be cast to non-null type com.unity3d.ironsourceads.internal.OnBannerListenerWrapper");
                ((lo) b12).onBannerLoadFail(sb3);
            }
        }
    }
}

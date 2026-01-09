package com.inmobi.media;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import java.lang.reflect.Method;
import java.util.Map;
/* loaded from: classes4.dex */
public final class M5 extends L5 {

    /* renamed from: a  reason: collision with root package name */
    public final InterstitialAdEventListener f21707a;

    public M5(InterstitialAdEventListener adEventListener) {
        kotlin.jvm.internal.r.g(adEventListener, "adEventListener");
        this.f21707a = adEventListener;
    }

    @Override // com.inmobi.media.AbstractC1163z
    public final void a(Object obj, Map params) {
        InMobiInterstitial ad2 = (InMobiInterstitial) obj;
        kotlin.jvm.internal.r.g(ad2, "ad");
        kotlin.jvm.internal.r.g(params, "params");
        this.f21707a.onAdClicked(ad2, params);
    }

    @Override // com.inmobi.media.AbstractC1163z
    public final void b(Object obj, AdMetaInfo info) {
        InMobiInterstitial ad2 = (InMobiInterstitial) obj;
        kotlin.jvm.internal.r.g(ad2, "ad");
        kotlin.jvm.internal.r.g(info, "info");
        this.f21707a.onAdLoadSucceeded(ad2, info);
    }

    @Override // com.inmobi.media.AbstractC1163z
    public final void a(Object obj, AdMetaInfo info) {
        InMobiInterstitial ad2 = (InMobiInterstitial) obj;
        kotlin.jvm.internal.r.g(ad2, "ad");
        kotlin.jvm.internal.r.g(info, "info");
        this.f21707a.onAdFetchSuccessful(ad2, info);
    }

    @Override // com.inmobi.media.AbstractC1163z
    public final void a(Object obj) {
        InMobiInterstitial ad2 = (InMobiInterstitial) obj;
        kotlin.jvm.internal.r.g(ad2, "ad");
        this.f21707a.onAdImpression(ad2);
    }

    @Override // com.inmobi.media.AbstractC1163z
    public final void a(Object obj, InMobiAdRequestStatus status) {
        InMobiInterstitial ad2 = (InMobiInterstitial) obj;
        kotlin.jvm.internal.r.g(ad2, "ad");
        kotlin.jvm.internal.r.g(status, "status");
        this.f21707a.onAdLoadFailed(ad2, status);
    }

    @Override // com.inmobi.media.AbstractC1163z
    public final void a(Object obj, String data) {
        InMobiInterstitial ad2 = (InMobiInterstitial) obj;
        kotlin.jvm.internal.r.g(ad2, "ad");
        kotlin.jvm.internal.r.g(data, "data");
        try {
            Class<?> cls = Class.forName("IMraidLog");
            Method declaredMethod = cls.getDeclaredMethod("imraidLog", InterstitialAdEventListener.class, InMobiInterstitial.class, String.class);
            kotlin.jvm.internal.r.f(declaredMethod, "getDeclaredMethod(...)");
            declaredMethod.invoke(cls.newInstance(), this.f21707a, ad2, data);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}

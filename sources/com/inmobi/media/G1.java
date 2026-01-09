package com.inmobi.media;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.listeners.BannerAdEventListener;
import java.lang.reflect.Method;
import java.util.Map;
/* loaded from: classes4.dex */
public final class G1 extends F1 {

    /* renamed from: a  reason: collision with root package name */
    public final BannerAdEventListener f21510a;

    public G1(BannerAdEventListener adEventListener) {
        kotlin.jvm.internal.r.g(adEventListener, "adEventListener");
        this.f21510a = adEventListener;
    }

    @Override // com.inmobi.media.AbstractC1163z
    public final void a(Object obj, Map params) {
        InMobiBanner ad2 = (InMobiBanner) obj;
        kotlin.jvm.internal.r.g(ad2, "ad");
        kotlin.jvm.internal.r.g(params, "params");
        this.f21510a.onAdClicked(ad2, params);
    }

    @Override // com.inmobi.media.AbstractC1163z
    public final void b(Object obj, AdMetaInfo info) {
        InMobiBanner ad2 = (InMobiBanner) obj;
        kotlin.jvm.internal.r.g(ad2, "ad");
        kotlin.jvm.internal.r.g(info, "info");
        this.f21510a.onAdLoadSucceeded(ad2, info);
    }

    @Override // com.inmobi.media.AbstractC1163z
    public final void a(Object obj, AdMetaInfo info) {
        InMobiBanner ad2 = (InMobiBanner) obj;
        kotlin.jvm.internal.r.g(ad2, "ad");
        kotlin.jvm.internal.r.g(info, "info");
        this.f21510a.onAdFetchSuccessful(ad2, info);
    }

    @Override // com.inmobi.media.AbstractC1163z
    public final void a(Object obj) {
        InMobiBanner ad2 = (InMobiBanner) obj;
        kotlin.jvm.internal.r.g(ad2, "ad");
        this.f21510a.onAdImpression(ad2);
    }

    @Override // com.inmobi.media.AbstractC1163z
    public final void a(Object obj, InMobiAdRequestStatus status) {
        InMobiBanner ad2 = (InMobiBanner) obj;
        kotlin.jvm.internal.r.g(ad2, "ad");
        kotlin.jvm.internal.r.g(status, "status");
        kotlin.jvm.internal.r.f(F1.class.getSimpleName(), "getSimpleName(...)");
        this.f21510a.onAdLoadFailed(ad2, status);
    }

    @Override // com.inmobi.media.AbstractC1163z
    public final void a(Object obj, String data) {
        InMobiBanner ad2 = (InMobiBanner) obj;
        kotlin.jvm.internal.r.g(ad2, "ad");
        kotlin.jvm.internal.r.g(data, "data");
        try {
            Class<?> cls = Class.forName("IMraidLog");
            Method declaredMethod = cls.getDeclaredMethod("imraidLog", BannerAdEventListener.class, InMobiBanner.class, String.class);
            kotlin.jvm.internal.r.f(declaredMethod, "getDeclaredMethod(...)");
            declaredMethod.invoke(cls.newInstance(), this.f21510a, ad2, data);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}

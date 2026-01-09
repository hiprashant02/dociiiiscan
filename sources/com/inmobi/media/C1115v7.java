package com.inmobi.media;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiNative;
import com.inmobi.ads.listeners.NativeAdEventListener;
import java.lang.reflect.Method;
/* renamed from: com.inmobi.media.v7  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1115v7 extends AbstractC1101u7 {

    /* renamed from: a  reason: collision with root package name */
    public final NativeAdEventListener f23050a;

    public C1115v7(NativeAdEventListener adEventListener) {
        kotlin.jvm.internal.r.g(adEventListener, "adEventListener");
        this.f23050a = adEventListener;
    }

    @Override // com.inmobi.media.AbstractC1163z
    public final void a(Object obj, AdMetaInfo info) {
        InMobiNative ad2 = (InMobiNative) obj;
        kotlin.jvm.internal.r.g(ad2, "ad");
        kotlin.jvm.internal.r.g(info, "info");
        this.f23050a.onAdFetchSuccessful(ad2, info);
    }

    @Override // com.inmobi.media.AbstractC1163z
    public final void b(Object obj, AdMetaInfo info) {
        InMobiNative ad2 = (InMobiNative) obj;
        kotlin.jvm.internal.r.g(ad2, "ad");
        kotlin.jvm.internal.r.g(info, "info");
        this.f23050a.onAdLoadSucceeded(ad2, info);
    }

    @Override // com.inmobi.media.AbstractC1163z
    public final void a(Object obj) {
        InMobiNative ad2 = (InMobiNative) obj;
        kotlin.jvm.internal.r.g(ad2, "ad");
        this.f23050a.onAdImpression(ad2);
    }

    @Override // com.inmobi.media.AbstractC1163z
    public final void a(Object obj, InMobiAdRequestStatus status) {
        InMobiNative ad2 = (InMobiNative) obj;
        kotlin.jvm.internal.r.g(ad2, "ad");
        kotlin.jvm.internal.r.g(status, "status");
        this.f23050a.onAdLoadFailed(ad2, status);
    }

    @Override // com.inmobi.media.AbstractC1163z
    public final void a(Object obj, String data) {
        InMobiNative ad2 = (InMobiNative) obj;
        kotlin.jvm.internal.r.g(ad2, "ad");
        kotlin.jvm.internal.r.g(data, "data");
        try {
            Class<?> cls = Class.forName("IMraidLog");
            Method declaredMethod = cls.getDeclaredMethod("imraidLog", NativeAdEventListener.class, InMobiNative.class, String.class);
            kotlin.jvm.internal.r.f(declaredMethod, "getDeclaredMethod(...)");
            declaredMethod.invoke(cls.newInstance(), this.f23050a, ad2, data);
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}

package com.vungle.ads;

import android.content.Context;
/* compiled from: InterstitialAd.kt */
/* loaded from: classes2.dex */
public final class p extends j {
    public /* synthetic */ p(Context context, String str, b bVar, int i10, kotlin.jvm.internal.j jVar) {
        this(context, str, (i10 & 4) != 0 ? new b() : bVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context, String placementId, b adConfig) {
        super(context, placementId, adConfig);
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(placementId, "placementId");
        kotlin.jvm.internal.r.g(adConfig, "adConfig");
    }

    @Override // com.vungle.ads.h
    public com.vungle.ads.internal.i constructAdInternal$vungle_ads_release(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        return new com.vungle.ads.internal.i(context);
    }
}

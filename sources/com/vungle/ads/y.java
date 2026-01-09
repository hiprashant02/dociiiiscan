package com.vungle.ads;

import android.content.Context;
import com.vungle.ads.internal.AdInternal;
/* compiled from: RewardedAd.kt */
/* loaded from: classes2.dex */
public final class y extends j {
    public /* synthetic */ y(Context context, String str, b bVar, int i10, kotlin.jvm.internal.j jVar) {
        this(context, str, (i10 & 4) != 0 ? new b() : bVar);
    }

    private final com.vungle.ads.internal.k getRewardedAdInternal() {
        AdInternal adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        kotlin.jvm.internal.r.e(adInternal$vungle_ads_release, "null cannot be cast to non-null type com.vungle.ads.internal.RewardedAdInternal");
        return (com.vungle.ads.internal.k) adInternal$vungle_ads_release;
    }

    public final void setAlertBodyText(String bodyText) {
        kotlin.jvm.internal.r.g(bodyText, "bodyText");
        getRewardedAdInternal().setAlertBodyText$vungle_ads_release(bodyText);
    }

    public final void setAlertCloseButtonText(String closeButtonText) {
        kotlin.jvm.internal.r.g(closeButtonText, "closeButtonText");
        getRewardedAdInternal().setAlertCloseButtonText$vungle_ads_release(closeButtonText);
    }

    public final void setAlertContinueButtonText(String continueButtonText) {
        kotlin.jvm.internal.r.g(continueButtonText, "continueButtonText");
        getRewardedAdInternal().setAlertContinueButtonText$vungle_ads_release(continueButtonText);
    }

    public final void setAlertTitleText(String titleText) {
        kotlin.jvm.internal.r.g(titleText, "titleText");
        getRewardedAdInternal().setAlertTitleText$vungle_ads_release(titleText);
    }

    public final void setUserId(String userId) {
        kotlin.jvm.internal.r.g(userId, "userId");
        getRewardedAdInternal().setUserId$vungle_ads_release(userId);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(Context context, String placementId, b adConfig) {
        super(context, placementId, adConfig);
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(placementId, "placementId");
        kotlin.jvm.internal.r.g(adConfig, "adConfig");
    }

    @Override // com.vungle.ads.h
    public com.vungle.ads.internal.k constructAdInternal$vungle_ads_release(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        return new com.vungle.ads.internal.k(context);
    }
}

package com.unity3d.ironsourceads.interstitial;

import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class InterstitialAdInfo {

    /* renamed from: a  reason: collision with root package name */
    private final String f40910a;

    /* renamed from: b  reason: collision with root package name */
    private final String f40911b;

    public InterstitialAdInfo(String instanceId, String adId) {
        r.g(instanceId, "instanceId");
        r.g(adId, "adId");
        this.f40910a = instanceId;
        this.f40911b = adId;
    }

    public final String getAdId() {
        return this.f40911b;
    }

    public final String getInstanceId() {
        return this.f40910a;
    }

    public String toString() {
        return "[instanceId: '" + this.f40910a + "', adId: '" + this.f40911b + "']";
    }
}

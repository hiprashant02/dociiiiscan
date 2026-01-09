package com.unity3d.ironsourceads.rewarded;

import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class RewardedAdInfo {

    /* renamed from: a  reason: collision with root package name */
    private final String f40923a;

    /* renamed from: b  reason: collision with root package name */
    private final String f40924b;

    public RewardedAdInfo(String instanceId, String adId) {
        r.g(instanceId, "instanceId");
        r.g(adId, "adId");
        this.f40923a = instanceId;
        this.f40924b = adId;
    }

    public final String getAdId() {
        return this.f40924b;
    }

    public final String getInstanceId() {
        return this.f40923a;
    }

    public String toString() {
        return "[instanceId: '" + this.f40923a + "', adId: '" + this.f40924b + "']";
    }
}

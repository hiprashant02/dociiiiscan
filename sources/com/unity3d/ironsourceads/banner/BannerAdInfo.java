package com.unity3d.ironsourceads.banner;

import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class BannerAdInfo {

    /* renamed from: a  reason: collision with root package name */
    private final String f40891a;

    /* renamed from: b  reason: collision with root package name */
    private final String f40892b;

    public BannerAdInfo(String instanceId, String adId) {
        r.g(instanceId, "instanceId");
        r.g(adId, "adId");
        this.f40891a = instanceId;
        this.f40892b = adId;
    }

    public static /* synthetic */ BannerAdInfo copy$default(BannerAdInfo bannerAdInfo, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bannerAdInfo.f40891a;
        }
        if ((i10 & 2) != 0) {
            str2 = bannerAdInfo.f40892b;
        }
        return bannerAdInfo.copy(str, str2);
    }

    public final String component1() {
        return this.f40891a;
    }

    public final String component2() {
        return this.f40892b;
    }

    public final BannerAdInfo copy(String instanceId, String adId) {
        r.g(instanceId, "instanceId");
        r.g(adId, "adId");
        return new BannerAdInfo(instanceId, adId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BannerAdInfo)) {
            return false;
        }
        BannerAdInfo bannerAdInfo = (BannerAdInfo) obj;
        if (r.b(this.f40891a, bannerAdInfo.f40891a) && r.b(this.f40892b, bannerAdInfo.f40892b)) {
            return true;
        }
        return false;
    }

    public final String getAdId() {
        return this.f40892b;
    }

    public final String getInstanceId() {
        return this.f40891a;
    }

    public int hashCode() {
        return (this.f40891a.hashCode() * 31) + this.f40892b.hashCode();
    }

    public String toString() {
        return "[instanceId: '" + this.f40891a + "', adId: '" + this.f40892b + "']";
    }
}

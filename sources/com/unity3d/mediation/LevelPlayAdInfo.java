package com.unity3d.mediation;

import com.ironsource.bm;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class LevelPlayAdInfo {

    /* renamed from: a  reason: collision with root package name */
    private final String f40939a;

    /* renamed from: b  reason: collision with root package name */
    private final String f40940b;

    /* renamed from: c  reason: collision with root package name */
    private final String f40941c;

    /* renamed from: d  reason: collision with root package name */
    private final ImpressionData f40942d;

    /* renamed from: e  reason: collision with root package name */
    private final bm f40943e;

    /* renamed from: f  reason: collision with root package name */
    private final LevelPlayAdSize f40944f;

    /* renamed from: g  reason: collision with root package name */
    private final String f40945g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LevelPlayAdInfo(LevelPlayAdInfo adInfo, String str) {
        this(adInfo.f40939a, adInfo.f40940b, adInfo.f40941c, adInfo.f40942d, adInfo.f40943e, adInfo.f40944f, str);
        r.g(adInfo, "adInfo");
    }

    private final String a() {
        return this.f40939a;
    }

    private final String b() {
        return this.f40940b;
    }

    private final String c() {
        return this.f40941c;
    }

    public static /* synthetic */ LevelPlayAdInfo copy$default(LevelPlayAdInfo levelPlayAdInfo, String str, String str2, String str3, ImpressionData impressionData, bm bmVar, LevelPlayAdSize levelPlayAdSize, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = levelPlayAdInfo.f40939a;
        }
        if ((i10 & 2) != 0) {
            str2 = levelPlayAdInfo.f40940b;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = levelPlayAdInfo.f40941c;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            impressionData = levelPlayAdInfo.f40942d;
        }
        ImpressionData impressionData2 = impressionData;
        if ((i10 & 16) != 0) {
            bmVar = levelPlayAdInfo.f40943e;
        }
        bm bmVar2 = bmVar;
        if ((i10 & 32) != 0) {
            levelPlayAdSize = levelPlayAdInfo.f40944f;
        }
        LevelPlayAdSize levelPlayAdSize2 = levelPlayAdSize;
        if ((i10 & 64) != 0) {
            str4 = levelPlayAdInfo.f40945g;
        }
        return levelPlayAdInfo.copy(str, str5, str6, impressionData2, bmVar2, levelPlayAdSize2, str4);
    }

    private final ImpressionData d() {
        return this.f40942d;
    }

    private final bm e() {
        return this.f40943e;
    }

    private final LevelPlayAdSize f() {
        return this.f40944f;
    }

    private final String g() {
        return this.f40945g;
    }

    public final LevelPlayAdInfo copy(String adId, String adUnitId, String adFormat, ImpressionData impressionData, bm bmVar, LevelPlayAdSize levelPlayAdSize, String str) {
        r.g(adId, "adId");
        r.g(adUnitId, "adUnitId");
        r.g(adFormat, "adFormat");
        return new LevelPlayAdInfo(adId, adUnitId, adFormat, impressionData, bmVar, levelPlayAdSize, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LevelPlayAdInfo)) {
            return false;
        }
        LevelPlayAdInfo levelPlayAdInfo = (LevelPlayAdInfo) obj;
        if (r.b(this.f40939a, levelPlayAdInfo.f40939a) && r.b(this.f40940b, levelPlayAdInfo.f40940b) && r.b(this.f40941c, levelPlayAdInfo.f40941c) && r.b(this.f40942d, levelPlayAdInfo.f40942d) && r.b(this.f40943e, levelPlayAdInfo.f40943e) && r.b(this.f40944f, levelPlayAdInfo.f40944f) && r.b(this.f40945g, levelPlayAdInfo.f40945g)) {
            return true;
        }
        return false;
    }

    public final String getAb() {
        String str;
        ImpressionData impressionData = this.f40942d;
        if (impressionData != null) {
            str = impressionData.getAb();
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getAdFormat() {
        String str;
        ImpressionData impressionData = this.f40942d;
        if (impressionData != null) {
            str = impressionData.getAdFormat();
        } else {
            str = null;
        }
        if (str == null) {
            return this.f40941c;
        }
        return str;
    }

    public final String getAdId() {
        return this.f40939a;
    }

    public final String getAdNetwork() {
        String str;
        ImpressionData impressionData = this.f40942d;
        if (impressionData != null) {
            str = impressionData.getAdNetwork();
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final LevelPlayAdSize getAdSize() {
        return this.f40944f;
    }

    public final String getAdUnitId() {
        String str;
        ImpressionData impressionData = this.f40942d;
        if (impressionData != null) {
            str = impressionData.getMediationAdUnitId();
        } else {
            str = null;
        }
        if (str == null) {
            return this.f40940b;
        }
        return str;
    }

    public final String getAdUnitName() {
        String str;
        ImpressionData impressionData = this.f40942d;
        if (impressionData != null) {
            str = impressionData.getMediationAdUnitName();
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getAuctionId() {
        String str;
        ImpressionData impressionData = this.f40942d;
        if (impressionData != null) {
            str = impressionData.getAuctionId();
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getCountry() {
        String str;
        ImpressionData impressionData = this.f40942d;
        if (impressionData != null) {
            str = impressionData.getCountry();
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getCreativeId() {
        String str;
        ImpressionData impressionData = this.f40942d;
        if (impressionData != null) {
            str = impressionData.getCreativeId();
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getEncryptedCPM() {
        String str;
        ImpressionData impressionData = this.f40942d;
        if (impressionData != null) {
            str = impressionData.getEncryptedCPM();
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getInstanceId() {
        String str;
        ImpressionData impressionData = this.f40942d;
        if (impressionData != null) {
            str = impressionData.getInstanceId();
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getInstanceName() {
        String str;
        ImpressionData impressionData = this.f40942d;
        if (impressionData != null) {
            str = impressionData.getInstanceName();
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getPlacementName() {
        String str = this.f40945g;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getPrecision() {
        String str;
        String c10;
        bm bmVar = this.f40943e;
        if (bmVar == null || (c10 = bmVar.c()) == null) {
            ImpressionData impressionData = this.f40942d;
            if (impressionData != null) {
                str = impressionData.getPrecision();
            } else {
                str = null;
            }
            if (str == null) {
                return "";
            }
            return str;
        }
        return c10;
    }

    public final double getRevenue() {
        Double d10;
        bm bmVar = this.f40943e;
        if (bmVar != null) {
            return bmVar.d();
        }
        ImpressionData impressionData = this.f40942d;
        if (impressionData != null) {
            d10 = impressionData.getRevenue();
        } else {
            d10 = null;
        }
        if (d10 != null) {
            return d10.doubleValue();
        }
        return 0.0d;
    }

    public final String getSegmentName() {
        String str;
        ImpressionData impressionData = this.f40942d;
        if (impressionData != null) {
            str = impressionData.getSegmentName();
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4 = ((((this.f40939a.hashCode() * 31) + this.f40940b.hashCode()) * 31) + this.f40941c.hashCode()) * 31;
        ImpressionData impressionData = this.f40942d;
        int i10 = 0;
        if (impressionData == null) {
            hashCode = 0;
        } else {
            hashCode = impressionData.hashCode();
        }
        int i11 = (hashCode4 + hashCode) * 31;
        bm bmVar = this.f40943e;
        if (bmVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = bmVar.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        LevelPlayAdSize levelPlayAdSize = this.f40944f;
        if (levelPlayAdSize == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = levelPlayAdSize.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str = this.f40945g;
        if (str != null) {
            i10 = str.hashCode();
        }
        return i13 + i10;
    }

    public String toString() {
        return "adId: " + getAdId() + ", adUnitId: " + getAdUnitId() + ", adUnitName: " + getAdUnitName() + ", adSize: " + this.f40944f + ", adFormat: " + getAdFormat() + ", placementName: " + getPlacementName() + ", auctionId: " + getAuctionId() + ", country: " + getCountry() + ", ab: " + getAb() + ", segmentName: " + getSegmentName() + ", adNetwork: " + getAdNetwork() + ", instanceName: " + getInstanceName() + ", instanceId: " + getInstanceId() + ", revenue: " + getRevenue() + ", precision: " + getPrecision() + ", encryptedCPM: " + getEncryptedCPM() + ", creativeId: " + getCreativeId();
    }

    public LevelPlayAdInfo(String adId, String adUnitId, String adFormat, ImpressionData impressionData, bm bmVar, LevelPlayAdSize levelPlayAdSize, String str) {
        r.g(adId, "adId");
        r.g(adUnitId, "adUnitId");
        r.g(adFormat, "adFormat");
        this.f40939a = adId;
        this.f40940b = adUnitId;
        this.f40941c = adFormat;
        this.f40942d = impressionData;
        this.f40943e = bmVar;
        this.f40944f = levelPlayAdSize;
        this.f40945g = str;
    }

    public /* synthetic */ LevelPlayAdInfo(String str, String str2, String str3, ImpressionData impressionData, bm bmVar, LevelPlayAdSize levelPlayAdSize, String str4, int i10, j jVar) {
        this(str, str2, str3, (i10 & 8) != 0 ? null : impressionData, (i10 & 16) != 0 ? null : bmVar, (i10 & 32) != 0 ? null : levelPlayAdSize, (i10 & 64) != 0 ? null : str4);
    }
}

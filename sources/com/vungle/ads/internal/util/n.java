package com.vungle.ads.internal.util;
/* compiled from: Logger.kt */
/* loaded from: classes5.dex */
public final class n {
    private String adSource;
    private String creativeId;
    private String eventId;
    private String mediationName;
    private String placementRefId;
    private String vmVersion;

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!kotlin.jvm.internal.r.b(n.class, cls)) {
            return false;
        }
        kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type com.vungle.ads.internal.util.LogEntry");
        n nVar = (n) obj;
        if (kotlin.jvm.internal.r.b(this.placementRefId, nVar.placementRefId) && kotlin.jvm.internal.r.b(this.creativeId, nVar.creativeId) && kotlin.jvm.internal.r.b(this.eventId, nVar.eventId) && kotlin.jvm.internal.r.b(this.adSource, nVar.adSource) && kotlin.jvm.internal.r.b(this.mediationName, nVar.mediationName) && kotlin.jvm.internal.r.b(this.vmVersion, nVar.vmVersion)) {
            return true;
        }
        return false;
    }

    public final String getAdSource$vungle_ads_release() {
        return this.adSource;
    }

    public final String getCreativeId$vungle_ads_release() {
        return this.creativeId;
    }

    public final String getEventId$vungle_ads_release() {
        return this.eventId;
    }

    public final String getMediationName$vungle_ads_release() {
        return this.mediationName;
    }

    public final String getPlacementRefId$vungle_ads_release() {
        return this.placementRefId;
    }

    public final String getVmVersion$vungle_ads_release() {
        return this.vmVersion;
    }

    public int hashCode() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        String str = this.placementRefId;
        int i15 = 0;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        int i16 = i10 * 31;
        String str2 = this.creativeId;
        if (str2 != null) {
            i11 = str2.hashCode();
        } else {
            i11 = 0;
        }
        int i17 = (i16 + i11) * 31;
        String str3 = this.eventId;
        if (str3 != null) {
            i12 = str3.hashCode();
        } else {
            i12 = 0;
        }
        int i18 = (i17 + i12) * 31;
        String str4 = this.adSource;
        if (str4 != null) {
            i13 = str4.hashCode();
        } else {
            i13 = 0;
        }
        int i19 = (i18 + i13) * 31;
        String str5 = this.mediationName;
        if (str5 != null) {
            i14 = str5.hashCode();
        } else {
            i14 = 0;
        }
        int i20 = (i19 + i14) * 31;
        String str6 = this.vmVersion;
        if (str6 != null) {
            i15 = str6.hashCode();
        }
        return i20 + i15;
    }

    public final void setAdSource$vungle_ads_release(String str) {
        this.adSource = str;
    }

    public final void setCreativeId$vungle_ads_release(String str) {
        this.creativeId = str;
    }

    public final void setEventId$vungle_ads_release(String str) {
        this.eventId = str;
    }

    public final void setMediationName$vungle_ads_release(String str) {
        this.mediationName = str;
    }

    public final void setPlacementRefId$vungle_ads_release(String str) {
        this.placementRefId = str;
    }

    public final void setVmVersion$vungle_ads_release(String str) {
        this.vmVersion = str;
    }

    public String toString() {
        return "LogEntry(placementRefId=" + this.placementRefId + ", creativeId=" + this.creativeId + ", eventId=" + this.eventId + ", adSource=" + this.adSource + ", mediationName=" + this.mediationName + ", vmVersion=" + this.vmVersion + ')';
    }
}

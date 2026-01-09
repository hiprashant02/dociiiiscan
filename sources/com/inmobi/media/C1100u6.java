package com.inmobi.media;
/* renamed from: com.inmobi.media.u6  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1100u6 {

    /* renamed from: a  reason: collision with root package name */
    public final long f23017a;

    /* renamed from: b  reason: collision with root package name */
    public final String f23018b;

    /* renamed from: c  reason: collision with root package name */
    public final String f23019c;

    /* renamed from: d  reason: collision with root package name */
    public final String f23020d;

    /* renamed from: e  reason: collision with root package name */
    public final String f23021e;

    /* renamed from: f  reason: collision with root package name */
    public final String f23022f;

    /* renamed from: g  reason: collision with root package name */
    public final String f23023g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f23024h;

    /* renamed from: i  reason: collision with root package name */
    public final String f23025i;

    public C1100u6(long j10, String impressionId, String placementType, String adType, String markupType, String creativeType, String metaDataBlob, boolean z10, String landingScheme) {
        kotlin.jvm.internal.r.g(impressionId, "impressionId");
        kotlin.jvm.internal.r.g(placementType, "placementType");
        kotlin.jvm.internal.r.g(adType, "adType");
        kotlin.jvm.internal.r.g(markupType, "markupType");
        kotlin.jvm.internal.r.g(creativeType, "creativeType");
        kotlin.jvm.internal.r.g(metaDataBlob, "metaDataBlob");
        kotlin.jvm.internal.r.g(landingScheme, "landingScheme");
        this.f23017a = j10;
        this.f23018b = impressionId;
        this.f23019c = placementType;
        this.f23020d = adType;
        this.f23021e = markupType;
        this.f23022f = creativeType;
        this.f23023g = metaDataBlob;
        this.f23024h = z10;
        this.f23025i = landingScheme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1100u6)) {
            return false;
        }
        C1100u6 c1100u6 = (C1100u6) obj;
        if (this.f23017a == c1100u6.f23017a && kotlin.jvm.internal.r.b(this.f23018b, c1100u6.f23018b) && kotlin.jvm.internal.r.b(this.f23019c, c1100u6.f23019c) && kotlin.jvm.internal.r.b(this.f23020d, c1100u6.f23020d) && kotlin.jvm.internal.r.b(this.f23021e, c1100u6.f23021e) && kotlin.jvm.internal.r.b(this.f23022f, c1100u6.f23022f) && kotlin.jvm.internal.r.b(this.f23023g, c1100u6.f23023g) && this.f23024h == c1100u6.f23024h && kotlin.jvm.internal.r.b(this.f23025i, c1100u6.f23025i)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int hashCode = this.f23018b.hashCode();
        int hashCode2 = this.f23019c.hashCode();
        int hashCode3 = this.f23020d.hashCode();
        int hashCode4 = this.f23021e.hashCode();
        int hashCode5 = this.f23022f.hashCode();
        int hashCode6 = (this.f23023g.hashCode() + ((hashCode5 + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + (Long.hashCode(this.f23017a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        boolean z10 = this.f23024h;
        int i10 = z10;
        if (z10 != 0) {
            i10 = 1;
        }
        return this.f23025i.hashCode() + ((hashCode6 + i10) * 31);
    }

    public final String toString() {
        return "LandingPageTelemetryMetaData(placementId=" + this.f23017a + ", impressionId=" + this.f23018b + ", placementType=" + this.f23019c + ", adType=" + this.f23020d + ", markupType=" + this.f23021e + ", creativeType=" + this.f23022f + ", metaDataBlob=" + this.f23023g + ", isRewarded=" + this.f23024h + ", landingScheme=" + this.f23025i + ')';
    }
}

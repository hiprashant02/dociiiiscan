package com.inmobi.media;
/* renamed from: com.inmobi.media.bb  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0825bb {

    /* renamed from: a  reason: collision with root package name */
    public final Y f22275a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22276b;

    /* renamed from: c  reason: collision with root package name */
    public final String f22277c;

    /* renamed from: d  reason: collision with root package name */
    public final int f22278d;

    /* renamed from: e  reason: collision with root package name */
    public final String f22279e;

    /* renamed from: f  reason: collision with root package name */
    public final String f22280f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f22281g;

    /* renamed from: h  reason: collision with root package name */
    public final int f22282h;

    /* renamed from: i  reason: collision with root package name */
    public final R0 f22283i;

    /* renamed from: j  reason: collision with root package name */
    public final C0870eb f22284j;

    public C0825bb(Y placement, String markupType, String telemetryMetadataBlob, int i10, String creativeType, String creativeId, boolean z10, int i11, R0 adUnitTelemetryData, C0870eb renderViewTelemetryData) {
        kotlin.jvm.internal.r.g(placement, "placement");
        kotlin.jvm.internal.r.g(markupType, "markupType");
        kotlin.jvm.internal.r.g(telemetryMetadataBlob, "telemetryMetadataBlob");
        kotlin.jvm.internal.r.g(creativeType, "creativeType");
        kotlin.jvm.internal.r.g(creativeId, "creativeId");
        kotlin.jvm.internal.r.g(adUnitTelemetryData, "adUnitTelemetryData");
        kotlin.jvm.internal.r.g(renderViewTelemetryData, "renderViewTelemetryData");
        this.f22275a = placement;
        this.f22276b = markupType;
        this.f22277c = telemetryMetadataBlob;
        this.f22278d = i10;
        this.f22279e = creativeType;
        this.f22280f = creativeId;
        this.f22281g = z10;
        this.f22282h = i11;
        this.f22283i = adUnitTelemetryData;
        this.f22284j = renderViewTelemetryData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0825bb)) {
            return false;
        }
        C0825bb c0825bb = (C0825bb) obj;
        if (kotlin.jvm.internal.r.b(this.f22275a, c0825bb.f22275a) && kotlin.jvm.internal.r.b(this.f22276b, c0825bb.f22276b) && kotlin.jvm.internal.r.b(this.f22277c, c0825bb.f22277c) && this.f22278d == c0825bb.f22278d && kotlin.jvm.internal.r.b(this.f22279e, c0825bb.f22279e) && kotlin.jvm.internal.r.b(this.f22280f, c0825bb.f22280f) && this.f22281g == c0825bb.f22281g && this.f22282h == c0825bb.f22282h && kotlin.jvm.internal.r.b(this.f22283i, c0825bb.f22283i) && kotlin.jvm.internal.r.b(this.f22284j, c0825bb.f22284j)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int hashCode = this.f22276b.hashCode();
        int hashCode2 = this.f22277c.hashCode();
        int hashCode3 = Integer.hashCode(this.f22278d);
        int hashCode4 = this.f22279e.hashCode();
        int hashCode5 = (this.f22280f.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + (this.f22275a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        boolean z10 = this.f22281g;
        int i10 = z10;
        if (z10 != 0) {
            i10 = 1;
        }
        int hashCode6 = Integer.hashCode(this.f22282h);
        int hashCode7 = this.f22283i.hashCode();
        return Integer.hashCode(this.f22284j.f22436a) + ((hashCode7 + ((hashCode6 + ((hashCode5 + i10) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RenderViewMetaData(placement=" + this.f22275a + ", markupType=" + this.f22276b + ", telemetryMetadataBlob=" + this.f22277c + ", internetAvailabilityAdRetryCount=" + this.f22278d + ", creativeType=" + this.f22279e + ", creativeId=" + this.f22280f + ", isRewarded=" + this.f22281g + ", adIndex=" + this.f22282h + ", adUnitTelemetryData=" + this.f22283i + ", renderViewTelemetryData=" + this.f22284j + ')';
    }
}

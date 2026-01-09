package com.inmobi.media;

import java.util.List;
/* renamed from: com.inmobi.media.lc  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0976lc {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f22687a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f22688b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f22689c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f22690d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f22691e;

    /* renamed from: f  reason: collision with root package name */
    public final List f22692f;

    /* renamed from: g  reason: collision with root package name */
    public final double f22693g;

    public C0976lc(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, List priorityEventsList, double d10) {
        kotlin.jvm.internal.r.g(priorityEventsList, "priorityEventsList");
        this.f22687a = z10;
        this.f22688b = z11;
        this.f22689c = z12;
        this.f22690d = z13;
        this.f22691e = z14;
        this.f22692f = priorityEventsList;
        this.f22693g = d10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0976lc)) {
            return false;
        }
        C0976lc c0976lc = (C0976lc) obj;
        if (this.f22687a == c0976lc.f22687a && this.f22688b == c0976lc.f22688b && this.f22689c == c0976lc.f22689c && this.f22690d == c0976lc.f22690d && this.f22691e == c0976lc.f22691e && kotlin.jvm.internal.r.b(this.f22692f, c0976lc.f22692f) && Double.compare(this.f22693g, c0976lc.f22693g) == 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    public final int hashCode() {
        boolean z10 = this.f22687a;
        int i10 = 1;
        ?? r02 = z10;
        if (z10) {
            r02 = 1;
        }
        int i11 = r02 * 31;
        ?? r22 = this.f22688b;
        int i12 = r22;
        if (r22 != 0) {
            i12 = 1;
        }
        int i13 = (i11 + i12) * 31;
        ?? r23 = this.f22689c;
        int i14 = r23;
        if (r23 != 0) {
            i14 = 1;
        }
        int i15 = (i13 + i14) * 31;
        ?? r24 = this.f22690d;
        int i16 = r24;
        if (r24 != 0) {
            i16 = 1;
        }
        int i17 = (i15 + i16) * 31;
        boolean z11 = this.f22691e;
        if (!z11) {
            i10 = z11 ? 1 : 0;
        }
        return Double.hashCode(this.f22693g) + ((this.f22692f.hashCode() + ((i17 + i10) * 31)) * 31);
    }

    public final String toString() {
        return "TelemetryConfigMetaData(isTelemetryEnabled=" + this.f22687a + ", isImageEnabled=" + this.f22688b + ", isGIFEnabled=" + this.f22689c + ", isVideoEnabled=" + this.f22690d + ", isGeneralEventsDisabled=" + this.f22691e + ", priorityEventsList=" + this.f22692f + ", samplingFactor=" + this.f22693g + ')';
    }
}

package com.inmobi.media;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
/* renamed from: com.inmobi.media.t6  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1086t6 implements Parcelable {
    public static final C1058r6 CREATOR = new C1058r6();

    /* renamed from: a  reason: collision with root package name */
    public final C1100u6 f22934a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22935b;

    /* renamed from: c  reason: collision with root package name */
    public final int f22936c;

    /* renamed from: d  reason: collision with root package name */
    public final long f22937d;

    /* renamed from: e  reason: collision with root package name */
    public final xj.j f22938e;

    /* renamed from: f  reason: collision with root package name */
    public int f22939f;

    /* renamed from: g  reason: collision with root package name */
    public String f22940g;

    public C1086t6(C1100u6 landingPageTelemetryMetaData, String urlType, int i10, long j10) {
        kotlin.jvm.internal.r.g(landingPageTelemetryMetaData, "landingPageTelemetryMetaData");
        kotlin.jvm.internal.r.g(urlType, "urlType");
        this.f22934a = landingPageTelemetryMetaData;
        this.f22935b = urlType;
        this.f22936c = i10;
        this.f22937d = j10;
        this.f22938e = xj.k.a(C1072s6.f22920a);
        this.f22939f = -1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1086t6)) {
            return false;
        }
        C1086t6 c1086t6 = (C1086t6) obj;
        if (kotlin.jvm.internal.r.b(this.f22934a, c1086t6.f22934a) && kotlin.jvm.internal.r.b(this.f22935b, c1086t6.f22935b) && this.f22936c == c1086t6.f22936c && this.f22937d == c1086t6.f22937d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f22935b.hashCode();
        int hashCode2 = Integer.hashCode(this.f22936c);
        return Long.hashCode(this.f22937d) + ((hashCode2 + ((hashCode + (this.f22934a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "LandingPageTelemetryControlInfo(landingPageTelemetryMetaData=" + this.f22934a + ", urlType=" + this.f22935b + ", counter=" + this.f22936c + ", startTime=" + this.f22937d + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        kotlin.jvm.internal.r.g(parcel, "parcel");
        parcel.writeLong(this.f22934a.f23017a);
        parcel.writeString(this.f22934a.f23018b);
        parcel.writeString(this.f22934a.f23019c);
        parcel.writeString(this.f22934a.f23020d);
        parcel.writeString(this.f22934a.f23021e);
        parcel.writeString(this.f22934a.f23022f);
        parcel.writeString(this.f22934a.f23023g);
        parcel.writeByte(this.f22934a.f23024h ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f22934a.f23025i);
        parcel.writeString(this.f22935b);
        parcel.writeInt(this.f22936c);
        parcel.writeLong(this.f22937d);
        parcel.writeInt(this.f22939f);
        parcel.writeString(this.f22940g);
    }

    public /* synthetic */ C1086t6(C1100u6 c1100u6, String str, int i10, int i11) {
        this(c1100u6, str, (i11 & 4) != 0 ? 0 : i10, SystemClock.elapsedRealtime());
    }
}

package com.inmobi.media;
/* loaded from: classes4.dex */
public final class V {

    /* renamed from: a  reason: collision with root package name */
    public final S0 f21999a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22000b;

    /* renamed from: c  reason: collision with root package name */
    public final Boolean f22001c;

    /* renamed from: d  reason: collision with root package name */
    public final String f22002d;

    /* renamed from: e  reason: collision with root package name */
    public final byte f22003e;

    public V(S0 adUnitTelemetry, String str, Boolean bool, String str2, byte b10) {
        kotlin.jvm.internal.r.g(adUnitTelemetry, "adUnitTelemetry");
        this.f21999a = adUnitTelemetry;
        this.f22000b = str;
        this.f22001c = bool;
        this.f22002d = str2;
        this.f22003e = b10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V)) {
            return false;
        }
        V v10 = (V) obj;
        if (kotlin.jvm.internal.r.b(this.f21999a, v10.f21999a) && kotlin.jvm.internal.r.b(this.f22000b, v10.f22000b) && kotlin.jvm.internal.r.b(this.f22001c, v10.f22001c) && kotlin.jvm.internal.r.b(this.f22002d, v10.f22002d) && this.f22003e == v10.f22003e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = this.f21999a.hashCode() * 31;
        String str = this.f22000b;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode3 + hashCode) * 31;
        Boolean bool = this.f22001c;
        if (bool == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = bool.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.f22002d;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return Byte.hashCode(this.f22003e) + ((i12 + i10) * 31);
    }

    public final String toString() {
        return "AdNotReadyMetadata(adUnitTelemetry=" + this.f21999a + ", creativeType=" + this.f22000b + ", isRewarded=" + this.f22001c + ", markupType=" + this.f22002d + ", adState=" + ((int) this.f22003e) + ')';
    }
}

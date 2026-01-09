package com.inmobi.media;
/* loaded from: classes4.dex */
public final class B3 {

    /* renamed from: a  reason: collision with root package name */
    public final long f21322a;

    /* renamed from: b  reason: collision with root package name */
    public final long f21323b;

    /* renamed from: c  reason: collision with root package name */
    public final long f21324c;

    public B3(long j10, long j11, long j12) {
        this.f21322a = j10;
        this.f21323b = j11;
        this.f21324c = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B3)) {
            return false;
        }
        B3 b32 = (B3) obj;
        if (this.f21322a == b32.f21322a && this.f21323b == b32.f21323b && this.f21324c == b32.f21324c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = Long.hashCode(this.f21323b);
        return Long.hashCode(this.f21324c) + ((hashCode + (Long.hashCode(this.f21322a) * 31)) * 31);
    }

    public final String toString() {
        return "DeviceMemoryInfo(maxHeapSize=" + this.f21322a + ", freeHeapSize=" + this.f21323b + ", currentHeapSize=" + this.f21324c + ')';
    }
}

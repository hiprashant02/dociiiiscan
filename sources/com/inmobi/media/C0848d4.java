package com.inmobi.media;
/* renamed from: com.inmobi.media.d4  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0848d4 {

    /* renamed from: a  reason: collision with root package name */
    public final int f22372a;

    /* renamed from: b  reason: collision with root package name */
    public final long f22373b;

    /* renamed from: c  reason: collision with root package name */
    public final long f22374c;

    /* renamed from: d  reason: collision with root package name */
    public final long f22375d;

    /* renamed from: e  reason: collision with root package name */
    public final int f22376e;

    /* renamed from: f  reason: collision with root package name */
    public final int f22377f;

    /* renamed from: g  reason: collision with root package name */
    public final int f22378g;

    /* renamed from: h  reason: collision with root package name */
    public final int f22379h;

    /* renamed from: i  reason: collision with root package name */
    public final long f22380i;

    /* renamed from: j  reason: collision with root package name */
    public final long f22381j;

    /* renamed from: k  reason: collision with root package name */
    public String f22382k;

    public C0848d4(int i10, long j10, long j11, long j12, int i11, int i12, int i13, int i14, long j13, long j14) {
        this.f22372a = i10;
        this.f22373b = j10;
        this.f22374c = j11;
        this.f22375d = j12;
        this.f22376e = i11;
        this.f22377f = i12;
        this.f22378g = i13;
        this.f22379h = i14;
        this.f22380i = j13;
        this.f22381j = j14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0848d4)) {
            return false;
        }
        C0848d4 c0848d4 = (C0848d4) obj;
        if (this.f22372a == c0848d4.f22372a && this.f22373b == c0848d4.f22373b && this.f22374c == c0848d4.f22374c && this.f22375d == c0848d4.f22375d && this.f22376e == c0848d4.f22376e && this.f22377f == c0848d4.f22377f && this.f22378g == c0848d4.f22378g && this.f22379h == c0848d4.f22379h && this.f22380i == c0848d4.f22380i && this.f22381j == c0848d4.f22381j) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = Long.hashCode(this.f22373b);
        int hashCode2 = Long.hashCode(this.f22374c);
        int hashCode3 = Long.hashCode(this.f22375d);
        int hashCode4 = Integer.hashCode(this.f22376e);
        int hashCode5 = Integer.hashCode(this.f22377f);
        int hashCode6 = Integer.hashCode(this.f22378g);
        int hashCode7 = Integer.hashCode(this.f22379h);
        int hashCode8 = Long.hashCode(this.f22380i);
        return Long.hashCode(this.f22381j) + ((hashCode8 + ((hashCode7 + ((hashCode6 + ((hashCode5 + ((hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + (Integer.hashCode(this.f22372a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "EventConfig(maxRetryCount=" + this.f22372a + ", timeToLiveInSec=" + this.f22373b + ", processingInterval=" + this.f22374c + ", ingestionLatencyInSec=" + this.f22375d + ", minBatchSizeWifi=" + this.f22376e + ", maxBatchSizeWifi=" + this.f22377f + ", minBatchSizeMobile=" + this.f22378g + ", maxBatchSizeMobile=" + this.f22379h + ", retryIntervalWifi=" + this.f22380i + ", retryIntervalMobile=" + this.f22381j + ')';
    }
}

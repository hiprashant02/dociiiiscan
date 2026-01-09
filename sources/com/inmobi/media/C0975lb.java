package com.inmobi.media;
/* renamed from: com.inmobi.media.lb  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0975lb {

    /* renamed from: a  reason: collision with root package name */
    public final int f22685a;

    /* renamed from: b  reason: collision with root package name */
    public final int f22686b;

    public C0975lb(int i10, int i11) {
        this.f22685a = i10;
        this.f22686b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0975lb)) {
            return false;
        }
        C0975lb c0975lb = (C0975lb) obj;
        if (this.f22685a == c0975lb.f22685a && this.f22686b == c0975lb.f22686b && Double.compare(1.0d, 1.0d) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.f22686b);
        return Double.hashCode(1.0d) + ((hashCode + (Integer.hashCode(this.f22685a) * 31)) * 31);
    }

    public final String toString() {
        return "RetryPolicy(maxNoOfRetries=" + this.f22685a + ", delayInMillis=" + this.f22686b + ", delayFactor=1.0)";
    }
}

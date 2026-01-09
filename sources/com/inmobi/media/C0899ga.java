package com.inmobi.media;
/* renamed from: com.inmobi.media.ga  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0899ga {

    /* renamed from: a  reason: collision with root package name */
    public int f22498a = 0;

    /* renamed from: b  reason: collision with root package name */
    public int f22499b = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0899ga)) {
            return false;
        }
        C0899ga c0899ga = (C0899ga) obj;
        if (this.f22498a == c0899ga.f22498a && this.f22499b == c0899ga.f22499b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f22499b) + (Integer.hashCode(this.f22498a) * 31);
    }

    public final String toString() {
        return "PurchaseData(noOfInAppPurchases=" + this.f22498a + ", noOfSubscriptions=" + this.f22499b + ')';
    }
}

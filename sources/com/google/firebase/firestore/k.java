package com.google.firebase.firestore;

import xc.w;
/* compiled from: GeoPoint.java */
/* loaded from: classes2.dex */
public class k implements Comparable<k> {

    /* renamed from: a  reason: collision with root package name */
    private final double f18839a;

    /* renamed from: b  reason: collision with root package name */
    private final double f18840b;

    public k(double d10, double d11) {
        if (!Double.isNaN(d10) && d10 >= -90.0d && d10 <= 90.0d) {
            if (!Double.isNaN(d11) && d11 >= -180.0d && d11 <= 180.0d) {
                this.f18839a = d10;
                this.f18840b = d11;
                return;
            }
            throw new IllegalArgumentException("Longitude must be in the range of [-180, 180]");
        }
        throw new IllegalArgumentException("Latitude must be in the range of [-90, 90]");
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(k kVar) {
        int j10 = w.j(this.f18839a, kVar.f18839a);
        if (j10 == 0) {
            return w.j(this.f18840b, kVar.f18840b);
        }
        return j10;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (this.f18839a != kVar.f18839a || this.f18840b != kVar.f18840b) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f18839a);
        long doubleToLongBits2 = Double.doubleToLongBits(this.f18840b);
        return (((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) * 31) + ((int) ((doubleToLongBits2 >>> 32) ^ doubleToLongBits2));
    }

    public String toString() {
        return "GeoPoint { latitude=" + this.f18839a + ", longitude=" + this.f18840b + " }";
    }
}

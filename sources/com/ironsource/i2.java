package com.ironsource;
/* loaded from: classes4.dex */
public final class i2 {

    /* renamed from: a  reason: collision with root package name */
    private final long f24735a;

    public i2(long j10) {
        this.f24735a = j10;
    }

    public final long a() {
        return this.f24735a;
    }

    public final long b() {
        return this.f24735a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof i2) && this.f24735a == ((i2) obj).f24735a) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Long.hashCode(this.f24735a);
    }

    public String toString() {
        return "AdUnitInteractionData(impressionTimeout=" + this.f24735a + ')';
    }

    public final i2 a(long j10) {
        return new i2(j10);
    }

    public static /* synthetic */ i2 a(i2 i2Var, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = i2Var.f24735a;
        }
        return i2Var.a(j10);
    }
}

package com.ironsource;
/* loaded from: classes4.dex */
public final class y3 {

    /* renamed from: a  reason: collision with root package name */
    private final String f28457a;

    public y3() {
        this(null, 1, null);
    }

    public static /* synthetic */ y3 a(y3 y3Var, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = y3Var.f28457a;
        }
        return y3Var.a(str);
    }

    public final String b() {
        return this.f28457a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof y3) && kotlin.jvm.internal.r.b(this.f28457a, ((y3) obj).f28457a)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.f28457a.hashCode();
    }

    public String toString() {
        return "ApplicationAuctionSettings(auctionData=" + this.f28457a + ')';
    }

    public y3(String auctionData) {
        kotlin.jvm.internal.r.g(auctionData, "auctionData");
        this.f28457a = auctionData;
    }

    public final y3 a(String auctionData) {
        kotlin.jvm.internal.r.g(auctionData, "auctionData");
        return new y3(auctionData);
    }

    public /* synthetic */ y3(String str, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? "" : str);
    }

    public final String a() {
        return this.f28457a;
    }
}

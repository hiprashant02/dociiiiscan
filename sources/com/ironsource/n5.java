package com.ironsource;

import java.util.Map;
/* loaded from: classes4.dex */
public final class n5 {

    /* renamed from: a  reason: collision with root package name */
    private final String f26270a;

    /* renamed from: b  reason: collision with root package name */
    private final com.ironsource.mediationsdk.d f26271b;

    public n5(String serverData) {
        kotlin.jvm.internal.r.g(serverData, "serverData");
        this.f26270a = serverData;
        this.f26271b = com.ironsource.mediationsdk.d.b();
    }

    public static /* synthetic */ n5 a(n5 n5Var, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = n5Var.f26270a;
        }
        return n5Var.a(str);
    }

    private final String c() {
        return this.f26270a;
    }

    public final Map<String, String> b() {
        Map<String, String> b10 = this.f26271b.b(this.f26270a);
        kotlin.jvm.internal.r.f(b10, "auctionDataUtils.getAuct…verDataParams(serverData)");
        return b10;
    }

    public final String d() {
        String c10 = this.f26271b.c(this.f26270a);
        kotlin.jvm.internal.r.f(c10, "auctionDataUtils.getDyna…romServerData(serverData)");
        return c10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof n5) && kotlin.jvm.internal.r.b(this.f26270a, ((n5) obj).f26270a)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.f26270a.hashCode();
    }

    public String toString() {
        return "AuctionServerData(serverData=" + this.f26270a + ')';
    }

    public final n5 a(String serverData) {
        kotlin.jvm.internal.r.g(serverData, "serverData");
        return new n5(serverData);
    }

    public final String a() {
        String a10 = this.f26271b.a(this.f26270a);
        kotlin.jvm.internal.r.f(a10, "auctionDataUtils.getAdmFromServerData(serverData)");
        return a10;
    }
}

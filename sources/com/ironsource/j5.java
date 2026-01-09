package com.ironsource;

import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class j5 {

    /* renamed from: a  reason: collision with root package name */
    private final String f24915a;

    /* renamed from: b  reason: collision with root package name */
    private final JSONObject f24916b;

    /* renamed from: c  reason: collision with root package name */
    private final m5 f24917c;

    /* renamed from: d  reason: collision with root package name */
    private final int f24918d;

    /* renamed from: e  reason: collision with root package name */
    private final String f24919e;

    public j5(String auctionId, JSONObject jSONObject, m5 m5Var, int i10, String auctionFallback) {
        kotlin.jvm.internal.r.g(auctionId, "auctionId");
        kotlin.jvm.internal.r.g(auctionFallback, "auctionFallback");
        this.f24915a = auctionId;
        this.f24916b = jSONObject;
        this.f24917c = m5Var;
        this.f24918d = i10;
        this.f24919e = auctionFallback;
    }

    public static /* synthetic */ j5 a(j5 j5Var, String str, JSONObject jSONObject, m5 m5Var, int i10, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = j5Var.f24915a;
        }
        if ((i11 & 2) != 0) {
            jSONObject = j5Var.f24916b;
        }
        JSONObject jSONObject2 = jSONObject;
        if ((i11 & 4) != 0) {
            m5Var = j5Var.f24917c;
        }
        m5 m5Var2 = m5Var;
        if ((i11 & 8) != 0) {
            i10 = j5Var.f24918d;
        }
        int i12 = i10;
        if ((i11 & 16) != 0) {
            str2 = j5Var.f24919e;
        }
        return j5Var.a(str, jSONObject2, m5Var2, i12, str2);
    }

    public final JSONObject b() {
        return this.f24916b;
    }

    public final m5 c() {
        return this.f24917c;
    }

    public final int d() {
        return this.f24918d;
    }

    public final String e() {
        return this.f24919e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j5)) {
            return false;
        }
        j5 j5Var = (j5) obj;
        if (kotlin.jvm.internal.r.b(this.f24915a, j5Var.f24915a) && kotlin.jvm.internal.r.b(this.f24916b, j5Var.f24916b) && kotlin.jvm.internal.r.b(this.f24917c, j5Var.f24917c) && this.f24918d == j5Var.f24918d && kotlin.jvm.internal.r.b(this.f24919e, j5Var.f24919e)) {
            return true;
        }
        return false;
    }

    public final String f() {
        return this.f24919e;
    }

    public final String g() {
        return this.f24915a;
    }

    public final JSONObject h() {
        return this.f24916b;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = this.f24915a.hashCode() * 31;
        JSONObject jSONObject = this.f24916b;
        int i10 = 0;
        if (jSONObject == null) {
            hashCode = 0;
        } else {
            hashCode = jSONObject.hashCode();
        }
        int i11 = (hashCode2 + hashCode) * 31;
        m5 m5Var = this.f24917c;
        if (m5Var != null) {
            i10 = m5Var.hashCode();
        }
        return ((((i11 + i10) * 31) + Integer.hashCode(this.f24918d)) * 31) + this.f24919e.hashCode();
    }

    public final int i() {
        return this.f24918d;
    }

    public final m5 j() {
        return this.f24917c;
    }

    public String toString() {
        return "AuctionResponseData(auctionId=" + this.f24915a + ", auctionResponseGenericParam=" + this.f24916b + ", genericNotifications=" + this.f24917c + ", auctionTrial=" + this.f24918d + ", auctionFallback=" + this.f24919e + ')';
    }

    public final j5 a(String auctionId, JSONObject jSONObject, m5 m5Var, int i10, String auctionFallback) {
        kotlin.jvm.internal.r.g(auctionId, "auctionId");
        kotlin.jvm.internal.r.g(auctionFallback, "auctionFallback");
        return new j5(auctionId, jSONObject, m5Var, i10, auctionFallback);
    }

    public final String a() {
        return this.f24915a;
    }
}

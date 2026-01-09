package com.ironsource;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public final class y4 {

    /* renamed from: a  reason: collision with root package name */
    private final String f28458a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f28459b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f28460c;

    /* renamed from: d  reason: collision with root package name */
    private String f28461d;

    /* renamed from: e  reason: collision with root package name */
    private Map<String, ? extends Object> f28462e;

    /* renamed from: f  reason: collision with root package name */
    private com.ironsource.mediationsdk.h f28463f;

    /* renamed from: g  reason: collision with root package name */
    private Map<String, Object> f28464g;

    public y4(String name, boolean z10) {
        Map<String, ? extends Object> g10;
        kotlin.jvm.internal.r.g(name, "name");
        this.f28458a = name;
        this.f28459b = z10;
        this.f28461d = "";
        g10 = yj.m0.g();
        this.f28462e = g10;
        this.f28464g = new HashMap();
    }

    public static /* synthetic */ y4 a(y4 y4Var, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = y4Var.f28458a;
        }
        if ((i10 & 2) != 0) {
            z10 = y4Var.f28459b;
        }
        return y4Var.a(str, z10);
    }

    public final void b(Map<String, ? extends Object> map) {
        kotlin.jvm.internal.r.g(map, "<set-?>");
        this.f28462e = map;
    }

    public final Map<String, Object> c() {
        return this.f28464g;
    }

    public final com.ironsource.mediationsdk.h d() {
        return this.f28463f;
    }

    public final boolean e() {
        return this.f28459b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y4)) {
            return false;
        }
        y4 y4Var = (y4) obj;
        if (kotlin.jvm.internal.r.b(this.f28458a, y4Var.f28458a) && this.f28459b == y4Var.f28459b) {
            return true;
        }
        return false;
    }

    public final Map<String, Object> f() {
        return this.f28462e;
    }

    public final String g() {
        return this.f28458a;
    }

    public final String h() {
        return this.f28461d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = this.f28458a.hashCode() * 31;
        boolean z10 = this.f28459b;
        int i10 = z10;
        if (z10 != 0) {
            i10 = 1;
        }
        return hashCode + i10;
    }

    public final boolean i() {
        return this.f28460c;
    }

    public String toString() {
        return "AuctionInstanceInfo(name=" + this.f28458a + ", bidder=" + this.f28459b + ')';
    }

    public final y4 a(String name, boolean z10) {
        kotlin.jvm.internal.r.g(name, "name");
        return new y4(name, z10);
    }

    public final boolean b() {
        return this.f28459b;
    }

    public final String a() {
        return this.f28458a;
    }

    public final void a(com.ironsource.mediationsdk.h hVar) {
        this.f28463f = hVar;
    }

    public final void a(String str) {
        kotlin.jvm.internal.r.g(str, "<set-?>");
        this.f28461d = str;
    }

    public final void a(Map<String, Object> map) {
        kotlin.jvm.internal.r.g(map, "<set-?>");
        this.f28464g = map;
    }

    public final void a(boolean z10) {
        this.f28460c = z10;
    }
}

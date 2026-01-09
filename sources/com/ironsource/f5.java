package com.ironsource;

import java.util.HashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public final class f5 {

    /* renamed from: a  reason: collision with root package name */
    private final String f24324a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f24325b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f24326c;

    /* renamed from: d  reason: collision with root package name */
    private String f24327d;

    /* renamed from: e  reason: collision with root package name */
    private Map<String, ? extends Object> f24328e;

    /* renamed from: f  reason: collision with root package name */
    private com.ironsource.mediationsdk.h f24329f;

    /* renamed from: g  reason: collision with root package name */
    private Map<String, Object> f24330g;

    public f5(String name, boolean z10) {
        kotlin.jvm.internal.r.g(name, "name");
        this.f24324a = name;
        this.f24325b = z10;
        this.f24327d = "";
        this.f24328e = yj.j0.g();
        this.f24330g = new HashMap();
    }

    public static /* synthetic */ f5 a(f5 f5Var, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = f5Var.f24324a;
        }
        if ((i10 & 2) != 0) {
            z10 = f5Var.f24325b;
        }
        return f5Var.a(str, z10);
    }

    public final void b(Map<String, ? extends Object> map) {
        kotlin.jvm.internal.r.g(map, "<set-?>");
        this.f24328e = map;
    }

    public final Map<String, Object> c() {
        return this.f24330g;
    }

    public final com.ironsource.mediationsdk.h d() {
        return this.f24329f;
    }

    public final boolean e() {
        return this.f24325b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f5)) {
            return false;
        }
        f5 f5Var = (f5) obj;
        if (kotlin.jvm.internal.r.b(this.f24324a, f5Var.f24324a) && this.f24325b == f5Var.f24325b) {
            return true;
        }
        return false;
    }

    public final Map<String, Object> f() {
        return this.f24328e;
    }

    public final String g() {
        return this.f24324a;
    }

    public final String h() {
        return this.f24327d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = this.f24324a.hashCode() * 31;
        boolean z10 = this.f24325b;
        int i10 = z10;
        if (z10 != 0) {
            i10 = 1;
        }
        return hashCode + i10;
    }

    public final boolean i() {
        return this.f24326c;
    }

    public String toString() {
        return "AuctionRequestInstanceInfo(name=" + this.f24324a + ", bidder=" + this.f24325b + ')';
    }

    public final f5 a(String name, boolean z10) {
        kotlin.jvm.internal.r.g(name, "name");
        return new f5(name, z10);
    }

    public final boolean b() {
        return this.f24325b;
    }

    public final String a() {
        return this.f24324a;
    }

    public final void a(com.ironsource.mediationsdk.h hVar) {
        this.f24329f = hVar;
    }

    public final void a(String str) {
        kotlin.jvm.internal.r.g(str, "<set-?>");
        this.f24327d = str;
    }

    public final void a(Map<String, Object> map) {
        kotlin.jvm.internal.r.g(map, "<set-?>");
        this.f24330g = map;
    }

    public final void a(boolean z10) {
        this.f24326c = z10;
    }
}

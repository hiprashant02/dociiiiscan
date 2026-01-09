package com.ironsource;
/* loaded from: classes4.dex */
public final class d8 {

    /* renamed from: a  reason: collision with root package name */
    private String f23938a;

    /* renamed from: b  reason: collision with root package name */
    private String f23939b;

    /* renamed from: c  reason: collision with root package name */
    private String f23940c;

    public d8(String cachedAppKey, String cachedUserId, String cachedSettings) {
        kotlin.jvm.internal.r.g(cachedAppKey, "cachedAppKey");
        kotlin.jvm.internal.r.g(cachedUserId, "cachedUserId");
        kotlin.jvm.internal.r.g(cachedSettings, "cachedSettings");
        this.f23938a = cachedAppKey;
        this.f23939b = cachedUserId;
        this.f23940c = cachedSettings;
    }

    public static /* synthetic */ d8 a(d8 d8Var, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = d8Var.f23938a;
        }
        if ((i10 & 2) != 0) {
            str2 = d8Var.f23939b;
        }
        if ((i10 & 4) != 0) {
            str3 = d8Var.f23940c;
        }
        return d8Var.a(str, str2, str3);
    }

    public final String b() {
        return this.f23939b;
    }

    public final String c() {
        return this.f23940c;
    }

    public final String d() {
        return this.f23938a;
    }

    public final String e() {
        return this.f23940c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d8)) {
            return false;
        }
        d8 d8Var = (d8) obj;
        if (kotlin.jvm.internal.r.b(this.f23938a, d8Var.f23938a) && kotlin.jvm.internal.r.b(this.f23939b, d8Var.f23939b) && kotlin.jvm.internal.r.b(this.f23940c, d8Var.f23940c)) {
            return true;
        }
        return false;
    }

    public final String f() {
        return this.f23939b;
    }

    public int hashCode() {
        return (((this.f23938a.hashCode() * 31) + this.f23939b.hashCode()) * 31) + this.f23940c.hashCode();
    }

    public String toString() {
        return "CachedResponse(cachedAppKey=" + this.f23938a + ", cachedUserId=" + this.f23939b + ", cachedSettings=" + this.f23940c + ')';
    }

    public final d8 a(String cachedAppKey, String cachedUserId, String cachedSettings) {
        kotlin.jvm.internal.r.g(cachedAppKey, "cachedAppKey");
        kotlin.jvm.internal.r.g(cachedUserId, "cachedUserId");
        kotlin.jvm.internal.r.g(cachedSettings, "cachedSettings");
        return new d8(cachedAppKey, cachedUserId, cachedSettings);
    }

    public final void b(String str) {
        kotlin.jvm.internal.r.g(str, "<set-?>");
        this.f23940c = str;
    }

    public final void c(String str) {
        kotlin.jvm.internal.r.g(str, "<set-?>");
        this.f23939b = str;
    }

    public final String a() {
        return this.f23938a;
    }

    public final void a(String str) {
        kotlin.jvm.internal.r.g(str, "<set-?>");
        this.f23938a = str;
    }
}

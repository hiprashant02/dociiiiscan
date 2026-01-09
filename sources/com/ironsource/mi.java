package com.ironsource;
/* loaded from: classes4.dex */
public final class mi {

    /* renamed from: a  reason: collision with root package name */
    private final String f26119a;

    /* renamed from: b  reason: collision with root package name */
    private final String f26120b;

    /* renamed from: c  reason: collision with root package name */
    private v0 f26121c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f26122d;

    /* renamed from: e  reason: collision with root package name */
    private String f26123e;

    /* renamed from: f  reason: collision with root package name */
    private String f26124f;

    public mi(String appKey, String userId) {
        kotlin.jvm.internal.r.g(appKey, "appKey");
        kotlin.jvm.internal.r.g(userId, "userId");
        this.f26119a = appKey;
        this.f26120b = userId;
    }

    public static /* synthetic */ mi a(mi miVar, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = miVar.f26119a;
        }
        if ((i10 & 2) != 0) {
            str2 = miVar.f26120b;
        }
        return miVar.a(str, str2);
    }

    public final String b() {
        return this.f26120b;
    }

    public final boolean c() {
        return this.f26122d;
    }

    public final String d() {
        return this.f26119a;
    }

    public final v0 e() {
        return this.f26121c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mi)) {
            return false;
        }
        mi miVar = (mi) obj;
        if (kotlin.jvm.internal.r.b(this.f26119a, miVar.f26119a) && kotlin.jvm.internal.r.b(this.f26120b, miVar.f26120b)) {
            return true;
        }
        return false;
    }

    public final String f() {
        return this.f26124f;
    }

    public final String g() {
        return this.f26123e;
    }

    public final String h() {
        return this.f26120b;
    }

    public int hashCode() {
        return (this.f26119a.hashCode() * 31) + this.f26120b.hashCode();
    }

    public String toString() {
        return "InitConfig(appKey=" + this.f26119a + ", userId=" + this.f26120b + ')';
    }

    public final mi a(String appKey, String userId) {
        kotlin.jvm.internal.r.g(appKey, "appKey");
        kotlin.jvm.internal.r.g(userId, "userId");
        return new mi(appKey, userId);
    }

    public final void b(String str) {
        this.f26123e = str;
    }

    public final <T> T a(mm<mi, T> mapper) {
        kotlin.jvm.internal.r.g(mapper, "mapper");
        return mapper.a(this);
    }

    public final String a() {
        return this.f26119a;
    }

    public final void a(v0 v0Var) {
        this.f26121c = v0Var;
    }

    public final void a(String str) {
        this.f26124f = str;
    }

    public final void a(boolean z10) {
        this.f26122d = z10;
    }
}

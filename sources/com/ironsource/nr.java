package com.ironsource;
/* loaded from: classes4.dex */
public final class nr {

    /* renamed from: c  reason: collision with root package name */
    public static final a f26403c = new a(null);

    /* renamed from: d  reason: collision with root package name */
    public static final int f26404d = 2070;

    /* renamed from: e  reason: collision with root package name */
    public static final int f26405e = 2080;

    /* renamed from: f  reason: collision with root package name */
    public static final int f26406f = 2090;

    /* renamed from: g  reason: collision with root package name */
    public static final int f26407g = 2100;

    /* renamed from: h  reason: collision with root package name */
    public static final int f26408h = 2110;

    /* renamed from: a  reason: collision with root package name */
    private final int f26409a;

    /* renamed from: b  reason: collision with root package name */
    private final String f26410b;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    public nr(int i10, String errorMessage) {
        kotlin.jvm.internal.r.g(errorMessage, "errorMessage");
        this.f26409a = i10;
        this.f26410b = errorMessage;
    }

    public final int a() {
        return this.f26409a;
    }

    public final String b() {
        return this.f26410b;
    }

    public final int c() {
        return this.f26409a;
    }

    public final String d() {
        return this.f26410b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nr)) {
            return false;
        }
        nr nrVar = (nr) obj;
        if (this.f26409a == nrVar.f26409a && kotlin.jvm.internal.r.b(this.f26410b, nrVar.f26410b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f26409a) * 31) + this.f26410b.hashCode();
    }

    public String toString() {
        return "SdkError(errorCode=" + this.f26409a + ", errorMessage=" + this.f26410b + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public nr(com.ironsource.mediationsdk.logger.IronSourceError r3) {
        /*
            r2 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.r.g(r3, r0)
            int r0 = r3.getErrorCode()
            java.lang.String r3 = r3.getErrorMessage()
            java.lang.String r1 = "error.errorMessage"
            kotlin.jvm.internal.r.f(r3, r1)
            r2.<init>(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.nr.<init>(com.ironsource.mediationsdk.logger.IronSourceError):void");
    }

    public final nr a(int i10, String errorMessage) {
        kotlin.jvm.internal.r.g(errorMessage, "errorMessage");
        return new nr(i10, errorMessage);
    }

    public static /* synthetic */ nr a(nr nrVar, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = nrVar.f26409a;
        }
        if ((i11 & 2) != 0) {
            str = nrVar.f26410b;
        }
        return nrVar.a(i10, str);
    }
}

package com.ironsource;
/* loaded from: classes4.dex */
public final class n9 {

    /* renamed from: a  reason: collision with root package name */
    private final Throwable f26318a;

    /* renamed from: b  reason: collision with root package name */
    private final String f26319b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f26320c;

    public n9(Throwable throwable) {
        boolean Q;
        boolean Q2;
        kotlin.jvm.internal.r.g(throwable, "throwable");
        this.f26318a = throwable;
        StringBuilder sb2 = new StringBuilder();
        StackTraceElement[] stackTrace = throwable.getStackTrace();
        kotlin.jvm.internal.r.f(stackTrace, "throwable.stackTrace");
        sb2.append(throwable.toString());
        sb2.append(System.lineSeparator());
        boolean z10 = false;
        for (StackTraceElement stackTraceElement : stackTrace) {
            sb2.append(stackTraceElement.toString());
            sb2.append(';' + System.lineSeparator());
            String stackTraceElement2 = stackTraceElement.toString();
            kotlin.jvm.internal.r.f(stackTraceElement2, "elem.toString()");
            String e10 = o9.d().e();
            kotlin.jvm.internal.r.f(e10, "getInstance().keyword");
            Q2 = kotlin.text.x.Q(stackTraceElement2, e10, false, 2, null);
            if (Q2) {
                z10 = true;
            }
        }
        Throwable cause = this.f26318a.getCause();
        if (cause != null) {
            sb2.append("--CAUSE");
            sb2.append(System.lineSeparator());
            sb2.append(cause.toString());
            sb2.append(System.lineSeparator());
            StackTraceElement[] stackTrace2 = cause.getStackTrace();
            kotlin.jvm.internal.r.f(stackTrace2, "cause.stackTrace");
            for (StackTraceElement stackTraceElement3 : stackTrace2) {
                sb2.append(stackTraceElement3.toString());
                sb2.append(';' + System.lineSeparator());
                String stackTraceElement4 = stackTraceElement3.toString();
                kotlin.jvm.internal.r.f(stackTraceElement4, "elem.toString()");
                String e11 = o9.d().e();
                kotlin.jvm.internal.r.f(e11, "getInstance().keyword");
                Q = kotlin.text.x.Q(stackTraceElement4, e11, false, 2, null);
                if (Q) {
                    z10 = true;
                }
            }
        }
        String sb3 = sb2.toString();
        kotlin.jvm.internal.r.f(sb3, "builder.toString()");
        this.f26319b = sb3;
        this.f26320c = z10;
    }

    public static /* synthetic */ n9 a(n9 n9Var, Throwable th2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            th2 = n9Var.f26318a;
        }
        return n9Var.a(th2);
    }

    public final String b() {
        return this.f26319b;
    }

    public final Throwable c() {
        return this.f26318a;
    }

    public final boolean d() {
        return this.f26320c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof n9) && kotlin.jvm.internal.r.b(this.f26318a, ((n9) obj).f26318a)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.f26318a.hashCode();
    }

    public String toString() {
        return "CrashReportWrapper(throwable=" + this.f26318a + ')';
    }

    public final n9 a(Throwable throwable) {
        kotlin.jvm.internal.r.g(throwable, "throwable");
        return new n9(throwable);
    }

    public final Throwable a() {
        return this.f26318a;
    }
}

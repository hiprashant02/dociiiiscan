package com.inmobi.media;
/* renamed from: com.inmobi.media.h3  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C0907h3 extends C1141x5 {

    /* renamed from: g  reason: collision with root package name */
    public final StackTraceElement[] f22519g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0907h3(Thread thread, Throwable error) {
        super("crashReporting", "CrashEvent", Xc.a(thread, error));
        kotlin.jvm.internal.r.g(thread, "thread");
        kotlin.jvm.internal.r.g(error, "error");
        StackTraceElement[] stackTrace = error.getStackTrace();
        kotlin.jvm.internal.r.f(stackTrace, "getStackTrace(...)");
        this.f22519g = stackTrace;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0907h3(java.lang.String r5) {
        /*
            r4 = this;
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.r.f(r0, r1)
            java.lang.String r1 = "component"
            java.lang.String r2 = "crashReporting"
            kotlin.jvm.internal.r.g(r2, r1)
            java.lang.String r1 = "eventType"
            java.lang.String r3 = "CatchEvent"
            kotlin.jvm.internal.r.g(r3, r1)
            java.lang.String r1 = "eventId"
            kotlin.jvm.internal.r.g(r0, r1)
            r4.<init>(r0, r2, r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C0907h3.<init>(java.lang.String):void");
    }
}

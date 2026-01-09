package com.apm.insight;

import com.apm.insight.l.g;
/* compiled from: Ensure.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static com.apm.insight.b.a f8867a = new com.apm.insight.b.a();

    public static com.apm.insight.b.a a() {
        return f8867a;
    }

    public static void a(Throwable th2, String str) {
        if (e.i().isEnsureEnable() && !g.a(th2)) {
            com.apm.insight.f.b.a(th2, str, "core_exception_monitor");
        }
    }
}

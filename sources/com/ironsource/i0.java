package com.ironsource;

import com.ironsource.q1;
/* loaded from: classes4.dex */
public final class i0 {

    /* renamed from: a  reason: collision with root package name */
    private q1.a f24728a;

    public i0(q1.a performance) {
        kotlin.jvm.internal.r.g(performance, "performance");
        this.f24728a = performance;
    }

    public static /* synthetic */ i0 a(i0 i0Var, q1.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = i0Var.f24728a;
        }
        return i0Var.a(aVar);
    }

    public final q1.a b() {
        return this.f24728a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof i0) && this.f24728a == ((i0) obj).f24728a) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.f24728a.hashCode();
    }

    public String toString() {
        return "AdInstancePerformance(performance=" + this.f24728a + ')';
    }

    public final i0 a(q1.a performance) {
        kotlin.jvm.internal.r.g(performance, "performance");
        return new i0(performance);
    }

    public final void b(q1.a aVar) {
        kotlin.jvm.internal.r.g(aVar, "<set-?>");
        this.f24728a = aVar;
    }

    public final q1.a a() {
        return this.f24728a;
    }
}

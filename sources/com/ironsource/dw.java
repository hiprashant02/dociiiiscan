package com.ironsource;

import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes4.dex */
public final class dw {

    /* renamed from: a  reason: collision with root package name */
    private final List<a0> f24038a;

    /* JADX WARN: Multi-variable type inference failed */
    public dw(List<? extends a0> instances) {
        kotlin.jvm.internal.r.g(instances, "instances");
        this.f24038a = instances;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ dw a(dw dwVar, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = dwVar.f24038a;
        }
        return dwVar.a(list);
    }

    public final List<a0> b() {
        return this.f24038a;
    }

    public final int c() {
        return this.f24038a.size();
    }

    public final String d() {
        String S;
        ArrayList arrayList = new ArrayList();
        for (a0 a0Var : this.f24038a) {
            arrayList.add(a(a0Var.h(), a0Var.q()));
        }
        S = yj.z.S(arrayList, SchemaConstants.SEPARATOR_COMMA, null, null, 0, null, null, 62, null);
        return S;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof dw) && kotlin.jvm.internal.r.b(this.f24038a, ((dw) obj).f24038a)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.f24038a.hashCode();
    }

    public String toString() {
        return "WaterfallInstances(instances=" + this.f24038a + ')';
    }

    public final dw a(List<? extends a0> instances) {
        kotlin.jvm.internal.r.g(instances, "instances");
        return new dw(instances);
    }

    private final String a(m5 m5Var, int i10) {
        kotlin.jvm.internal.j0 j0Var = kotlin.jvm.internal.j0.f48060a;
        String format = String.format("%s%s", Arrays.copyOf(new Object[]{Integer.valueOf(i10), m5Var.c()}, 2));
        kotlin.jvm.internal.r.f(format, "format(format, *args)");
        return format;
    }

    public final List<a0> a() {
        return this.f24038a;
    }
}

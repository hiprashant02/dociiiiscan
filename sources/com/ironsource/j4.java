package com.ironsource;

import java.util.Map;
/* loaded from: classes4.dex */
public final class j4 {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, String> f24914a;

    public j4() {
        this(null, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ j4 a(j4 j4Var, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = j4Var.f24914a;
        }
        return j4Var.a(map);
    }

    public final Map<String, String> b() {
        return this.f24914a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof j4) && kotlin.jvm.internal.r.b(this.f24914a, ((j4) obj).f24914a)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.f24914a.hashCode();
    }

    public String toString() {
        return "ApplicationExternalSettings(mediationTypes=" + this.f24914a + ')';
    }

    public j4(Map<String, String> mediationTypes) {
        kotlin.jvm.internal.r.g(mediationTypes, "mediationTypes");
        this.f24914a = mediationTypes;
    }

    public final j4 a(Map<String, String> mediationTypes) {
        kotlin.jvm.internal.r.g(mediationTypes, "mediationTypes");
        return new j4(mediationTypes);
    }

    public /* synthetic */ j4(Map map, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? yj.m0.g() : map);
    }

    public final Map<String, String> a() {
        return this.f24914a;
    }
}

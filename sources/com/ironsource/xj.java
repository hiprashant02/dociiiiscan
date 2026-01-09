package com.ironsource;
/* loaded from: classes4.dex */
public final class xj {

    /* renamed from: a  reason: collision with root package name */
    private final String f28385a;

    /* renamed from: b  reason: collision with root package name */
    private final String f28386b;

    public xj(String advId, String advIdType) {
        kotlin.jvm.internal.r.g(advId, "advId");
        kotlin.jvm.internal.r.g(advIdType, "advIdType");
        this.f28385a = advId;
        this.f28386b = advIdType;
    }

    public static /* synthetic */ xj a(xj xjVar, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = xjVar.f28385a;
        }
        if ((i10 & 2) != 0) {
            str2 = xjVar.f28386b;
        }
        return xjVar.a(str, str2);
    }

    public final String b() {
        return this.f28386b;
    }

    public final String c() {
        return this.f28385a;
    }

    public final String d() {
        return this.f28386b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xj)) {
            return false;
        }
        xj xjVar = (xj) obj;
        if (kotlin.jvm.internal.r.b(this.f28385a, xjVar.f28385a) && kotlin.jvm.internal.r.b(this.f28386b, xjVar.f28386b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.f28385a.hashCode() * 31) + this.f28386b.hashCode();
    }

    public String toString() {
        return "IronSourceAdvId(advId=" + this.f28385a + ", advIdType=" + this.f28386b + ')';
    }

    public final xj a(String advId, String advIdType) {
        kotlin.jvm.internal.r.g(advId, "advId");
        kotlin.jvm.internal.r.g(advIdType, "advIdType");
        return new xj(advId, advIdType);
    }

    public final String a() {
        return this.f28385a;
    }
}

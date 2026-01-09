package com.ironsource;
/* loaded from: classes4.dex */
public final class wi {

    /* renamed from: a  reason: collision with root package name */
    private final String f28252a;

    /* renamed from: b  reason: collision with root package name */
    private final int f28253b;

    /* renamed from: c  reason: collision with root package name */
    private final String f28254c;

    public wi() {
        this(null, 0, null, 7, null);
    }

    public static /* synthetic */ wi a(wi wiVar, String str, int i10, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = wiVar.f28252a;
        }
        if ((i11 & 2) != 0) {
            i10 = wiVar.f28253b;
        }
        if ((i11 & 4) != 0) {
            str2 = wiVar.f28254c;
        }
        return wiVar.a(str, i10, str2);
    }

    public final int b() {
        return this.f28253b;
    }

    public final String c() {
        return this.f28254c;
    }

    public final String d() {
        return this.f28254c;
    }

    public final String e() {
        return this.f28252a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wi)) {
            return false;
        }
        wi wiVar = (wi) obj;
        if (kotlin.jvm.internal.r.b(this.f28252a, wiVar.f28252a) && this.f28253b == wiVar.f28253b && kotlin.jvm.internal.r.b(this.f28254c, wiVar.f28254c)) {
            return true;
        }
        return false;
    }

    public final int f() {
        return this.f28253b;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = ((this.f28252a.hashCode() * 31) + Integer.hashCode(this.f28253b)) * 31;
        String str = this.f28254c;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public String toString() {
        return "InstanceInformation(instanceId=" + this.f28252a + ", instanceType=" + this.f28253b + ", dynamicDemandSourceId=" + this.f28254c + ')';
    }

    public wi(String instanceId, int i10, String str) {
        kotlin.jvm.internal.r.g(instanceId, "instanceId");
        this.f28252a = instanceId;
        this.f28253b = i10;
        this.f28254c = str;
    }

    public final wi a(String instanceId, int i10, String str) {
        kotlin.jvm.internal.r.g(instanceId, "instanceId");
        return new wi(instanceId, i10, str);
    }

    public /* synthetic */ wi(String str, int i10, String str2, int i11, kotlin.jvm.internal.j jVar) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? 0 : i10, (i11 & 4) != 0 ? "" : str2);
    }

    public final String a() {
        return this.f28252a;
    }
}

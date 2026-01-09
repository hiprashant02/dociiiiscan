package com.ironsource;
/* loaded from: classes4.dex */
public final class dm {

    /* renamed from: a  reason: collision with root package name */
    private final xi f24002a;

    /* renamed from: b  reason: collision with root package name */
    private final String f24003b;

    /* renamed from: c  reason: collision with root package name */
    private final long f24004c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f24005d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f24006e;

    public dm(xi instanceType, String adSourceNameForEvents, long j10, boolean z10, boolean z11) {
        kotlin.jvm.internal.r.g(instanceType, "instanceType");
        kotlin.jvm.internal.r.g(adSourceNameForEvents, "adSourceNameForEvents");
        this.f24002a = instanceType;
        this.f24003b = adSourceNameForEvents;
        this.f24004c = j10;
        this.f24005d = z10;
        this.f24006e = z11;
    }

    public static /* synthetic */ dm a(dm dmVar, xi xiVar, String str, long j10, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            xiVar = dmVar.f24002a;
        }
        if ((i10 & 2) != 0) {
            str = dmVar.f24003b;
        }
        String str2 = str;
        if ((i10 & 4) != 0) {
            j10 = dmVar.f24004c;
        }
        long j11 = j10;
        if ((i10 & 8) != 0) {
            z10 = dmVar.f24005d;
        }
        boolean z12 = z10;
        if ((i10 & 16) != 0) {
            z11 = dmVar.f24006e;
        }
        return dmVar.a(xiVar, str2, j11, z12, z11);
    }

    public final String b() {
        return this.f24003b;
    }

    public final long c() {
        return this.f24004c;
    }

    public final boolean d() {
        return this.f24005d;
    }

    public final boolean e() {
        return this.f24006e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dm)) {
            return false;
        }
        dm dmVar = (dm) obj;
        if (this.f24002a == dmVar.f24002a && kotlin.jvm.internal.r.b(this.f24003b, dmVar.f24003b) && this.f24004c == dmVar.f24004c && this.f24005d == dmVar.f24005d && this.f24006e == dmVar.f24006e) {
            return true;
        }
        return false;
    }

    public final String f() {
        return this.f24003b;
    }

    public final xi g() {
        return this.f24002a;
    }

    public final long h() {
        return this.f24004c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((((this.f24002a.hashCode() * 31) + this.f24003b.hashCode()) * 31) + Long.hashCode(this.f24004c)) * 31;
        boolean z10 = this.f24005d;
        int i10 = 1;
        int i11 = z10;
        if (z10 != 0) {
            i11 = 1;
        }
        int i12 = (hashCode + i11) * 31;
        boolean z11 = this.f24006e;
        if (!z11) {
            i10 = z11 ? 1 : 0;
        }
        return i12 + i10;
    }

    public final boolean i() {
        return this.f24006e;
    }

    public final boolean j() {
        return this.f24005d;
    }

    public String toString() {
        return "LoadTaskConfig(instanceType=" + this.f24002a + ", adSourceNameForEvents=" + this.f24003b + ", loadTimeoutInMills=" + this.f24004c + ", isOneFlow=" + this.f24005d + ", isMultipleAdObjects=" + this.f24006e + ')';
    }

    public /* synthetic */ dm(xi xiVar, String str, long j10, boolean z10, boolean z11, int i10, kotlin.jvm.internal.j jVar) {
        this(xiVar, str, j10, z10, (i10 & 16) != 0 ? true : z11);
    }

    public final dm a(xi instanceType, String adSourceNameForEvents, long j10, boolean z10, boolean z11) {
        kotlin.jvm.internal.r.g(instanceType, "instanceType");
        kotlin.jvm.internal.r.g(adSourceNameForEvents, "adSourceNameForEvents");
        return new dm(instanceType, adSourceNameForEvents, j10, z10, z11);
    }

    public final xi a() {
        return this.f24002a;
    }
}

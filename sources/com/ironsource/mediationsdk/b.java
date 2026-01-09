package com.ironsource.mediationsdk;

import com.ironsource.mediationsdk.s;
/* loaded from: classes4.dex */
final class b {

    /* renamed from: a  reason: collision with root package name */
    private final s.d f25405a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f25406b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f25407c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f25408d;

    public b(s.d sdkState, boolean z10, boolean z11, boolean z12) {
        kotlin.jvm.internal.r.g(sdkState, "sdkState");
        this.f25405a = sdkState;
        this.f25406b = z10;
        this.f25407c = z11;
        this.f25408d = z12;
    }

    public static /* synthetic */ b a(b bVar, s.d dVar, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            dVar = bVar.f25405a;
        }
        if ((i10 & 2) != 0) {
            z10 = bVar.f25406b;
        }
        if ((i10 & 4) != 0) {
            z11 = bVar.f25407c;
        }
        if ((i10 & 8) != 0) {
            z12 = bVar.f25408d;
        }
        return bVar.a(dVar, z10, z11, z12);
    }

    public final boolean b() {
        return this.f25406b;
    }

    public final boolean c() {
        return this.f25407c;
    }

    public final boolean d() {
        return this.f25408d;
    }

    public final s.d e() {
        return this.f25405a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f25405a == bVar.f25405a && this.f25406b == bVar.f25406b && this.f25407c == bVar.f25407c && this.f25408d == bVar.f25408d) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        return this.f25408d;
    }

    public final boolean g() {
        return this.f25407c;
    }

    public final boolean h() {
        return this.f25406b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = this.f25405a.hashCode() * 31;
        boolean z10 = this.f25406b;
        int i10 = 1;
        int i11 = z10;
        if (z10 != 0) {
            i11 = 1;
        }
        int i12 = (hashCode + i11) * 31;
        boolean z11 = this.f25407c;
        int i13 = z11;
        if (z11 != 0) {
            i13 = 1;
        }
        int i14 = (i12 + i13) * 31;
        boolean z12 = this.f25408d;
        if (!z12) {
            i10 = z12 ? 1 : 0;
        }
        return i14 + i10;
    }

    public String toString() {
        return "AdUnitInitStateInfo(sdkState=" + this.f25405a + ", isRetryForMoreThan15Secs=" + this.f25406b + ", isDemandOnlyInitRequested=" + this.f25407c + ", isAdUnitInitRequested=" + this.f25408d + ')';
    }

    public final b a(s.d sdkState, boolean z10, boolean z11, boolean z12) {
        kotlin.jvm.internal.r.g(sdkState, "sdkState");
        return new b(sdkState, z10, z11, z12);
    }

    public final s.d a() {
        return this.f25405a;
    }
}

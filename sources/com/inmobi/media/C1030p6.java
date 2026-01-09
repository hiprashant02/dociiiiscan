package com.inmobi.media;
/* renamed from: com.inmobi.media.p6  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1030p6 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f22819a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22820b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f22821c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f22822d;

    public C1030p6(boolean z10, String landingScheme, boolean z11, boolean z12) {
        kotlin.jvm.internal.r.g(landingScheme, "landingScheme");
        this.f22819a = z10;
        this.f22820b = landingScheme;
        this.f22821c = z11;
        this.f22822d = z12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1030p6)) {
            return false;
        }
        C1030p6 c1030p6 = (C1030p6) obj;
        if (this.f22819a == c1030p6.f22819a && kotlin.jvm.internal.r.b(this.f22820b, c1030p6.f22820b) && this.f22821c == c1030p6.f22821c && this.f22822d == c1030p6.f22822d) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final int hashCode() {
        boolean z10 = this.f22819a;
        int i10 = 1;
        ?? r02 = z10;
        if (z10) {
            r02 = 1;
        }
        int hashCode = (this.f22820b.hashCode() + (r02 * 31)) * 31;
        ?? r03 = this.f22821c;
        int i11 = r03;
        if (r03 != 0) {
            i11 = 1;
        }
        int i12 = (hashCode + i11) * 31;
        boolean z11 = this.f22822d;
        if (!z11) {
            i10 = z11 ? 1 : 0;
        }
        return i12 + i10;
    }

    public final String toString() {
        return "LandingPageState(isInAppBrowser=" + this.f22819a + ", landingScheme=" + this.f22820b + ", isCCTEnabled=" + this.f22821c + ", isPartialTabsEnabled=" + this.f22822d + ')';
    }
}

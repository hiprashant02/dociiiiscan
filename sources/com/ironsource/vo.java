package com.ironsource;
/* loaded from: classes4.dex */
public final class vo {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f28156a;

    /* renamed from: b  reason: collision with root package name */
    private final int f28157b;

    public vo() {
        this(false, 0, 3, null);
    }

    public static /* synthetic */ vo a(vo voVar, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = voVar.f28156a;
        }
        if ((i11 & 2) != 0) {
            i10 = voVar.f28157b;
        }
        return voVar.a(z10, i10);
    }

    public final int b() {
        return this.f28157b;
    }

    public final int c() {
        return this.f28157b;
    }

    public final boolean d() {
        return this.f28156a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vo)) {
            return false;
        }
        vo voVar = (vo) obj;
        if (this.f28156a == voVar.f28156a && this.f28157b == voVar.f28157b) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z10 = this.f28156a;
        ?? r02 = z10;
        if (z10) {
            r02 = 1;
        }
        return (r02 * 31) + Integer.hashCode(this.f28157b);
    }

    public String toString() {
        return "OpenUrlConfigurations(isImmersive=" + this.f28156a + ", flags=" + this.f28157b + ')';
    }

    public vo(boolean z10, int i10) {
        this.f28156a = z10;
        this.f28157b = i10;
    }

    public final vo a(boolean z10, int i10) {
        return new vo(z10, i10);
    }

    public /* synthetic */ vo(boolean z10, int i10, int i11, kotlin.jvm.internal.j jVar) {
        this((i11 & 1) != 0 ? false : z10, (i11 & 2) != 0 ? 805306368 : i10);
    }

    public final boolean a() {
        return this.f28156a;
    }
}

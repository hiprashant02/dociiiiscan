package com.ironsource;

import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class uv {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f27999a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f28000b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f28001c;

    public uv(boolean z10, boolean z11, boolean z12) {
        this.f27999a = z10;
        this.f28000b = z11;
        this.f28001c = z12;
    }

    public static /* synthetic */ uv a(uv uvVar, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = uvVar.f27999a;
        }
        if ((i10 & 2) != 0) {
            z11 = uvVar.f28000b;
        }
        if ((i10 & 4) != 0) {
            z12 = uvVar.f28001c;
        }
        return uvVar.a(z10, z11, z12);
    }

    public final boolean b() {
        return this.f28000b;
    }

    public final boolean c() {
        return this.f28001c;
    }

    public final boolean d() {
        return this.f28001c;
    }

    public final boolean e() {
        return this.f27999a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uv)) {
            return false;
        }
        uv uvVar = (uv) obj;
        if (this.f27999a == uvVar.f27999a && this.f28000b == uvVar.f28000b && this.f28001c == uvVar.f28001c) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        return this.f28000b;
    }

    public final JSONObject g() {
        JSONObject put = new JSONObject().put(vg.f28086k, this.f27999a).put(vg.f28087l, this.f28000b).put(vg.f28088m, this.f28001c);
        kotlin.jvm.internal.r.f(put, "JSONObject()\n        .pu…ts.IS_SHOWN_KEY, isShown)");
        return put;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    public int hashCode() {
        boolean z10 = this.f27999a;
        int i10 = 1;
        ?? r02 = z10;
        if (z10) {
            r02 = 1;
        }
        int i11 = r02 * 31;
        ?? r22 = this.f28000b;
        int i12 = r22;
        if (r22 != 0) {
            i12 = 1;
        }
        int i13 = (i11 + i12) * 31;
        boolean z11 = this.f28001c;
        if (!z11) {
            i10 = z11 ? 1 : 0;
        }
        return i13 + i10;
    }

    public String toString() {
        return "ViewVisibilityParams(isVisible=" + this.f27999a + ", isWindowVisible=" + this.f28000b + ", isShown=" + this.f28001c + ')';
    }

    public final uv a(boolean z10, boolean z11, boolean z12) {
        return new uv(z10, z11, z12);
    }

    public final boolean a() {
        return this.f27999a;
    }
}

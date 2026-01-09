package com.ironsource;

import java.util.Arrays;
/* loaded from: classes4.dex */
public final class kp {

    /* renamed from: a  reason: collision with root package name */
    private boolean f25067a;

    /* renamed from: b  reason: collision with root package name */
    private String f25068b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f25069c;

    /* renamed from: d  reason: collision with root package name */
    private int f25070d;

    /* renamed from: e  reason: collision with root package name */
    private int[] f25071e;

    /* renamed from: f  reason: collision with root package name */
    private int[] f25072f;

    public kp() {
        this(false, null, false, 0, null, null, 63, null);
    }

    public static /* synthetic */ kp a(kp kpVar, boolean z10, String str, boolean z11, int i10, int[] iArr, int[] iArr2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = kpVar.f25067a;
        }
        if ((i11 & 2) != 0) {
            str = kpVar.f25068b;
        }
        String str2 = str;
        if ((i11 & 4) != 0) {
            z11 = kpVar.f25069c;
        }
        boolean z12 = z11;
        if ((i11 & 8) != 0) {
            i10 = kpVar.f25070d;
        }
        int i12 = i10;
        if ((i11 & 16) != 0) {
            iArr = kpVar.f25071e;
        }
        int[] iArr3 = iArr;
        if ((i11 & 32) != 0) {
            iArr2 = kpVar.f25072f;
        }
        return kpVar.a(z10, str2, z12, i12, iArr3, iArr2);
    }

    public final String b() {
        return this.f25068b;
    }

    public final boolean c() {
        return this.f25069c;
    }

    public final int d() {
        return this.f25070d;
    }

    public final int[] e() {
        return this.f25071e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kp)) {
            return false;
        }
        kp kpVar = (kp) obj;
        if (this.f25067a == kpVar.f25067a && kotlin.jvm.internal.r.b(this.f25068b, kpVar.f25068b) && this.f25069c == kpVar.f25069c && this.f25070d == kpVar.f25070d && kotlin.jvm.internal.r.b(this.f25071e, kpVar.f25071e) && kotlin.jvm.internal.r.b(this.f25072f, kpVar.f25072f)) {
            return true;
        }
        return false;
    }

    public final int[] f() {
        return this.f25072f;
    }

    public final boolean g() {
        return this.f25069c;
    }

    public final int h() {
        return this.f25070d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    public int hashCode() {
        int hashCode;
        boolean z10 = this.f25067a;
        int i10 = 1;
        ?? r02 = z10;
        if (z10) {
            r02 = 1;
        }
        int hashCode2 = ((r02 * 31) + this.f25068b.hashCode()) * 31;
        boolean z11 = this.f25069c;
        if (!z11) {
            i10 = z11 ? 1 : 0;
        }
        int hashCode3 = (((hashCode2 + i10) * 31) + Integer.hashCode(this.f25070d)) * 31;
        int[] iArr = this.f25071e;
        int i11 = 0;
        if (iArr == null) {
            hashCode = 0;
        } else {
            hashCode = Arrays.hashCode(iArr);
        }
        int i12 = (hashCode3 + hashCode) * 31;
        int[] iArr2 = this.f25072f;
        if (iArr2 != null) {
            i11 = Arrays.hashCode(iArr2);
        }
        return i12 + i11;
    }

    public final boolean i() {
        return this.f25067a;
    }

    public final String j() {
        return this.f25068b;
    }

    public final int[] k() {
        return this.f25072f;
    }

    public final int[] l() {
        return this.f25071e;
    }

    public String toString() {
        return "PixelSettings(pixelEventsEnabled=" + this.f25067a + ", pixelEventsUrl=" + this.f25068b + ", pixelEventsCompression=" + this.f25069c + ", pixelEventsCompressionLevel=" + this.f25070d + ", pixelOptOut=" + Arrays.toString(this.f25071e) + ", pixelOptIn=" + Arrays.toString(this.f25072f) + ')';
    }

    public kp(boolean z10, String pixelEventsUrl, boolean z11, int i10, int[] iArr, int[] iArr2) {
        kotlin.jvm.internal.r.g(pixelEventsUrl, "pixelEventsUrl");
        this.f25067a = z10;
        this.f25068b = pixelEventsUrl;
        this.f25069c = z11;
        this.f25070d = i10;
        this.f25071e = iArr;
        this.f25072f = iArr2;
    }

    public final kp a(boolean z10, String pixelEventsUrl, boolean z11, int i10, int[] iArr, int[] iArr2) {
        kotlin.jvm.internal.r.g(pixelEventsUrl, "pixelEventsUrl");
        return new kp(z10, pixelEventsUrl, z11, i10, iArr, iArr2);
    }

    public final void b(boolean z10) {
        this.f25067a = z10;
    }

    public /* synthetic */ kp(boolean z10, String str, boolean z11, int i10, int[] iArr, int[] iArr2, int i11, kotlin.jvm.internal.j jVar) {
        this((i11 & 1) != 0 ? true : z10, (i11 & 2) != 0 ? lp.f25210a : str, (i11 & 4) != 0 ? false : z11, (i11 & 8) != 0 ? -1 : i10, (i11 & 16) != 0 ? null : iArr, (i11 & 32) != 0 ? null : iArr2);
    }

    public final void a(int i10) {
        this.f25070d = i10;
    }

    public final void b(int[] iArr) {
        this.f25071e = iArr;
    }

    public final void a(String str) {
        kotlin.jvm.internal.r.g(str, "<set-?>");
        this.f25068b = str;
    }

    public final void a(boolean z10) {
        this.f25069c = z10;
    }

    public final void a(int[] iArr) {
        this.f25072f = iArr;
    }

    public final boolean a() {
        return this.f25067a;
    }
}

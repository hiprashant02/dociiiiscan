package com.ironsource;
/* loaded from: classes4.dex */
public final class l8 {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f25115a;

    /* renamed from: b  reason: collision with root package name */
    private final n8 f25116b;

    /* loaded from: classes4.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f25117a;

        static {
            int[] iArr = new int[n8.values().length];
            try {
                iArr[n8.Delivery.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n8.Pacing.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[n8.ShowCount.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f25117a = iArr;
        }
    }

    public l8(boolean z10, n8 n8Var) {
        this.f25115a = z10;
        this.f25116b = n8Var;
    }

    public static /* synthetic */ l8 a(l8 l8Var, boolean z10, n8 n8Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = l8Var.f25115a;
        }
        if ((i10 & 2) != 0) {
            n8Var = l8Var.f25116b;
        }
        return l8Var.a(z10, n8Var);
    }

    public final n8 b() {
        return this.f25116b;
    }

    public final n8 c() {
        return this.f25116b;
    }

    public final boolean d() {
        return this.f25115a;
    }

    public final String e() {
        int i10;
        n8 n8Var = this.f25116b;
        if (n8Var == null) {
            i10 = -1;
        } else {
            i10 = a.f25117a[n8Var.ordinal()];
        }
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    return null;
                }
                return "Max ad cap reached";
            }
            return "In pacing mode";
        }
        return "Placement delivery is false";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l8)) {
            return false;
        }
        l8 l8Var = (l8) obj;
        if (this.f25115a == l8Var.f25115a && this.f25116b == l8Var.f25116b) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        int hashCode;
        boolean z10 = this.f25115a;
        ?? r02 = z10;
        if (z10) {
            r02 = 1;
        }
        int i10 = r02 * 31;
        n8 n8Var = this.f25116b;
        if (n8Var == null) {
            hashCode = 0;
        } else {
            hashCode = n8Var.hashCode();
        }
        return i10 + hashCode;
    }

    public String toString() {
        return "CappingStatus(isCapped=" + this.f25115a + " reason=" + this.f25116b + ')';
    }

    public /* synthetic */ l8(boolean z10, n8 n8Var, int i10, kotlin.jvm.internal.j jVar) {
        this(z10, (i10 & 2) != 0 ? null : n8Var);
    }

    public final l8 a(boolean z10, n8 n8Var) {
        return new l8(z10, n8Var);
    }

    public final boolean a() {
        return this.f25115a;
    }
}

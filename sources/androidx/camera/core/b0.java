package androidx.camera.core;
/* compiled from: DynamicRange.java */
/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: c  reason: collision with root package name */
    public static final b0 f2714c = new b0(0, 0);

    /* renamed from: d  reason: collision with root package name */
    public static final b0 f2715d = new b0(1, 8);

    /* renamed from: e  reason: collision with root package name */
    public static final b0 f2716e = new b0(2, 10);

    /* renamed from: f  reason: collision with root package name */
    public static final b0 f2717f = new b0(3, 10);

    /* renamed from: g  reason: collision with root package name */
    public static final b0 f2718g = new b0(4, 10);

    /* renamed from: h  reason: collision with root package name */
    public static final b0 f2719h = new b0(5, 10);

    /* renamed from: i  reason: collision with root package name */
    public static final b0 f2720i = new b0(6, 10);

    /* renamed from: j  reason: collision with root package name */
    public static final b0 f2721j = new b0(6, 8);

    /* renamed from: a  reason: collision with root package name */
    private final int f2722a;

    /* renamed from: b  reason: collision with root package name */
    private final int f2723b;

    public b0(int i10, int i11) {
        this.f2722a = i10;
        this.f2723b = i11;
    }

    private static String c(int i10) {
        switch (i10) {
            case 0:
                return "UNSPECIFIED";
            case 1:
                return "SDR";
            case 2:
                return "HDR_UNSPECIFIED";
            case 3:
                return "HLG";
            case 4:
                return "HDR10";
            case 5:
                return "HDR10_PLUS";
            case 6:
                return "DOLBY_VISION";
            default:
                return "<Unknown>";
        }
    }

    public int a() {
        return this.f2723b;
    }

    public int b() {
        return this.f2722a;
    }

    public boolean d() {
        if (e() && b() != 1 && a() == 10) {
            return true;
        }
        return false;
    }

    public boolean e() {
        if (b() != 0 && b() != 2 && a() != 0) {
            return true;
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        if (this.f2722a == b0Var.b() && this.f2723b == b0Var.a()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((this.f2722a ^ 1000003) * 1000003) ^ this.f2723b;
    }

    public String toString() {
        return "DynamicRange@" + Integer.toHexString(System.identityHashCode(this)) + "{encoding=" + c(this.f2722a) + ", bitDepth=" + this.f2723b + "}";
    }
}

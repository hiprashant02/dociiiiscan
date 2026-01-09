package w9;
/* compiled from: MathUtils.java */
/* loaded from: classes2.dex */
public class b {
    public static int a(float f10) {
        return ((int) (f10 + 16384.999999999996d)) - 16384;
    }

    public static int b(float f10) {
        return ((int) (f10 + 16384.0d)) - 16384;
    }

    public static float c(float f10, float f11, float f12) {
        if (f10 <= f11) {
            return f11;
        }
        if (f10 >= f12) {
            return f12;
        }
        return f10;
    }

    public static float d(float f10, float f11) {
        if (f10 > f11) {
            return f11;
        }
        return f10;
    }

    public static float e(float f10, float f11) {
        if (f10 < f11) {
            return f11;
        }
        return f10;
    }
}

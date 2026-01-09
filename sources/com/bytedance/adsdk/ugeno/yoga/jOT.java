package com.bytedance.adsdk.ugeno.yoga;
/* loaded from: classes.dex */
public class jOT {
    public static long Ry(float f10, float f11) {
        int floatToRawIntBits = Float.floatToRawIntBits(f10);
        return Float.floatToRawIntBits(f11) | (floatToRawIntBits << 32);
    }

    public static long Ry(int i10, int i11) {
        return Ry(i10, i11);
    }
}

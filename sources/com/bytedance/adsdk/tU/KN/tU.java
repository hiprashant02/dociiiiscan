package com.bytedance.adsdk.tU.KN;

import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes.dex */
public class tU {
    private static float Ry(float f10) {
        return f10 <= 0.0031308f ? f10 * 12.92f : (float) ((Math.pow(f10, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    private static float tU(float f10) {
        if (f10 <= 0.04045f) {
            return f10 / 12.92f;
        }
        return (float) Math.pow((f10 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static int Ry(float f10, int i10, int i11) {
        if (i10 == i11) {
            return i10;
        }
        float f11 = ((i10 >> 24) & LoaderCallbackInterface.INIT_FAILED) / 255.0f;
        float tU = tU(((i10 >> 16) & LoaderCallbackInterface.INIT_FAILED) / 255.0f);
        float tU2 = tU(((i10 >> 8) & LoaderCallbackInterface.INIT_FAILED) / 255.0f);
        float tU3 = tU((i10 & LoaderCallbackInterface.INIT_FAILED) / 255.0f);
        float tU4 = tU(((i11 >> 16) & LoaderCallbackInterface.INIT_FAILED) / 255.0f);
        float tU5 = tU(((i11 >> 8) & LoaderCallbackInterface.INIT_FAILED) / 255.0f);
        float tU6 = tU3 + (f10 * (tU((i11 & LoaderCallbackInterface.INIT_FAILED) / 255.0f) - tU3));
        return (Math.round(Ry(tU + ((tU4 - tU) * f10)) * 255.0f) << 16) | (Math.round((f11 + (((((i11 >> 24) & LoaderCallbackInterface.INIT_FAILED) / 255.0f) - f11) * f10)) * 255.0f) << 24) | (Math.round(Ry(tU2 + ((tU5 - tU2) * f10)) * 255.0f) << 8) | Math.round(Ry(tU6) * 255.0f);
    }
}

package com.bytedance.sdk.openadsdk.core.jC.Ry;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.Window;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class Ry {
    public static Pair<Float, Float> Ry(Window window, int i10) {
        View decorView = window.getDecorView();
        float[] fArr = {decorView.getWidth() - (decorView.getPaddingLeft() * 2), decorView.getHeight() - (decorView.getPaddingTop() * 2)};
        fArr[0] = uV.LbE(window.getContext(), fArr[0]);
        float LbE = uV.LbE(window.getContext(), fArr[1]);
        fArr[1] = LbE;
        if (fArr[0] < 10.0f || LbE < 10.0f) {
            fArr = Ry(window.getContext(), uV.LbE(window.getContext(), uV.Ry()), i10);
        }
        float max = Math.max(fArr[0], fArr[1]);
        float min = Math.min(fArr[0], fArr[1]);
        if (i10 == 1) {
            fArr[0] = min;
            fArr[1] = max;
        } else {
            fArr[0] = max;
            fArr[1] = min;
        }
        return new Pair<>(Float.valueOf(fArr[0]), Float.valueOf(fArr[1]));
    }

    public static float tU(Context context) {
        return uV.LbE(context, uV.BOt(context));
    }

    private static float[] Ry(Context context, int i10, int i11) {
        float Ry = Ry(context);
        float tU = tU(context);
        if ((i11 == 1) != (Ry > tU)) {
            float f10 = Ry + tU;
            tU = f10 - tU;
            Ry = f10 - tU;
        }
        if (i11 == 1) {
            Ry -= i10;
        } else {
            tU -= i10;
        }
        return new float[]{tU, Ry};
    }

    public static float Ry(Context context) {
        return uV.LbE(context, uV.QM(context));
    }
}

package com.bytedance.adsdk.tU.KN;

import android.graphics.Path;
import android.graphics.PointF;
import com.bytedance.adsdk.tU.zJ.tU.fzd;
import com.bytedance.component.sdk.annotation.FloatRange;
/* loaded from: classes.dex */
public class QlQ {
    private static final PointF Ry = new PointF();

    public static float Ry(float f10, float f11, @FloatRange(from = 0.0d, to = 1.0d) float f12) {
        return f10 + (f12 * (f11 - f10));
    }

    private static int tU(int i10, int i11) {
        int i12 = i10 / i11;
        return (((i10 ^ i11) >= 0) || i10 % i11 == 0) ? i12 : i12 - 1;
    }

    public static boolean zJ(float f10, float f11, float f12) {
        if (f10 >= f11 && f10 <= f12) {
            return true;
        }
        return false;
    }

    public static int Ry(int i10, int i11, @FloatRange(from = 0.0d, to = 1.0d) float f10) {
        return (int) (i10 + (f10 * (i11 - i10)));
    }

    public static PointF Ry(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float tU(float f10, float f11, float f12) {
        return Math.max(f11, Math.min(f12, f10));
    }

    public static void Ry(fzd fzdVar, Path path) {
        path.reset();
        PointF Ry2 = fzdVar.Ry();
        path.moveTo(Ry2.x, Ry2.y);
        Ry.set(Ry2.x, Ry2.y);
        for (int i10 = 0; i10 < fzdVar.zJ().size(); i10++) {
            com.bytedance.adsdk.tU.zJ.Ry ry = fzdVar.zJ().get(i10);
            PointF Ry3 = ry.Ry();
            PointF tU = ry.tU();
            PointF zJ = ry.zJ();
            PointF pointF = Ry;
            if (Ry3.equals(pointF) && tU.equals(zJ)) {
                path.lineTo(zJ.x, zJ.y);
            } else {
                path.cubicTo(Ry3.x, Ry3.y, tU.x, tU.y, zJ.x, zJ.y);
            }
            pointF.set(zJ.x, zJ.y);
        }
        if (fzdVar.tU()) {
            path.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int Ry(float f10, float f11) {
        return Ry((int) f10, (int) f11);
    }

    private static int Ry(int i10, int i11) {
        return i10 - (i11 * tU(i10, i11));
    }

    public static int Ry(int i10, int i11, int i12) {
        return Math.max(i11, Math.min(i12, i10));
    }
}

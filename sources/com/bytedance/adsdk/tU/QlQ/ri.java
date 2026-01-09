package com.bytedance.adsdk.tU.QlQ;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.SparseArray;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
class ri {
    private static final Interpolator Ry = new LinearInterpolator();
    private static SparseArray<WeakReference<Interpolator>> tU;

    ri() {
    }

    private static SparseArray<WeakReference<Interpolator>> Ry() {
        if (tU == null) {
            tU = new SparseArray<>();
        }
        return tU;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0262 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static <T> com.bytedance.adsdk.tU.ISU.Ry<T> tU(com.bytedance.adsdk.tU.ISU r23, android.util.JsonReader r24, float r25, com.bytedance.adsdk.tU.QlQ.cD<T> r26) {
        /*
            Method dump skipped, instructions count: 706
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.tU.QlQ.ri.tU(com.bytedance.adsdk.tU.ISU, android.util.JsonReader, float, com.bytedance.adsdk.tU.QlQ.cD):com.bytedance.adsdk.tU.ISU.Ry");
    }

    private static WeakReference<Interpolator> Ry(int i10) {
        WeakReference<Interpolator> weakReference;
        synchronized (ri.class) {
            weakReference = Ry().get(i10);
        }
        return weakReference;
    }

    private static void Ry(int i10, WeakReference<Interpolator> weakReference) {
        synchronized (ri.class) {
            tU.put(i10, weakReference);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T> com.bytedance.adsdk.tU.ISU.Ry<T> Ry(JsonReader jsonReader, com.bytedance.adsdk.tU.ISU isu, float f10, cD<T> cDVar, boolean z10, boolean z11) {
        if (z10 && z11) {
            return tU(isu, jsonReader, f10, cDVar);
        }
        if (z10) {
            return Ry(isu, jsonReader, f10, cDVar);
        }
        return Ry(jsonReader, f10, cDVar);
    }

    private static <T> com.bytedance.adsdk.tU.ISU.Ry<T> Ry(com.bytedance.adsdk.tU.ISU isu, JsonReader jsonReader, float f10, cD<T> cDVar) {
        Interpolator Ry2;
        jsonReader.beginObject();
        PointF pointF = null;
        T t10 = null;
        T t11 = null;
        PointF pointF2 = null;
        PointF pointF3 = null;
        float f11 = 0.0f;
        boolean z10 = false;
        PointF pointF4 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            char c10 = 65535;
            switch (nextName.hashCode()) {
                case 101:
                    if (nextName.equals("e")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 104:
                    if (nextName.equals("h")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 105:
                    if (nextName.equals("i")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 111:
                    if (nextName.equals("o")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 115:
                    if (nextName.equals("s")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 116:
                    if (nextName.equals("t")) {
                        c10 = 5;
                        break;
                    }
                    break;
                case 3701:
                    if (nextName.equals("ti")) {
                        c10 = 6;
                        break;
                    }
                    break;
                case 3707:
                    if (nextName.equals("to")) {
                        c10 = 7;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    t10 = cDVar.tU(jsonReader, f10);
                    break;
                case 1:
                    if (jsonReader.nextInt() != 1) {
                        z10 = false;
                        break;
                    } else {
                        z10 = true;
                        break;
                    }
                case 2:
                    pointF4 = vv.tU(jsonReader, 1.0f);
                    break;
                case 3:
                    pointF = vv.tU(jsonReader, 1.0f);
                    break;
                case 4:
                    t11 = cDVar.tU(jsonReader, f10);
                    break;
                case 5:
                    f11 = (float) jsonReader.nextDouble();
                    break;
                case 6:
                    pointF3 = vv.tU(jsonReader, f10);
                    break;
                case 7:
                    pointF2 = vv.tU(jsonReader, f10);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (z10) {
            t10 = t11;
        } else if (pointF != null && pointF4 != null) {
            Ry2 = Ry(pointF, pointF4);
            com.bytedance.adsdk.tU.ISU.Ry<T> ry = new com.bytedance.adsdk.tU.ISU.Ry<>(isu, t11, t10, Ry2, f11, null);
            ry.jC = pointF2;
            ry.QM = pointF3;
            return ry;
        }
        Ry2 = Ry;
        com.bytedance.adsdk.tU.ISU.Ry<T> ry2 = new com.bytedance.adsdk.tU.ISU.Ry<>(isu, t11, t10, Ry2, f11, null);
        ry2.jC = pointF2;
        ry2.QM = pointF3;
        return ry2;
    }

    private static Interpolator Ry(PointF pointF, PointF pointF2) {
        Interpolator linearInterpolator;
        pointF.x = com.bytedance.adsdk.tU.KN.QlQ.tU(pointF.x, -1.0f, 1.0f);
        pointF.y = com.bytedance.adsdk.tU.KN.QlQ.tU(pointF.y, -100.0f, 100.0f);
        pointF2.x = com.bytedance.adsdk.tU.KN.QlQ.tU(pointF2.x, -1.0f, 1.0f);
        float tU2 = com.bytedance.adsdk.tU.KN.QlQ.tU(pointF2.y, -100.0f, 100.0f);
        pointF2.y = tU2;
        int Ry2 = com.bytedance.adsdk.tU.KN.KN.Ry(pointF.x, pointF.y, pointF2.x, tU2);
        WeakReference<Interpolator> Ry3 = com.bytedance.adsdk.tU.QlQ.Ry() ? null : Ry(Ry2);
        Interpolator interpolator = Ry3 != null ? Ry3.get() : null;
        if (Ry3 == null || interpolator == null) {
            try {
                linearInterpolator = com.bytedance.adsdk.tU.FtF.Ry(pointF.x, pointF.y, pointF2.x, pointF2.y);
            } catch (IllegalArgumentException e10) {
                if ("The Path cannot loop back on itself.".equals(e10.getMessage())) {
                    linearInterpolator = com.bytedance.adsdk.tU.FtF.Ry(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y);
                } else {
                    linearInterpolator = new LinearInterpolator();
                }
            }
            interpolator = linearInterpolator;
            if (!com.bytedance.adsdk.tU.QlQ.Ry()) {
                try {
                    Ry(Ry2, new WeakReference(interpolator));
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
        }
        return interpolator;
    }

    private static <T> com.bytedance.adsdk.tU.ISU.Ry<T> Ry(JsonReader jsonReader, float f10, cD<T> cDVar) {
        return new com.bytedance.adsdk.tU.ISU.Ry<>(cDVar.tU(jsonReader, f10));
    }
}

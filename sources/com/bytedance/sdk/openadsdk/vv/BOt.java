package com.bytedance.sdk.openadsdk.vv;

import android.content.Context;
import android.hardware.SensorEventListener;
import android.os.Vibrator;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public class BOt {
    public static WeakReference<Ry> Ry;
    protected static final float[] tU = new float[3];
    protected static final float[] zJ = new float[3];
    protected static final float[] LbE = new float[9];
    protected static final float[] QlQ = new float[3];

    public static void LbE(Context context, SensorEventListener sensorEventListener, int i10) {
        if (sensorEventListener != null && context != null) {
            try {
                WeakReference<Ry> weakReference = Ry;
                if (weakReference != null) {
                    weakReference.get();
                }
            } catch (Throwable th2) {
                ISU.Ry("SensorHub", "startListenRotationVector err", th2);
            }
        }
    }

    public static void Ry(Context context, SensorEventListener sensorEventListener) {
    }

    public static void tU(Context context, SensorEventListener sensorEventListener, int i10) {
        if (sensorEventListener != null && context != null) {
            try {
                WeakReference<Ry> weakReference = Ry;
                if (weakReference != null) {
                    weakReference.get();
                }
            } catch (Throwable th2) {
                ISU.Ry("SensorHub", "startListenGyroscope error", th2);
            }
        }
    }

    public static void zJ(Context context, SensorEventListener sensorEventListener, int i10) {
        if (sensorEventListener != null && context != null) {
            try {
                WeakReference<Ry> weakReference = Ry;
                if (weakReference != null) {
                    weakReference.get();
                }
            } catch (Throwable th2) {
                ISU.Ry("SensorHub", "startListenLinearAcceleration error", th2);
            }
        }
    }

    public static void Ry(Ry ry) {
        Ry = new WeakReference<>(ry);
    }

    public static void Ry(Context context, SensorEventListener sensorEventListener, int i10) {
        if (sensorEventListener == null || context == null) {
            return;
        }
        try {
            WeakReference<Ry> weakReference = Ry;
            if (weakReference != null) {
                weakReference.get();
            }
        } catch (Throwable th2) {
            ISU.Ry("SensorHub", "startListenAccelerometer error", th2);
        }
    }

    public static void Ry(Context context, long j10) {
        if (context == null) {
            return;
        }
        ((Vibrator) context.getSystemService("vibrator")).vibrate(j10);
    }
}

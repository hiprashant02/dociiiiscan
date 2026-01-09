package com.bytedance.sdk.component.KN.Ry.ISU;

import android.os.Handler;
import android.os.HandlerThread;
/* loaded from: classes.dex */
public class Ry {
    private static volatile HandlerThread Ry = null;
    private static volatile Handler tU = null;
    private static int zJ = 3000;

    static {
        HandlerThread handlerThread = new HandlerThread("csj_ad_log", 10);
        Ry = handlerThread;
        handlerThread.start();
    }

    public static Handler Ry() {
        if (Ry != null && Ry.isAlive()) {
            if (tU == null) {
                synchronized (Ry.class) {
                    if (tU == null) {
                        tU = new Handler(Ry.getLooper());
                    }
                }
            }
        } else {
            synchronized (Ry.class) {
                if (Ry == null || !Ry.isAlive()) {
                    HandlerThread handlerThread = new HandlerThread("csj_init_handle", -1);
                    Ry = handlerThread;
                    handlerThread.start();
                    tU = new Handler(Ry.getLooper());
                }
            }
        }
        return tU;
    }

    public static int tU() {
        if (zJ <= 0) {
            zJ = 3000;
        }
        return zJ;
    }
}

package com.bytedance.sdk.openadsdk.pIU.Ry;

import android.os.Handler;
import android.os.HandlerThread;
/* loaded from: classes.dex */
public class Ry {
    private static Handler Ry;
    private static HandlerThread tU;

    public static Handler Ry() {
        HandlerThread handlerThread;
        try {
            handlerThread = tU;
        } catch (Throwable unused) {
        }
        if (handlerThread != null && handlerThread.isAlive()) {
            if (Ry == null) {
                synchronized (Ry.class) {
                    if (Ry == null) {
                        Ry = new Handler(tU.getLooper());
                    }
                }
            }
            return Ry;
        }
        synchronized (Ry.class) {
            HandlerThread handlerThread2 = tU;
            if (handlerThread2 == null || !handlerThread2.isAlive()) {
                HandlerThread handlerThread3 = new HandlerThread("csj_ev");
                tU = handlerThread3;
                handlerThread3.start();
                Ry = new Handler(tU.getLooper());
            }
        }
        return Ry;
    }
}

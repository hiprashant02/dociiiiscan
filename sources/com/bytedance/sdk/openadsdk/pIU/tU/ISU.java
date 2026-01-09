package com.bytedance.sdk.openadsdk.pIU.tU;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.bytedance.sdk.component.utils.AC;
/* loaded from: classes.dex */
public class ISU {
    private static Ry Ry;
    private static HandlerThread tU;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Ry extends Handler {
        public Ry(Looper looper) {
            super(looper);
        }

        public void Ry(tU tUVar) {
            if (tUVar == null) {
                return;
            }
            int intValue = tUVar.jOT().intValue();
            if (!hasMessages(intValue)) {
                Message obtain = Message.obtain();
                obtain.what = intValue;
                obtain.obj = tUVar;
                sendMessageDelayed(obtain, tUVar.KN());
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            tU tUVar = (tU) message.obj;
            if (tUVar == null) {
                return;
            }
            int tU = tUVar.tU();
            if (tU == 1) {
                tUVar.ISU();
            } else if (tU == 2) {
                tUVar.jC();
            } else {
                QlQ.tU(tUVar.jOT());
                return;
            }
            if (tUVar.QM()) {
                QlQ.tU(tUVar.jOT());
            } else if (tUVar.AC()) {
                Ry(tUVar);
            }
        }
    }

    public static void Ry() {
    }

    public static void tU(tU tUVar) {
        if (tUVar == null || Ry == null) {
            return;
        }
        try {
            int intValue = tUVar.jOT().intValue();
            if (Ry.hasMessages(intValue)) {
                Ry.removeMessages(intValue);
            }
        } catch (Exception unused) {
        }
    }

    public static void Ry(tU tUVar) {
        if (tUVar == null) {
            return;
        }
        tU();
        Ry ry = Ry;
        if (ry != null) {
            ry.Ry(tUVar);
        }
    }

    public static void tU() {
        if (Ry != null) {
            return;
        }
        try {
            HandlerThread handlerThread = tU;
            if (handlerThread != null && handlerThread.isAlive()) {
                return;
            }
            synchronized (ISU.class) {
                HandlerThread handlerThread2 = tU;
                if (handlerThread2 == null || !handlerThread2.isAlive()) {
                    HandlerThread handlerThread3 = new HandlerThread("csj_MRC");
                    tU = handlerThread3;
                    handlerThread3.start();
                    Ry = new Ry(tU.getLooper());
                }
            }
        } catch (Throwable th2) {
            AC.Ry("MRC", th2.getMessage());
        }
    }
}

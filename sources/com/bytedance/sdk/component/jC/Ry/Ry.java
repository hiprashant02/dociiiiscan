package com.bytedance.sdk.component.jC.Ry;

import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.qv;
/* loaded from: classes.dex */
public class Ry {
    private final LbE<tU> Ry;
    private Handler tU;

    /* renamed from: com.bytedance.sdk.component.jC.Ry.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0208Ry {
        private static final Ry Ry = new Ry();
    }

    public Handler tU() {
        if (this.tU == null) {
            synchronized (Ry.class) {
                if (this.tU == null) {
                    this.tU = Ry("csj_io_handler");
                }
            }
        }
        return this.tU;
    }

    private Ry() {
        this.Ry = LbE.Ry(2);
    }

    public static Ry Ry() {
        return C0208Ry.Ry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(final Handler handler, final Handler handler2) {
        if (handler.getLooper().getQueue().isIdle()) {
            handler.removeCallbacksAndMessages(null);
            handler.getLooper().quit();
            return;
        }
        handler2.postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.jC.Ry.Ry.1
            @Override // java.lang.Runnable
            public void run() {
                Ry.this.Ry(handler, handler2);
            }
        }, 1000L);
    }

    private tU tU(qv.Ry ry, String str) {
        HandlerThread handlerThread = new HandlerThread(str);
        handlerThread.start();
        return new tU(handlerThread, ry);
    }

    public qv Ry(qv.Ry ry, final String str) {
        tU Ry = this.Ry.Ry();
        if (Ry != null) {
            Ry.Ry(ry);
            Ry.post(new Runnable() { // from class: com.bytedance.sdk.component.jC.Ry.Ry.2
                @Override // java.lang.Runnable
                public void run() {
                    Thread.currentThread().setName(str);
                }
            });
            return Ry;
        }
        return tU(ry, str);
    }

    public qv Ry(String str) {
        return Ry((qv.Ry) null, str);
    }

    public boolean Ry(qv qvVar) {
        if (qvVar instanceof tU) {
            tU tUVar = (tU) qvVar;
            if (this.Ry.Ry((LbE<tU>) tUVar)) {
                return true;
            }
            tUVar.tU();
            return true;
        }
        return false;
    }
}

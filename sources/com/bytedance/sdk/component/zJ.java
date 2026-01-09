package com.bytedance.sdk.component;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.Iterator;
import java.util.LinkedList;
/* loaded from: classes.dex */
public class zJ {
    private static volatile Handler tU;
    private static final Object Ry = new Object();
    private static final LinkedList<Runnable> zJ = new LinkedList<>();
    private static Object LbE = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Ry extends Handler {
        Ry(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 1) {
                try {
                    zJ.zJ();
                } catch (OutOfMemoryError unused) {
                }
            }
        }
    }

    private static Handler tU() {
        Handler handler;
        if (tU == null) {
            synchronized (Ry) {
                if (tU == null) {
                    HandlerThread handlerThread = new HandlerThread("queued-work-looper", -2);
                    handlerThread.start();
                    tU = new Ry(handlerThread.getLooper());
                }
                handler = tU;
            }
            return handler;
        }
        return tU;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zJ() {
        LinkedList linkedList;
        synchronized (LbE) {
            synchronized (Ry) {
                LinkedList<Runnable> linkedList2 = zJ;
                linkedList = (LinkedList) linkedList2.clone();
                linkedList2.clear();
                tU().removeMessages(1);
            }
            if (linkedList.size() > 0) {
                Iterator it2 = linkedList.iterator();
                while (it2.hasNext()) {
                    ((Runnable) it2.next()).run();
                }
            }
        }
    }

    public static void Ry(Runnable runnable, boolean z10) {
        try {
            Handler tU2 = tU();
            synchronized (Ry) {
                zJ.add(runnable);
                if (z10) {
                    tU2.sendEmptyMessageDelayed(1, 100L);
                } else {
                    tU2.sendEmptyMessage(1);
                }
            }
        } catch (OutOfMemoryError unused) {
        }
    }
}

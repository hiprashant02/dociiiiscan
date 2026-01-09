package com.bytedance.sdk.openadsdk.LbE;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public class AC {
    private static volatile AC Ry;
    private Map<String, Object> KN;
    private final Executor LbE = Executors.newCachedThreadPool();
    private tU QlQ = tU.Ry();
    private HandlerThread tU;
    private final Handler zJ;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Ry implements Serializable, Runnable {
        public String LbE;
        public Map<String, Object> QlQ;
        public vv zJ;
        public final AtomicInteger Ry = new AtomicInteger(0);
        public final AtomicBoolean tU = new AtomicBoolean(false);
        private final long KN = SystemClock.elapsedRealtime();

        public Ry(vv vvVar, String str, Map<String, Object> map) {
            this.zJ = vvVar;
            this.LbE = str;
            this.QlQ = map;
        }

        public static Ry Ry(vv vvVar, String str, Map<String, Object> map) {
            return new Ry(vvVar, str, map);
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            boolean z10;
            if (this.zJ != null && !TextUtils.isEmpty(this.LbE)) {
                if (this.tU.get()) {
                    str = "dpl_success";
                } else {
                    str = "dpl_failed";
                }
                if (this.QlQ == null) {
                    this.QlQ = new HashMap();
                }
                vv vvVar = this.zJ;
                if (vvVar != null && vvVar.zX() == 0) {
                    Map<String, Object> map = this.QlQ;
                    vv vvVar2 = this.zJ;
                    if (vvVar2 != null && !vvVar2.QlQ()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    map.put("auto_click", Boolean.valueOf(z10));
                }
                this.QlQ.put("lifeCycleInit", Boolean.valueOf(com.bytedance.sdk.openadsdk.core.kj.Ry().zJ()));
                this.QlQ.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(SystemClock.elapsedRealtime() - this.KN));
                zJ.Ry(this.zJ, this.LbE, str, this.QlQ);
            }
        }

        public void tU() {
            this.Ry.incrementAndGet();
        }

        public Ry Ry(boolean z10) {
            this.tU.set(z10);
            return this;
        }

        public int Ry() {
            return this.Ry.get();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class tU {
        public int Ry = 300;
        public int tU = 6000;

        private tU() {
        }

        public static tU Ry() {
            return new tU();
        }
    }

    private AC() {
        if (this.tU == null) {
            HandlerThread handlerThread = new HandlerThread("OpenAppSuccEvent_HandlerThread", 10);
            this.tU = handlerThread;
            handlerThread.start();
        }
        this.zJ = new Handler(this.tU.getLooper(), new Handler.Callback() { // from class: com.bytedance.sdk.openadsdk.LbE.AC.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                Ry ry;
                if (message.what == 100) {
                    Object obj = message.obj;
                    if (obj != null && (obj instanceof Ry)) {
                        ry = (Ry) obj;
                    } else {
                        ry = null;
                    }
                    if (ry != null) {
                        AC.this.tU(ry);
                        return true;
                    }
                    return true;
                }
                return true;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(Ry ry) {
        if (ry == null) {
            return;
        }
        boolean LbE = com.bytedance.sdk.openadsdk.core.kj.Ry().LbE();
        boolean Ry2 = com.bytedance.sdk.openadsdk.core.kj.Ry().Ry(true);
        if (!LbE && Ry2) {
            Ry(ry);
            return;
        }
        if (ry.QlQ == null) {
            ry.QlQ = new HashMap();
        }
        ry.QlQ.put("is_background", Boolean.valueOf(LbE));
        ry.QlQ.put("has_focus", Boolean.valueOf(Ry2));
        zJ(ry.Ry(true));
    }

    private void zJ(Ry ry) {
        if (ry == null) {
            return;
        }
        this.LbE.execute(ry);
    }

    public static AC Ry() {
        if (Ry == null) {
            synchronized (AC.class) {
                if (Ry == null) {
                    Ry = new AC();
                }
            }
        }
        return Ry;
    }

    public AC Ry(Map<String, Object> map) {
        this.KN = map;
        return Ry();
    }

    public void Ry(vv vvVar, String str) {
        Message obtainMessage = this.zJ.obtainMessage();
        obtainMessage.what = 100;
        obtainMessage.obj = Ry.Ry(vvVar, str, this.KN);
        obtainMessage.sendToTarget();
    }

    private void Ry(Ry ry) {
        if (ry == null) {
            return;
        }
        ry.tU();
        int Ry2 = ry.Ry();
        tU tUVar = this.QlQ;
        if (Ry2 * tUVar.Ry > tUVar.tU) {
            zJ(ry.Ry(false));
            return;
        }
        Message obtainMessage = this.zJ.obtainMessage();
        obtainMessage.what = 100;
        obtainMessage.obj = ry;
        this.zJ.sendMessageDelayed(obtainMessage, this.QlQ.Ry);
    }
}

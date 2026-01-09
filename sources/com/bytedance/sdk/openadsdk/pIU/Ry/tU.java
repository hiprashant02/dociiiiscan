package com.bytedance.sdk.openadsdk.pIU.Ry;

import android.os.Handler;
import android.os.SystemClock;
import com.bytedance.sdk.component.jC.jC;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class tU {
    private final vv tU;
    private int Ry = zJ.tU;
    private final AtomicBoolean zJ = new AtomicBoolean(false);
    private final AtomicBoolean LbE = new AtomicBoolean(true);
    private final AtomicInteger QlQ = new AtomicInteger(0);
    private long KN = 0;
    private long ISU = 0;
    private final Runnable jC = new Runnable() { // from class: com.bytedance.sdk.openadsdk.pIU.Ry.tU.3
        @Override // java.lang.Runnable
        public void run() {
            tU.this.LbE();
        }
    };

    public tU(vv vvVar) {
        this.tU = vvVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void KN() {
        if (this.QlQ.get() == 1 && this.KN != 0) {
            Handler Ry = Ry.Ry();
            if (Ry != null) {
                Ry.removeCallbacks(this.jC);
            }
            this.ISU += SystemClock.elapsedRealtime() - this.KN;
            this.KN = 0L;
            this.QlQ.set(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void LbE() {
        if (this.zJ.compareAndSet(false, true)) {
            tU();
            final long elapsedRealtime = this.ISU + (SystemClock.elapsedRealtime() - this.KN);
            this.ISU = elapsedRealtime;
            qi.zJ(new jC("ev_tracker") { // from class: com.bytedance.sdk.openadsdk.pIU.Ry.tU.1
                @Override // java.lang.Runnable
                public void run() {
                    String Ry = xD.Ry(tU.this.tU);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("ev_wait_time_server", tU.this.tU.wU() * 1000);
                        jSONObject.put("ev_wait_time_client", elapsedRealtime);
                    } catch (JSONException e10) {
                        AC.Ry("EvTracker", e10.getMessage());
                    }
                    com.bytedance.sdk.openadsdk.LbE.zJ.tU(tU.this.tU, Ry, tU.this.tU.Bgz(), jSONObject);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void QlQ() {
        if (this.QlQ.get() == 2) {
            this.KN = SystemClock.elapsedRealtime();
            Handler Ry = Ry.Ry();
            if (Ry != null) {
                Ry.postDelayed(this.jC, this.Ry - this.ISU);
            }
            this.QlQ.set(1);
        }
    }

    public void Ry() {
        if (this.QlQ.get() != 0) {
            return;
        }
        this.Ry = this.tU.wU() * 1000;
        this.QlQ.set(1);
        this.KN = SystemClock.elapsedRealtime();
        Handler Ry = Ry.Ry();
        if (Ry != null) {
            Ry.postDelayed(this.jC, this.Ry);
        }
    }

    public void tU() {
        this.QlQ.set(3);
        Handler Ry = Ry.Ry();
        if (Ry != null) {
            Ry.removeCallbacks(this.jC);
        }
    }

    public boolean zJ() {
        return this.QlQ.get() == 3;
    }

    public void Ry(final int i10) {
        Handler Ry;
        if (this.QlQ.get() == 3 || (Ry = Ry.Ry()) == null) {
            return;
        }
        Ry.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.pIU.Ry.tU.2
            @Override // java.lang.Runnable
            public void run() {
                if (i10 == 4 && tU.this.LbE.get()) {
                    tU.this.QlQ();
                    return;
                }
                int i11 = i10;
                if (i11 == 8) {
                    tU.this.KN();
                } else if (i11 == 5) {
                    tU.this.LbE();
                }
            }
        });
    }

    public void Ry(boolean z10) {
        this.LbE.set(z10);
    }
}

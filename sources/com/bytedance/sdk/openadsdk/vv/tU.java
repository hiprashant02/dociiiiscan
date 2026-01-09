package com.bytedance.sdk.openadsdk.vv;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class tU {
    private int LbE;
    private Ry QlQ;
    private jC tU;
    private ScheduledExecutorService Ry = null;
    private long zJ = 0;

    /* loaded from: classes.dex */
    public interface Ry {
    }

    public tU(jC jCVar, int i10) {
        this.tU = jCVar;
        this.LbE = i10;
    }

    public void Ry(long j10) {
        this.zJ = j10;
    }

    public boolean tU() {
        ScheduledExecutorService scheduledExecutorService = this.Ry;
        if (scheduledExecutorService != null) {
            return scheduledExecutorService.isShutdown();
        }
        return true;
    }

    public void Ry(int i10) {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1);
        this.Ry = newScheduledThreadPool;
        newScheduledThreadPool.scheduleAtFixedRate(new Runnable() { // from class: com.bytedance.sdk.openadsdk.vv.tU.1
            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                long unused = tU.this.zJ;
                if (System.currentTimeMillis() - tU.this.zJ > tU.this.LbE) {
                    tU.this.Ry.shutdown();
                    if (tU.this.tU != null) {
                        tU.this.tU.tU(0, "Automatic detection of stuck");
                    }
                    if (tU.this.QlQ != null) {
                        Ry unused2 = tU.this.QlQ;
                    }
                }
            }
        }, 0L, i10, TimeUnit.MILLISECONDS);
    }

    public void Ry() {
        ScheduledExecutorService scheduledExecutorService = this.Ry;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
    }
}

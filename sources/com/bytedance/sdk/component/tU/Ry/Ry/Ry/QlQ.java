package com.bytedance.sdk.component.tU.Ry.Ry.Ry;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes.dex */
public class QlQ extends com.bytedance.sdk.component.tU.Ry.LbE {
    private ExecutorService Ry;
    private List<com.bytedance.sdk.component.tU.Ry.tU> tU = new CopyOnWriteArrayList();
    private List<com.bytedance.sdk.component.tU.Ry.tU> zJ = new CopyOnWriteArrayList();
    private AtomicInteger LbE = new AtomicInteger(64);

    public QlQ() {
        if (this.Ry == null) {
            this.Ry = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 20L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() { // from class: com.bytedance.sdk.component.tU.Ry.Ry.Ry.QlQ.1
                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    Thread thread = new Thread(runnable, "systemHttp Dispatcher");
                    thread.setDaemon(false);
                    thread.setPriority(10);
                    return thread;
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.tU.Ry.LbE
    public List<com.bytedance.sdk.component.tU.Ry.tU> LbE() {
        return this.zJ;
    }

    @Override // com.bytedance.sdk.component.tU.Ry.LbE
    public void Ry(int i10) {
        this.LbE.set(i10);
    }

    @Override // com.bytedance.sdk.component.tU.Ry.LbE
    public ExecutorService tU() {
        return this.Ry;
    }

    @Override // com.bytedance.sdk.component.tU.Ry.LbE
    public List<com.bytedance.sdk.component.tU.Ry.tU> zJ() {
        return this.tU;
    }

    @Override // com.bytedance.sdk.component.tU.Ry.LbE
    public int Ry() {
        return this.LbE.get();
    }
}

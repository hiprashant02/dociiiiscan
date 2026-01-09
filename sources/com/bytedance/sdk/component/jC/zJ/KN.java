package com.bytedance.sdk.component.jC.zJ;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.AC;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class KN extends ThreadPoolExecutor {
    private boolean ISU;
    private int KN;
    private int LbE;
    private int QlQ;
    private final String Ry;
    private LinkedHashMap<String, com.bytedance.sdk.component.jC.zJ.Ry.Ry> jC;
    private int tU;
    private int zJ;

    /* loaded from: classes.dex */
    public static class Ry {
        private String Ry = "cache";
        private int tU = 4;
        private int zJ = 100;
        private int LbE = 0;
        private long QlQ = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
        private boolean KN = false;
        private TimeUnit ISU = TimeUnit.MILLISECONDS;
        private int jC = -1;
        private int QM = 20;
        private boolean BOt = false;
        private BlockingQueue<Runnable> jOT = new PriorityBlockingQueue();
        private ThreadFactory AC = null;

        public Ry LbE(int i10) {
            this.QM = i10;
            return this;
        }

        public Ry QlQ(int i10) {
            this.jC = i10;
            return this;
        }

        public Ry Ry(String str) {
            this.Ry = str;
            return this;
        }

        public Ry tU(int i10) {
            this.zJ = i10;
            return this;
        }

        public Ry zJ(int i10) {
            this.LbE = i10;
            return this;
        }

        public Ry Ry(int i10) {
            this.tU = i10;
            return this;
        }

        public Ry tU(boolean z10) {
            this.BOt = z10;
            return this;
        }

        public Ry Ry(long j10) {
            this.QlQ = j10;
            return this;
        }

        public Ry Ry(boolean z10) {
            this.KN = z10;
            return this;
        }

        public KN Ry() {
            if (this.AC == null) {
                this.AC = new LbE(this.Ry);
            }
            if (this.tU < 0) {
                this.tU = 8;
            }
            if (this.tU == 0) {
                this.jOT = new SynchronousQueue();
            }
            if (this.jOT == null) {
                this.jOT = new LinkedBlockingQueue();
            }
            if (this.zJ > 100) {
                this.zJ = 100;
            }
            int i10 = this.zJ;
            int i11 = this.tU;
            if (i10 < i11) {
                this.zJ = i11;
            }
            if (this.QM < 0) {
                this.QM = 20;
            }
            if (this.QM > 100) {
                this.QM = 100;
            }
            return new KN(this);
        }
    }

    private boolean ISU() {
        if (this.tU > 0) {
            return true;
        }
        return false;
    }

    private void KN() {
        if (getCompletedTaskCount() > this.tU) {
            QlQ Ry2 = zJ.Ry();
            if (Ry2 != null) {
                Ry2.Ry(this);
            }
            this.tU = -1;
        }
    }

    private void LbE() {
        try {
            if (this.LbE != 0 && getCorePoolSize() < this.QlQ) {
                int size = getQueue().size();
                if (getActiveCount() >= this.LbE && size >= this.KN) {
                    setCorePoolSize(this.QlQ);
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private void QlQ() {
        try {
            if (this.LbE != 0 && getCorePoolSize() > this.LbE && getQueue().size() == 0) {
                setCorePoolSize(this.LbE);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public void Ry(Ry ry) {
        try {
            if (ry.tU >= 0 && this.LbE != ry.tU) {
                int i10 = ry.tU;
                this.LbE = i10;
                setCorePoolSize(i10);
            }
            this.QlQ = ry.zJ;
            this.KN = ry.LbE;
            allowCoreThreadTimeOut(ry.KN);
            this.tU = ry.jC;
            this.zJ = ry.QM;
            this.ISU = ry.BOt;
        } catch (Throwable th2) {
            AC.Ry("PAGThreadPoolExecutor", th2.getMessage());
        }
        String unused = ry.Ry;
        int unused2 = ry.tU;
        int unused3 = ry.zJ;
        long unused4 = ry.QlQ;
        int unused5 = ry.LbE;
        int unused6 = ry.QM;
        boolean unused7 = ry.BOt;
        BlockingQueue unused8 = ry.jOT;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable runnable, Throwable th2) {
        boolean z10 = runnable instanceof tU;
        if (z10) {
            ((tU) runnable).zJ(SystemClock.elapsedRealtime());
            try {
                if (ISU() && this.jC != null) {
                    Ry((tU) runnable);
                    KN();
                }
            } catch (Exception e10) {
                AC.Ry("PAGThreadPoolExecutor", e10.getMessage());
            }
        }
        super.afterExecute(runnable, th2);
        if (z10) {
            tU tUVar = (tU) runnable;
            tUVar.tU();
            tUVar.Ry();
            tUVar.zJ();
            tUVar.LbE();
            tUVar.QlQ();
        }
        QlQ();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void beforeExecute(Thread thread, Runnable runnable) {
        if (runnable instanceof tU) {
            ((tU) runnable).tU(SystemClock.elapsedRealtime());
        }
        super.beforeExecute(thread, runnable);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        com.bytedance.sdk.component.jC.zJ.Ry tU;
        if (!(runnable instanceof tU)) {
            runnable = new tU("unknown", runnable) { // from class: com.bytedance.sdk.component.jC.zJ.KN.3
                @Override // java.lang.Runnable
                public void run() {
                    Runnable jC = jC();
                    if (jC != null) {
                        jC.run();
                    }
                }
            };
        }
        if (!"cache".equals(this.Ry)) {
            String name = Thread.currentThread().getName();
            if (!TextUtils.isEmpty(name) && name.startsWith(LbE.Ry(this.Ry)) && (tU = zJ.tU()) != null) {
                tU.Ry(this, (tU) runnable);
            }
        }
        ((tU) runnable).Ry(SystemClock.elapsedRealtime());
        try {
            super.execute(runnable);
            LbE();
        } catch (Throwable th2) {
            Ry(runnable, th2);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        if ("aidl".equals(this.Ry)) {
            return;
        }
        super.shutdown();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        if ("aidl".equals(this.Ry)) {
            return Collections.emptyList();
        }
        return super.shutdownNow();
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        int i10;
        String str;
        runnable.getClass();
        final RunnableFuture newTaskFor = newTaskFor(runnable, null);
        if (runnable instanceof tU) {
            tU tUVar = (tU) runnable;
            i10 = tUVar.Ry();
            str = tUVar.tU();
        } else {
            i10 = 6;
            str = "";
        }
        if (i10 == 0 || TextUtils.isEmpty(str)) {
            new RuntimeException();
        }
        execute(new tU(i10, str) { // from class: com.bytedance.sdk.component.jC.zJ.KN.2
            @Override // java.lang.Runnable
            public void run() {
                newTaskFor.run();
            }
        });
        return newTaskFor;
    }

    public String tU() {
        return this.Ry;
    }

    public boolean zJ() {
        return this.ISU;
    }

    private KN(Ry ry) {
        super(ry.tU, Integer.MAX_VALUE, ry.QlQ, ry.ISU, ry.jOT, ry.AC);
        this.ISU = false;
        String unused = ry.Ry;
        int unused2 = ry.tU;
        int unused3 = ry.zJ;
        long unused4 = ry.QlQ;
        int unused5 = ry.LbE;
        int unused6 = ry.QM;
        boolean unused7 = ry.BOt;
        BlockingQueue unused8 = ry.jOT;
        this.Ry = ry.Ry;
        this.LbE = ry.tU;
        this.QlQ = ry.zJ;
        this.KN = ry.LbE;
        allowCoreThreadTimeOut(ry.KN);
        this.tU = ry.jC;
        this.zJ = ry.QM;
        this.ISU = ry.BOt;
        if (ISU()) {
            final int i10 = this.zJ + 4;
            this.jC = new LinkedHashMap<String, com.bytedance.sdk.component.jC.zJ.Ry.Ry>(i10, 0.75f, true) { // from class: com.bytedance.sdk.component.jC.zJ.KN.1
                @Override // java.util.LinkedHashMap
                protected boolean removeEldestEntry(Map.Entry<String, com.bytedance.sdk.component.jC.zJ.Ry.Ry> entry) {
                    if (size() > i10) {
                        return true;
                    }
                    return false;
                }
            };
        }
    }

    private void Ry(Runnable runnable, Throwable th2) {
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                Handler zJ = zJ.zJ();
                if (zJ != null) {
                    zJ.post(runnable);
                    return;
                }
                return;
            }
            runnable.run();
        } catch (Throwable th3) {
            AC.Ry("PAGThreadPoolExecutor", "try exc failed", th3);
        }
    }

    private void Ry(tU tUVar) {
        LinkedHashMap<String, com.bytedance.sdk.component.jC.zJ.Ry.Ry> linkedHashMap = this.jC;
        if (linkedHashMap != null) {
            com.bytedance.sdk.component.jC.zJ.Ry.Ry ry = linkedHashMap.get(tUVar.tU());
            if (ry == null) {
                synchronized (linkedHashMap) {
                    ry = linkedHashMap.get(tUVar.tU());
                    if (ry == null) {
                        ry = new com.bytedance.sdk.component.jC.zJ.Ry.Ry();
                        linkedHashMap.put(tUVar.tU(), ry);
                    }
                }
            }
            ry.Ry(tUVar);
        }
    }

    public LinkedHashMap<String, com.bytedance.sdk.component.jC.zJ.Ry.Ry> Ry() {
        return this.jC;
    }
}

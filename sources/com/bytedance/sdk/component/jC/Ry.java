package com.bytedance.sdk.component.jC;

import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.AC;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class Ry extends ThreadPoolExecutor {
    private String Ry;

    /* renamed from: com.bytedance.sdk.component.jC.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0207Ry {
        private RejectedExecutionHandler jC;
        private String Ry = "io";
        private int tU = 1;
        private long zJ = 30;
        private TimeUnit LbE = TimeUnit.SECONDS;
        private int QlQ = Integer.MAX_VALUE;
        private BlockingQueue<Runnable> KN = null;
        private ThreadFactory ISU = null;
        private int QM = 5;

        public C0207Ry Ry(String str) {
            this.Ry = str;
            return this;
        }

        public C0207Ry tU(int i10) {
            this.QM = i10;
            return this;
        }

        public C0207Ry Ry(int i10) {
            this.tU = i10;
            return this;
        }

        public C0207Ry Ry(long j10) {
            this.zJ = j10;
            return this;
        }

        public C0207Ry Ry(TimeUnit timeUnit) {
            this.LbE = timeUnit;
            return this;
        }

        public C0207Ry Ry(BlockingQueue<Runnable> blockingQueue) {
            this.KN = blockingQueue;
            return this;
        }

        public C0207Ry Ry(ThreadFactory threadFactory) {
            this.ISU = threadFactory;
            return this;
        }

        public C0207Ry Ry(RejectedExecutionHandler rejectedExecutionHandler) {
            this.jC = rejectedExecutionHandler;
            return this;
        }

        public Ry Ry() {
            if (this.ISU == null) {
                this.ISU = QlQ.Ry().createThreadFactory(this.QM, this.Ry);
            }
            if (this.jC == null) {
                this.jC = KN.jC();
            }
            if (this.KN == null) {
                this.KN = new LinkedBlockingQueue();
            }
            return new Ry(this.Ry, this.tU, this.QlQ, this.zJ, this.LbE, this.KN, this.ISU, this.jC);
        }
    }

    public Ry(String str, int i10, int i11, long j10, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i10, i11, j10, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
        this.Ry = str;
    }

    private void Ry(Runnable runnable) {
        try {
            super.execute(runnable);
        } catch (OutOfMemoryError e10) {
            Ry(runnable, e10);
        } catch (Throwable th2) {
            Ry(runnable, th2);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable runnable, Throwable th2) {
        BlockingQueue<Runnable> queue;
        super.afterExecute(runnable, th2);
        if (KN.ISU() && !TextUtils.isEmpty(this.Ry) && (queue = getQueue()) != null) {
            String str = this.Ry;
            str.hashCode();
            char c10 = 65535;
            switch (str.hashCode()) {
                case 3366:
                    if (str.equals("io")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 107332:
                    if (str.equals("log")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 2993840:
                    if (str.equals("aidl")) {
                        c10 = 2;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    Ry(queue, 2);
                    return;
                case 1:
                    Ry(queue, 4);
                    return;
                case 2:
                    Ry(queue, 2);
                    return;
                default:
                    return;
            }
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        BlockingQueue<Runnable> queue;
        if (runnable instanceof jC) {
            Ry(new tU((jC) runnable, this));
        } else {
            Ry(new tU(new jC("unknown") { // from class: com.bytedance.sdk.component.jC.Ry.1
                @Override // java.lang.Runnable
                public void run() {
                    runnable.run();
                }
            }, this));
        }
        if (KN.ISU() && !TextUtils.isEmpty(this.Ry) && (queue = getQueue()) != null) {
            String str = this.Ry;
            str.hashCode();
            char c10 = 65535;
            switch (str.hashCode()) {
                case 3366:
                    if (str.equals("io")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case 107332:
                    if (str.equals("log")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 2993840:
                    if (str.equals("aidl")) {
                        c10 = 2;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    Ry(queue, KN.Ry + 2, getCorePoolSize() * 2);
                    return;
                case 1:
                    Ry(queue, 8, 8);
                    return;
                case 2:
                    Ry(queue, 5, 5);
                    return;
                default:
                    return;
            }
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public void shutdown() {
        if (!"io".equals(this.Ry) && !"aidl".equals(this.Ry)) {
            super.shutdown();
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        if (!"io".equals(this.Ry) && !"aidl".equals(this.Ry)) {
            return super.shutdownNow();
        }
        return Collections.emptyList();
    }

    private void Ry(Runnable runnable, OutOfMemoryError outOfMemoryError) {
        Ry(runnable, (Throwable) outOfMemoryError);
    }

    private void Ry(Runnable runnable, Throwable th2) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            try {
                runnable.run();
            } catch (Throwable th3) {
                AC.Ry("", "try exc failed", th3);
            }
        }
    }

    private void Ry(BlockingQueue<Runnable> blockingQueue, int i10) {
        if (getCorePoolSize() == i10 || blockingQueue == null || blockingQueue.size() > 0) {
            return;
        }
        try {
            setCorePoolSize(i10);
            getCorePoolSize();
            getMaximumPoolSize();
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private void Ry(BlockingQueue<Runnable> blockingQueue, int i10, int i11) {
        if (getCorePoolSize() == i10 || blockingQueue == null || blockingQueue.size() < i11) {
            return;
        }
        try {
            setCorePoolSize(i10);
            getCorePoolSize();
            getMaximumPoolSize();
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public String Ry() {
        return this.Ry;
    }
}

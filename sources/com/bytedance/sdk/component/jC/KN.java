package com.bytedance.sdk.component.jC;

import com.bytedance.sdk.component.jC.Ry;
import com.ironsource.b9;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class KN extends QlQ {
    private static volatile ThreadPoolExecutor BOt;
    private static volatile ThreadPoolExecutor ISU;
    private static volatile ThreadPoolExecutor KN;
    private static volatile ThreadPoolExecutor QM;
    private static volatile ThreadPoolExecutor QlQ;
    private static volatile ThreadPoolExecutor jC;
    private static volatile ScheduledExecutorService jOT;
    public static zJ tU;
    public static final int Ry = Runtime.getRuntime().availableProcessors();
    public static int zJ = 120;
    public static boolean LbE = true;

    public static ExecutorService BOt() {
        if (QM == null) {
            synchronized (KN.class) {
                if (QM == null) {
                    Ry Ry2 = new Ry.C0207Ry().Ry("computation").Ry(3).tU(10).Ry(20L).Ry(TimeUnit.SECONDS).Ry(new PriorityBlockingQueue()).Ry(jC()).Ry(QlQ.Ry().createThreadFactory(10, "computation")).Ry();
                    QM = Ry2;
                    Ry2.allowCoreThreadTimeOut(true);
                }
            }
        }
        return QM;
    }

    public static boolean ISU() {
        return LbE;
    }

    public static ScheduledExecutorService KN() {
        if (jOT == null) {
            synchronized (KN.class) {
                if (jOT == null) {
                    jOT = Executors.newSingleThreadScheduledExecutor(QlQ.Ry().createThreadFactory(5, "scheduled"));
                }
            }
        }
        return jOT;
    }

    public static ExecutorService LbE() {
        if (jC == null) {
            synchronized (KN.class) {
                if (jC == null) {
                    Ry Ry2 = new Ry.C0207Ry().Ry("log").tU(10).Ry(4).Ry(20L).Ry(TimeUnit.SECONDS).Ry(new PriorityBlockingQueue()).Ry(jC()).Ry(QlQ.Ry().createThreadFactory(10, "log")).Ry();
                    jC = Ry2;
                    Ry2.allowCoreThreadTimeOut(true);
                }
            }
        }
        return jC;
    }

    public static zJ QM() {
        return tU;
    }

    public static ExecutorService QlQ() {
        if (BOt == null) {
            synchronized (KN.class) {
                if (BOt == null) {
                    Ry Ry2 = new Ry.C0207Ry().Ry("aidl").tU(10).Ry(2).Ry(30L).Ry(TimeUnit.SECONDS).Ry(new PriorityBlockingQueue()).Ry(jC()).Ry(QlQ.Ry().createThreadFactory(10, "aidl")).Ry();
                    BOt = Ry2;
                    Ry2.allowCoreThreadTimeOut(true);
                }
            }
        }
        return BOt;
    }

    public static void Ry(jC jCVar) {
        if (QlQ == null) {
            tU();
        }
        if (jCVar == null || QlQ == null) {
            return;
        }
        QlQ.execute(jCVar);
    }

    public static RejectedExecutionHandler jC() {
        return new RejectedExecutionHandler() { // from class: com.bytedance.sdk.component.jC.KN.1
            @Override // java.util.concurrent.RejectedExecutionHandler
            public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            }
        };
    }

    public static ExecutorService tU() {
        if (QlQ == null) {
            synchronized (KN.class) {
                if (QlQ == null) {
                    QlQ = new Ry.C0207Ry().Ry(b9.a.f23505f).Ry(0).tU(10).Ry(5L).Ry(TimeUnit.SECONDS).Ry(new SynchronousQueue()).Ry(jC()).Ry(QlQ.Ry().createThreadFactory(10, b9.a.f23505f)).Ry();
                }
            }
        }
        return QlQ;
    }

    public static ExecutorService zJ() {
        return Ry(10);
    }

    public static void zJ(jC jCVar) {
        if (jC == null) {
            LbE();
        }
        if (jCVar == null || jC == null) {
            return;
        }
        jC.execute(jCVar);
    }

    public static ExecutorService Ry(int i10) {
        if (KN == null) {
            synchronized (KN.class) {
                if (KN == null) {
                    Ry Ry2 = new Ry.C0207Ry().Ry("io").Ry(2).tU(i10).Ry(20L).Ry(TimeUnit.SECONDS).Ry(new LinkedBlockingQueue()).Ry(jC()).Ry(QlQ.Ry().createThreadFactory(i10, "io")).Ry();
                    KN = Ry2;
                    Ry2.allowCoreThreadTimeOut(true);
                }
            }
        }
        return KN;
    }

    public static void zJ(jC jCVar, int i10) {
        if (jCVar != null) {
            jCVar.setPriority(i10);
        }
        LbE(jCVar);
    }

    public static void zJ(int i10) {
        zJ = i10;
    }

    public static void tU(jC jCVar) {
        if (KN == null) {
            zJ();
        }
        if (KN != null) {
            KN.execute(jCVar);
        }
    }

    public static void LbE(jC jCVar) {
        if (BOt == null) {
            QlQ();
        }
        if (jCVar == null || BOt == null) {
            return;
        }
        BOt.execute(jCVar);
    }

    public static void QlQ(jC jCVar) {
        if (ISU == null) {
            tU(5);
        }
        if (jCVar == null || ISU == null) {
            return;
        }
        ISU.execute(jCVar);
    }

    public static void tU(jC jCVar, int i10) {
        if (jCVar != null) {
            jCVar.setPriority(i10);
        }
        zJ(jCVar);
    }

    public static void Ry(jC jCVar, int i10) {
        tU(jCVar);
    }

    public static void Ry(jC jCVar, int i10, int i11) {
        if (KN == null) {
            Ry(i11);
        }
        if (jCVar == null || KN == null) {
            return;
        }
        jCVar.setPriority(i10);
        KN.execute(jCVar);
    }

    public static ExecutorService tU(int i10) {
        if (ISU == null) {
            synchronized (KN.class) {
                if (ISU == null) {
                    Ry Ry2 = new Ry.C0207Ry().Ry("ad").Ry(2).tU(i10).Ry(20L).Ry(TimeUnit.SECONDS).Ry(new LinkedBlockingQueue()).Ry(jC()).Ry(QlQ.Ry().createThreadFactory(i10, "ad")).Ry();
                    ISU = Ry2;
                    Ry2.allowCoreThreadTimeOut(true);
                }
            }
        }
        return ISU;
    }

    public static void Ry(boolean z10) {
        LbE = z10;
    }

    public static void Ry(zJ zJVar) {
        tU = zJVar;
    }
}

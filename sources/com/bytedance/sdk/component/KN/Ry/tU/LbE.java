package com.bytedance.sdk.component.KN.Ry.tU;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.component.KN.Ry.QlQ;
import com.bytedance.sdk.component.KN.Ry.jC;
import java.util.Comparator;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
public class LbE {
    private final PriorityBlockingQueue<com.bytedance.sdk.component.KN.Ry.LbE.Ry> AC;
    private volatile Handler BOt;
    private volatile com.bytedance.sdk.component.KN.Ry.tU.zJ.zJ QM;
    private final Comparator<com.bytedance.sdk.component.KN.Ry.LbE.Ry> jOT;
    public volatile boolean tU = false;
    public volatile boolean zJ = false;
    public static final LbE Ry = new LbE();
    public static final com.bytedance.sdk.component.KN.Ry.tU.Ry.Ry LbE = new com.bytedance.sdk.component.KN.Ry.tU.Ry.Ry();
    public static final AtomicLong QlQ = new AtomicLong(0);
    public static final AtomicLong KN = new AtomicLong(0);
    public static final long ISU = System.currentTimeMillis();
    public static long jC = 0;

    private LbE() {
        Comparator<com.bytedance.sdk.component.KN.Ry.LbE.Ry> comparator = new Comparator<com.bytedance.sdk.component.KN.Ry.LbE.Ry>() { // from class: com.bytedance.sdk.component.KN.Ry.tU.LbE.1
            @Override // java.util.Comparator
            /* renamed from: Ry */
            public int compare(com.bytedance.sdk.component.KN.Ry.LbE.Ry ry, com.bytedance.sdk.component.KN.Ry.LbE.Ry ry2) {
                return LbE.this.Ry(ry, ry2);
            }
        };
        this.jOT = comparator;
        this.AC = new PriorityBlockingQueue<>(8, comparator);
    }

    public boolean LbE() {
        try {
            if (this.QM == null && !com.bytedance.sdk.component.KN.Ry.tU.tU()) {
                synchronized (this) {
                    if (this.QM == null) {
                        this.QM = new com.bytedance.sdk.component.KN.Ry.tU.zJ.zJ(this.AC);
                        this.QM.start();
                        return true;
                    }
                    return false;
                }
            }
            return false;
        } catch (Throwable th2) {
            th2.getMessage();
            return false;
        }
    }

    public void QlQ() {
        com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(LbE.xD(), 1);
        final com.bytedance.sdk.component.KN.Ry.tU.zJ.zJ zJVar = this.QM;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            QlQ pjf = jC.ISU().pjf();
            if (pjf != null) {
                Executor LbE2 = pjf.LbE();
                if (LbE2 == null) {
                    LbE2 = pjf.QlQ();
                }
                if (LbE2 != null) {
                    LbE2.execute(new com.bytedance.sdk.component.KN.Ry.QlQ.QlQ("flush") { // from class: com.bytedance.sdk.component.KN.Ry.tU.LbE.3
                        @Override // java.lang.Runnable
                        public void run() {
                            com.bytedance.sdk.component.KN.Ry.tU.zJ.zJ zJVar2 = zJVar;
                            if (zJVar2 != null) {
                                zJVar2.zJ(2);
                            }
                        }
                    });
                }
            }
        } else if (zJVar != null) {
            zJVar.zJ(2);
        }
    }

    public void tU() {
        LbE();
        QlQ();
    }

    public void zJ() {
        if (this.QM != null && this.QM.isAlive()) {
            synchronized (this) {
                if (this.QM != null && this.QM.isAlive()) {
                    if (this.BOt != null) {
                        this.BOt.removeCallbacksAndMessages(null);
                    }
                    this.QM.Ry(false);
                    this.QM.quitSafely();
                    this.QM = null;
                }
            }
        }
    }

    public PriorityBlockingQueue<com.bytedance.sdk.component.KN.Ry.LbE.Ry> Ry() {
        return this.AC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int Ry(com.bytedance.sdk.component.KN.Ry.LbE.Ry ry, com.bytedance.sdk.component.KN.Ry.LbE.Ry ry2) {
        long j10;
        long j11;
        long j12;
        long j13;
        if (ry == null) {
            return ry2 == null ? 0 : -1;
        } else if (ry2 == null) {
            return 1;
        } else {
            if (ry.QlQ() == ry2.QlQ()) {
                if (ry.Ry() != null) {
                    j10 = ry.Ry().Ry();
                    j11 = ry.Ry().tU();
                } else {
                    j10 = 0;
                    j11 = 0;
                }
                if (ry2.Ry() != null) {
                    j13 = ry2.Ry().Ry();
                    j12 = ry2.Ry().tU();
                } else {
                    j12 = 0;
                    j13 = 0;
                }
                if (j10 == 0 || j13 == 0) {
                    return 0;
                }
                long j14 = j10 - j13;
                if (Math.abs(j14) > 2147483647L) {
                    return 0;
                }
                if (j14 == 0) {
                    if (j11 == 0 || j12 == 0) {
                        return 0;
                    }
                    return (int) (j11 - j12);
                }
                return (int) j14;
            }
            return ry.QlQ() - ry2.QlQ();
        }
    }

    public void Ry(Handler handler) {
        this.BOt = handler;
    }

    public void Ry(com.bytedance.sdk.component.KN.Ry.LbE.Ry ry, int i10) {
        LbE();
        QlQ pjf = jC.ISU().pjf();
        com.bytedance.sdk.component.KN.Ry.tU.zJ.zJ zJVar = this.QM;
        if (zJVar != null) {
            Ry(pjf, ry);
            zJVar.Ry(ry, ry.QlQ() == 4);
        }
    }

    private void Ry(final QlQ qlQ, com.bytedance.sdk.component.KN.Ry.LbE.Ry ry) {
        if (qlQ != null) {
            try {
                if (qlQ.ISU()) {
                    final long tU = (ry == null || ry.Ry() == null) ? 0L : ry.Ry().tU();
                    if (tU == 1) {
                        jC = System.currentTimeMillis();
                    }
                    AtomicLong WI = LbE.WI();
                    com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(WI, 1);
                    if (WI.get() == 200) {
                        if (Looper.getMainLooper() == Looper.myLooper()) {
                            Executor LbE2 = qlQ.LbE();
                            if (LbE2 == null) {
                                LbE2 = qlQ.QlQ();
                            }
                            if (LbE2 != null) {
                                LbE2.execute(new com.bytedance.sdk.component.KN.Ry.QlQ.QlQ("report") { // from class: com.bytedance.sdk.component.KN.Ry.tU.LbE.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        LbE.this.Ry(qlQ, tU);
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        Ry(qlQ, tU);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(QlQ qlQ, long j10) {
        com.bytedance.sdk.component.KN.Ry.tU.zJ.zJ zJVar = this.QM;
        if (qlQ == null || zJVar == null) {
            return;
        }
        com.bytedance.sdk.component.KN.Ry.tU.Ry.Ry ry = LbE;
        zJVar.Ry(qlQ.Ry(ry.tU(j10)), true);
        ry.Jl();
    }
}

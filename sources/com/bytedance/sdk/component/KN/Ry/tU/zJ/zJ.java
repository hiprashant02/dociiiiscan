package com.bytedance.sdk.component.KN.Ry.tU.zJ;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bytedance.sdk.component.KN.Ry.QlQ;
import com.bytedance.sdk.component.KN.Ry.Ry.LbE;
import com.bytedance.sdk.component.KN.Ry.jC;
import com.inmobi.commons.core.configs.TelemetryConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class zJ extends HandlerThread implements Handler.Callback {
    private static int FtF = 10;
    private static int vv = 200;
    private final AtomicInteger AC;
    private long ACI;
    private final long BOt;
    private volatile long ISU;
    private volatile int KN;
    private com.bytedance.sdk.component.KN.Ry.tU.zJ LbE;
    private final AtomicInteger QM;
    private final PriorityBlockingQueue<com.bytedance.sdk.component.KN.Ry.LbE.Ry> QlQ;
    protected LbE Ry;
    private final int eJ;
    private final List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> fzd;
    private volatile long jC;
    private final long jOT;

    /* renamed from: kj  reason: collision with root package name */
    private final AtomicInteger f10672kj;

    /* renamed from: kp  reason: collision with root package name */
    private final int f10673kp;
    private final AtomicInteger pjf;

    /* renamed from: ri  reason: collision with root package name */
    private final int f10674ri;
    private volatile boolean tU;
    private volatile Handler yN;
    private final Object zJ;

    public zJ(PriorityBlockingQueue<com.bytedance.sdk.component.KN.Ry.LbE.Ry> priorityBlockingQueue) {
        super("csj_log");
        this.tU = true;
        this.zJ = new Object();
        this.ISU = 0L;
        this.jC = 0L;
        this.QM = new AtomicInteger(0);
        this.BOt = TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL;
        this.jOT = 5000000000L;
        this.AC = new AtomicInteger(0);
        this.fzd = new ArrayList();
        this.f10672kj = new AtomicInteger(0);
        this.pjf = new AtomicInteger(0);
        this.ACI = 60000L;
        this.f10674ri = 1;
        this.eJ = 2;
        this.f10673kp = 3;
        this.QlQ = priorityBlockingQueue;
        this.Ry = new com.bytedance.sdk.component.KN.Ry.Ry.tU();
        if (!com.bytedance.sdk.component.KN.Ry.tU.tU()) {
            long kj2 = jC.ISU().pjf().kj();
            if (kj2 > 0) {
                this.ACI = kj2;
            }
        }
    }

    private void BOt() {
        long nanoTime;
        com.bytedance.sdk.component.KN.Ry.tU.LbE lbE;
        if (this.yN.hasMessages(11)) {
            QM();
        } else {
            QlQ(1);
        }
        com.bytedance.sdk.component.KN.Ry.tU.Ry.Ry ry = com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE;
        com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(ry.tU(), 1);
        if (this.KN == 2) {
            com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(ry.ISU(), 1);
            synchronized (this.zJ) {
                try {
                    try {
                        long nanoTime2 = System.nanoTime();
                        this.zJ.wait(TelemetryConfig.DEFAULT_LOG_RETRY_INTERVAL);
                        nanoTime = System.nanoTime() - nanoTime2;
                        lbE = com.bytedance.sdk.component.KN.Ry.tU.LbE.Ry;
                        if (!lbE.tU) {
                            boolean z10 = lbE.zJ;
                        }
                    } catch (InterruptedException e10) {
                        e10.getMessage();
                    }
                    if (nanoTime < 5000000000L && 5000000000L - nanoTime >= 50000000) {
                        if (!lbE.tU && !lbE.zJ) {
                            com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(ry.NpP(), 1);
                            zJ(2);
                            return;
                        }
                        com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(ry.jOT(), 1);
                        return;
                    }
                    com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(ry.BOt(), 1);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    private void ISU() {
        if (this.QlQ.size() >= 100) {
            for (int i10 = 0; i10 < 100; i10++) {
                com.bytedance.sdk.component.KN.Ry.LbE.Ry poll = this.QlQ.poll();
                if (!(poll instanceof com.bytedance.sdk.component.KN.Ry.LbE.tU) && poll != null) {
                    Ry(poll);
                }
            }
        }
    }

    private void KN() {
        com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.kp(), 1);
        Ry(false);
        com.bytedance.sdk.component.KN.Ry.tU.LbE.Ry.zJ();
    }

    private void LbE() {
        if (!isAlive()) {
            com.bytedance.sdk.component.KN.Ry.tU.LbE.Ry.LbE();
        } else if (Ry()) {
        } else {
            zJ(6);
        }
    }

    private void QM() {
        try {
            if (this.QlQ.size() == 0 && this.yN.hasMessages(11) && Ry()) {
                Ry(false);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private void QlQ() {
        while (Ry()) {
            try {
                com.bytedance.sdk.component.KN.Ry.tU.Ry.Ry ry = com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE;
                com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(ry.jC(), 1);
                com.bytedance.sdk.component.KN.Ry.LbE.Ry poll = this.QlQ.poll(this.ACI, TimeUnit.MILLISECONDS);
                int size = this.QlQ.size();
                if (poll instanceof com.bytedance.sdk.component.KN.Ry.LbE.tU) {
                    Ry(poll, size);
                } else if (poll == null) {
                    int incrementAndGet = this.QM.incrementAndGet();
                    com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(ry.YrO(), 1);
                    if (LbE(incrementAndGet)) {
                        KN();
                        return;
                    } else if (incrementAndGet < 4) {
                        this.KN = 1;
                        tU((com.bytedance.sdk.component.KN.Ry.LbE.Ry) null);
                    }
                } else {
                    Ry(poll);
                    tU(poll);
                }
            } catch (Throwable th2) {
                th2.getMessage();
                com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.MC(), 1);
            }
        }
    }

    private boolean jC() {
        if (com.bytedance.sdk.component.KN.Ry.tU.LbE.Ry.tU) {
            if (this.KN == 4 || this.KN == 7 || this.KN == 6 || this.KN == 5 || this.KN == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    private void zJ() {
        LbE();
        com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.uV(), 1);
        zJ(1);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i10 = message.what;
        try {
        } catch (Throwable th2) {
            th2.getMessage();
        }
        if (i10 != 1) {
            if (i10 != 2 && i10 != 3) {
                if (i10 == 11) {
                    ArrayList arrayList = new ArrayList(this.fzd);
                    this.fzd.clear();
                    Ry((List<com.bytedance.sdk.component.KN.Ry.LbE.Ry>) arrayList, false, "timeout_dispatch");
                    BOt();
                }
                return true;
            }
            zJ();
        } else {
            com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.QM(), 1);
            tU();
            Ry(true);
            QlQ();
        }
        return true;
    }

    @Override // android.os.HandlerThread
    protected void onLooperPrepared() {
        super.onLooperPrepared();
        this.yN = new Handler(getLooper(), this);
        com.bytedance.sdk.component.KN.Ry.tU.LbE.Ry.Ry(this.yN);
        this.yN.sendEmptyMessage(1);
    }

    public static void tU(int i10) {
        vv = i10;
    }

    private void tU() {
        long FtF2 = jC.ISU().FtF();
        if (FtF2 <= 0) {
            return;
        }
        this.Ry.Ry(Integer.MAX_VALUE, FtF2);
    }

    public static void Ry(int i10) {
        FtF = i10;
    }

    public void zJ(int i10) {
        try {
            boolean Ry = Ry(i10, com.bytedance.sdk.component.KN.Ry.tU.LbE.Ry.tU);
            if (i10 == 6 || Ry) {
                com.bytedance.sdk.component.KN.Ry.LbE.tU tUVar = new com.bytedance.sdk.component.KN.Ry.LbE.tU();
                tUVar.tU(i10);
                this.QlQ.add(tUVar);
                QlQ(3);
            }
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }

    private boolean LbE(int i10) {
        if (i10 < 4 || this.AC.get() != 0) {
            return false;
        }
        com.bytedance.sdk.component.KN.Ry.tU.LbE lbE = com.bytedance.sdk.component.KN.Ry.tU.LbE.Ry;
        return (lbE.tU || lbE.zJ) ? false : true;
    }

    private void tU(com.bytedance.sdk.component.KN.Ry.LbE.Ry ry) {
        if (com.bytedance.sdk.component.KN.Ry.zJ.Ry.tU() && jC.ISU().Ry()) {
            return;
        }
        int i10 = 0;
        if (jC()) {
            com.bytedance.sdk.component.KN.Ry.zJ.Ry.Ry(this.KN);
            com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.AC(), 1);
            if (this.QlQ.size() != 0) {
                return;
            }
            if (!this.yN.hasMessages(2)) {
                com.bytedance.sdk.component.KN.Ry.tU.LbE.Ry.tU = false;
                this.jC = 0L;
                this.ISU = 0L;
                this.f10672kj.set(0);
                this.pjf.set(0);
            } else {
                Ry(false);
                return;
            }
        }
        do {
            boolean Ry = Ry(this.KN, com.bytedance.sdk.component.KN.Ry.tU.LbE.Ry.tU);
            com.bytedance.sdk.component.KN.Ry.zJ.Ry.Ry(Ry, this.KN, ry);
            com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.yN(), 1);
            if (Ry) {
                List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> Ry2 = this.Ry.Ry(this.KN, -1, null);
                if (Ry2 != null) {
                    Ry2.size();
                    Ry(Ry2);
                } else {
                    QM();
                }
            } else {
                QM();
            }
            i10++;
            if (!Ry) {
                return;
            }
        } while (i10 <= 6);
    }

    public void Ry(boolean z10) {
        this.tU = z10;
    }

    public boolean Ry() {
        return this.tU;
    }

    public boolean Ry(int i10, boolean z10) {
        QlQ pjf = jC.ISU().pjf();
        if (pjf == null || !pjf.Ry(jC.ISU().KN())) {
            return false;
        }
        return this.Ry.Ry(i10, z10);
    }

    public void Ry(com.bytedance.sdk.component.KN.Ry.LbE.Ry ry, boolean z10) {
        if (ry == null) {
            return;
        }
        ry.LbE();
        if (z10) {
            if (this.yN != null) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(ry);
                Ry((List<com.bytedance.sdk.component.KN.Ry.LbE.Ry>) arrayList, true, "ignore_result_dispatch");
                return;
            }
            return;
        }
        this.QlQ.add(ry);
        QlQ(2);
    }

    private void QlQ(int i10) {
        if (!Ry()) {
            if (this.yN == null) {
                return;
            }
            com.bytedance.sdk.component.KN.Ry.tU.Ry.Ry ry = com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE;
            com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(ry.zJ(), 1);
            if (this.yN.hasMessages(1)) {
                return;
            }
            if (i10 == 1) {
                com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(ry.KN(), 1);
            } else if (i10 == 2) {
                com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(ry.LbE(), 1);
            } else if (i10 == 3) {
                com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(ry.QlQ(), 1);
            }
            this.yN.sendEmptyMessage(1);
            return;
        }
        com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.Ry(), 1);
    }

    private void Ry(com.bytedance.sdk.component.KN.Ry.LbE.Ry ry, int i10) {
        this.QM.set(0);
        if (i10 == 0) {
            this.KN = ((com.bytedance.sdk.component.KN.Ry.LbE.tU) ry).jOT();
            if (this.KN != 6) {
                com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.cD(), 1);
                tU(ry);
                return;
            }
            return;
        }
        com.bytedance.sdk.component.KN.Ry.LbE.tU tUVar = (com.bytedance.sdk.component.KN.Ry.LbE.tU) ry;
        if (tUVar.jOT() == 1) {
            this.KN = 1;
            tU(ry);
        } else if (tUVar.jOT() == 2) {
            ISU();
            this.KN = 2;
            tU(ry);
        }
    }

    private void tU(List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> list) {
        this.fzd.addAll(list);
        this.fzd.size();
        QlQ pjf = jC.ISU().pjf();
        if (pjf != null && pjf.AC() != null) {
            FtF = pjf.AC().tU();
        }
        if (this.fzd.size() >= FtF) {
            if (this.yN.hasMessages(11)) {
                this.yN.removeMessages(11);
            }
            ArrayList arrayList = new ArrayList(this.fzd);
            this.fzd.clear();
            Ry((List<com.bytedance.sdk.component.KN.Ry.LbE.Ry>) arrayList, false, "max_size_dispatch");
            BOt();
        } else if (this.QlQ.size() == 0) {
            Ry(false);
            if (this.yN.hasMessages(11)) {
                this.yN.removeMessages(11);
            }
            if (this.yN.hasMessages(1)) {
                this.yN.removeMessages(1);
            }
            long j10 = vv;
            if (pjf != null && pjf.AC() != null) {
                j10 = pjf.AC().Ry();
            }
            this.yN.sendEmptyMessageDelayed(11, j10);
        } else {
            this.fzd.size();
        }
    }

    private void Ry(com.bytedance.sdk.component.KN.Ry.LbE.Ry ry) {
        this.QM.set(0);
        com.bytedance.sdk.component.KN.Ry.tU.LbE lbE = com.bytedance.sdk.component.KN.Ry.tU.LbE.Ry;
        if (lbE.tU) {
            this.KN = 5;
        } else if (lbE.zJ) {
            this.KN = 7;
        } else {
            this.KN = 4;
        }
        com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.qH(), 1);
        this.Ry.Ry(ry, this.KN);
        com.bytedance.sdk.component.KN.Ry.zJ.Ry.ISU(ry);
    }

    private void Ry(List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> list, String str) {
        Ry(str);
        Ry(list, false, str);
        BOt();
    }

    private void Ry(List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> list) {
        if (list.size() != 0) {
            com.bytedance.sdk.component.KN.Ry.zJ.Ry.Ry(list, this.QlQ.size());
            if (list.size() <= 1 && !com.bytedance.sdk.component.KN.Ry.zJ.Ry.zJ()) {
                com.bytedance.sdk.component.KN.Ry.LbE.Ry ry = list.get(0);
                if (ry != null) {
                    if (ry.QlQ() == 1) {
                        Ry(list, "highPriority");
                        return;
                    } else if (ry.LbE() == 0 && ry.QlQ() == 2) {
                        if (ry.tU() == 3) {
                            Ry(list, "version_v3");
                            return;
                        } else {
                            tU(list);
                            return;
                        }
                    } else if (ry.LbE() == 1) {
                        Ry(list, "stats");
                        return;
                    } else if (ry.LbE() == 3) {
                        Ry(list, "adType_v3");
                        return;
                    } else if (ry.LbE() == 2) {
                        Ry(list, "other");
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            Ry(list, "batchRead");
            return;
        }
        QM();
    }

    private void tU(List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> list, final boolean z10, final long j10) {
        this.AC.incrementAndGet();
        com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.ka(), 1);
        try {
            HashMap hashMap = new HashMap();
            Iterator<com.bytedance.sdk.component.KN.Ry.LbE.Ry> it2 = list.iterator();
            while (it2.hasNext()) {
                com.bytedance.sdk.component.KN.Ry.LbE.Ry next = it2.next();
                int BOt = next == null ? 0 : next.BOt();
                if (hashMap.get(Integer.valueOf(BOt)) == null) {
                    hashMap.put(Integer.valueOf(BOt), new ArrayList());
                }
                ((List) hashMap.get(Integer.valueOf(BOt))).add(next);
            }
            for (Integer num : hashMap.keySet()) {
                int intValue = num.intValue();
                if (intValue != 0 && jC.ISU().zJ() != null && jC.ISU().zJ().get(Integer.valueOf(intValue)) != null) {
                    jC.ISU().zJ().get(Integer.valueOf(intValue)).Ry(list, new com.bytedance.sdk.component.KN.Ry.tU.tU() { // from class: com.bytedance.sdk.component.KN.Ry.tU.zJ.zJ.3
                        @Override // com.bytedance.sdk.component.KN.Ry.tU.tU
                        public void Ry(List<Ry> list2) {
                            try {
                                zJ.this.AC.decrementAndGet();
                                if (list2 != null && list2.size() != 0) {
                                    int size = list2.size();
                                    for (int i10 = 0; i10 < size; i10++) {
                                        Ry ry = list2.get(i10);
                                        if (ry != null) {
                                            zJ.this.Ry(z10, ry.Ry(), ry.tU(), j10);
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                    });
                }
                this.LbE.Ry(list, new com.bytedance.sdk.component.KN.Ry.tU.tU() { // from class: com.bytedance.sdk.component.KN.Ry.tU.zJ.zJ.2
                    @Override // com.bytedance.sdk.component.KN.Ry.tU.tU
                    public void Ry(List<Ry> list2) {
                        try {
                            zJ.this.AC.decrementAndGet();
                            if (list2 != null && list2.size() != 0) {
                                int size = list2.size();
                                for (int i10 = 0; i10 < size; i10++) {
                                    Ry ry = list2.get(i10);
                                    if (ry != null) {
                                        zJ.this.Ry(z10, ry.Ry(), ry.tU(), j10);
                                    }
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                });
            }
        } catch (Exception e10) {
            e10.getMessage();
            com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.MC(), 1);
            this.AC.decrementAndGet();
        }
    }

    private void Ry(String str) {
        if (this.yN.hasMessages(11)) {
            this.yN.removeMessages(11);
        }
        if (this.fzd.size() != 0) {
            ArrayList arrayList = new ArrayList(this.fzd);
            this.fzd.clear();
            Ry((List<com.bytedance.sdk.component.KN.Ry.LbE.Ry>) arrayList, false, "before_".concat(String.valueOf(str)));
            BOt();
            arrayList.size();
        }
    }

    private void Ry(List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> list, boolean z10, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        com.bytedance.sdk.component.KN.Ry.zJ.Ry.Ry(list, this.KN, str);
        com.bytedance.sdk.component.KN.Ry.tU.zJ jC = jC.ISU().jC();
        this.LbE = jC;
        if (jC != null) {
            tU(list, z10, currentTimeMillis);
        } else {
            Ry(list, z10, currentTimeMillis);
        }
    }

    private void Ry(final List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> list, final boolean z10, final long j10) {
        QlQ pjf = jC.ISU().pjf();
        if (pjf != null) {
            Executor QlQ = pjf.QlQ();
            if (list.get(0).QlQ() == 1) {
                QlQ = pjf.LbE();
            }
            if (QlQ == null) {
                return;
            }
            this.AC.incrementAndGet();
            QlQ.execute(new com.bytedance.sdk.component.KN.Ry.QlQ.QlQ("csj_log_upload") { // from class: com.bytedance.sdk.component.KN.Ry.tU.zJ.zJ.1
                @Override // java.lang.Runnable
                public void run() {
                    zJ zJVar = zJ.this;
                    zJVar.Ry(list, z10, j10, zJVar.KN);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> list, boolean z10, long j10, int i10) {
        tU Ry;
        try {
            com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.ka(), 1);
            if (list.get(0).LbE() == 0) {
                Ry = jC.QlQ().Ry(list);
                Ry(Ry, list);
                if (Ry != null) {
                    com.bytedance.sdk.component.KN.Ry.zJ.Ry.Ry(list, Ry.LbE);
                }
            } else {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (com.bytedance.sdk.component.KN.Ry.LbE.Ry ry : list) {
                        jSONArray.put(ry.ISU());
                    }
                    jSONObject.put("stats_list", jSONArray);
                } catch (Exception e10) {
                    e10.getMessage();
                }
                Ry = jC.QlQ().Ry(jSONObject);
            }
            tU tUVar = Ry;
            this.AC.decrementAndGet();
            Ry(z10, tUVar, list, j10);
        } catch (Throwable th2) {
            th2.getMessage();
            com.bytedance.sdk.component.KN.Ry.zJ.tU.Ry(com.bytedance.sdk.component.KN.Ry.tU.LbE.LbE.MC(), 1);
            this.AC.decrementAndGet();
        }
    }

    private void Ry(tU tUVar, List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> list) {
        if (tUVar == null || !tUVar.Ry) {
            return;
        }
        List<Object> Ry = com.bytedance.sdk.component.KN.Ry.tU.Ry();
        if (list == null || Ry == null || Ry.size() == 0) {
            return;
        }
        for (com.bytedance.sdk.component.KN.Ry.LbE.Ry ry : list) {
            if (ry.QlQ() == 1) {
                com.bytedance.sdk.component.KN.Ry.zJ.Ry.Ry(ry);
                com.bytedance.sdk.component.KN.Ry.zJ.Ry.QlQ(ry);
                Iterator<Object> it2 = Ry.iterator();
                while (it2.hasNext()) {
                    it2.next();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(boolean z10, tU tUVar, List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> list, long j10) {
        if (z10 || tUVar == null) {
            return;
        }
        int i10 = tUVar.tU;
        int i11 = -2;
        if (tUVar.QlQ) {
            i10 = -1;
        } else if (i10 < 0) {
            i10 = -2;
        }
        if (i10 == 510 || i10 == 511) {
            i10 = -2;
        }
        if (tUVar.Ry || ((i10 < 500 || i10 >= 509) && i10 <= 513)) {
            i11 = i10;
        }
        if (list != null) {
            list.size();
            this.AC.get();
        }
        Ry(i11, list, j10);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00e5 A[Catch: all -> 0x00f3, TryCatch #0 {, blocks: (B:5:0x0005, B:8:0x000b, B:53:0x00e1, B:55:0x00e5, B:56:0x00ea, B:18:0x0030, B:20:0x003e, B:22:0x0040, B:24:0x004d, B:26:0x004f, B:28:0x005d, B:29:0x0062, B:30:0x0067, B:32:0x006d, B:34:0x0071, B:36:0x007d, B:37:0x0082, B:39:0x008a, B:40:0x008f, B:41:0x00ac, B:43:0x00ba, B:45:0x00bc, B:47:0x00c9, B:49:0x00cb, B:51:0x00d9, B:52:0x00de, B:59:0x00f1), top: B:64:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void Ry(int r6, java.util.List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> r7, long r8) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.KN.Ry.tU.zJ.zJ.Ry(int, java.util.List, long):void");
    }

    public void Ry(int i10, long j10) {
        if (this.yN == null) {
            return;
        }
        Message obtain = Message.obtain();
        obtain.what = i10;
        if (i10 == 2) {
            this.yN.sendMessageDelayed(obtain, (((this.f10672kj.incrementAndGet() - 1) % 4) + 1) * j10);
        } else if (i10 == 3) {
            this.yN.sendMessageDelayed(obtain, (((this.pjf.incrementAndGet() - 1) % 4) + 1) * j10);
        }
    }
}

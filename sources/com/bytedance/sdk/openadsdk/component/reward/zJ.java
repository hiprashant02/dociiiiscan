package com.bytedance.sdk.openadsdk.component.reward;

import android.os.CountDownTimer;
import b4.a;
import c4.b;
import com.bytedance.sdk.openadsdk.LbE.QlQ.tU.kj;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.yN.LbE.Ry;
import y3.c;
/* loaded from: classes.dex */
public class zJ implements c {
    private final a ISU;
    private final vv KN;
    private boolean QlQ;
    private final Ry Ry;
    private Ry.InterfaceC0251Ry jC;
    private boolean tU = true;
    private long zJ = 0;
    private boolean LbE = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Ry implements v3.a {
        private final a ISU;
        private long KN;
        private CountDownTimer LbE;
        private c.b QlQ;
        private final long Ry;
        private final com.bytedance.sdk.openadsdk.LbE.ISU jC;
        private long tU;
        private int zJ = 0;

        public Ry(long j10, a aVar, com.bytedance.sdk.openadsdk.LbE.ISU isu) {
            this.Ry = j10;
            this.ISU = aVar;
            this.jC = isu;
        }

        public long AC() {
            return 0L;
        }

        public void BOt() {
            this.zJ = 2;
            this.tU = this.KN;
            CountDownTimer countDownTimer = this.LbE;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.LbE = null;
            }
        }

        @Override // v3.a
        public boolean ISU() {
            if (this.zJ == 2) {
                return true;
            }
            return false;
        }

        @Override // v3.a
        public int LbE() {
            return 0;
        }

        public void QM() {
            if (this.zJ == 1) {
                return;
            }
            this.zJ = 1;
            final long fzd = fzd();
            final long j10 = fzd - this.tU;
            CountDownTimer countDownTimer = new CountDownTimer(j10, 200L) { // from class: com.bytedance.sdk.openadsdk.component.reward.zJ.Ry.1
                @Override // android.os.CountDownTimer
                public void onFinish() {
                    Ry.this.zJ = 4;
                    Ry.this.KN = fzd;
                    if (Ry.this.QlQ != null) {
                        Ry.this.QlQ.Ry(Ry.this.kj(), 100);
                    }
                    kj.Ry ry = new kj.Ry();
                    ry.Ry(fzd);
                    ry.zJ(fzd);
                    ry.tU(Ry.this.AC());
                    ry.LbE(Ry.this.yN());
                    com.bytedance.sdk.openadsdk.LbE.QlQ.Ry.Ry.tU(Ry.this.ISU, ry, Ry.this.jC);
                }

                @Override // android.os.CountDownTimer
                public void onTick(long j11) {
                    long j12 = (j10 - j11) + Ry.this.tU;
                    Ry.this.KN = j12;
                    if (Ry.this.QlQ != null) {
                        Ry.this.QlQ.Ry(j12, fzd);
                    }
                }
            };
            this.LbE = countDownTimer;
            countDownTimer.start();
        }

        @Override // v3.a
        public int QlQ() {
            return 0;
        }

        @Override // v3.a
        public boolean Ry() {
            return false;
        }

        public long fzd() {
            return this.Ry;
        }

        @Override // v3.a
        public boolean jC() {
            if (this.zJ == 0) {
                return true;
            }
            return false;
        }

        public void jOT() {
            this.zJ = 0;
            CountDownTimer countDownTimer = this.LbE;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.LbE = null;
            }
            if (this.QlQ != null) {
                this.QlQ = null;
            }
        }

        public long kj() {
            return this.KN;
        }

        @Override // v3.a
        public boolean tU() {
            return false;
        }

        public int yN() {
            return 0;
        }

        @Override // v3.a
        public boolean zJ() {
            return false;
        }

        @Override // v3.a
        public boolean KN() {
            return this.zJ == 1;
        }

        public void Ry(long j10) {
            this.tU = j10;
        }

        public void Ry(c.b bVar) {
            this.QlQ = bVar;
        }
    }

    public zJ(vv vvVar, com.bytedance.sdk.openadsdk.LbE.ISU isu) {
        long j10;
        a aVar = new a() { // from class: com.bytedance.sdk.openadsdk.component.reward.zJ.1
        };
        this.ISU = aVar;
        this.KN = vvVar;
        b Jl = vvVar.Jl();
        long j11 = 10;
        if (Jl != null) {
            j10 = (long) Jl.h();
        } else {
            j10 = 10;
        }
        if (j10 <= 0) {
            Jl.t(10.0d);
        } else {
            j11 = j10;
        }
        this.Ry = new Ry(j11 * 1000, aVar, isu);
    }

    @Override // y3.c
    public v3.a AC() {
        return this.Ry;
    }

    public a ACI() {
        return this.ISU;
    }

    @Override // y3.c
    public int BOt() {
        return e4.a.a(this.Ry.KN, this.Ry.Ry);
    }

    @Override // y3.c
    public boolean FtF() {
        return false;
    }

    @Override // y3.c
    public int ISU() {
        return 0;
    }

    @Override // y3.c
    public long KN() {
        return 0L;
    }

    @Override // y3.c
    public void LbE(boolean z10) {
    }

    @Override // y3.c
    public long QM() {
        return QlQ();
    }

    @Override // y3.c
    public void QlQ(boolean z10) {
    }

    @Override // y3.c
    public void Ry(c.a aVar) {
    }

    @Override // y3.c
    public boolean fzd() {
        return this.LbE;
    }

    @Override // y3.c
    public long jC() {
        return this.Ry.fzd();
    }

    @Override // y3.c
    public boolean jOT() {
        return false;
    }

    @Override // y3.c
    public boolean kj() {
        return this.QlQ;
    }

    @Override // y3.c
    public boolean pjf() {
        return false;
    }

    @Override // y3.c
    public void tU(c4.c cVar) {
    }

    @Override // y3.c
    public y3.b yN() {
        return null;
    }

    @Override // y3.c
    public void zJ(long j10) {
    }

    @Override // y3.c
    public void LbE() {
        zJ();
    }

    @Override // y3.c
    public long QlQ() {
        return this.Ry.kj();
    }

    @Override // y3.c
    public void Ry(c.InterfaceC0750c interfaceC0750c) {
    }

    @Override // y3.c
    public void tU() {
        this.Ry.QM();
        kj.Ry ry = new kj.Ry();
        ry.Ry(QlQ());
        ry.zJ(jC());
        ry.tU(KN());
        com.bytedance.sdk.openadsdk.LbE.QlQ.Ry.Ry.tU(this.ISU, ry);
        Ry.InterfaceC0251Ry interfaceC0251Ry = this.jC;
        if (interfaceC0251Ry != null) {
            interfaceC0251Ry.Ry(1);
        }
    }

    @Override // y3.c
    public void zJ() {
        this.Ry.jOT();
    }

    @Override // y3.c
    public void Ry() {
        this.Ry.BOt();
        kj.Ry ry = new kj.Ry();
        ry.Ry(QlQ());
        ry.zJ(jC());
        ry.tU(KN());
        com.bytedance.sdk.openadsdk.LbE.QlQ.Ry.Ry.Ry(this.ISU, ry);
        Ry.InterfaceC0251Ry interfaceC0251Ry = this.jC;
        if (interfaceC0251Ry != null) {
            interfaceC0251Ry.Ry(2);
        }
    }

    @Override // y3.c
    public void zJ(boolean z10) {
        this.QlQ = z10;
    }

    @Override // y3.c
    public void tU(long j10) {
        this.zJ = j10;
    }

    @Override // y3.c
    public void Ry(boolean z10, int i10) {
        zJ();
    }

    @Override // y3.c
    public void tU(boolean z10) {
        this.LbE = z10;
    }

    @Override // y3.c
    public boolean Ry(c4.c cVar) {
        this.LbE = cVar.jC();
        if (cVar.ISU() > 0) {
            this.Ry.Ry(cVar.ISU());
        }
        com.bytedance.sdk.openadsdk.LbE.QlQ.Ry.Ry.Ry(this.KN, this.ISU, cVar);
        this.Ry.QM();
        return true;
    }

    @Override // y3.c
    public void Ry(long j10) {
        this.Ry.Ry(j10);
    }

    @Override // y3.c
    public void Ry(boolean z10) {
        this.tU = z10;
    }

    @Override // y3.c
    public void Ry(c.b bVar) {
        this.Ry.Ry(bVar);
    }

    public void Ry(Ry.InterfaceC0251Ry interfaceC0251Ry) {
        this.jC = interfaceC0251Ry;
    }
}

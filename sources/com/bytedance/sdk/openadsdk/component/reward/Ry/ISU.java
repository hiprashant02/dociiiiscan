package com.bytedance.sdk.openadsdk.component.reward.Ry;

import android.os.Handler;
import android.os.Message;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
/* loaded from: classes.dex */
public class ISU extends BOt implements Handler.Callback {
    boolean KN;
    int LbE;
    int QlQ;
    boolean Ry;
    long tU;
    private final Handler vv;
    int zJ;

    public ISU(Ry ry) {
        super(ry);
        this.vv = new Handler(this);
        this.Ry = false;
        this.tU = 0L;
        this.zJ = 0;
        this.LbE = 0;
        this.QlQ = 0;
        this.KN = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void AC() {
        boolean z10;
        boolean z11;
        boolean z12 = false;
        if ((1.0f - (this.zJ / this.LbE)) * 100.0f >= com.bytedance.sdk.openadsdk.core.FtF.LbE().VgX(String.valueOf(this.jOT.KN)).KN) {
            z10 = true;
        } else {
            z10 = false;
        }
        int Ry = com.bytedance.sdk.openadsdk.core.FtF.LbE().Ry(String.valueOf(this.jOT.KN));
        if (Ry == 0) {
            com.bytedance.sdk.openadsdk.vv.Ry.Ry ry = this.FtF;
            if (ry != null) {
                z11 = ry.KN();
            } else {
                z11 = false;
            }
            if (this.fzd) {
                z11 = true;
            }
            if (z10 && z11) {
                z12 = true;
            }
        } else if (Ry == 1) {
            z12 = z10;
        }
        if (z12) {
            this.jOT.f10830wb.Ry(true);
        }
    }

    public int ISU() {
        return this.zJ;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.Ry.BOt
    public void KN() {
        if (!this.yN || this.f10816kj) {
            return;
        }
        super.KN();
        this.vv.removeCallbacksAndMessages(null);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.Ry.BOt
    public void LbE() {
        com.bytedance.sdk.openadsdk.core.widget.tU tUVar;
        if (!this.yN) {
            return;
        }
        super.LbE();
        if (DeviceUtils.ISU() == 0) {
            this.jOT.HVo = true;
        }
        Ry ry = this.jOT;
        if (ry.HVo) {
            ry.xD.tU(true);
            zJ(true);
        }
        com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar2 = this.jOT.sI;
        if ((tUVar2 == null || (tUVar = tUVar2.yN) == null || !tUVar.isShowing()) && ISU() > 0) {
            Ry(0L);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.Ry.BOt
    public boolean QM() {
        return this.KN;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.Ry.BOt
    public void QlQ() {
        if (!this.yN) {
            return;
        }
        super.QlQ();
        if (pIU.zJ(this.jOT.tU)) {
            this.jOT.YrO.removeMessages(600);
        }
        this.vv.removeMessages(900);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 900 && this.ISU && pIU.zJ(this.jOT.tU) && !this.ACI.get()) {
            int i10 = message.arg1;
            if (i10 > 0) {
                this.jOT.xD.LbE(true);
                int i11 = this.QlQ - (this.LbE - i10);
                if (i11 == i10) {
                    this.jOT.xD.Ry(String.valueOf(i10), null);
                } else if (i11 > 0) {
                    this.jOT.xD.Ry(String.valueOf(i10), String.format(com.bytedance.sdk.component.utils.vv.Ry(this.jOT.f10823cm.getApplicationContext(), "tt_skip_ad_time_text"), Integer.valueOf(i11)));
                } else {
                    this.KN = true;
                    if (pIU.BOt(this.jOT.tU)) {
                        this.jOT.xD.zJ();
                        this.jOT.xD.QlQ(true);
                    } else {
                        this.jOT.vv.set(true);
                        this.jOT.sI.kj();
                    }
                }
                Message obtain = Message.obtain();
                obtain.what = 900;
                int i12 = i10 - 1;
                obtain.arg1 = i12;
                this.vv.sendMessageDelayed(obtain, 1000L);
                this.zJ = i12;
            } else {
                this.KN = true;
                if (pIU.BOt(this.QM) && (!pIU.pIU(this.QM) || !this.FtF.QlQ())) {
                    this.jOT.xD.zJ();
                    this.jOT.xD.QlQ(true);
                } else {
                    this.jOT.xD.LbE(false);
                    this.jOT.vv.set(true);
                    this.jOT.sI.kj();
                }
                com.bytedance.sdk.openadsdk.vv.Ry.Ry ry = this.FtF;
                if (ry == null || ry.QlQ()) {
                    this.fzd = true;
                }
            }
            AC();
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.Ry.BOt
    public void jC() {
        if (!this.yN) {
            return;
        }
        this.vv.removeMessages(900);
        this.vv.removeMessages(600);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.Ry.BOt
    protected com.bytedance.sdk.openadsdk.AC.QlQ tU() {
        return new com.bytedance.sdk.openadsdk.AC.QlQ() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.ISU.1
            @Override // com.bytedance.sdk.openadsdk.AC.QlQ
            public void Ry() {
                ISU.this.AC();
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.Ry.BOt
    public void zJ() {
        if (!this.yN) {
            return;
        }
        this.ISU = true;
        this.FtF.Ry();
        if (pIU.BOt(this.QM)) {
            this.jOT.f10827qi.KN();
        }
        this.LbE = this.QM.ib();
        this.QlQ = com.bytedance.sdk.openadsdk.core.FtF.LbE().Ry(String.valueOf(this.jOT.KN), this.QM.LqB());
        this.tU = System.currentTimeMillis();
        Handler handler = this.vv;
        handler.sendMessage(handler.obtainMessage(900, this.LbE, 0));
        this.jOT.f10830wb.jOT();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.Ry.BOt
    public void Ry() {
        if (this.yN && !this.AC) {
            super.Ry();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.Ry.BOt
    public void tU(int i10) {
        this.zJ = i10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.component.reward.Ry.BOt
    public void Ry(boolean z10) {
        if (this.pjf != null) {
            try {
                com.bytedance.sdk.openadsdk.vv.Ry.tU Ry = com.bytedance.sdk.openadsdk.vv.Ry.LbE.Ry().Ry(this.QM, this.pjf, tU());
                this.FtF = Ry;
                Ry.Ry(this.jOT.f10830wb);
            } catch (Throwable unused) {
                com.bytedance.sdk.component.utils.AC.Ry("RVIVPlayableNewManager", "PreRender injection exception");
            }
            if (this.FtF == null) {
                super.Ry(z10);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.Ry.BOt
    public void Ry(long j10) {
        if (this.yN && this.ISU) {
            Message obtain = Message.obtain();
            obtain.what = 900;
            obtain.arg1 = ISU();
            this.vv.sendMessageDelayed(obtain, j10);
        }
    }
}

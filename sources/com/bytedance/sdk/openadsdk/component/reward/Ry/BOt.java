package com.bytedance.sdk.openadsdk.component.reward.Ry;

import android.app.Activity;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class BOt implements com.bytedance.sdk.openadsdk.AC.ISU {
    protected boolean AC;
    protected AtomicBoolean ACI = new AtomicBoolean(false);
    protected final String BOt;
    protected com.bytedance.sdk.openadsdk.vv.Ry.Ry FtF;
    protected volatile boolean ISU;
    protected final com.bytedance.sdk.openadsdk.core.model.vv QM;
    protected boolean fzd;
    protected final Activity jC;
    protected final Ry jOT;

    /* renamed from: kj  reason: collision with root package name */
    protected boolean f10816kj;
    protected FrameLayout pjf;
    protected boolean yN;

    public BOt(Ry ry) {
        this.jOT = ry;
        this.jC = ry.f10823cm;
        this.BOt = ry.QlQ;
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = ry.tU;
        this.QM = vvVar;
        this.yN = pIU.QlQ(vvVar);
    }

    private void ISU() {
        com.bytedance.sdk.openadsdk.utils.AC ac2;
        int PH = this.QM.PH();
        boolean z10 = true;
        if (PH == -1) {
            if (pIU.QM(this.QM)) {
                com.bytedance.sdk.openadsdk.vv.Ry.Ry ry = this.FtF;
                if (ry != null && ry.QlQ()) {
                    this.jOT.vv.set(true);
                    this.jOT.sI.kj();
                } else {
                    this.jOT.sI.qv();
                    z10 = false;
                }
            } else {
                this.jOT.vv.set(true);
                this.jOT.sI.kj();
            }
        } else {
            if (PH >= 0) {
                this.jOT.xD.LbE(false);
                if (pIU.QM(this.QM)) {
                    com.bytedance.sdk.openadsdk.vv.Ry.Ry ry2 = this.FtF;
                    if (ry2 != null && ry2.QlQ()) {
                        this.jOT.YrO.sendEmptyMessageDelayed(600, PH);
                    } else {
                        this.jOT.YrO.sendEmptyMessageDelayed(1, PH);
                    }
                } else {
                    this.jOT.YrO.sendEmptyMessageDelayed(600, PH);
                }
            }
            z10 = false;
        }
        if (z10 && (ac2 = this.jOT.jM) != null) {
            ac2.Ry(PH);
        }
    }

    public boolean BOt() {
        return this.ISU;
    }

    public void KN() {
        if (!this.yN || this.f10816kj) {
            return;
        }
        this.f10816kj = true;
        com.bytedance.sdk.openadsdk.vv.Ry.Ry ry = this.FtF;
        if (ry != null) {
            ry.LbE();
        }
        FrameLayout frameLayout = this.pjf;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        DeviceUtils.AudioInfoReceiver.tU(this);
    }

    public void LbE() {
        com.bytedance.sdk.openadsdk.vv.Ry.Ry ry;
        if (this.yN && !this.ACI.get() && (ry = this.FtF) != null) {
            ry.tU();
        }
    }

    public boolean QM() {
        return false;
    }

    public void QlQ() {
        com.bytedance.sdk.openadsdk.vv.Ry.Ry ry;
        if (this.yN && !this.ACI.get() && (ry = this.FtF) != null) {
            ry.zJ();
        }
    }

    public void Ry(long j10) {
    }

    public void jOT() {
        if (this.ACI.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.vv.Ry.Ry ry = this.FtF;
            if (ry != null) {
                ry.Ry(true);
            }
            this.jOT.f10827qi.KN(true);
            Ry ry2 = this.jOT;
            ry2.uV.Ry(true, ry2.sI);
            if (this.jOT.uV.ISU()) {
                Ry ry3 = this.jOT;
                ry3.jM.Ry(ry3.jC);
                return;
            }
            Ry ry4 = this.jOT;
            ry4.f10827qi.Ry(ry4.HVo, true);
            this.jOT.f10827qi.zJ(true);
            this.jOT.f10827qi.tU(true);
            this.jOT.YrO.removeMessages(600);
            return;
        }
        this.jOT.f10827qi.QM();
    }

    public void tU(int i10) {
    }

    public void zJ() {
        if (this.yN) {
            this.ISU = true;
            zJ(this.jOT.HVo);
            this.FtF.Ry();
            ISU();
            if (pIU.BOt(this.QM)) {
                this.jOT.f10827qi.KN();
            }
        }
    }

    public void Ry() {
        if (this.yN && !this.AC) {
            this.AC = true;
            DeviceUtils.AudioInfoReceiver.Ry(this);
        }
    }

    public void tU(boolean z10) {
        if (this.yN) {
            Ry ry = this.jOT;
            if (ry.Jl) {
                this.pjf = (FrameLayout) ry.MC.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.LlD);
                Ry(z10);
            }
        }
    }

    protected com.bytedance.sdk.openadsdk.AC.QlQ tU() {
        return new com.bytedance.sdk.openadsdk.AC.QlQ() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.BOt.1
            @Override // com.bytedance.sdk.openadsdk.AC.QlQ
            public void Ry() {
                BOt.this.jOT.f10830wb.Ry(false);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void Ry(boolean z10) {
        FrameLayout frameLayout = this.pjf;
        if (frameLayout != null) {
            Ry ry = this.jOT;
            com.bytedance.sdk.openadsdk.vv.Ry.Ry ry2 = new com.bytedance.sdk.openadsdk.vv.Ry.Ry(ry.cD, this.QM, ry.FBi, z10, frameLayout);
            this.FtF = ry2;
            ry2.Ry(this.jOT.f10830wb);
            this.FtF.Ry(true, tU());
        }
    }

    public void zJ(boolean z10) {
        if (this.yN && this.FtF != null && this.ISU) {
            this.FtF.Ry(z10);
        }
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.tU.QlQ qlQ) {
        com.bytedance.sdk.openadsdk.vv.Ry.Ry ry;
        if (this.yN && (ry = this.FtF) != null) {
            ry.Ry(qlQ);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.AC.ISU
    public void Ry(int i10) {
        if (this.jOT.kV.tU()) {
            Ry ry = this.jOT;
            boolean z10 = ry.HVo;
            ry.kV.Ry();
            if (i10 == 0) {
                this.jOT.xD.tU(true);
                zJ(true);
                return;
            }
            this.jOT.xD.tU(false);
            zJ(false);
            return;
        }
        this.jOT.kV.Ry(-1);
        Ry ry2 = this.jOT;
        boolean z11 = ry2.HVo;
        ry2.kV.Ry();
        Ry ry3 = this.jOT;
        if (ry3.nvZ) {
            if (i10 == 0) {
                ry3.HVo = true;
                ry3.xD.tU(true);
                zJ(true);
                return;
            }
            ry3.HVo = false;
            ry3.xD.tU(false);
            zJ(false);
        }
    }

    public void jC() {
    }
}

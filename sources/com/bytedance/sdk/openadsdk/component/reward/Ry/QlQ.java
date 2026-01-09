package com.bytedance.sdk.openadsdk.component.reward.Ry;

import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.LbE.tU;
import com.bytedance.sdk.openadsdk.core.iy;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.utils.ri;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.google.logging.type.LogSeverity;
import java.util.HashMap;
import java.util.Objects;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class QlQ {
    private final com.bytedance.sdk.openadsdk.component.reward.Ry.Ry Ry;
    private final com.bytedance.sdk.openadsdk.component.reward.view.KN tU;
    private Ry zJ;

    /* loaded from: classes.dex */
    public interface Ry {
        void Ry(boolean z10, boolean z11, boolean z12, com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar, int i10);

        void pjf();
    }

    public QlQ(com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry) {
        this.Ry = ry;
        this.tU = new com.bytedance.sdk.openadsdk.component.reward.view.KN(ry);
    }

    private void QM() {
        if (pIU.vv(this.Ry.tU)) {
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.Ry;
            if (ry.HVo) {
                ry.xD.tU(true);
                this.Ry.kV.Ry(true);
            }
        }
    }

    private int jC() {
        int RBl = this.Ry.tU.RBl();
        if (RBl <= 5000 && RBl >= 0) {
            if (RBl < 1000) {
                RBl += 1000;
            }
            int Ry2 = com.bytedance.sdk.openadsdk.core.FtF.LbE().Ry(this.Ry.tU.UMT());
            if (Ry2 <= 5000 && Ry2 >= 0) {
                if (Ry2 < 1000) {
                    Ry2 += 1000;
                }
                return Math.min(RBl, Ry2);
            }
        }
        return -1;
    }

    public boolean ISU() {
        return this.tU.KN();
    }

    public Ry KN() {
        return this.zJ;
    }

    public void LbE() {
        Ry(true);
    }

    public boolean QlQ() {
        com.bytedance.sdk.openadsdk.component.reward.view.KN kn2 = this.tU;
        if (kn2 != null) {
            return kn2.QlQ();
        }
        return false;
    }

    public void Ry() {
        this.tU.Ry();
    }

    public void tU() {
        this.tU.zJ();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0071, code lost:
        if (com.bytedance.sdk.openadsdk.core.model.pIU.QM(r5.Ry.tU) == false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean zJ(com.bytedance.sdk.openadsdk.component.reward.tU.tU r6) {
        /*
            r5 = this;
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r5.Ry
            int r1 = r5.jC()
            r0.jC = r1
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r5.Ry
            int r1 = r0.jC
            com.bytedance.sdk.openadsdk.core.model.vv r0 = r0.tU
            boolean r0 = r0.KN()
            r1 = 0
            if (r0 != 0) goto L91
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r5.Ry
            int r2 = r0.jC
            r3 = -1
            r4 = 1
            if (r2 != r3) goto L4f
            com.bytedance.sdk.openadsdk.core.model.vv r0 = r0.tU
            boolean r0 = com.bytedance.sdk.openadsdk.core.model.pIU.jC(r0)
            if (r0 == 0) goto L33
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r5.Ry
            com.bytedance.sdk.openadsdk.component.reward.Ry.ACI r0 = r0.f10827qi
            boolean r0 = r0.ACI()
            if (r0 == 0) goto L33
            r6.qv()
            goto L75
        L33:
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r5.Ry
            com.bytedance.sdk.openadsdk.core.model.vv r0 = r0.tU
            boolean r0 = com.bytedance.sdk.openadsdk.core.model.pIU.BOt(r0)
            if (r0 == 0) goto L4b
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r5.Ry
            com.bytedance.sdk.openadsdk.component.reward.Ry.ACI r0 = r0.f10827qi
            boolean r0 = r0.ACI()
            if (r0 == 0) goto L4b
            r6.qv()
            goto L75
        L4b:
            r6.kj()
            goto L73
        L4f:
            if (r2 < 0) goto L75
            java.util.concurrent.atomic.AtomicBoolean r6 = r0.eJ
            r6.set(r1)
            android.os.Message r6 = android.os.Message.obtain()
            r0 = 700(0x2bc, float:9.81E-43)
            r6.what = r0
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r5.Ry
            int r2 = r0.jC
            r6.arg1 = r2
            com.bytedance.sdk.component.utils.qv r0 = r0.YrO
            r0.sendMessage(r6)
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r6 = r5.Ry
            com.bytedance.sdk.openadsdk.core.model.vv r6 = r6.tU
            boolean r6 = com.bytedance.sdk.openadsdk.core.model.pIU.QM(r6)
            if (r6 != 0) goto L75
        L73:
            r6 = r4
            goto L76
        L75:
            r6 = r1
        L76:
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r0 = r5.Ry
            com.bytedance.sdk.openadsdk.component.reward.Ry.ACI r0 = r0.f10827qi
            boolean r0 = r0.utO()
            if (r0 == 0) goto L81
            goto L82
        L81:
            r1 = r6
        L82:
            if (r1 == 0) goto L90
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry r6 = r5.Ry
            com.bytedance.sdk.openadsdk.utils.AC r0 = r6.jM
            if (r0 == 0) goto L90
            int r6 = r6.jC
            long r1 = (long) r6
            r0.Ry(r1)
        L90:
            return r4
        L91:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.Ry.QlQ.zJ(com.bytedance.sdk.openadsdk.component.reward.tU.tU):boolean");
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.tU.QlQ qlQ) {
        this.tU.Ry(qlQ);
    }

    public void tU(com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar) {
        com.bytedance.sdk.openadsdk.utils.AC ac2;
        int PH = this.Ry.tU.PH();
        boolean z10 = true;
        if (pIU.ACI(this.Ry.tU)) {
            PH = (this.Ry.tU.ib() + 1) * 1000;
        }
        if (PH != -1) {
            if (PH >= 0) {
                this.Ry.xD.LbE(false);
                if (pIU.jC(this.Ry.tU)) {
                    if (pIU.pIU(this.Ry.tU) && this.Ry.Gn.ISU()) {
                        this.Ry.YrO.sendEmptyMessageDelayed(600, PH);
                    } else {
                        this.Ry.YrO.sendEmptyMessageDelayed(1, PH);
                    }
                } else {
                    this.Ry.YrO.sendEmptyMessageDelayed(600, PH);
                }
            }
            z10 = false;
        } else if (pIU.jC(this.Ry.tU)) {
            if (pIU.pIU(this.Ry.tU) && this.Ry.Gn.ISU()) {
                tUVar.kj();
            } else {
                tUVar.qv();
            }
            z10 = false;
        } else {
            tUVar.kj();
        }
        if (!z10 || (ac2 = this.Ry.jM) == null) {
            return;
        }
        ac2.Ry(PH);
    }

    public void Ry(boolean z10, boolean z11, boolean z12, com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar, int i10) {
        int i11;
        if (this.Ry != null) {
            com.bytedance.sdk.openadsdk.KN.tU.Ry().Ry("videoForceBreak", this.Ry.tU);
            com.bytedance.sdk.openadsdk.pIU.Ry.zJ.tU(this.Ry.tU);
        }
        Objects.toString(tUVar);
        if (this.Ry.f10823cm.isFinishing() || tUVar == null) {
            return;
        }
        this.Ry.NpP.AC();
        if (z11) {
            this.Ry.f10825kj.set(true);
        }
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.Ry;
        boolean z13 = false;
        if (ry.FKK && !ry.pjf.get() && !com.bytedance.sdk.openadsdk.core.model.FtF.QM(this.Ry.tU) && (!com.bytedance.sdk.openadsdk.core.model.FtF.tU(this.Ry.tU) || !this.Ry.f10825kj.get() || !this.Ry.FtF.get())) {
            if ((com.bytedance.sdk.openadsdk.core.model.FtF.tU(this.Ry.tU) && z12) || !tU(z11)) {
                return;
            }
            if (com.bytedance.sdk.openadsdk.core.model.FtF.tU(this.Ry.tU) || com.bytedance.sdk.openadsdk.core.model.FtF.LbE(this.Ry.tU) || com.bytedance.sdk.openadsdk.core.model.FtF.QlQ(this.Ry.tU)) {
                this.Ry.xD.zJ(false);
                tUVar.kj();
                return;
            }
        }
        if (this.Ry.f10823cm.isDestroyed() || this.Ry.f10823cm.isFinishing()) {
            return;
        }
        if (this.Ry.tU.eB()) {
            com.bytedance.sdk.openadsdk.component.reward.view.jC jCVar = this.Ry.utO;
            com.bytedance.sdk.openadsdk.core.jC.zJ brandBannerController = (jCVar == null || jCVar.Ry() == null) ? null : jCVar.Ry().getBrandBannerController();
            if (brandBannerController != null) {
                brandBannerController.tU();
            }
            this.Ry.f10823cm.finish();
            return;
        }
        Ry ry2 = this.zJ;
        if (ry2 != null) {
            ry2.Ry(z10, z11, z12, tUVar, i10);
            return;
        }
        this.Ry.pIU.yN();
        this.Ry.f10827qi.bi();
        this.Ry.jOT.set(false);
        this.Ry.AC.set(false);
        this.Ry.gM.Ry();
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry3 = this.Ry;
        fzd fzdVar = ry3.xD;
        if (!ry3.ISU && ry3.tU.GzA()) {
            z13 = true;
        }
        fzdVar.Ry(z13);
        if (this.Ry.BOt.getAndSet(true)) {
            return;
        }
        if (pIU.tU(this.Ry.tU)) {
            HashMap hashMap = new HashMap();
            if (this.Ry.f10827qi.NpP()) {
                i11 = 1;
            } else {
                i11 = !this.Ry.f10827qi.vv() ? -1 : 2;
            }
            hashMap.put("webview_state", Integer.valueOf(i11));
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry4 = this.Ry;
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(ry4.tU, ry4.QlQ, z10, z11, z12, ry4.f10823cm.isFinishing(), i10, hashMap);
        }
        if (this.Ry.tU.tU() && pIU.ISU(this.Ry.tU) && z10) {
            this.Ry.xD.LbE(true);
        }
        if (pIU.ISU(this.Ry.tU)) {
            this.Ry.xD.zJ(true);
        }
        QM();
        if (pIU.QlQ(this.Ry.tU)) {
            this.Ry.xD.zJ(true);
            this.Ry.NpP.zJ();
            com.bytedance.sdk.openadsdk.component.reward.view.jC jCVar2 = this.Ry.utO;
            if (jCVar2 != null) {
                jCVar2.KN();
            }
            this.Ry.Gn.ACI();
            return;
        }
        Ry(z10, tUVar);
    }

    private boolean tU(boolean z10) {
        com.bytedance.sdk.openadsdk.component.reward.view.tU Ry2;
        if (!com.bytedance.sdk.openadsdk.core.model.FtF.zJ(this.Ry.tU) || (Ry2 = this.Ry.utO.Ry()) == null || Ry2.LbE != 0 || z10) {
            return true;
        }
        this.Ry.xD.zJ(false);
        return false;
    }

    public void zJ() {
        this.tU.LbE();
    }

    public void Ry(boolean z10, com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar) {
        kj kjVar;
        if (pIU.ACI(this.Ry.tU)) {
            return;
        }
        this.Ry.ACI.set(z10);
        tUVar.fzd();
        boolean z11 = false;
        if (this.Ry.tU.OT()) {
            this.Ry.xD.LbE(false);
        } else {
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.Ry;
            ry.xD.LbE(pIU.ACI(ry.tU));
        }
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.Ry;
        ry2.xD.zJ(pIU.ISU(ry2.tU));
        if (this.Ry.tU.tU() && pIU.ISU(this.Ry.tU) && z10) {
            this.Ry.xD.LbE(true);
        }
        this.Ry.f10827qi.iy();
        com.bytedance.sdk.openadsdk.core.model.FtF ftF = this.Ry.NpP.f10836kj;
        if (ftF != null) {
            ftF.QlQ();
        }
        this.Ry.NpP.zJ();
        com.bytedance.sdk.openadsdk.component.reward.view.jC jCVar = this.Ry.utO;
        if (jCVar != null) {
            jCVar.KN();
        }
        jC jCVar2 = this.Ry.Gn;
        if (jCVar2 != null) {
            jCVar2.ISU(jC.tU);
        }
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry3 = this.Ry;
        if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.model.vv.Ry(ry3.cD, ry3.tU))) {
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry4 = this.Ry;
            ri.Ry(ry4.f10823cm, pIU.yN(ry4.tU), this.Ry.tU, tU.Ry.zJ);
            return;
        }
        if (com.bytedance.sdk.openadsdk.core.model.vv.zJ(this.Ry.tU) && (kjVar = this.Ry.MSB) != null) {
            kjVar.KN();
        }
        if (!com.bytedance.sdk.openadsdk.core.model.vv.Ry(this.Ry.tU) && (com.bytedance.sdk.openadsdk.core.model.vv.zJ(this.Ry.tU) || !this.Ry.f10827qi.cm())) {
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry5 = this.Ry;
            if (com.bytedance.sdk.openadsdk.core.model.vv.Ry(ry5.tU, ry5.f10827qi.ACI(), this.Ry.f10827qi.YrO(), this.Ry.MSB.AC(), this.Ry.f10827qi.gM()) || pIU.ISU(this.Ry.tU)) {
                if (!com.bytedance.sdk.openadsdk.core.model.vv.LbE(this.Ry.tU) && !pIU.ISU(this.Ry.tU) && !com.bytedance.sdk.openadsdk.core.model.vv.zJ(this.Ry.tU)) {
                    this.Ry.f10827qi.Ry(true, 0, (String) null);
                }
                if (pIU.ISU(this.Ry.tU)) {
                    if (pIU.pIU(this.Ry.tU) && !this.Ry.f10827qi.NpP()) {
                        if (!this.Ry.f10827qi.ACI()) {
                            if (this.Ry.Gn.LbE() != null) {
                                this.Ry.Gn.LbE().Ry(2);
                            }
                            this.Ry.Gn.QlQ();
                        } else {
                            if (this.Ry.Gn.LbE() != null) {
                                this.Ry.Gn.LbE().Ry(-1);
                            }
                            this.Ry.Gn.KN();
                            this.Ry.xD.LbE(false);
                            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry6 = this.Ry;
                            ry6.Gn.Ry(ry6.f10822bi.QlQ());
                        }
                        z11 = true;
                    } else {
                        if (this.Ry.f10827qi.NpP() && this.Ry.Gn.LbE() != null) {
                            this.Ry.Gn.LbE().Ry(1);
                        }
                        tU(tUVar);
                    }
                } else {
                    zJ(tUVar);
                }
                if (z11) {
                    return;
                }
                Ry(tUVar);
                return;
            }
        }
        LbE();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Ry(com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar) {
        this.Ry.f10827qi.Ry(0.0f);
        this.Ry.NpP.Ry(0.0f);
        if (!com.bytedance.sdk.openadsdk.core.model.vv.zJ(this.Ry.tU)) {
            this.Ry.MSB.Ry(8);
            this.Ry.f10827qi.tU(0);
            this.Ry.f10827qi.wb();
        } else {
            this.Ry.f10827qi.tU(8);
            this.Ry.MSB.Ry(0);
            this.Ry.MSB.ISU();
        }
        if (this.Ry.ISU) {
            uV.Ry((View) tUVar.fzd, 0);
            this.Ry.NpP.QlQ(8);
        }
        this.Ry.NpP.zJ(8);
        this.Ry.NpP.ISU();
        if (com.bytedance.sdk.openadsdk.core.model.vv.zJ(this.Ry.tU)) {
            this.Ry.YrO.sendEmptyMessageDelayed(LogSeverity.EMERGENCY_VALUE, 100L);
            return;
        }
        this.Ry.YrO.sendEmptyMessageDelayed(500, 100L);
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.Ry;
        ry.f10827qi.Ry(ry.HVo, true);
        this.Ry.f10827qi.zJ(true);
        this.Ry.f10827qi.tU(true);
        iy AC = this.Ry.f10827qi.AC();
        if (AC != null) {
            AC.Ry("prerender_page_show", (JSONObject) null);
        }
    }

    public void Ry(boolean z10) {
        if (!com.bytedance.sdk.openadsdk.core.model.vv.LbE(this.Ry.tU)) {
            this.Ry.f10827qi.Ry(false, 408, "end_card_timeout");
        }
        this.Ry.f10827qi.kV();
        this.Ry.f10827qi.tU(8);
        this.Ry.MSB.Ry(8);
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.Ry;
        if (ry.ISU) {
            uV.Ry((View) ry.sI.fzd, 8);
            this.Ry.NpP.QlQ(0);
        }
        this.Ry.NpP.zJ(8);
        if (this.Ry.tU.OT()) {
            if (!this.tU.Ry(this.Ry.pIU)) {
                this.Ry.f10823cm.finish();
            }
        } else {
            com.bytedance.sdk.openadsdk.activity.KN kn2 = this.Ry.Cn;
            if (kn2 != null) {
                this.tU.Ry(kn2.qv().ISU());
            }
            this.tU.tU();
        }
        this.Ry.NpP.ISU();
        if (z10) {
            zJ(this.Ry.sI);
        }
        this.Ry.xD.zJ(false);
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.Ry;
        ry2.f10822bi.Ry(ry2.tU.LqB());
    }

    public void Ry(Ry ry) {
        this.zJ = ry;
    }
}

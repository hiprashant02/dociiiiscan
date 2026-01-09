package com.bytedance.sdk.openadsdk.component.reward.tU;

import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import c4.b;
import com.bytedance.sdk.component.utils.qv;
import com.bytedance.sdk.openadsdk.LbE.tU;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.activity.tU;
import com.bytedance.sdk.openadsdk.common.yN;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.core.model.FtF;
import com.bytedance.sdk.openadsdk.core.model.kj;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.AC;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.fzd;
import com.bytedance.sdk.openadsdk.utils.uV;
import java.util.List;
import java.util.Objects;
/* loaded from: classes.dex */
public abstract class tU extends com.bytedance.sdk.openadsdk.component.reward.tU.Ry {
    protected com.bytedance.sdk.openadsdk.core.tU.QlQ AC;
    public LinearLayout fzd;
    protected String jOT;

    /* renamed from: kj  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.AC.QlQ f10835kj;
    public com.bytedance.sdk.openadsdk.core.widget.tU yN;

    /* loaded from: classes.dex */
    public interface Ry {
        void Ry(boolean z10);
    }

    public tU(com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry) {
        super(ry);
    }

    public void AC() {
        LinearLayout linearLayout = (LinearLayout) this.Ry.MC.findViewById(fzd.yN);
        this.fzd = linearLayout;
        uV.Ry((View) linearLayout, 8);
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.Ry;
        ry.f10824ka = new yN(ry.f10823cm, ry.tU, "landingpage_endcard");
        this.Ry.f10824ka.zJ().setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.tU.tU.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                tU.this.Ry.NpP.BOt().performClick();
            }
        });
        this.fzd.addView(this.Ry.f10824ka.QlQ(), new LinearLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.Ry;
        ry2.f10827qi.Ry(ry2.f10824ka);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void ACI() {
        int i10;
        if (this.Ry.BOt.get()) {
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.Ry;
            if (!ry.ISU && ry.eJ.getAndSet(false) && ((i10 = this.Ry.jC) >= 0 || i10 == -1)) {
                Message obtain = Message.obtain();
                obtain.what = 700;
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.Ry;
                obtain.arg1 = ry2.jC;
                ry2.YrO.sendMessage(obtain);
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry3 = this.Ry;
        if (ry3.QM > 0 && ry3.f10826kp.getAndSet(false)) {
            Message obtain2 = Message.obtain();
            obtain2.what = 900;
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry4 = this.Ry;
            obtain2.arg1 = ry4.QM;
            ry4.YrO.sendMessage(obtain2);
        }
    }

    public View BOt() {
        com.bytedance.sdk.openadsdk.core.QlQ.ISU isu;
        if (this.tU.kV() != 5) {
            isu = new com.bytedance.sdk.openadsdk.core.QlQ.ISU(this.Ry.f10823cm);
            isu.setId(fzd.Yd);
        } else {
            isu = null;
        }
        Objects.toString(isu);
        return isu;
    }

    public void FtF() {
        if (!pIU.BOt(this.tU) || this.Ry.f10827qi.MC()) {
            ACI();
        }
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.Ry;
        if (ry == null) {
            return;
        }
        AC ac2 = ry.jM;
        if (ac2 != null) {
            ac2.Ry();
        }
        this.Ry.Ry();
    }

    public void Gn() {
        this.AC = this.Ry.f10822bi.zJ();
    }

    public abstract void ISU();

    public abstract boolean KN();

    public Ry LbE() {
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x00fb, code lost:
        if (r2.Ry == 1) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View QM() {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.tU.tU.QM():android.view.View");
    }

    public abstract boolean QlQ();

    public abstract void Ry(FrameLayout frameLayout);

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.Ry
    public void Ry(com.bytedance.sdk.openadsdk.core.yN.LbE.tU tUVar, qv qvVar) {
        super.Ry(tUVar, qvVar);
        if (this.Ry.tU.tU()) {
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.Ry;
            if (ry.FKK) {
                ry.f10827qi.Ry(false);
            }
        }
        if (pIU.ACI(this.Ry.tU)) {
            this.Ry.Gn.AC();
        }
    }

    public final void VgX() {
        String str;
        if (this.Ry.f10823cm.isFinishing()) {
            return;
        }
        this.Ry.f10827qi.kj();
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.Ry;
        if (ry.LbE) {
            str = "reward_endcard";
        } else {
            str = "fullscreen_endcard";
        }
        ry.f10827qi.Ry(this.f10835kj, str, ry.f10830wb);
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.Ry;
        ry2.Gn.Ry(this.f10835kj, ry2.HVo);
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry3 = this.Ry;
        ry3.f10827qi.Ry(str, ry3.f10830wb);
        this.Ry.f10827qi.QlQ();
    }

    protected boolean bi() {
        return true;
    }

    public void eJ() {
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.Ry;
        if (ry == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.view.BOt bOt = ry.NpP;
        if (bOt != null) {
            bOt.pjf();
        }
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.Ry;
        boolean z10 = ry2.HVo;
        ry2.kV.Ry();
        DeviceUtils.ISU();
        this.Ry.f10827qi.ri();
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry3 = this.Ry;
        if (ry3.HVo) {
            ry3.f10823cm.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.tU.tU.2
                @Override // java.lang.Runnable
                public void run() {
                    if (tU.this.Ry.kV.Ry() > 0) {
                        tU.this.Ry.kV.Ry(false);
                    }
                }
            });
        }
    }

    public void fzd() {
        com.bytedance.sdk.openadsdk.core.widget.tU tUVar = this.yN;
        if (tUVar != null && tUVar.isShowing()) {
            this.yN.dismiss();
        }
    }

    public RFEndCardBackUpLayout jC() {
        return new RFEndCardBackUpLayout(this.Ry.cD);
    }

    public void jOT() {
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.Ry;
        ry.VgX.Ry(ry.LbE);
        this.Ry.NpP.tU();
        this.Ry.uV.Ry();
        if (!this.Ry.tU.OT()) {
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.Ry;
            if (ry2.ISU && TextUtils.isEmpty(vv.Ry(ry2.cD, this.tU))) {
                AC();
            }
            this.Ry.f10827qi.Ry();
            this.Ry.MSB.Ry();
        }
        this.Ry.Gn.kj();
        this.Ry.xD.Ry();
        if (pIU.ISU(this.Ry.tU)) {
            com.bytedance.sdk.component.QM.LbE BOt = this.Ry.f10827qi.BOt();
            if (BOt != null) {
                BOt.setBackgroundColor(-16777216);
            }
            this.Ry.f10827qi.jOT().setBackgroundColor(-16777216);
            this.Ry.xD.zJ(true);
            if (pIU.ACI(this.Ry.tU)) {
                this.Ry.NpP.LbE();
                uV.Ry((View) BOt, 4);
                uV.Ry((View) this.Ry.f10827qi.jOT(), 0);
            }
        }
        if (pIU.KN(this.Ry.tU)) {
            this.Ry.NpP.LbE();
            uV.Ry((View) this.Ry.f10827qi.BOt(), 4);
        }
        if (!FtF.LbE(this.Ry.tU) && !FtF.tU(this.Ry.tU) && !FtF.QlQ(this.Ry.tU)) {
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry3 = this.Ry;
            com.bytedance.sdk.openadsdk.component.reward.view.BOt bOt = ry3.NpP;
            int zJ = uV.zJ(ry3.cD, ry3.f10829rn);
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry4 = this.Ry;
            bOt.Ry(zJ, uV.zJ(ry4.cD, ry4.fEc));
            this.Ry.qv.Ry();
            if (pIU.ACI(this.Ry.tU)) {
                this.Ry.f10827qi.Ry(true);
                this.Ry.f10827qi.QlQ();
                Ry(false, false, false, tU.C0219tU.zJ);
                return;
            }
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry5 = this.Ry;
            if (ry5.OgT) {
                ry5.NpP.Ry(0);
            }
        }
    }

    public void kj() {
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.Ry;
        if (ry.ISU) {
            return;
        }
        ry.xD.KN();
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.Ry;
        if (!ry2.XXD || !(ry2.Cn instanceof com.bytedance.sdk.openadsdk.activity.Ry)) {
            ry2.NpP.QlQ(0);
        }
    }

    public void kp() {
        com.bytedance.sdk.openadsdk.component.reward.view.jC jCVar = this.Ry.utO;
        if (jCVar != null) {
            jCVar.KN();
        }
        com.bytedance.sdk.openadsdk.component.reward.view.BOt bOt = this.Ry.NpP;
        if (bOt != null) {
            bOt.fzd();
        }
        this.Ry.pIU.Gn();
        if (!QlQ()) {
            this.Ry.BOt.get();
        }
        this.Ry.f10827qi.pjf();
        this.Ry.Gn.ISU(com.bytedance.sdk.openadsdk.component.reward.Ry.jC.Ry);
        this.Ry.NpP.AC();
        this.Ry.uV.zJ();
        this.Ry.VgX.tU();
        AC ac2 = this.Ry.jM;
        if (ac2 != null) {
            ac2.zJ();
        }
    }

    public void pIU() {
        int vv;
        com.bytedance.sdk.openadsdk.component.reward.Ry.jC jCVar;
        com.bytedance.sdk.openadsdk.component.reward.Ry.fzd fzdVar;
        if (com.bytedance.sdk.openadsdk.core.FtF.LbE().eJ(String.valueOf(this.Ry.KN)) == 1) {
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.Ry;
            if (ry.LbE) {
                if (pIU.zJ(ry.tU)) {
                    vv = com.bytedance.sdk.openadsdk.core.FtF.LbE().Ry(String.valueOf(this.Ry.KN), true);
                } else {
                    vv = com.bytedance.sdk.openadsdk.core.FtF.LbE().BOt(String.valueOf(this.Ry.KN));
                }
            } else if (pIU.zJ(ry.tU)) {
                vv = com.bytedance.sdk.openadsdk.core.FtF.LbE().Ry(String.valueOf(this.Ry.KN), false);
            } else {
                vv = com.bytedance.sdk.openadsdk.core.FtF.LbE().vv(String.valueOf(this.Ry.KN));
            }
            com.bytedance.sdk.openadsdk.component.reward.view.BOt bOt = this.Ry.NpP;
            if (bOt != null && bOt.QM()) {
                com.bytedance.sdk.openadsdk.component.reward.view.BOt bOt2 = this.Ry.NpP;
                if (bOt2 != null) {
                    bOt2.BOt().performClick();
                }
            } else if ((!this.Ry.BOt.get() || pIU.zJ(this.Ry.tU)) && vv != -1) {
                com.bytedance.sdk.openadsdk.component.reward.Ry.FtF ftF = this.Ry.pIU;
                if (((ftF != null && ftF.jC() >= vv * 1000) || ((jCVar = this.Ry.Gn) != null && jCVar.LbE(vv))) && (fzdVar = this.Ry.xD) != null) {
                    fzdVar.LbE();
                }
            }
        }
    }

    public void pjf() {
        this.BOt.removeMessages(300);
    }

    public void qv() {
        this.Ry.xD.zJ();
        this.Ry.xD.QlQ(true);
    }

    public void ri() {
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.Ry;
        if (ry == null) {
            return;
        }
        ry.nvZ = false;
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.Ry;
        boolean z10 = ry2.nvZ;
        boolean z11 = ry2.HVo;
        if (!ry2.jOT.get()) {
            this.Ry.pIU.BOt();
        }
        pjf();
        this.Ry.f10827qi.eJ();
        this.Ry.Gn.pjf();
        this.Ry.f10826kp.set(true);
        if (this.Ry.BOt.get()) {
            this.Ry.eJ.set(true);
        }
        AC ac2 = this.Ry.jM;
        if (ac2 != null) {
            ac2.tU();
        }
        this.Ry.tU();
    }

    public void utO() {
        vv vvVar;
        if (!KN() && ((this instanceof jC) || (this instanceof QM))) {
            this.Ry.f10822bi.tU();
            return;
        }
        if (!this.QM.Ry(this.QlQ.QM(), false)) {
            this.BOt.removeMessages(300);
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.Ry;
            if (ry.XXD) {
                com.bytedance.sdk.openadsdk.activity.KN kn2 = ry.Cn;
                if (kn2 instanceof com.bytedance.sdk.openadsdk.activity.Ry) {
                    ((com.bytedance.sdk.openadsdk.activity.Ry) kn2).eJ();
                }
            }
            Ry(tU.C0219tU.Ry);
            com.bytedance.sdk.openadsdk.component.reward.Ry.FtF ftF = this.QlQ;
            ftF.Ry(!ftF.VgX(), 4);
        }
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.Ry;
        if (ry2 != null && (vvVar = ry2.tU) != null && ry2.jM != null && vvVar.eB()) {
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry3 = this.Ry;
            ry3.jM.Ry(ry3.pIU.ri());
        }
    }

    public void Ry(com.bytedance.sdk.openadsdk.component.reward.view.ISU isu) {
        Ry(isu, this.Ry);
    }

    public void Ry(boolean z10, boolean z11, boolean z12, int i10) {
        this.Ry.uV.Ry(z10, z11, z12, this, i10);
    }

    public void Ry(int i10) {
        this.QlQ.yN();
        Ry(false, true, false, i10);
        if (this.Ry.LbE) {
            this.QM.Ry(10000);
        }
    }

    public void Ry(com.bytedance.sdk.openadsdk.AC.QlQ qlQ) {
        this.f10835kj = qlQ;
        zJ();
        if (!this.Ry.tU.OT() && bi()) {
            VgX();
        }
        if (bi()) {
            this.Ry.uV.tU();
        }
        if (FtF.LbE(this.Ry.tU) || FtF.QlQ(this.Ry.tU)) {
            this.BOt.sendEmptyMessageDelayed(500, 100L);
        }
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.Ry;
        ry.NpP.Ry(ry.pNK == 100.0f);
        Gn();
        ISU();
    }

    public void vv() {
    }

    public void yN() {
    }

    public void Ry(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.Ry.FtF ftF;
        int i10 = message.what;
        if (i10 == 1) {
            qv();
        } else if (i10 == 300) {
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.Ry;
            if (ry.XXD) {
                com.bytedance.sdk.openadsdk.activity.KN kn2 = ry.Cn;
                if (kn2 instanceof com.bytedance.sdk.openadsdk.activity.Ry) {
                    ((com.bytedance.sdk.openadsdk.activity.Ry) kn2).eJ();
                    if (this.Ry.tU.Sp() != null || this.Ry.tU.Sp().Ry() == null) {
                    }
                    this.Ry.tU.Sp().Ry().Ry(com.bytedance.sdk.openadsdk.core.AC.Ry.Ry.GENERAL_LINEAR_AD_ERROR);
                    return;
                }
            }
            Ry(tU.C0219tU.tU);
            this.Ry.pIU.Ry(!ftF.VgX(), 1 ^ this.Ry.pIU.VgX());
            if (this.Ry.tU.Sp() != null) {
            }
        } else if (i10 == 400) {
            this.Ry.pIU.yN();
            Ry(false, true, false, 3);
        } else if (i10 == 500) {
            if (!pIU.ISU(this.Ry.tU)) {
                this.Ry.xD.zJ(false);
            }
            com.bytedance.sdk.component.QM.LbE BOt = this.Ry.f10827qi.BOt();
            if (BOt != null && BOt.getWebView() != null) {
                BOt.QM();
                BOt.getWebView().resumeTimers();
            }
            if (this.Ry.f10827qi.BOt() != null) {
                this.Ry.f10827qi.Ry(1.0f);
                this.Ry.NpP.Ry(1.0f);
            }
            if (!this.Ry.tU.LqB() && this.Ry.pIU.tU() && this.Ry.ACI.get()) {
                this.Ry.pIU.yN();
            }
        } else if (i10 == 600) {
            kj();
        } else if (i10 == 700) {
            int i11 = message.arg1;
            if (this.Ry.eJ.get()) {
                return;
            }
            if (i11 > 0) {
                this.Ry.xD.tU();
                this.Ry.xD.Ry((i11 / 1000) + "s");
                this.Ry.xD.QlQ(false);
                Message obtain = Message.obtain();
                obtain.what = 700;
                obtain.arg1 = i11 - 1000;
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.Ry;
                ry2.jC -= 1000;
                this.BOt.sendMessageDelayed(obtain, 1000L);
                return;
            }
            this.BOt.removeMessages(700);
            if (pIU.QM(this.tU)) {
                if (!this.Ry.Gn.ISU() && this.Ry.f10827qi.ACI()) {
                    qv();
                    return;
                } else {
                    kj();
                    return;
                }
            }
            kj();
        } else if (i10 != 800) {
            if (i10 == 900 && !this.Ry.f10826kp.get()) {
                int i12 = message.arg1;
                double bi2 = this.Ry.pIU.bi();
                Ry(i12, (long) (1000.0d * bi2));
                if (i12 > 0) {
                    this.Ry.xD.tU();
                    this.Ry.xD.Ry((i12 / 1000) + "s");
                    this.Ry.xD.QlQ(false);
                    Message obtain2 = Message.obtain();
                    obtain2.what = 900;
                    int i13 = i12 - 1000;
                    obtain2.arg1 = i13;
                    this.Ry.QM = i13;
                    this.BOt.sendMessageDelayed(obtain2, 1000L);
                    com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry3 = this.Ry;
                    if (ry3.XXD) {
                        com.bytedance.sdk.openadsdk.activity.KN kn3 = ry3.Cn;
                        if (!(kn3 instanceof com.bytedance.sdk.openadsdk.activity.Ry) || bi2 <= 0.0d) {
                            return;
                        }
                        ((com.bytedance.sdk.openadsdk.activity.Ry) kn3).Ry((float) (1.0d - ((i12 / 1000.0f) / bi2)));
                        return;
                    }
                    return;
                }
                this.BOt.removeMessages(900);
                kj();
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry4 = this.Ry;
                com.bytedance.sdk.openadsdk.activity.KN kn4 = ry4.Cn;
                if (ry4.XXD && (kn4 instanceof com.bytedance.sdk.openadsdk.activity.Ry)) {
                    kn4.qv().Ry(kn4, new tU.QlQ(5, this.Ry));
                }
            }
        } else {
            if (!pIU.ISU(this.Ry.tU)) {
                this.Ry.xD.zJ(false);
            }
            this.Ry.NpP.Ry(1.0f);
            if (!this.Ry.tU.LqB() && this.Ry.pIU.tU() && this.Ry.ACI.get()) {
                this.Ry.pIU.yN();
            }
        }
    }

    private void Ry(long j10, long j11) {
        long j12 = j11 - j10;
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.Ry;
        Activity activity = ry.f10823cm;
        if (activity instanceof TTRewardVideoActivity) {
            ((TTRewardVideoActivity) activity).Ry(j12, j11);
            return;
        }
        com.bytedance.sdk.openadsdk.core.yN.LbE.tU tUVar = ry.f10830wb;
        if (tUVar instanceof com.bytedance.sdk.openadsdk.activity.QlQ) {
            ((com.bytedance.sdk.openadsdk.activity.QlQ) tUVar).Ry(j12, j11);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void Ry(FrameLayout frameLayout, final com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry) {
        final com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE;
        Context context = frameLayout.getContext();
        if (ry.FKK) {
            com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(context);
            zJVar.setId(fzd.BOt);
            frameLayout.addView(zJVar, new FrameLayout.LayoutParams(-1, -1));
            FrameLayout Ry2 = Ry(context);
            String str = "";
            if (vv.QlQ(ry.tU)) {
                b Jl = ry.tU.Jl();
                if (Jl != null) {
                    str = Jl.c();
                }
            } else {
                List<kj> fEc = ry.tU.fEc();
                if (fEc != null && !fEc.isEmpty()) {
                    str = fEc.get(0).Ry();
                }
            }
            if (TextUtils.isEmpty(str)) {
                lbE = null;
            } else {
                lbE = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(context);
                int i10 = fzd.UDz;
                lbE.setId(i10);
                lbE.setTag(i10, str);
                lbE.setScaleType(ImageView.ScaleType.CENTER_CROP);
                Ry2.addView(lbE);
            }
            zJVar.addView(Ry2);
            View zJVar2 = new com.bytedance.sdk.openadsdk.component.reward.view.zJ(context);
            zJVar2.setId(fzd.AC);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            frameLayout.addView(zJVar2, layoutParams);
            zJVar2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.tU.tU.3
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                    int height = view.getHeight();
                    if (height <= 0) {
                        return;
                    }
                    View findViewById = com.bytedance.sdk.openadsdk.component.reward.Ry.Ry.this.MC.findViewById(520093757);
                    if (findViewById != null) {
                        ViewGroup.LayoutParams layoutParams2 = findViewById.getLayoutParams();
                        if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams2).bottomMargin = height;
                        }
                    }
                    View findViewById2 = com.bytedance.sdk.openadsdk.component.reward.Ry.Ry.this.MC.findViewById(fzd.HPA);
                    if (findViewById2 != null) {
                        ViewGroup.LayoutParams layoutParams3 = findViewById2.getLayoutParams();
                        if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams3).bottomMargin = height;
                        }
                    }
                    View findViewById3 = com.bytedance.sdk.openadsdk.component.reward.Ry.Ry.this.MC.findViewById(fzd.jw);
                    if (findViewById3 != null) {
                        ViewGroup.LayoutParams layoutParams4 = findViewById3.getLayoutParams();
                        if (layoutParams4 instanceof FrameLayout.LayoutParams) {
                            ((FrameLayout.LayoutParams) layoutParams4).bottomMargin = height;
                        }
                    }
                    com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE2 = lbE;
                    if (lbE2 != null) {
                        ViewGroup.LayoutParams layoutParams5 = lbE2.getLayoutParams();
                        if (layoutParams5 instanceof ViewGroup.MarginLayoutParams) {
                            ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin = height;
                            lbE.setLayoutParams(layoutParams5);
                        }
                    }
                }
            });
            com.bytedance.sdk.openadsdk.core.QlQ.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.QlQ.QlQ(context);
            qlQ.setId(fzd.yN);
            qlQ.setOrientation(1);
            qlQ.setVisibility(8);
            frameLayout.addView(qlQ, new FrameLayout.LayoutParams(-1, -1));
        }
        if (ry.Jl) {
            View lbE2 = new com.bytedance.sdk.component.QM.LbE(context, true);
            lbE2.setId(fzd.fzd);
            lbE2.setLayerType(2, null);
            lbE2.setVisibility(4);
            frameLayout.addView(lbE2, new FrameLayout.LayoutParams(-1, -1));
            View frameLayout2 = new FrameLayout(context);
            frameLayout2.setId(fzd.f10977kj);
            frameLayout2.setVisibility(4);
            frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
            if (pIU.tU(ry.tU)) {
                View zJVar3 = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(context);
                zJVar3.setId(fzd.LlD);
                zJVar3.setVisibility(4);
                frameLayout.addView(zJVar3, new FrameLayout.LayoutParams(-1, -1));
            }
        }
        View lbE3 = new com.bytedance.sdk.component.QM.LbE(context, true);
        lbE3.setId(fzd.pjf);
        lbE3.setVisibility(8);
        frameLayout.addView(lbE3, new FrameLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static FrameLayout Ry(Context context) {
        com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(context);
        zJVar.setId(fzd.jOT);
        zJVar.setBackgroundColor(-16777216);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        zJVar.setLayoutParams(layoutParams);
        return zJVar;
    }
}

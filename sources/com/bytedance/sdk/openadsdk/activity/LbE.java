package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.bytedance.sdk.openadsdk.LbE.QlQ.tU.kj;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.model.vv;
/* loaded from: classes.dex */
public class LbE extends Ry {
    private boolean KN;
    int QlQ;

    public LbE(tU tUVar, vv vvVar, int i10) {
        super(tUVar, vvVar, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void LbE(int i10) {
        int vv = FtF.LbE().vv(String.valueOf(this.zJ.KN));
        if (FtF.LbE().KN(String.valueOf(this.zJ.KN)) && (vv.QlQ(this.zJ.tU) || this.zJ.zJ)) {
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.zJ;
            if (!ry.WI) {
                ry.Ry(true);
            }
            if (i10 <= vv) {
                QlQ(vv - i10);
                this.zJ.xD.QlQ(false);
                return;
            }
            tU();
        } else if (i10 >= vv) {
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.zJ;
            if (!ry2.WI) {
                ry2.Ry(true);
            }
            tU();
        }
    }

    private void QlQ(int i10) {
        this.zJ.xD.Ry(null, new SpannableStringBuilder(String.format(com.bytedance.sdk.component.utils.vv.Ry(FtF.Ry(), "tt_skip_ad_time_text"), Integer.valueOf(i10))));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ry
    protected void ISU() {
        bi();
        if (this.jC.tU()) {
            this.zJ.utO.BOt();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ry, com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void Ry(Bundle bundle) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    protected boolean a_() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.KN
    public String b_() {
        return "fullscreen_interstitial_ad";
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void c_() {
        if (this.zJ.tU.Kk() != 100.0f) {
            this.KN = true;
        }
        iy();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ry
    public void tU() {
        if (!vv.QlQ(this.zJ.tU)) {
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.zJ;
            if (!ry.zJ) {
                ry.xD.Ry(null, "X");
                this.zJ.xD.QlQ(true);
            }
        }
        this.zJ.xD.Ry(null, TTAdDislikeToast.getSkipText());
        this.zJ.xD.QlQ(true);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ry, com.bytedance.sdk.openadsdk.activity.KN
    public void zJ(Activity activity) {
        super.zJ(activity);
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.zJ;
        if (ry == null || !tU(ry.tU) || Ry(this.zJ.tU)) {
            return;
        }
        if (this.KN) {
            this.KN = false;
            utO();
        } else if (this.zJ.f10827qi.MSB()) {
            utO();
        }
    }

    private boolean Ry(vv vvVar) {
        return vvVar == null || vvVar.Kk() == 100.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean Ry(long r10, boolean r12) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.LbE.Ry(long, boolean):boolean");
    }

    private boolean tU(vv vvVar) {
        if (vvVar == null) {
            return false;
        }
        return FtF.LbE().ri(String.valueOf(this.zJ.KN));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.Ry
    protected void zJ() {
        final View BOt = this.zJ.NpP.BOt();
        if (BOt != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.LbE.1
                /* JADX WARN: Removed duplicated region for block: B:30:0x00d7 A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:31:0x00d8  */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onClick(android.view.View r5) {
                    /*
                        Method dump skipped, instructions count: 249
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.LbE.AnonymousClass1.onClick(android.view.View):void");
                }
            };
            BOt.setOnClickListener(onClickListener);
            BOt.setTag(BOt.getId(), onClickListener);
        }
        this.zJ.xD.Ry(new com.bytedance.sdk.openadsdk.component.reward.top.tU() { // from class: com.bytedance.sdk.openadsdk.activity.LbE.2
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.tU
            public void LbE(View view) {
                View view2 = BOt;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.tU
            public void Ry(View view) {
                if (pIU.jC(LbE.this.zJ.tU) && (pIU.ACI(LbE.this.zJ.tU) || LbE.this.zJ.BOt.get())) {
                    if (LbE.this.zJ.Gn.Ry()) {
                        LbE.this.zJ.Gn.Ry(5);
                    } else {
                        LbE.this.zJ.f10827qi.jC();
                    }
                } else if (!pIU.ACI(LbE.this.zJ.tU) && (!com.bytedance.sdk.openadsdk.core.model.FtF.Ry(LbE.this.zJ.tU) || LbE.this.zJ.pjf.get())) {
                    if (LbE.this.zJ.tU.thC()) {
                        if (LbE.this.zJ.NpP.jOT() != null) {
                            LbE.this.zJ.tU.MSB(2);
                            LbE.this.zJ.NpP.FtF();
                            return;
                        }
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = LbE.this.zJ;
                    if (!ry.zJ && ry.tU.LG() && !LbE.this.zJ.tU.OT()) {
                        LbE.this.zJ.tU.MSB(13);
                        try {
                            LbE.this.zJ.NpP.FtF();
                            return;
                        } catch (Exception unused) {
                        }
                    }
                    kj.Ry ry2 = new kj.Ry();
                    ry2.Ry(LbE.this.zJ.pIU.ISU());
                    ry2.zJ(LbE.this.zJ.pIU.vv());
                    ry2.tU(LbE.this.zJ.pIU.jOT());
                    ry2.zJ(3);
                    ry2.LbE(LbE.this.zJ.pIU.ACI());
                    com.bytedance.sdk.openadsdk.LbE.QlQ.Ry.Ry.Ry(LbE.this.zJ.pIU.zJ(), ry2, LbE.this.zJ.pIU.Ry());
                    com.bytedance.sdk.openadsdk.core.pIU.zJ(LbE.this.zJ.KN);
                    LbE.this.zJ.pIU.Ry("skip", false);
                    LbE.this.zJ.xD.LbE(false);
                    LbE lbE = LbE.this;
                    if (lbE.zJ.zJ) {
                        lbE.Ry(true, 4);
                    } else {
                        lbE.utO();
                    }
                    vv vvVar = LbE.this.zJ.tU;
                    if (vvVar != null && vvVar.Sp() != null) {
                        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry3 = LbE.this.zJ;
                        if (ry3.pIU != null) {
                            ry3.tU.Sp().Ry().KN(LbE.this.zJ.pIU.ISU());
                            LbE.this.zJ.tU.Sp().Ry().QlQ(LbE.this.zJ.pIU.ISU());
                        }
                    }
                    com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(LbE.this.zJ.tU, 5);
                } else {
                    if (!pIU.jC(LbE.this.zJ.tU) && LbE.this.zJ.Gn.Ry()) {
                        LbE.this.zJ.Gn.Ry(4);
                    }
                    LbE.this.utO();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.tU
            public void tU(View view) {
                LbE lbE = LbE.this;
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = lbE.zJ;
                ry.HVo = !ry.HVo;
                com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = lbE.tU;
                if (tUVar != null && tUVar.LbE() != null) {
                    LbE.this.tU.LbE().Ry(LbE.this.zJ.HVo);
                }
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = LbE.this.zJ;
                ry2.pIU.tU(ry2.HVo);
                if (pIU.vv(LbE.this.zJ.tU) && !LbE.this.zJ.BOt.get()) {
                    return;
                }
                if (pIU.ISU(LbE.this.zJ.tU)) {
                    com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry3 = LbE.this.zJ;
                    ry3.kV.Ry(ry3.HVo, true);
                }
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry4 = LbE.this.zJ;
                ry4.f10827qi.LbE(ry4.HVo);
                vv vvVar = LbE.this.zJ.tU;
                if (vvVar != null && vvVar.Sp() != null && LbE.this.zJ.tU.Sp().Ry() != null) {
                    com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry5 = LbE.this.zJ;
                    if (ry5.pIU != null) {
                        if (ry5.HVo) {
                            ry5.tU.Sp().Ry().jC(LbE.this.zJ.pIU.ISU());
                        } else {
                            ry5.tU.Sp().Ry().QM(LbE.this.zJ.pIU.ISU());
                        }
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.tU
            public void zJ(View view) {
                LbE lbE = LbE.this;
                lbE.zJ.gM.Ry(lbE.tU);
            }
        });
    }
}

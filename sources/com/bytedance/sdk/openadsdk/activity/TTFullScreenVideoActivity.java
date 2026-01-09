package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import c4.b;
import com.bytedance.sdk.component.jC.jC;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.vv;
import com.bytedance.sdk.openadsdk.LbE.ISU;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.tU.QM;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.pIU;
import com.bytedance.sdk.openadsdk.core.qv;
import com.bytedance.sdk.openadsdk.utils.eJ;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.yN;
import org.json.JSONObject;
import y3.c;
/* loaded from: classes.dex */
public class TTFullScreenVideoActivity extends TTBaseVideoActivity {
    private static com.bytedance.sdk.openadsdk.Ry.zJ.tU AC;
    private com.bytedance.sdk.openadsdk.Ry.zJ.tU jOT;
    private boolean yN;

    private void LbE(int i10) {
        this.tU.xD.Ry(null, String.format(vv.Ry(FtF.Ry(), "tt_skip_ad_time_text"), Integer.valueOf(i10)));
    }

    private void ri() {
        if (!this.jC) {
            this.jC = true;
            eJ.Ry("BVA", "invoke callback onAdClose, ".concat(String.valueOf(this)));
            if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
                Ry("onAdClose");
                return;
            }
            com.bytedance.sdk.openadsdk.Ry.zJ.tU tUVar = this.jOT;
            if (tUVar != null) {
                tUVar.tU();
            }
        }
    }

    private boolean tU(com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        if (vvVar == null) {
            return false;
        }
        return FtF.LbE().ri(String.valueOf(this.tU.KN));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vv() {
        eJ.Ry("BVA", "invoke callback onAdClicked, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            Ry("onAdVideoBarClick");
            return;
        }
        com.bytedance.sdk.openadsdk.Ry.zJ.tU tUVar = this.jOT;
        if (tUVar != null) {
            tUVar.onAdClicked();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean FtF() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void QlQ() {
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            Ry("onAdShow");
        } else {
            com.bytedance.sdk.openadsdk.Ry.zJ.tU tUVar = this.jOT;
            if (tUVar != null) {
                tUVar.Ry();
            }
        }
        if (ACI()) {
            this.tU.utO.BOt();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void Ry(int i10) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void c_() {
        if (this.tU.tU.Kk() != 100.0f) {
            this.yN = true;
        }
        vv();
    }

    protected void finalize() {
        super.finalize();
        AC = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        if (this.tU != null) {
            com.bytedance.sdk.openadsdk.KN.tU.Ry().Ry("videoForceBreak", this.tU.tU);
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.tU;
            ry.Gn.Ry(ry.Un);
        }
        try {
            ri();
        } catch (Exception unused) {
        }
        super.finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.tU;
        if (ry != null && !com.bytedance.sdk.openadsdk.core.model.vv.QlQ(ry.tU)) {
            b Jl = this.tU.tU.Jl();
            if (Jl == null) {
                b bVar = new b();
                bVar.t(10.0d);
                this.tU.tU.Ry(bVar);
            } else if (Jl.h() <= 0.0d) {
                Jl.t(10.0d);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ri();
        if (com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            Ry("recycleRes");
        }
        this.jOT = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        com.bytedance.sdk.openadsdk.component.reward.view.tU Ry;
        super.onResume();
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.tU;
        if (ry != null && (Ry = ry.utO.Ry()) != null) {
            Ry.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.KN() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.1
                @Override // com.bytedance.sdk.openadsdk.core.widget.KN
                public void Ry() {
                    TTFullScreenVideoActivity.this.vv();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        AC = this.jOT;
        super.onSaveInstanceState(bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.tU;
        if (ry != null && tU(ry.tU) && !Ry(this.tU.tU)) {
            if (this.yN) {
                this.yN = false;
                finish();
            } else if (this.tU.f10827qi.MSB()) {
                finish();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void pjf() {
        final View BOt = this.tU.NpP.BOt();
        if (BOt != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.3
                /* JADX WARN: Removed duplicated region for block: B:33:0x00ee A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:34:0x00ef  */
                @Override // android.view.View.OnClickListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onClick(android.view.View r5) {
                    /*
                        Method dump skipped, instructions count: 272
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.AnonymousClass3.onClick(android.view.View):void");
                }
            };
            BOt.setOnClickListener(onClickListener);
            BOt.setTag(BOt.getId(), onClickListener);
        }
        this.tU.xD.Ry(new com.bytedance.sdk.openadsdk.component.reward.top.tU() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.4
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.tU
            public void LbE(View view) {
                View view2 = BOt;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:60:0x01ab  */
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.tU
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void Ry(android.view.View r5) {
                /*
                    Method dump skipped, instructions count: 562
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.AnonymousClass4.Ry(android.view.View):void");
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.tU
            public void tU(View view) {
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = tTFullScreenVideoActivity.tU;
                ry.HVo = !ry.HVo;
                com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = tTFullScreenVideoActivity.zJ;
                if (tUVar != null && tUVar.LbE() != null) {
                    TTFullScreenVideoActivity.this.zJ.LbE().Ry(TTFullScreenVideoActivity.this.tU.HVo);
                }
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = TTFullScreenVideoActivity.this.tU;
                ry2.pIU.tU(ry2.HVo);
                if (pIU.vv(TTFullScreenVideoActivity.this.tU.tU) && !TTFullScreenVideoActivity.this.tU.BOt.get()) {
                    return;
                }
                if (pIU.ISU(TTFullScreenVideoActivity.this.tU.tU)) {
                    com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry3 = TTFullScreenVideoActivity.this.tU;
                    ry3.kV.Ry(ry3.HVo, true);
                }
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry4 = TTFullScreenVideoActivity.this.tU;
                ry4.f10827qi.LbE(ry4.HVo);
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry5 = TTFullScreenVideoActivity.this.tU;
                ry5.Gn.KN(ry5.HVo);
                com.bytedance.sdk.openadsdk.core.model.vv vvVar = TTFullScreenVideoActivity.this.tU.tU;
                if (vvVar != null && vvVar.Sp() != null && TTFullScreenVideoActivity.this.tU.tU.Sp().Ry() != null) {
                    com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry6 = TTFullScreenVideoActivity.this.tU;
                    if (ry6.pIU != null) {
                        if (ry6.HVo) {
                            ry6.tU.Sp().Ry().jC(TTFullScreenVideoActivity.this.tU.pIU.ISU());
                        } else {
                            ry6.tU.Sp().Ry().QM(TTFullScreenVideoActivity.this.tU.pIU.ISU());
                        }
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.tU
            public void zJ(View view) {
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                tTFullScreenVideoActivity.tU.gM.Ry(tTFullScreenVideoActivity.zJ);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void zJ(int i10) {
        int vv = FtF.LbE().vv(String.valueOf(this.tU.KN));
        if (FtF.LbE().KN(String.valueOf(this.tU.KN)) && (com.bytedance.sdk.openadsdk.core.model.vv.QlQ(this.tU.tU) || this.tU.zJ)) {
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.tU;
            if (!ry.WI) {
                ry.Ry(true);
            }
            if (i10 <= vv) {
                LbE(vv - i10);
                this.tU.xD.QlQ(false);
                return;
            }
            Ry();
        } else if (i10 >= vv) {
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = this.tU;
            if (!ry2.WI) {
                ry2.Ry(true);
            }
            Ry();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void Ry(String str, JSONObject jSONObject) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void LbE() {
        vv();
        this.tU.tU.pz();
        this.tU.tU.Ry(true);
        if (com.bytedance.sdk.openadsdk.core.model.vv.QlQ(this.tU.tU)) {
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.tU;
            com.bytedance.sdk.openadsdk.core.model.vv vvVar = ry.tU;
            com.bytedance.sdk.openadsdk.LbE.zJ.tU(vvVar, ry.QlQ, vvVar.rEZ());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void Ry(boolean z10) {
    }

    private void Ry(final String str) {
        qi.zJ(new jC("FullScreen_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTFullScreenVideoActivity.this.tU(1).executeFullVideoCallback(TTFullScreenVideoActivity.this.tU.Fyd, str);
                } catch (Throwable th2) {
                    AC.Ry("TTAD.FSVA", "fullscreen_interstitial_ad", "executeFullVideoCallback execute throw Exception : ", th2);
                }
            }
        }, 5);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void Ry(Intent intent) {
        super.Ry(intent);
        this.tU.Un = intent.getBooleanExtra("is_verity_playable", false);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void Ry(Bundle bundle) {
        if (!com.bytedance.sdk.openadsdk.multipro.tU.zJ()) {
            this.jOT = qv.Ry().LbE();
        }
        if (this.jOT != null || bundle == null) {
            return;
        }
        this.jOT = AC;
        AC = null;
    }

    public boolean Ry(long j10, boolean z10) {
        ISU isu = new ISU();
        isu.Ry(System.currentTimeMillis(), 1.0f);
        com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar = this.zJ;
        if (tUVar != null && (tUVar instanceof QM)) {
            this.tU.pIU.Ry(((QM) tUVar).iy(), isu);
        } else {
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.tU;
            ry.pIU.Ry(ry.NpP.KN(), isu);
        }
        c.b bVar = new c.b() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.5
            boolean Ry;

            @Override // y3.c.b
            public void Ry(long j11, int i10) {
                com.bytedance.sdk.openadsdk.utils.AC ac2;
                if (this.Ry) {
                    return;
                }
                this.Ry = true;
                TTFullScreenVideoActivity.this.LbE.removeMessages(300);
                TTFullScreenVideoActivity.this.kj();
                TTFullScreenVideoActivity.this.tU.pIU.Ry(j11, j11);
                TTFullScreenVideoActivity.this.tU.vv.set(true);
                if (TTFullScreenVideoActivity.this.tU.tU.ACI() == 36) {
                    com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = TTFullScreenVideoActivity.this.tU;
                    if (ry2.zJ) {
                        ry2.qv.zJ().LbE();
                        yN.tU();
                    }
                }
                if (TTFullScreenVideoActivity.this.tU.tU.ai()) {
                    TTFullScreenVideoActivity.this.tU.tU.MSB(1);
                    TTFullScreenVideoActivity.this.tU.NpP.FtF();
                }
                if (TTFullScreenVideoActivity.this.tU.tU.ACI() == 21 && !TTFullScreenVideoActivity.this.tU.tU.QlQ()) {
                    TTFullScreenVideoActivity.this.tU.tU.tU(true);
                    TTFullScreenVideoActivity.this.tU.NpP.FtF();
                }
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry3 = TTFullScreenVideoActivity.this.tU;
                if (ry3.zJ) {
                    if (ry3.tU.Pcd()) {
                        TTFullScreenVideoActivity.this.tU.xD.zJ();
                        return;
                    }
                    TTFullScreenVideoActivity.this.Ry(false, 5);
                    if (com.bytedance.sdk.openadsdk.core.model.FtF.tU(TTFullScreenVideoActivity.this.tU.tU) && (ac2 = TTFullScreenVideoActivity.this.tU.jM) != null) {
                        ac2.Ry(0L);
                    }
                    if (com.bytedance.sdk.openadsdk.core.model.vv.QlQ(TTFullScreenVideoActivity.this.tU.tU)) {
                        return;
                    }
                    TTFullScreenVideoActivity.this.tU.pIU.Ry("skip", true);
                } else if (ry3.tU.Pcd()) {
                    TTFullScreenVideoActivity.this.tU.xD.zJ();
                } else {
                    if (!com.bytedance.sdk.openadsdk.core.model.vv.QlQ(TTFullScreenVideoActivity.this.tU.tU)) {
                        TTFullScreenVideoActivity.this.tU.pIU.Ry("skip", true);
                    }
                    TTFullScreenVideoActivity.this.finish();
                }
            }

            @Override // y3.c.b
            public void tU(long j11, int i10) {
                TTFullScreenVideoActivity.this.LbE.removeMessages(300);
                if (TTFullScreenVideoActivity.this.tU.pIU.tU()) {
                    TTFullScreenVideoActivity.this.yN();
                    return;
                }
                TTFullScreenVideoActivity.this.tU.pIU.yN();
                AC.Ry("TTAD.FSVA", "fullscreen_interstitial_ad", "onError、、、、、、、、");
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                if (tTFullScreenVideoActivity.tU.zJ) {
                    tTFullScreenVideoActivity.Ry(false, true, 3);
                    com.bytedance.sdk.openadsdk.component.reward.Ry.FtF ftF = TTFullScreenVideoActivity.this.tU.pIU;
                    ftF.Ry(!ftF.VgX(), 2);
                    return;
                }
                tTFullScreenVideoActivity.finish();
            }

            @Override // y3.c.b
            public void Ry() {
                TTFullScreenVideoActivity.this.LbE.removeMessages(300);
                TTFullScreenVideoActivity.this.kj();
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                if (tTFullScreenVideoActivity.tU.zJ) {
                    tTFullScreenVideoActivity.Ry(false, true, 6);
                } else {
                    tTFullScreenVideoActivity.finish();
                }
                com.bytedance.sdk.openadsdk.component.reward.Ry.FtF ftF = TTFullScreenVideoActivity.this.tU.pIU;
                ftF.Ry(!ftF.VgX(), 1 ^ TTFullScreenVideoActivity.this.tU.pIU.VgX());
                TTFullScreenVideoActivity.this.tU.pIU.yN();
            }

            @Override // y3.c.b
            public void Ry(long j11, long j12) {
                com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry2 = TTFullScreenVideoActivity.this.tU;
                if (!ry2.nvZ && ry2.pIU.tU()) {
                    TTFullScreenVideoActivity.this.tU.pIU.kj();
                }
                if (TTFullScreenVideoActivity.this.tU.BOt.get()) {
                    return;
                }
                TTFullScreenVideoActivity.this.LbE.removeMessages(300);
                if (j11 != TTFullScreenVideoActivity.this.tU.pIU.jC()) {
                    TTFullScreenVideoActivity.this.kj();
                }
                TTFullScreenVideoActivity.this.tU.pIU.Ry(j11, j12);
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                long j13 = j11 / 1000;
                tTFullScreenVideoActivity.KN = (int) (tTFullScreenVideoActivity.tU.pIU.bi() - j13);
                int i10 = (int) j13;
                if ((TTFullScreenVideoActivity.this.tU.f10828ri.get() || TTFullScreenVideoActivity.this.tU.jOT.get()) && TTFullScreenVideoActivity.this.tU.pIU.tU()) {
                    TTFullScreenVideoActivity.this.tU.pIU.kj();
                }
                TTFullScreenVideoActivity.this.zJ(i10);
                TTFullScreenVideoActivity tTFullScreenVideoActivity2 = TTFullScreenVideoActivity.this;
                int i11 = tTFullScreenVideoActivity2.KN;
                if (i11 >= 0) {
                    tTFullScreenVideoActivity2.tU.xD.Ry(String.valueOf(i11), null);
                }
            }
        };
        this.tU.pIU.Ry(bVar);
        com.bytedance.sdk.openadsdk.core.model.FtF ftF = this.tU.NpP.f10836kj;
        if (ftF != null) {
            ftF.Ry(bVar);
        }
        return this.tU.pIU.Ry(j10, z10, null, this.zJ);
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.LbE.tU
    public void fzd() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void Ry() {
        if (!com.bytedance.sdk.openadsdk.core.model.vv.QlQ(this.tU.tU)) {
            com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry = this.tU;
            if (!ry.zJ) {
                ry.xD.Ry(null, "X");
                this.tU.xD.QlQ(true);
            }
        }
        this.tU.xD.Ry(null, TTAdDislikeToast.getSkipText());
        this.tU.xD.QlQ(true);
    }

    private boolean Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        return vvVar == null || vvVar.Kk() == 100.0f;
    }
}

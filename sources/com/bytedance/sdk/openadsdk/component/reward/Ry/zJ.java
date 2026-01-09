package com.bytedance.sdk.openadsdk.component.reward.Ry;

import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.kj;
import com.bytedance.sdk.openadsdk.core.model.pIU;
/* loaded from: classes.dex */
public class zJ {
    private final Ry Ry;
    private com.bytedance.sdk.openadsdk.common.kj tU;
    private TTAdDislikeToast zJ;

    public zJ(Ry ry) {
        this.Ry = ry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zJ() {
        this.zJ.show(TTAdDislikeToast.getDislikeSendTip());
    }

    public void Ry(com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar) {
        if (this.Ry.f10823cm.isFinishing()) {
            return;
        }
        if (this.Ry.AC.get()) {
            this.zJ.show(TTAdDislikeToast.getDislikeTip());
            return;
        }
        if (this.tU == null) {
            try {
                tU(tUVar);
            } catch (Throwable th2) {
                ApmHelper.reportCustomError("initDislike error", "RewardFullDislikeManager", th2);
            }
        }
        com.bytedance.sdk.openadsdk.common.kj kjVar = this.tU;
        if (kjVar != null) {
            kjVar.Ry();
        }
    }

    public void tU() {
        TTAdDislikeToast tTAdDislikeToast = this.zJ;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.onDestroy();
        }
    }

    private void tU(final com.bytedance.sdk.openadsdk.component.reward.tU.tU tUVar) {
        if (this.tU == null) {
            Ry ry = this.Ry;
            com.bytedance.sdk.openadsdk.common.kj kjVar = new com.bytedance.sdk.openadsdk.common.kj(ry.f10823cm, ry.tU);
            this.tU = kjVar;
            kjVar.setCallback(new kj.Ry() { // from class: com.bytedance.sdk.openadsdk.component.reward.Ry.zJ.1
                @Override // com.bytedance.sdk.openadsdk.common.kj.Ry
                public void Ry(View view) {
                    zJ.this.Ry.jOT.set(true);
                    String str = "landing_page";
                    if (!com.bytedance.sdk.openadsdk.core.model.FtF.tU(zJ.this.Ry.tU) && !com.bytedance.sdk.openadsdk.core.model.FtF.LbE(zJ.this.Ry.tU) && !com.bytedance.sdk.openadsdk.core.model.FtF.QlQ(zJ.this.Ry.tU)) {
                        if (!zJ.this.Ry.BOt.get()) {
                            str = "video_player";
                        } else if (pIU.tU(zJ.this.Ry.tU)) {
                            str = "playable";
                        } else if (!zJ.this.Ry.tU.NpP()) {
                            str = "endcard";
                        }
                    }
                    zJ.this.tU.setDislikeSource(str);
                    if (zJ.this.Ry.pIU.QlQ) {
                        if (zJ.this.Ry.utO != null) {
                            zJ.this.Ry.utO.Ry(8, false);
                            return;
                        }
                        return;
                    }
                    tUVar.pjf();
                    if (zJ.this.Ry.pIU.tU()) {
                        zJ.this.Ry.pIU.kj();
                    }
                    com.bytedance.sdk.openadsdk.pIU.Ry.zJ.Ry(zJ.this.Ry.tU, 8);
                }

                @Override // com.bytedance.sdk.openadsdk.common.kj.Ry
                public void tU(View view) {
                    zJ.this.Ry.jOT.set(false);
                    if (zJ.this.Ry.pIU.QlQ) {
                        if (zJ.this.Ry.utO != null) {
                            zJ.this.Ry.utO.Ry(0, true);
                            return;
                        }
                        return;
                    }
                    zJ.this.Ry.pIU.Ry(tUVar);
                    if (zJ.this.Ry.pIU.LbE()) {
                        zJ.this.Ry.pIU.fzd();
                    }
                    com.bytedance.sdk.openadsdk.pIU.Ry.zJ.Ry(zJ.this.Ry.tU, 4);
                }

                @Override // com.bytedance.sdk.openadsdk.common.kj.Ry
                public void Ry(FilterWord filterWord) {
                    if (zJ.this.Ry.AC.get() || filterWord == null || filterWord.hasSecondOptions()) {
                        return;
                    }
                    zJ.this.Ry.AC.set(true);
                    zJ.this.zJ();
                }
            });
            ((FrameLayout) this.Ry.f10823cm.findViewById(16908290)).addView(this.tU);
        }
        if (this.zJ == null) {
            this.zJ = new TTAdDislikeToast(this.Ry.f10823cm);
            ((FrameLayout) this.Ry.f10823cm.findViewById(16908290)).addView(this.zJ);
        }
    }

    public void Ry() {
        TTAdDislikeToast tTAdDislikeToast = this.zJ;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.hide();
        }
    }
}

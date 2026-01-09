package com.bytedance.sdk.openadsdk.component.reward.tU;

import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.component.reward.tU.tU;
import com.bytedance.sdk.openadsdk.core.model.vv;
/* loaded from: classes.dex */
public class QM extends tU {

    /* renamed from: kj  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.component.reward.view.Ry f10833kj;

    public QM(com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry) {
        super(ry);
    }

    private boolean gM() {
        return vv.QlQ(this.tU);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public void ISU() {
        boolean z10;
        this.KN.zJ(8);
        this.KN.tU(8);
        if (this.tU.qv() == 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.jC.Ry(false);
            this.jC.zJ(false);
            this.jC.LbE(false);
            this.KN.QlQ(8);
            return;
        }
        this.jC.Ry(this.tU.GzA());
        this.jC.zJ(gM());
        this.jC.LbE(gM());
        if (gM()) {
            this.KN.QlQ(8);
            return;
        }
        this.jC.KN();
        this.KN.QlQ(0);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public boolean KN() {
        return gM();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public tU.Ry LbE() {
        return new tU.Ry() { // from class: com.bytedance.sdk.openadsdk.component.reward.tU.QM.1
            @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU.Ry
            public void Ry(boolean z10) {
                if (QM.this.f10833kj != null) {
                    QM.this.f10833kj.setIsMute(z10);
                }
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public boolean QlQ() {
        return gM();
    }

    public FrameLayout iy() {
        com.bytedance.sdk.openadsdk.component.reward.view.Ry ry = this.f10833kj;
        if (ry != null) {
            return ry.getVideoContainer();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.tU.tU
    public void Ry(FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.component.reward.view.Ry ry = new com.bytedance.sdk.openadsdk.component.reward.view.Ry(this.Ry.f10823cm, this.jOT);
        this.f10833kj = ry;
        ry.setDownloadListener(this.AC);
        com.bytedance.sdk.openadsdk.component.reward.view.Ry ry2 = this.f10833kj;
        vv vvVar = this.tU;
        com.bytedance.sdk.openadsdk.component.reward.Ry.Ry ry3 = this.Ry;
        ry2.Ry(vvVar, ry3.pNK, ry3.FBi, this.zJ, this.LbE);
        frameLayout.addView(this.f10833kj.getInteractionStyleRootView());
    }

    public static boolean Ry(vv vvVar) {
        return (vvVar.LqB() || vvVar.Kk() == 100.0f) ? false : true;
    }
}

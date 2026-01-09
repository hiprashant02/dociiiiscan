package com.bytedance.sdk.openadsdk.component.reward.Ry;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class fzd {
    private boolean KN;
    private final Ry LbE;
    private boolean QlQ = false;
    com.bytedance.sdk.openadsdk.component.reward.top.zJ Ry;
    com.bytedance.sdk.component.adexpress.dynamic.LbE tU;
    private final Activity zJ;

    public fzd(Ry ry) {
        this.zJ = ry.f10823cm;
        this.LbE = ry;
    }

    public void KN() {
        com.bytedance.sdk.openadsdk.component.reward.top.zJ zJVar;
        if (!this.KN && (zJVar = this.Ry) != null) {
            zJVar.setSkipInvisiable();
        }
    }

    public void LbE(boolean z10) {
        com.bytedance.sdk.openadsdk.component.reward.top.zJ zJVar;
        if (this.KN || (zJVar = this.Ry) == null) {
            return;
        }
        zJVar.setShowSkip(z10);
    }

    public void QlQ(boolean z10) {
        com.bytedance.sdk.openadsdk.component.reward.top.zJ zJVar;
        if (this.KN || (zJVar = this.Ry) == null) {
            return;
        }
        zJVar.setSkipEnable(z10);
    }

    public void Ry() {
        if (this.QlQ) {
            return;
        }
        this.QlQ = true;
        Ry ry = this.LbE;
        com.bytedance.sdk.openadsdk.component.reward.top.zJ zJVar = ry.akK;
        if (zJVar != null) {
            this.Ry = zJVar;
            this.KN = true;
        } else {
            this.Ry = (com.bytedance.sdk.openadsdk.component.reward.top.zJ) ry.MC.findViewById(com.bytedance.sdk.openadsdk.utils.fzd.eB);
        }
        com.bytedance.sdk.openadsdk.component.reward.top.zJ zJVar2 = this.Ry;
        if (zJVar2 != null) {
            zJVar2.Ry(this.LbE.tU);
            if (this.LbE.tU.OT()) {
                Ry(false);
            } else {
                Ry(this.LbE.tU.GzA());
            }
        }
    }

    public void tU(boolean z10) {
        com.bytedance.sdk.openadsdk.component.reward.top.zJ zJVar = this.Ry;
        if (zJVar != null) {
            zJVar.setSoundMute(z10);
        }
        com.bytedance.sdk.component.adexpress.dynamic.LbE lbE = this.tU;
        if (lbE != null) {
            lbE.setSoundMute(z10);
        }
    }

    public void zJ(boolean z10) {
        com.bytedance.sdk.openadsdk.component.reward.top.zJ zJVar;
        if (this.KN || (zJVar = this.Ry) == null) {
            return;
        }
        zJVar.setShowSound(z10);
    }

    public void LbE() {
        com.bytedance.sdk.openadsdk.component.reward.top.zJ zJVar = this.Ry;
        if (zJVar != null) {
            zJVar.clickSkip();
        }
    }

    public void QlQ() {
        com.bytedance.sdk.openadsdk.component.reward.top.zJ zJVar = this.Ry;
        if (zJVar != null) {
            zJVar.clickSound();
        }
    }

    public void zJ() {
        com.bytedance.sdk.openadsdk.component.reward.top.zJ zJVar;
        if (this.KN || (zJVar = this.Ry) == null) {
            return;
        }
        zJVar.showSkipButton();
    }

    public void tU() {
        com.bytedance.sdk.openadsdk.component.reward.top.zJ zJVar;
        if (this.KN || (zJVar = this.Ry) == null) {
            return;
        }
        zJVar.showCountDownText();
    }

    public void Ry(boolean z10) {
        com.bytedance.sdk.openadsdk.component.reward.top.zJ zJVar;
        if (this.KN || (zJVar = this.Ry) == null) {
            return;
        }
        zJVar.setShowDislike(z10);
    }

    public void Ry(String str, CharSequence charSequence) {
        com.bytedance.sdk.openadsdk.component.reward.top.zJ zJVar;
        if (this.KN || (zJVar = this.Ry) == null) {
            return;
        }
        zJVar.setTime(String.valueOf(str), charSequence);
    }

    public void Ry(CharSequence charSequence) {
        com.bytedance.sdk.openadsdk.component.reward.top.zJ zJVar;
        if (this.KN || (zJVar = this.Ry) == null) {
            return;
        }
        zJVar.setSkipText(charSequence);
    }

    public void Ry(com.bytedance.sdk.openadsdk.component.reward.top.tU tUVar) {
        com.bytedance.sdk.openadsdk.component.reward.top.zJ zJVar = this.Ry;
        if (zJVar != null) {
            zJVar.setListener(tUVar);
        }
    }

    public void Ry(com.bytedance.sdk.component.adexpress.dynamic.LbE lbE) {
        this.tU = lbE;
    }

    public void Ry(int i10) {
        View findViewById;
        com.bytedance.sdk.openadsdk.component.reward.top.zJ zJVar = this.Ry;
        if (zJVar == null || zJVar.getITopLayout() == null || i10 == 0 || (findViewById = this.Ry.getITopLayout().findViewById(520093713)) == null || !(findViewById.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || findViewById.getWidth() <= 0 || findViewById.getVisibility() != 0) {
            return;
        }
        int[] iArr = new int[2];
        findViewById.getLocationOnScreen(iArr);
        int width = i10 - (iArr[0] + findViewById.getWidth());
        if (width < uV.zJ(this.zJ, 16.0f)) {
            ((ViewGroup.MarginLayoutParams) findViewById.getLayoutParams()).rightMargin += uV.zJ(this.zJ, 16.0f) - width;
            findViewById.requestLayout();
        }
    }
}

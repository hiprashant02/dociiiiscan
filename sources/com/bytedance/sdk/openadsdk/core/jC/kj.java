package com.bytedance.sdk.openadsdk.core.jC;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.utils.uV;
import y3.b;
import y3.c;
/* loaded from: classes.dex */
public class kj extends com.bytedance.sdk.openadsdk.core.yN.tU.KN implements View.OnClickListener {
    private boolean pjf;

    public kj(Context context, com.bytedance.sdk.openadsdk.core.model.vv vvVar, String str, com.bytedance.sdk.openadsdk.LbE.ISU isu) {
        super(context, vvVar, false, str, false, false, isu);
        this.pjf = false;
        setOnClickListener(this);
        setNeedNativeVideoPlayBtnVisible(false);
    }

    private void ACI() {
        ISU();
        RelativeLayout relativeLayout = this.ISU;
        if (relativeLayout != null) {
            if (relativeLayout.getVisibility() == 0) {
                return;
            }
            com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry(this.Ry.Jl().c(), this.Ry.Jl().L(), this.Ry.Jl().G(), this.jC, this.Ry);
        }
        FtF();
    }

    private void FtF() {
        uV.Ry((View) this.ISU, 0);
        uV.Ry((View) this.jC, 0);
        uV.Ry((View) this.BOt, 8);
    }

    public void LbE() {
        ImageView imageView = this.BOt;
        if (imageView != null) {
            uV.Ry((View) imageView, 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void QlQ() {
        ISU();
        uV.Ry((View) this.ISU, 0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ImageView imageView = this.QM;
        if (imageView != null && imageView.getVisibility() == 0) {
            uV.QlQ(this.ISU);
        }
        zJ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.KN, android.view.View
    public void onWindowFocusChanged(boolean z10) {
        ImageView imageView = this.QM;
        if (imageView != null && imageView.getVisibility() == 0) {
            ACI();
        } else {
            super.onWindowFocusChanged(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.KN, android.view.View
    public void onWindowVisibilityChanged(int i10) {
        ImageView imageView = this.QM;
        if (imageView != null && imageView.getVisibility() == 0) {
            ACI();
        } else {
            super.onWindowVisibilityChanged(i10);
        }
    }

    public void setCanInterruptVideoPlay(boolean z10) {
        this.pjf = z10;
    }

    public void setShouldCheckNetChange(boolean z10) {
        c cVar = this.tU;
        if (cVar != null) {
            cVar.QlQ(z10);
        }
    }

    public void setShowAdInteractionView(boolean z10) {
        b yN;
        c cVar = this.tU;
        if (cVar != null && (yN = cVar.yN()) != null) {
            yN.Ry(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.KN
    public void tU() {
        if (!this.QlQ || !pIU.tU(this.AC)) {
            this.LbE = false;
        }
        super.tU();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.KN
    public void zJ() {
        if (this.pjf) {
            super.zJ();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.KN
    protected void Ry(boolean z10) {
    }
}

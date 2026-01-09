package com.bytedance.sdk.openadsdk.pIU.tU;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.pIU.tU.QlQ;
/* loaded from: classes.dex */
public class jC extends tU {
    private int LbE;

    public jC(Integer num, View view, vv vvVar, QlQ.Ry ry) {
        super(num, view, vvVar, 2000, ry);
        this.LbE = 0;
    }

    @Override // com.bytedance.sdk.openadsdk.pIU.tU.tU
    public boolean AC() {
        boolean z10;
        int i10 = this.LbE;
        if (i10 != 2 && i10 != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            this.zJ.set(false);
        }
        if (!z10 || super.AC()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.pIU.tU.tU
    public int KN() {
        return 200;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.pIU.tU.tU
    public void LbE() {
        super.LbE();
    }

    @Override // com.bytedance.sdk.openadsdk.pIU.tU.tU
    public void Ry() {
        if (this.LbE != 1) {
            return;
        }
        super.Ry();
    }

    @Override // com.bytedance.sdk.openadsdk.pIU.tU.tU
    protected void tU(int i10) {
        if (QM()) {
            return;
        }
        if (i10 == 6 || i10 == 5) {
            this.LbE = 0;
            jC();
        }
        if (i10 == 3 || i10 == 2) {
            this.LbE = 2;
            jC();
        }
        if (this.LbE != 1 && i10 == 0) {
            this.LbE = 1;
            Ry();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.pIU.tU.tU
    protected boolean zJ() {
        if (KN.Ry(this.Ry.get(), this.tU.him()) && this.LbE == 1) {
            return true;
        }
        return false;
    }
}

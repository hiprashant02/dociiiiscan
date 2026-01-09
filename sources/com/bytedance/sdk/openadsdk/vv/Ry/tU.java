package com.bytedance.sdk.openadsdk.vv.Ry;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AC.QlQ;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class tU extends Ry {
    private String KN;
    private final FrameLayout LbE;
    private FrameLayout QlQ;
    private volatile boolean tU;
    private QlQ zJ;

    public tU(Context context, vv vvVar, int i10, boolean z10, FrameLayout frameLayout, String str) {
        super(context, vvVar, i10, z10, frameLayout);
        this.LbE = frameLayout;
        this.KN = str;
        tU(false);
        int zJ = uV.zJ(context);
        int LbE = uV.LbE(context);
        if (i10 == 1) {
            if (zJ <= LbE) {
                this.Ry.layout(0, 0, zJ, LbE);
                return;
            }
        } else if (i10 == 2) {
            if (zJ > LbE) {
                this.Ry.layout(0, 0, zJ, LbE);
                return;
            }
        } else {
            return;
        }
        this.Ry.layout(0, 0, LbE, zJ);
    }

    public void ISU() {
        super.Ry(true, new QlQ() { // from class: com.bytedance.sdk.openadsdk.vv.Ry.tU.1
            @Override // com.bytedance.sdk.openadsdk.AC.QlQ
            public void Ry() {
                if (tU.this.zJ == null) {
                    tU.this.tU = true;
                } else {
                    tU.this.zJ.Ry();
                }
            }
        });
    }

    public String jC() {
        return this.KN;
    }

    public void Ry(FrameLayout frameLayout, QlQ qlQ) {
        this.QlQ = frameLayout;
        frameLayout.addView(this.LbE);
        this.zJ = qlQ;
        if (this.tU) {
            this.zJ.Ry();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.vv.Ry.Ry
    public void Ry() {
        this.QlQ.setVisibility(0);
        super.Ry();
    }
}

package com.bytedance.sdk.component.adexpress.dynamic.zJ.Ry;

import android.view.MotionEvent;
import android.view.View;
/* loaded from: classes.dex */
public class jC implements View.OnTouchListener {
    private float ISU;
    private float KN;
    private float LbE;
    private float QlQ;
    private final com.bytedance.sdk.component.adexpress.dynamic.zJ.jC Ry;
    private final boolean tU;
    private final int zJ = 10;

    public jC(com.bytedance.sdk.component.adexpress.dynamic.zJ.jC jCVar, boolean z10) {
        this.Ry = jCVar;
        this.tU = z10;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.zJ.jC jCVar;
        com.bytedance.sdk.component.adexpress.dynamic.zJ.jC jCVar2;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                this.KN = motionEvent.getX();
                this.ISU = motionEvent.getY();
                new StringBuilder(", mEndY: ").append(this.ISU);
                if (!this.tU && (jCVar2 = this.Ry) != null) {
                    jCVar2.Ry();
                } else {
                    float f10 = this.KN - this.LbE;
                    float f11 = this.ISU - this.QlQ;
                    if (com.bytedance.sdk.component.adexpress.LbE.jC.tU(com.bytedance.sdk.component.adexpress.LbE.Ry(), Math.abs((float) Math.sqrt((f10 * f10) + (f11 * f11)))) > 10.0f && (jCVar = this.Ry) != null) {
                        jCVar.Ry();
                    }
                }
            }
        } else {
            this.LbE = motionEvent.getX();
            this.QlQ = motionEvent.getY();
            new StringBuilder(", mStartY: ").append(this.QlQ);
        }
        return true;
    }
}

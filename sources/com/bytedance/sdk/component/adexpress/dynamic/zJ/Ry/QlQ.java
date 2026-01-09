package com.bytedance.sdk.component.adexpress.dynamic.zJ.Ry;

import android.view.MotionEvent;
import android.view.View;
/* loaded from: classes.dex */
public class QlQ implements View.OnTouchListener {
    private com.bytedance.sdk.component.adexpress.dynamic.zJ.jC LbE;
    private int QlQ;
    private float Ry;
    private float tU;
    private boolean zJ;

    public QlQ(com.bytedance.sdk.component.adexpress.dynamic.zJ.jC jCVar, int i10) {
        this.LbE = jCVar;
        this.QlQ = i10;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.zJ.jC jCVar;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float y10 = motionEvent.getY();
                    this.tU = y10;
                    if (Math.abs(y10 - this.Ry) > 10.0f) {
                        this.zJ = true;
                    }
                }
            } else if (!this.zJ) {
                return false;
            } else {
                int tU = com.bytedance.sdk.component.adexpress.LbE.jC.tU(com.bytedance.sdk.component.adexpress.LbE.Ry(), Math.abs(this.tU - this.Ry));
                if (this.tU - this.Ry < 0.0f && tU > this.QlQ && (jCVar = this.LbE) != null) {
                    jCVar.Ry();
                    this.Ry = 0.0f;
                    this.tU = 0.0f;
                    this.zJ = false;
                }
            }
        } else {
            this.Ry = motionEvent.getY();
        }
        return true;
    }
}

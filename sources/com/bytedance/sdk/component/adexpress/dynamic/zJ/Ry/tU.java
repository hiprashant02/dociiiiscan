package com.bytedance.sdk.component.adexpress.dynamic.zJ.Ry;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.zJ.QM;
/* loaded from: classes.dex */
public class tU implements View.OnTouchListener {
    private com.bytedance.sdk.component.adexpress.dynamic.zJ.jC KN;
    private boolean LbE;
    private QM QlQ;
    private float Ry;
    private float tU;
    private long zJ;

    public tU(QM qm2, com.bytedance.sdk.component.adexpress.dynamic.zJ.jC jCVar) {
        this.QlQ = qm2;
        this.KN = jCVar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float x10 = motionEvent.getX();
                    float y10 = motionEvent.getY();
                    if (Math.abs(x10 - this.Ry) >= com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), 10.0f) || Math.abs(y10 - this.tU) >= com.bytedance.sdk.component.adexpress.LbE.jC.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), 10.0f)) {
                        this.LbE = true;
                        this.QlQ.KN();
                    }
                }
            } else if (this.LbE) {
                return false;
            } else {
                if (System.currentTimeMillis() - this.zJ >= 1500) {
                    com.bytedance.sdk.component.adexpress.dynamic.zJ.jC jCVar = this.KN;
                    if (jCVar != null) {
                        jCVar.Ry();
                    }
                }
                this.QlQ.KN();
            }
        } else {
            this.zJ = System.currentTimeMillis();
            this.Ry = motionEvent.getX();
            this.tU = motionEvent.getY();
            this.QlQ.QlQ();
        }
        return true;
    }
}

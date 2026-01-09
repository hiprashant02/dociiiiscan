package com.bytedance.sdk.component.adexpress.dynamic.zJ.Ry;

import android.view.MotionEvent;
import android.view.View;
/* loaded from: classes.dex */
public class KN implements View.OnTouchListener {
    private static int zJ = 10;
    private boolean LbE;
    private com.bytedance.sdk.component.adexpress.dynamic.zJ.jC QlQ;
    private float Ry;
    private float tU;

    public KN(com.bytedance.sdk.component.adexpress.dynamic.zJ.jC jCVar) {
        this.QlQ = jCVar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        this.LbE = false;
                    }
                } else {
                    float x10 = motionEvent.getX();
                    float y10 = motionEvent.getY();
                    if (Math.abs(x10 - this.Ry) >= zJ || Math.abs(y10 - this.tU) >= zJ) {
                        this.LbE = true;
                    }
                }
            } else if (this.LbE) {
                this.LbE = false;
                return false;
            } else {
                float x11 = motionEvent.getX();
                float y11 = motionEvent.getY();
                if (Math.abs(x11 - this.Ry) < zJ && Math.abs(y11 - this.tU) < zJ) {
                    com.bytedance.sdk.component.adexpress.dynamic.zJ.jC jCVar = this.QlQ;
                    if (jCVar != null) {
                        jCVar.Ry();
                    }
                } else {
                    this.LbE = false;
                }
            }
        } else {
            this.Ry = motionEvent.getX();
            this.tU = motionEvent.getY();
        }
        return true;
    }
}

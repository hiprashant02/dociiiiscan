package com.bytedance.sdk.component.adexpress.dynamic.zJ.Ry;

import android.view.MotionEvent;
import android.view.View;
/* loaded from: classes.dex */
public class LbE implements View.OnTouchListener {
    private int BOt;
    private float ISU;
    private float KN;
    private float LbE;
    private com.bytedance.sdk.component.adexpress.dynamic.zJ.jC QM;
    private boolean QlQ = true;
    private float Ry;
    private boolean jC;
    private boolean jOT;
    private float tU;
    private float zJ;

    public LbE(com.bytedance.sdk.component.adexpress.dynamic.zJ.jC jCVar, int i10, boolean z10) {
        this.QM = jCVar;
        this.BOt = i10;
        this.jOT = z10;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.zJ.jC jCVar;
        com.bytedance.sdk.component.adexpress.dynamic.zJ.jC jCVar2;
        com.bytedance.sdk.component.adexpress.dynamic.zJ.jC jCVar3;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float y10 = motionEvent.getY();
                    this.ISU = y10;
                    if (Math.abs(y10 - this.KN) > 10.0f) {
                        this.jC = true;
                    }
                    this.LbE = motionEvent.getX();
                    this.zJ = motionEvent.getY();
                    if (Math.abs(this.LbE - this.Ry) > 8.0f || Math.abs(this.zJ - this.tU) > 8.0f) {
                        this.QlQ = false;
                    }
                }
            } else if (!this.jC && !this.QlQ) {
                return false;
            } else {
                if (!this.jOT && (jCVar3 = this.QM) != null) {
                    jCVar3.Ry();
                } else {
                    int tU = com.bytedance.sdk.component.adexpress.LbE.jC.tU(com.bytedance.sdk.component.adexpress.LbE.Ry(), Math.abs(this.ISU - this.KN));
                    if (this.ISU - this.KN < 0.0f && tU > this.BOt && (jCVar2 = this.QM) != null) {
                        jCVar2.Ry();
                    } else if (this.QlQ && (jCVar = this.QM) != null) {
                        jCVar.Ry();
                    }
                }
            }
        } else {
            this.Ry = motionEvent.getX();
            this.tU = motionEvent.getY();
            this.KN = motionEvent.getY();
            this.QlQ = true;
        }
        return true;
    }
}

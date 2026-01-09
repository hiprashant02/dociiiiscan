package com.bytedance.sdk.component.adexpress.dynamic.zJ.Ry;

import android.view.MotionEvent;
import android.view.View;
/* loaded from: classes.dex */
public class zJ implements View.OnTouchListener {
    private int ISU;
    private com.bytedance.sdk.component.adexpress.dynamic.zJ.jC KN;
    private float LbE;
    private boolean QM;
    private boolean QlQ;
    private float Ry;
    private boolean jC;
    private float tU;
    private float zJ;

    public zJ(com.bytedance.sdk.component.adexpress.dynamic.zJ.jC jCVar) {
        this(jCVar, 5);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.zJ.jC jCVar;
        com.bytedance.sdk.component.adexpress.dynamic.zJ.jC jCVar2;
        com.bytedance.sdk.component.adexpress.dynamic.zJ.jC jCVar3;
        if (this.QM) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    this.LbE = motionEvent.getX();
                    this.zJ = motionEvent.getY();
                    if (Math.abs(this.LbE - this.Ry) > 10.0f) {
                        this.QlQ = true;
                    }
                    if (Math.abs(this.LbE - this.Ry) > 8.0f || Math.abs(this.zJ - this.tU) > 8.0f) {
                        this.jC = false;
                    }
                    int tU = com.bytedance.sdk.component.adexpress.LbE.jC.tU(com.bytedance.sdk.component.adexpress.LbE.Ry(), Math.abs(this.LbE - this.Ry));
                    if (this.LbE > this.Ry && tU > this.ISU && (jCVar3 = this.KN) != null) {
                        jCVar3.Ry();
                        this.QM = true;
                    }
                }
            } else if (!this.QlQ && !this.jC) {
                return false;
            } else {
                float x10 = motionEvent.getX();
                float y10 = motionEvent.getY();
                int tU2 = com.bytedance.sdk.component.adexpress.LbE.jC.tU(com.bytedance.sdk.component.adexpress.LbE.Ry(), Math.abs(this.LbE - this.Ry));
                if (this.LbE > this.Ry && tU2 > this.ISU && (jCVar2 = this.KN) != null) {
                    jCVar2.Ry();
                    this.QM = true;
                }
                float abs = Math.abs(x10 - this.Ry);
                float abs2 = Math.abs(y10 - this.tU);
                if ((abs < 8.0f || abs2 < 8.0f) && (jCVar = this.KN) != null) {
                    jCVar.tU();
                    this.QM = true;
                }
            }
        } else {
            this.Ry = motionEvent.getX();
            this.tU = motionEvent.getY();
        }
        return true;
    }

    public zJ(com.bytedance.sdk.component.adexpress.dynamic.zJ.jC jCVar, int i10) {
        this.ISU = 5;
        this.jC = true;
        this.KN = jCVar;
        if (i10 > 0) {
            this.ISU = i10;
        }
    }
}

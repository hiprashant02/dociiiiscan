package com.bytedance.adsdk.ugeno.LbE.zJ;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.LbE.ISU;
/* loaded from: classes.dex */
public class LbE extends Ry {
    private float BOt;
    private float QM;
    private boolean jOT;

    public LbE(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.LbE.zJ.Ry
    public boolean Ry(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        return Ry(this.tU, (MotionEvent) objArr[0]);
    }

    public boolean Ry(com.bytedance.adsdk.ugeno.tU.zJ zJVar, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.QM = motionEvent.getRawX();
            this.BOt = motionEvent.getRawY();
        } else if (action != 1) {
            if (action == 2) {
                float rawX = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                if (Math.abs(rawX - this.QM) >= 15.0f || Math.abs(rawY - this.BOt) >= 15.0f) {
                    this.jOT = true;
                }
            } else if (action == 3) {
                this.jOT = false;
            }
        } else if (this.jOT) {
            this.jOT = false;
            this.QM = 0.0f;
            this.BOt = 0.0f;
            return false;
        } else {
            float rawX2 = motionEvent.getRawX();
            float rawY2 = motionEvent.getRawY();
            if (Math.abs(rawX2 - this.QM) < 15.0f && Math.abs(rawY2 - this.BOt) < 15.0f) {
                ISU isu = this.Ry;
                if (isu != null) {
                    isu.Ry(zJVar, this.KN, this.zJ.tU());
                    this.QM = 0.0f;
                    this.BOt = 0.0f;
                    return true;
                }
            } else {
                this.jOT = false;
            }
        }
        return true;
    }
}

package com.bytedance.adsdk.ugeno.core.tU;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.core.AC;
import com.bytedance.adsdk.ugeno.core.BOt;
/* loaded from: classes.dex */
public class tU {
    private Context LbE;
    private boolean QlQ;
    private float Ry;
    private float tU;
    private BOt zJ;

    public tU(Context context, BOt bOt) {
        this.LbE = context;
        this.zJ = bOt;
    }

    public boolean Ry(AC ac2, com.bytedance.adsdk.ugeno.tU.zJ zJVar, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        this.QlQ = false;
                    }
                } else {
                    float x10 = motionEvent.getX();
                    float y10 = motionEvent.getY();
                    if (Math.abs(x10 - this.Ry) >= 15.0f || Math.abs(y10 - this.tU) >= 15.0f) {
                        this.QlQ = true;
                    }
                }
            } else if (this.QlQ) {
                this.QlQ = false;
                return false;
            } else {
                float x11 = motionEvent.getX();
                float y11 = motionEvent.getY();
                if (Math.abs(x11 - this.Ry) < 15.0f && Math.abs(y11 - this.tU) < 15.0f) {
                    if (ac2 != null) {
                        ac2.Ry(this.zJ, zJVar, zJVar);
                        return true;
                    }
                } else {
                    this.QlQ = false;
                }
            }
        } else {
            this.Ry = motionEvent.getX();
            this.tU = motionEvent.getY();
        }
        return true;
    }
}

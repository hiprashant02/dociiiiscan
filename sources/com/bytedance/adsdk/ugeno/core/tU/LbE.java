package com.bytedance.adsdk.ugeno.core.tU;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.ISU.jC;
import com.bytedance.adsdk.ugeno.core.AC;
import com.bytedance.adsdk.ugeno.core.BOt;
/* loaded from: classes.dex */
public class LbE {
    private Context ISU;
    private String KN;
    private BOt LbE;
    private BOt QlQ;
    private boolean jC;
    private float Ry = Float.MIN_VALUE;
    private float tU = Float.MIN_VALUE;
    private int zJ = 0;

    public LbE(Context context, BOt bOt, boolean z10) {
        this.ISU = context;
        this.LbE = bOt;
        this.jC = z10;
        tU();
    }

    private void tU() {
        BOt bOt = this.LbE;
        if (bOt == null) {
            return;
        }
        this.zJ = bOt.zJ().optInt("slideThreshold");
        this.KN = this.LbE.zJ().optString("slideDirection");
    }

    public void Ry() {
        this.Ry = Float.MIN_VALUE;
        this.tU = Float.MIN_VALUE;
    }

    public boolean Ry(AC ac2, com.bytedance.adsdk.ugeno.tU.zJ zJVar, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3) {
                    if (this.Ry == Float.MIN_VALUE || this.tU == Float.MIN_VALUE) {
                        return false;
                    }
                }
            }
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            if (this.jC && Math.abs(x10 - this.Ry) <= 10.0f && Math.abs(y10 - this.tU) <= 10.0f && ac2 != null) {
                Ry();
                ac2.Ry(this.QlQ, zJVar, zJVar);
                return true;
            } else if (this.zJ == 0 && ac2 != null) {
                Ry();
                ac2.Ry(this.LbE, zJVar, zJVar);
                return true;
            } else {
                int tU = jC.tU(this.ISU, x10 - this.Ry);
                int tU2 = jC.tU(this.ISU, y10 - this.tU);
                if (TextUtils.equals(this.KN, "up")) {
                    tU = -tU2;
                } else if (TextUtils.equals(this.KN, "down")) {
                    tU = tU2;
                } else if (TextUtils.equals(this.KN, "left")) {
                    tU = -tU;
                } else if (!TextUtils.equals(this.KN, "right")) {
                    tU = (int) Math.abs(Math.sqrt(Math.pow(tU, 2.0d) + Math.pow(tU2, 2.0d)));
                }
                if (tU < this.zJ) {
                    Ry();
                    return false;
                } else if (ac2 != null) {
                    Ry();
                    ac2.Ry(this.LbE, zJVar, zJVar);
                    return true;
                } else {
                    Ry();
                }
            }
        } else {
            this.Ry = motionEvent.getX();
            this.tU = motionEvent.getY();
        }
        return true;
    }

    public LbE(Context context, BOt bOt, BOt bOt2, boolean z10) {
        this.ISU = context;
        this.LbE = bOt;
        this.QlQ = bOt2;
        this.jC = z10;
        tU();
    }
}

package com.bytedance.sdk.openadsdk.core.widget;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class ACI {
    private int ISU;
    private int KN;
    private float LbE;
    private float QlQ;
    private final Ry Ry;
    private boolean jOT;
    private final boolean tU = false;
    private boolean zJ = false;
    private boolean jC = true;
    private boolean QM = false;
    private final View.OnTouchListener BOt = new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.ACI.1
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (ACI.this.Ry.pIU()) {
                if (!ACI.this.zJ) {
                    return true;
                }
                return false;
            }
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 3) {
                        ACI.this.jOT = false;
                    }
                } else {
                    if (Math.abs(x10 - ACI.this.KN) > 20.0f || Math.abs(y10 - ACI.this.ISU) > 20.0f) {
                        ACI.this.jC = false;
                    }
                    ACI.this.jC = true;
                    ACI.this.QM = false;
                    ACI.this.LbE = 0.0f;
                    ACI.this.QlQ = 0.0f;
                    ACI.this.KN = 0;
                    if (ACI.this.Ry != null) {
                        ACI.this.Ry.Ry(view, ACI.this.jC);
                    }
                    ACI.this.jOT = false;
                }
            } else {
                ACI aci = ACI.this;
                aci.jOT = aci.Ry(motionEvent);
                ACI.this.LbE = x10;
                ACI.this.QlQ = y10;
                ACI.this.KN = (int) x10;
                ACI.this.ISU = (int) y10;
                ACI.this.jC = true;
                if (ACI.this.Ry != null && ACI.this.zJ) {
                    ACI.this.Ry.Ry(view, true);
                }
            }
            if (!ACI.this.zJ) {
                return true;
            }
            return false;
        }
    };

    /* loaded from: classes.dex */
    public interface Ry {
        void Ry(View view, boolean z10);

        boolean pIU();
    }

    public ACI(Ry ry) {
        this.Ry = ry;
    }

    public void Ry(View view) {
        if (view != null) {
            view.setOnTouchListener(this.BOt);
        }
    }

    public void Ry(boolean z10) {
        this.zJ = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Ry(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            int zJ = uV.zJ(com.bytedance.sdk.openadsdk.core.FtF.Ry().getApplicationContext());
            int LbE = uV.LbE(com.bytedance.sdk.openadsdk.core.FtF.Ry().getApplicationContext());
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            float f10 = zJ;
            if (rawX <= f10 * 0.01f || rawX >= f10 * 0.99f) {
                return true;
            }
            float f11 = LbE;
            return rawY <= 0.01f * f11 || rawY >= f11 * 0.99f;
        }
        return false;
    }
}

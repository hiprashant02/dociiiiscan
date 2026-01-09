package com.bytedance.sdk.component.adexpress.dynamic.zJ.Ry;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.SoftReference;
/* loaded from: classes.dex */
public class Ry implements View.OnTouchListener {
    private static int zJ = 10;
    private com.bytedance.sdk.component.adexpress.dynamic.zJ.jC LbE;
    private int QlQ;
    private float Ry;
    private float tU;
    private RectF KN = new RectF();
    private long ISU = 0;
    private final int jC = 200;
    private final int QM = 3;
    private SoftReference<ViewGroup> BOt = new SoftReference<>(null);

    public Ry(com.bytedance.sdk.component.adexpress.dynamic.zJ.jC jCVar, int i10, final ViewGroup viewGroup) {
        this.QlQ = zJ;
        this.LbE = jCVar;
        if (i10 > 0) {
            this.QlQ = i10;
        }
        if (viewGroup != null) {
            viewGroup.post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.zJ.Ry.Ry.1
                @Override // java.lang.Runnable
                public void run() {
                    Ry.this.BOt = new SoftReference(viewGroup);
                }
            });
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.zJ.jC jCVar;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                RectF rectF = this.KN;
                if (rectF != null && !rectF.contains(this.Ry, this.tU)) {
                    return false;
                }
                float rawX = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                float abs = Math.abs(rawX - this.Ry);
                float abs2 = Math.abs(rawY - this.tU);
                int i10 = this.QlQ;
                if (abs >= i10 && abs2 >= i10) {
                    com.bytedance.sdk.component.adexpress.dynamic.zJ.jC jCVar2 = this.LbE;
                    if (jCVar2 != null) {
                        jCVar2.Ry();
                    }
                } else if ((System.currentTimeMillis() - this.ISU < 200 || (abs < 3.0f && abs2 < 3.0f)) && (jCVar = this.LbE) != null) {
                    jCVar.Ry();
                }
            }
        } else {
            this.KN = Ry(this.BOt.get());
            this.Ry = motionEvent.getRawX();
            this.tU = motionEvent.getRawY();
            this.ISU = System.currentTimeMillis();
        }
        return true;
    }

    private RectF Ry(View view) {
        if (view == null) {
            return new RectF();
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        return new RectF(i10, iArr[1], i10 + view.getWidth(), iArr[1] + view.getHeight());
    }
}

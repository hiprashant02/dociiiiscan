package com.bytedance.adsdk.ugeno.core;

import android.animation.AnimatorSet;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
/* loaded from: classes.dex */
public class ISU {
    private String ISU;
    private int KN;
    private View LbE;
    private int QlQ;
    Paint Ry;
    private Ry tU;
    private AnimatorSet zJ = new AnimatorSet();

    public ISU(View view, Ry ry) {
        this.LbE = view;
        this.tU = ry;
        Paint paint = new Paint();
        this.Ry = paint;
        paint.setAntiAlias(true);
    }

    public void tU() {
        AnimatorSet animatorSet = this.zJ;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0186, code lost:
        if (r2.equals("accelerate") == false) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Ry() {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.core.ISU.Ry():void");
    }

    public void Ry(Canvas canvas, IAnimation iAnimation) {
        try {
            if (iAnimation.getRipple() == 0.0f || TextUtils.isEmpty(this.ISU)) {
                return;
            }
            this.Ry.setColor(com.bytedance.adsdk.ugeno.ISU.Ry.Ry(this.ISU));
            this.Ry.setAlpha(90);
            ((ViewGroup) this.LbE.getParent()).setClipChildren(true);
            int i10 = this.QlQ;
            int i11 = this.KN;
            canvas.drawCircle(i10, i11, Math.min(i10, i11) * 2 * iAnimation.getRipple(), this.Ry);
        } catch (Throwable th2) {
            Log.d("UGenAnimation", "ripple animation error " + th2.getMessage());
        }
    }

    public void Ry(int i10, int i11) {
        this.QlQ = i10 / 2;
        this.KN = i11 / 2;
    }
}

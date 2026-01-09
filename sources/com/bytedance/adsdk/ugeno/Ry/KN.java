package com.bytedance.adsdk.ugeno.Ry;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
/* loaded from: classes.dex */
public class KN implements QlQ {
    private float KN;
    private float LbE;
    private float QlQ;
    private View Ry;
    private float tU;
    private float zJ;

    public KN(View view) {
        this.Ry = view;
    }

    public void LbE(float f10) {
        this.QlQ = f10;
        this.Ry.postInvalidate();
    }

    public void QlQ(float f10) {
        this.KN = f10;
        this.Ry.postInvalidate();
    }

    public void Ry(float f10) {
        View view = this.Ry;
        if (view == null) {
            return;
        }
        this.tU = f10;
        Drawable background = view.getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setCornerRadius(f10);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.QlQ, com.bytedance.adsdk.ugeno.core.IAnimation
    public float getRipple() {
        return this.zJ;
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.QlQ
    public float getRubIn() {
        return this.KN;
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.QlQ
    public float getShine() {
        return this.LbE;
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.QlQ
    public float getStretch() {
        return this.QlQ;
    }

    public void tU(float f10) {
        View view = this.Ry;
        if (view == null) {
            return;
        }
        this.zJ = f10;
        view.postInvalidate();
    }

    public void zJ(float f10) {
        View view = this.Ry;
        if (view == null) {
            return;
        }
        this.LbE = f10;
        view.postInvalidate();
    }

    public float Ry() {
        return this.tU;
    }

    public void Ry(int i10) {
        View view = this.Ry;
        if (view == null) {
            return;
        }
        Drawable background = view.getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(i10);
        } else if (background instanceof ColorDrawable) {
            ((ColorDrawable) background.mutate()).setColor(i10);
        }
    }
}

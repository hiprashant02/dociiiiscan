package com.bytedance.adsdk.ugeno.QM.KN;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.Ry.KN;
import com.bytedance.adsdk.ugeno.Ry.QlQ;
import com.bytedance.adsdk.ugeno.core.IAnimation;
import com.bytedance.adsdk.ugeno.zJ;
/* loaded from: classes.dex */
public class Ry extends TextView implements QlQ, IAnimation {
    private zJ Ry;
    private float tU;
    private KN zJ;

    public Ry(Context context) {
        super(context);
        this.zJ = new KN(this);
    }

    public void Ry(zJ zJVar) {
        this.Ry = zJVar;
    }

    public float getBorderRadius() {
        return this.zJ.Ry();
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.QlQ, com.bytedance.adsdk.ugeno.core.IAnimation
    public float getRipple() {
        return this.tU;
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.QlQ
    public float getRubIn() {
        return this.zJ.getRubIn();
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.QlQ
    public float getShine() {
        return this.zJ.getShine();
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.QlQ
    public float getStretch() {
        return this.zJ.getStretch();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        zJ zJVar = this.Ry;
        if (zJVar != null) {
            zJVar.ISU();
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zJ zJVar = this.Ry;
        if (zJVar != null) {
            zJVar.jC();
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        zJ zJVar = this.Ry;
        if (zJVar != null) {
            zJVar.Ry(canvas, this);
            this.Ry.Ry(canvas);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        zJ zJVar = this.Ry;
        if (zJVar != null) {
            zJVar.Ry(i10, i11, i12, i13);
        }
        super.onLayout(z10, i10, i11, i12, i13);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i10, int i11) {
        zJ zJVar = this.Ry;
        if (zJVar != null) {
            int[] Ry = zJVar.Ry(i10, i11);
            super.onMeasure(Ry[0], Ry[1]);
            return;
        }
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        zJ zJVar = this.Ry;
        if (zJVar != null) {
            zJVar.tU(i10, i11, i12, i12);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        this.zJ.Ry(i10);
    }

    public void setBorderRadius(float f10) {
        KN kn2 = this.zJ;
        if (kn2 != null) {
            kn2.Ry(f10);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.IAnimation
    public void setRipple(float f10) {
        this.tU = f10;
        KN kn2 = this.zJ;
        if (kn2 != null) {
            kn2.tU(f10);
        }
        postInvalidate();
    }

    public void setRubIn(float f10) {
        KN kn2 = this.zJ;
        if (kn2 != null) {
            kn2.QlQ(f10);
        }
    }

    public void setShine(float f10) {
        KN kn2 = this.zJ;
        if (kn2 != null) {
            kn2.zJ(f10);
        }
    }

    public void setStretch(float f10) {
        KN kn2 = this.zJ;
        if (kn2 != null) {
            kn2.LbE(f10);
        }
    }
}

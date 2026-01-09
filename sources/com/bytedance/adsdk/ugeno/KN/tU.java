package com.bytedance.adsdk.ugeno.KN;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
/* loaded from: classes.dex */
public class tU extends Ry<com.bytedance.adsdk.ugeno.tU.zJ> {
    private com.bytedance.adsdk.ugeno.zJ zJ;

    public tU(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.KN.Ry
    public View ISU(int i10) {
        return ((com.bytedance.adsdk.ugeno.tU.zJ) this.Ry.get(i10)).QM();
    }

    public void Ry(com.bytedance.adsdk.ugeno.zJ zJVar) {
        this.zJ = zJVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.adsdk.ugeno.zJ zJVar = this.zJ;
        if (zJVar != null) {
            zJVar.ISU();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.adsdk.ugeno.zJ zJVar = this.zJ;
        if (zJVar != null) {
            zJVar.jC();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        com.bytedance.adsdk.ugeno.zJ zJVar = this.zJ;
        if (zJVar != null) {
            zJVar.KN();
        }
        super.onLayout(z10, i10, i11, i12, i13);
        com.bytedance.adsdk.ugeno.zJ zJVar2 = this.zJ;
        if (zJVar2 != null) {
            zJVar2.Ry(i10, i11, i12, i13);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        com.bytedance.adsdk.ugeno.zJ zJVar = this.zJ;
        if (zJVar != null) {
            int[] Ry = zJVar.Ry(i10, i11);
            super.onMeasure(Ry[0], Ry[1]);
        } else {
            super.onMeasure(i10, i11);
        }
        com.bytedance.adsdk.ugeno.zJ zJVar2 = this.zJ;
        if (zJVar2 != null) {
            zJVar2.QlQ();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        com.bytedance.adsdk.ugeno.zJ zJVar = this.zJ;
        if (zJVar != null) {
            zJVar.tU(i10, i11, i12, i13);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
    }
}

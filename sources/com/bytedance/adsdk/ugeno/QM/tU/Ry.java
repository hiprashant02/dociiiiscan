package com.bytedance.adsdk.ugeno.QM.tU;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.core.BOt;
import com.bytedance.adsdk.ugeno.zJ;
import java.util.Map;
/* loaded from: classes.dex */
public class Ry extends FrameLayout {
    private zJ Ry;
    private Map<Integer, BOt> tU;

    public Ry(Context context) {
        super(context);
    }

    public void Ry(zJ zJVar) {
        this.Ry = zJVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        zJ zJVar = this.Ry;
        if (zJVar != null) {
            zJVar.ISU();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zJ zJVar = this.Ry;
        if (zJVar != null) {
            zJVar.jC();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Map<Integer, BOt> map = this.tU;
        if (map != null && map.containsKey(4)) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        zJ zJVar = this.Ry;
        if (zJVar != null) {
            zJVar.KN();
        }
        super.onLayout(z10, i10, i11, i12, i13);
        zJ zJVar2 = this.Ry;
        if (zJVar2 != null) {
            zJVar2.Ry(i10, i11, i12, i13);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        zJ zJVar = this.Ry;
        if (zJVar != null) {
            int[] Ry = zJVar.Ry(i10, i11);
            super.onMeasure(Ry[0], Ry[1]);
        } else {
            super.onMeasure(i10, i11);
        }
        zJ zJVar2 = this.Ry;
        if (zJVar2 != null) {
            zJVar2.QlQ();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        zJ zJVar = this.Ry;
        if (zJVar != null) {
            zJVar.tU(i10, i11, i12, i13);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
    }

    public void setEventMap(Map<Integer, BOt> map) {
        this.tU = map;
    }
}

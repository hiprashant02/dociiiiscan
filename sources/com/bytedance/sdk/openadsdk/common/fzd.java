package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
/* loaded from: classes.dex */
public class fzd extends View {
    private final Ry Ry;
    private View tU;

    /* loaded from: classes.dex */
    public interface Ry {
        View Ry(Context context);
    }

    public fzd(Context context, Ry ry) {
        super(context);
        this.Ry = ry;
        Ry();
    }

    private void Ry() {
        setVisibility(8);
        setWillNotDraw(true);
    }

    private View tU() {
        Ry ry;
        if (this.tU == null && (ry = this.Ry) != null) {
            this.tU = ry.Ry(getContext());
            Ry(this.tU, (ViewGroup) getParent());
        }
        return this.tU;
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        View view = this.tU;
        if (view != null) {
            view.setVisibility(i10);
            return;
        }
        super.setVisibility(i10);
        if (i10 == 0 || i10 == 4) {
            tU();
        }
    }

    private void Ry(View view, ViewGroup viewGroup) {
        int indexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, indexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, indexOfChild);
        }
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
    }
}

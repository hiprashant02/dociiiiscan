package com.bytedance.adsdk.ugeno.QM.QlQ;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.adsdk.ugeno.ISU.LbE;
import com.bytedance.adsdk.ugeno.ISU.jC;
import com.bytedance.adsdk.ugeno.zJ;
/* loaded from: classes.dex */
public class Ry extends FrameLayout {
    private Context ISU;
    private LinearLayout KN;
    private float LbE;
    private LinearLayout QlQ;
    private float Ry;
    private zJ jC;
    private float tU;
    private double zJ;

    public Ry(Context context) {
        super(context);
        this.ISU = context;
        this.QlQ = new LinearLayout(context);
        this.KN = new LinearLayout(context);
        this.QlQ.setOrientation(0);
        this.QlQ.setGravity(8388611);
        this.KN.setOrientation(0);
        this.KN.setGravity(8388611);
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) this.Ry, (int) this.tU);
        float f10 = this.LbE;
        layoutParams.leftMargin = (int) f10;
        layoutParams.topMargin = 0;
        layoutParams.rightMargin = (int) f10;
        layoutParams.bottomMargin = 1;
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    public void Ry(double d10, int i10, int i11, float f10, int i12) {
        removeAllViews();
        this.QlQ.removeAllViews();
        this.KN.removeAllViews();
        this.Ry = (int) jC.Ry(this.ISU, f10);
        this.tU = (int) jC.Ry(this.ISU, f10);
        this.zJ = d10;
        this.LbE = i12;
        for (int i13 = 0; i13 < 5; i13++) {
            ImageView starImageView = getStarImageView();
            starImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView.setImageResource(LbE.Ry(this.ISU, "tt_ugen_rating_star"));
            starImageView.setColorFilter(i10, PorterDuff.Mode.SRC_IN);
            this.KN.addView(starImageView);
        }
        for (int i14 = 0; i14 < 5; i14++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView2.setImageResource(LbE.Ry(this.ISU, "tt_ugen_rating_star"));
            starImageView2.setColorFilter(i11);
            this.QlQ.addView(starImageView2);
        }
        addView(this.QlQ);
        addView(this.KN);
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        zJ zJVar = this.jC;
        if (zJVar != null) {
            zJVar.ISU();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zJ zJVar = this.jC;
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
        zJ zJVar = this.jC;
        if (zJVar != null) {
            zJVar.Ry(i10, i11, i12, i13);
        }
        super.onLayout(z10, i10, i11, i12, i13);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        zJ zJVar = this.jC;
        if (zJVar != null) {
            zJVar.Ry(i10, i11);
        }
        super.onMeasure(i10, i11);
        this.QlQ.measure(i10, i11);
        double floor = Math.floor(this.zJ);
        float f10 = this.LbE;
        float f11 = this.Ry;
        this.KN.measure(View.MeasureSpec.makeMeasureSpec((int) (((f10 + f10 + f11) * floor) + f10 + ((this.zJ - floor) * f11)), 1073741824), View.MeasureSpec.makeMeasureSpec(this.QlQ.getMeasuredHeight(), 1073741824));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        zJ zJVar = this.jC;
        if (zJVar != null) {
            zJVar.tU(i10, i11, i12, i13);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
    }

    public void Ry(zJ zJVar) {
        this.jC = zJVar;
    }
}

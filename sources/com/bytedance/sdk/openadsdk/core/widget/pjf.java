package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class pjf extends View {
    private float KN;
    private Drawable LbE;
    private Drawable QlQ;
    private final Path Ry;
    private final boolean tU;
    private int zJ;

    public pjf(Context context) {
        this(context, false);
    }

    private void Ry() {
        Context context = getContext();
        this.LbE = com.bytedance.sdk.component.utils.vv.zJ(context, this.tU ? "tt_star_thick_dark" : "tt_star_thick");
        this.QlQ = com.bytedance.sdk.component.utils.vv.zJ(context, "tt_star");
    }

    private void tU() {
        int width = getWidth();
        int height = getHeight();
        if (this.KN > 0.0f && width > 0 && height > 0) {
            this.Ry.reset();
            this.Ry.addRect(new RectF(0.0f, 0.0f, width * this.KN, height), Path.Direction.CCW);
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.zJ <= 0) {
            return;
        }
        int save = canvas.save();
        for (int i10 = 0; i10 < 5; i10++) {
            this.LbE.draw(canvas);
            canvas.translate(this.zJ, 0.0f);
        }
        canvas.restoreToCount(save);
        canvas.clipPath(this.Ry);
        for (int i11 = 0; i11 < 5; i11++) {
            this.QlQ.draw(canvas);
            canvas.translate(this.zJ, 0.0f);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.zJ * 5, 1073741824), View.MeasureSpec.makeMeasureSpec(this.zJ, 1073741824));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        tU();
    }

    public pjf(Context context, boolean z10) {
        super(context);
        this.Ry = new Path();
        this.tU = z10;
        Ry();
    }

    public void Ry(double d10, int i10) {
        int Ry = (int) uV.Ry(getContext(), i10, false);
        this.zJ = Ry;
        this.LbE.setBounds(0, 0, Ry, Ry);
        Drawable drawable = this.QlQ;
        int i11 = this.zJ;
        drawable.setBounds(0, 0, i11, i11);
        this.KN = ((float) d10) / 5.0f;
        tU();
        requestLayout();
    }
}

package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
/* loaded from: classes.dex */
public class vv extends Drawable {
    private RectF LbE;
    private Paint Ry;
    private int tU;
    private int zJ;

    public vv(int i10, int i11) {
        this.zJ = i10;
        this.tU = i11;
        Paint paint = new Paint();
        this.Ry = paint;
        paint.setColor(0);
        this.Ry.setAntiAlias(true);
        this.Ry.setShadowLayer(i11, 0.0f, 0.0f, -16777216);
        this.Ry.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        RectF rectF = this.LbE;
        int i10 = this.zJ;
        canvas.drawRoundRect(rectF, i10, i10, this.Ry);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.Ry.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int i10, int i11, int i12, int i13) {
        super.setBounds(i10, i11, i12, i13);
        int i14 = this.tU;
        this.LbE = new RectF(i10 + i14, i11 + i14, i12 - i14, i13 - i14);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.Ry.setColorFilter(colorFilter);
    }
}

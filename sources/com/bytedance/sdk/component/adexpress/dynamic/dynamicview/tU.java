package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.GradientDrawable;
/* loaded from: classes.dex */
public class tU extends GradientDrawable {
    protected Path Ry;
    private final Paint tU;

    public tU() {
        this.Ry = new Path();
        Paint paint = new Paint(1);
        this.tU = paint;
        paint.setColor(-1);
    }

    protected void Ry(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Path path = this.Ry;
        if (path != null && !path.isEmpty()) {
            int saveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.tU, 31);
            Ry(canvas);
            this.tU.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            canvas.drawPath(this.Ry, this.tU);
            this.tU.setXfermode(null);
            canvas.restoreToCount(saveLayer);
            return;
        }
        Ry(canvas);
    }

    public void Ry(int i10, int i11, int i12, int i13) {
        this.Ry.addRect(i10, i11, i12, i13, Path.Direction.CW);
        invalidateSelf();
    }

    public tU(GradientDrawable.Orientation orientation, int[] iArr) {
        super(orientation, iArr);
        this.Ry = new Path();
        Paint paint = new Paint(1);
        this.tU = paint;
        paint.setColor(-1);
    }
}

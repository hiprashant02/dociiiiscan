package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
/* loaded from: classes.dex */
public class FtF extends com.bytedance.sdk.openadsdk.core.QlQ.LbE {
    private BitmapShader KN;
    private final Matrix LbE;
    private final RectF QlQ;
    private final Paint Ry;
    private int tU;
    private int zJ;

    public FtF(Context context) {
        this(context, null);
    }

    private Bitmap Ry(Drawable drawable) {
        int intrinsicWidth;
        int intrinsicHeight;
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        if (drawable.getIntrinsicWidth() <= 0) {
            intrinsicWidth = getWidth();
        } else {
            intrinsicWidth = drawable.getIntrinsicWidth();
        }
        if (drawable.getIntrinsicHeight() <= 0) {
            intrinsicHeight = getHeight();
        } else {
            intrinsicHeight = drawable.getIntrinsicHeight();
        }
        Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return createBitmap;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        Bitmap Ry;
        Drawable drawable = getDrawable();
        if (drawable == null) {
            super.onDraw(canvas);
            return;
        }
        if (this.KN == null && (Ry = Ry(drawable)) != null) {
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            this.KN = new BitmapShader(Ry, tileMode, tileMode);
            float f10 = 1.0f;
            if (Ry.getWidth() != getWidth() || Ry.getHeight() != getHeight()) {
                f10 = Math.max((getWidth() * 1.0f) / Ry.getWidth(), (getHeight() * 1.0f) / Ry.getHeight());
            }
            this.LbE.setScale(f10, f10);
            this.KN.setLocalMatrix(this.LbE);
        }
        BitmapShader bitmapShader = this.KN;
        if (bitmapShader != null) {
            this.Ry.setShader(bitmapShader);
            canvas.drawRoundRect(this.QlQ, this.tU, this.zJ, this.Ry);
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.QlQ.set(0.0f, 0.0f, i10, i11);
    }

    public void setXRound(int i10) {
        this.tU = i10;
        postInvalidate();
    }

    public void setYRound(int i10) {
        this.zJ = i10;
        postInvalidate();
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        super.unscheduleDrawable(drawable);
        this.KN = null;
    }

    public FtF(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FtF(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.tU = 25;
        this.zJ = 25;
        this.QlQ = new RectF();
        Paint paint = new Paint();
        this.Ry = paint;
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        this.LbE = new Matrix();
    }
}

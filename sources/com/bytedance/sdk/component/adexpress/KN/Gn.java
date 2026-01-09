package com.bytedance.sdk.component.adexpress.KN;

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
import android.widget.ImageView;
/* loaded from: classes.dex */
public class Gn extends ImageView {
    private Matrix LbE;
    private Paint Ry;
    private int tU;
    private int zJ;

    public Gn(Context context) {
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
        Drawable drawable = getDrawable();
        if (drawable != null) {
            Bitmap Ry = Ry(drawable);
            if (Ry != null) {
                Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                BitmapShader bitmapShader = new BitmapShader(Ry, tileMode, tileMode);
                float f10 = 1.0f;
                if (Ry.getWidth() != getWidth() || Ry.getHeight() != getHeight()) {
                    f10 = Math.max((getWidth() * 1.0f) / Ry.getWidth(), (getHeight() * 1.0f) / Ry.getHeight());
                }
                this.LbE.setScale(f10, f10);
                bitmapShader.setLocalMatrix(this.LbE);
                this.Ry.setShader(bitmapShader);
                canvas.drawRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.tU, this.zJ, this.Ry);
                return;
            }
            super.onDraw(canvas);
            return;
        }
        super.onDraw(canvas);
    }

    public void setXRound(int i10) {
        this.tU = i10;
        postInvalidate();
    }

    public void setYRound(int i10) {
        this.zJ = i10;
        postInvalidate();
    }

    public Gn(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public Gn(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.tU = 25;
        this.zJ = 25;
        Paint paint = new Paint();
        this.Ry = paint;
        paint.setAntiAlias(true);
        this.Ry.setFilterBitmap(true);
        this.LbE = new Matrix();
    }
}

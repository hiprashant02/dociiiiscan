package com.bytedance.sdk.component.adexpress.KN;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Movie;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import k3.b;
import k3.c;
/* loaded from: classes.dex */
public class yN extends ImageView {
    private volatile boolean AC;
    private int BOt;
    private float ISU;
    private boolean KN;
    private AnimatedImageDrawable LbE;
    private float QM;
    private boolean QlQ;
    private Movie Ry;
    private boolean fzd;
    private float jC;
    private int jOT;
    private long tU;
    private boolean yN;
    private int zJ;

    public yN(Context context) {
        super(context);
        boolean z10;
        if (Build.VERSION.SDK_INT >= 28) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.QlQ = z10;
        this.KN = false;
        this.yN = true;
        this.fzd = true;
        Ry();
    }

    private void setDrawable(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        setImageDrawable(drawable);
        if (Build.VERSION.SDK_INT >= 28 && b.a(drawable)) {
            AnimatedImageDrawable a10 = c.a(drawable);
            this.LbE = a10;
            if (!this.AC) {
                a10.start();
            }
            if (!this.fzd) {
                a10.setRepeatCount(0);
            }
        }
        tU();
    }

    private void tU() {
        if (this.Ry != null && !this.QlQ && this.yN) {
            postInvalidateOnAnimation();
        }
    }

    private void zJ() {
        if (this.Ry == null) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.tU == 0) {
            this.tU = uptimeMillis;
        }
        int duration = this.Ry.duration();
        if (duration == 0) {
            duration = 1000;
        }
        if (!this.fzd && Math.abs(duration - this.zJ) < 60) {
            this.zJ = duration;
            this.AC = true;
            return;
        }
        this.zJ = (int) ((uptimeMillis - this.tU) % duration);
    }

    void Ry() {
        if (this.QlQ) {
            return;
        }
        setLayerType(1, null);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.Ry != null && !this.QlQ) {
            try {
                if (!this.AC) {
                    zJ();
                    Ry(canvas);
                    tU();
                    return;
                }
                Ry(canvas);
                return;
            } catch (Throwable th2) {
                com.bytedance.sdk.component.utils.AC.Ry("GifView", "onDraw->Throwable->", th2);
                return;
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11;
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.Ry != null && !this.QlQ) {
            this.ISU = (getWidth() - this.BOt) / 2.0f;
            this.jC = (getHeight() - this.jOT) / 2.0f;
        }
        if (getVisibility() == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.yN = z11;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i10, int i11) {
        Movie movie;
        float f10;
        float f11;
        int size;
        int size2;
        super.onMeasure(i10, i11);
        if (!this.QlQ && (movie = this.Ry) != null) {
            int width = movie.width();
            int height = this.Ry.height();
            if (View.MeasureSpec.getMode(i10) != 0 && width > (size2 = View.MeasureSpec.getSize(i10))) {
                f10 = width / size2;
            } else {
                f10 = 1.0f;
            }
            if (View.MeasureSpec.getMode(i11) != 0 && height > (size = View.MeasureSpec.getSize(i11))) {
                f11 = height / size;
            } else {
                f11 = 1.0f;
            }
            float max = 1.0f / Math.max(f10, f11);
            this.QM = max;
            int i12 = (int) (width * max);
            this.BOt = i12;
            int i13 = (int) (height * max);
            this.jOT = i13;
            setMeasuredDimension(i12, i13);
        }
    }

    @Override // android.view.View
    public void onScreenStateChanged(int i10) {
        super.onScreenStateChanged(i10);
        if (this.Ry != null) {
            boolean z10 = true;
            if (i10 != 1) {
                z10 = false;
            }
            this.yN = z10;
            tU();
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i10) {
        boolean z10;
        super.onVisibilityChanged(view, i10);
        if (this.Ry != null) {
            if (i10 == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.yN = z10;
            tU();
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i10) {
        boolean z10;
        super.onWindowVisibilityChanged(i10);
        if (this.Ry != null) {
            if (i10 == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.yN = z10;
            tU();
        }
    }

    public void setRepeatConfig(boolean z10) {
        AnimatedImageDrawable animatedImageDrawable;
        this.fzd = z10;
        if (!z10) {
            try {
                if (Build.VERSION.SDK_INT >= 28 && (animatedImageDrawable = this.LbE) != null) {
                    animatedImageDrawable.setRepeatCount(0);
                }
            } catch (Exception e10) {
                com.bytedance.sdk.component.utils.AC.Ry("GifView", "setRepeatConfig error", e10);
            }
        }
    }

    private void Ry(Canvas canvas) {
        Movie movie = this.Ry;
        if (movie == null) {
            return;
        }
        movie.setTime(this.zJ);
        float f10 = this.QM;
        if (f10 == 0.0f) {
            canvas.scale(1.0f, 1.0f);
            this.Ry.draw(canvas, 0.0f, 0.0f);
        } else {
            canvas.scale(f10, f10);
            Movie movie2 = this.Ry;
            float f11 = this.ISU;
            float f12 = this.QM;
            movie2.draw(canvas, f11 / f12, this.jC / f12);
        }
        canvas.restore();
    }
}

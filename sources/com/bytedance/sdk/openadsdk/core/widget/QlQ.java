package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.Movie;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import java.io.File;
import k3.c;
/* loaded from: classes.dex */
public class QlQ extends ImageView {
    private int AC;
    private float BOt;
    private boolean ISU;
    private boolean KN;
    private int LbE;
    private float QM;
    private AnimatedImageDrawable QlQ;
    private int Ry;
    private boolean fzd;
    private float jC;
    private int jOT;

    /* renamed from: kj  reason: collision with root package name */
    private boolean f10929kj;
    private Movie tU;
    private volatile boolean yN;
    private long zJ;

    public QlQ(Context context) {
        super(context);
        boolean z10;
        if (Build.VERSION.SDK_INT >= 28) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.KN = z10;
        this.ISU = false;
        this.fzd = true;
        this.f10929kj = true;
        Ry();
    }

    private void LbE() {
        if (this.tU == null) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.zJ == 0) {
            this.zJ = uptimeMillis;
        }
        int duration = this.tU.duration();
        if (duration == 0) {
            duration = 1000;
        }
        if (!this.f10929kj && Math.abs(duration - this.LbE) < 60) {
            this.LbE = duration;
            this.yN = true;
            return;
        }
        this.LbE = (int) ((uptimeMillis - this.zJ) % duration);
    }

    private AnimatedImageDrawable tU(int i10) {
        ImageDecoder.Source createSource;
        if (i10 != -1 && Build.VERSION.SDK_INT >= 28) {
            createSource = ImageDecoder.createSource(getResources(), i10);
            return Ry(createSource);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003d, code lost:
        if (r2 == null) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.graphics.ImageDecoder.Source zJ(byte[] r6) {
        /*
            r5 = this;
            r0 = 0
            android.content.Context r1 = r5.getContext()     // Catch: java.lang.Throwable -> L34
            boolean r2 = com.bytedance.sdk.openadsdk.multipro.tU.zJ()     // Catch: java.lang.Throwable -> L34
            if (r2 == 0) goto Le
            java.lang.String r2 = "GIF_AD_CACHE/"
            goto L10
        Le:
            java.lang.String r2 = "/GIF_CACHE/"
        L10:
            java.lang.String r3 = "TT_GIF_FILE"
            java.io.File r1 = Ry(r1, r2, r3)     // Catch: java.lang.Throwable -> L34
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L34
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L34
            int r3 = r6.length     // Catch: java.lang.Throwable -> L32
            r4 = 0
            r2.write(r6, r4, r3)     // Catch: java.lang.Throwable -> L32
            int r6 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L32
            r3 = 28
            if (r6 < r3) goto L2e
            android.graphics.ImageDecoder$Source r6 = com.bytedance.sdk.openadsdk.core.jOT.a.a(r1)     // Catch: java.lang.Throwable -> L32
            r2.close()     // Catch: java.lang.Throwable -> L2d
        L2d:
            return r6
        L2e:
            r2.close()     // Catch: java.lang.Throwable -> L40
            goto L40
        L32:
            r6 = move-exception
            goto L36
        L34:
            r6 = move-exception
            r2 = r0
        L36:
            java.lang.String r1 = "GifView"
            java.lang.String r3 = "GifView  getSourceByFile fail : "
            com.bytedance.sdk.component.utils.AC.Ry(r1, r3, r6)     // Catch: java.lang.Throwable -> L41
            if (r2 == 0) goto L40
            goto L2e
        L40:
            return r0
        L41:
            r6 = move-exception
            if (r2 == 0) goto L47
            r2.close()     // Catch: java.lang.Throwable -> L47
        L47:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.widget.QlQ.zJ(byte[]):android.graphics.ImageDecoder$Source");
    }

    void Ry() {
        if (this.KN) {
            return;
        }
        setLayerType(1, null);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.tU != null && !this.KN) {
            try {
                if (!this.yN) {
                    LbE();
                    Ry(canvas);
                    zJ();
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
        if (this.tU != null && !this.KN) {
            this.jC = (getWidth() - this.jOT) / 2.0f;
            this.QM = (getHeight() - this.AC) / 2.0f;
        }
        if (getVisibility() == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.fzd = z11;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i10, int i11) {
        Movie movie;
        float f10;
        float f11;
        int size;
        int size2;
        super.onMeasure(i10, i11);
        if (!this.KN && (movie = this.tU) != null) {
            int width = movie.width();
            int height = this.tU.height();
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
            this.BOt = max;
            int i12 = (int) (width * max);
            this.jOT = i12;
            int i13 = (int) (height * max);
            this.AC = i13;
            setMeasuredDimension(i12, i13);
        }
    }

    @Override // android.view.View
    public void onScreenStateChanged(int i10) {
        super.onScreenStateChanged(i10);
        if (this.tU != null) {
            boolean z10 = true;
            if (i10 != 1) {
                z10 = false;
            }
            this.fzd = z10;
            zJ();
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i10) {
        boolean z10;
        super.onVisibilityChanged(view, i10);
        if (this.tU != null) {
            if (i10 == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.fzd = z10;
            zJ();
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i10) {
        boolean z10;
        super.onWindowVisibilityChanged(i10);
        if (this.tU != null) {
            if (i10 == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.fzd = z10;
            zJ();
        }
    }

    public void setRepeatConfig(boolean z10) {
        AnimatedImageDrawable animatedImageDrawable;
        this.f10929kj = z10;
        if (!z10) {
            try {
                if (Build.VERSION.SDK_INT >= 28 && (animatedImageDrawable = this.QlQ) != null) {
                    animatedImageDrawable.setRepeatCount(0);
                }
            } catch (Exception e10) {
                com.bytedance.sdk.component.utils.AC.Ry("GifView", "setRepeatConfig error", e10);
            }
        }
    }

    public void Ry(int i10, boolean z10) {
        this.yN = z10;
        this.Ry = i10;
        if (i10 != -1) {
            if (!this.KN) {
                this.tU = Ry(i10);
            } else {
                this.QlQ = tU(i10);
            }
        }
    }

    private AnimatedImageDrawable tU(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return Ry(zJ(bArr));
    }

    public void tU() {
        boolean isRunning;
        if (this.tU == null || !this.yN) {
            return;
        }
        this.yN = false;
        if (!this.KN) {
            this.zJ = SystemClock.uptimeMillis() - this.LbE;
            invalidate();
            return;
        }
        AnimatedImageDrawable animatedImageDrawable = this.QlQ;
        if (animatedImageDrawable != null) {
            isRunning = animatedImageDrawable.isRunning();
            if (isRunning) {
                return;
            }
            this.QlQ.start();
        }
    }

    public void Ry(byte[] bArr, boolean z10) {
        this.yN = z10;
        if (bArr != null) {
            if (!this.KN) {
                this.tU = Ry(bArr);
            } else {
                this.QlQ = tU(bArr);
            }
            zJ();
        }
    }

    private void zJ() {
        if (this.tU == null || this.KN || !this.fzd) {
            return;
        }
        postInvalidateOnAnimation();
    }

    private Movie Ry(int i10) {
        try {
            return Movie.decodeStream(getResources().openRawResource(i10));
        } catch (Throwable unused) {
            return null;
        }
    }

    private Movie Ry(byte[] bArr) {
        try {
            return Movie.decodeByteArray(bArr, 0, bArr.length);
        } catch (Throwable unused) {
            return null;
        }
    }

    private AnimatedImageDrawable Ry(ImageDecoder.Source source) {
        Drawable decodeDrawable;
        if (Build.VERSION.SDK_INT < 28) {
            return null;
        }
        decodeDrawable = ImageDecoder.decodeDrawable(source);
        setImageDrawable(decodeDrawable);
        if (k3.b.a(decodeDrawable)) {
            AnimatedImageDrawable a10 = c.a(decodeDrawable);
            if (!this.yN) {
                a10.start();
            }
            return a10;
        }
        return null;
    }

    public static File Ry(Context context, String str, String str2) {
        return com.bytedance.sdk.component.utils.KN.Ry(context, com.bytedance.sdk.openadsdk.multipro.tU.zJ(), str, str2);
    }

    private void Ry(Canvas canvas) {
        Movie movie = this.tU;
        if (movie == null) {
            return;
        }
        movie.setTime(this.LbE);
        float f10 = this.BOt;
        if (f10 == 0.0f) {
            canvas.scale(1.0f, 1.0f);
            this.tU.draw(canvas, 0.0f, 0.0f);
        } else {
            canvas.scale(f10, f10);
            Movie movie2 = this.tU;
            float f11 = this.jC;
            float f12 = this.BOt;
            movie2.draw(canvas, f11 / f12, this.QM / f12);
        }
        canvas.restore();
    }
}

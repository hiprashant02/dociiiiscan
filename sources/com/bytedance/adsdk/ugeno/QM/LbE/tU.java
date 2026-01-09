package com.bytedance.adsdk.ugeno.QM.LbE;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Log;
import android.widget.ImageView;
import java.util.HashSet;
import k3.b;
/* loaded from: classes.dex */
public class tU extends Drawable {
    private Shader.TileMode AC;
    private float ACI;
    private final Matrix BOt;
    private boolean FtF;
    private final int ISU;
    private final int KN;
    private final Bitmap LbE;
    private final Paint QM;
    private final Paint QlQ;
    private boolean fzd;
    private final RectF jC;
    private final RectF jOT;

    /* renamed from: kj  reason: collision with root package name */
    private float f10609kj;
    private final boolean[] pjf;

    /* renamed from: ri  reason: collision with root package name */
    private ImageView.ScaleType f10610ri;
    private ColorStateList vv;
    private Shader.TileMode yN;
    private final RectF zJ;
    private final RectF Ry = new RectF();
    private final RectF tU = new RectF();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.adsdk.ugeno.QM.LbE.tU$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] Ry;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            Ry = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                Ry[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                Ry[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                Ry[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                Ry[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                Ry[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                Ry[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public tU(Bitmap bitmap) {
        RectF rectF = new RectF();
        this.zJ = rectF;
        this.jC = new RectF();
        this.BOt = new Matrix();
        this.jOT = new RectF();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.AC = tileMode;
        this.yN = tileMode;
        this.fzd = true;
        this.f10609kj = 0.0f;
        this.pjf = new boolean[]{true, true, true, true};
        this.FtF = false;
        this.ACI = 0.0f;
        this.vv = ColorStateList.valueOf(-16777216);
        this.f10610ri = ImageView.ScaleType.FIT_CENTER;
        this.LbE = bitmap;
        int width = bitmap.getWidth();
        this.KN = width;
        int height = bitmap.getHeight();
        this.ISU = height;
        rectF.set(0.0f, 0.0f, width, height);
        Paint paint = new Paint();
        this.QlQ = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.QM = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setColor(this.vv.getColorForState(getState(), -16777216));
        paint2.setStrokeWidth(this.ACI);
    }

    public static tU Ry(Bitmap bitmap) {
        if (bitmap != null) {
            return new tU(bitmap);
        }
        return null;
    }

    public static Bitmap tU(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(Math.max(drawable.getIntrinsicWidth(), 2), Math.max(drawable.getIntrinsicHeight(), 2), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return createBitmap;
        } catch (Throwable unused) {
            Log.w("RoundedDrawable", "Failed to create bitmap from drawable!");
            return null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.fzd) {
            BitmapShader bitmapShader = new BitmapShader(this.LbE, this.AC, this.yN);
            Shader.TileMode tileMode = this.AC;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            if (tileMode == tileMode2 && this.yN == tileMode2) {
                bitmapShader.setLocalMatrix(this.BOt);
            }
            this.QlQ.setShader(bitmapShader);
            this.fzd = false;
        }
        if (this.FtF) {
            if (this.ACI > 0.0f) {
                canvas.drawOval(this.tU, this.QlQ);
                canvas.drawOval(this.jC, this.QM);
                return;
            }
            canvas.drawOval(this.tU, this.QlQ);
        } else if (Ry(this.pjf)) {
            float f10 = this.f10609kj;
            if (this.ACI > 0.0f) {
                canvas.drawRoundRect(this.tU, f10, f10, this.QlQ);
                canvas.drawRoundRect(this.jC, f10, f10, this.QM);
                Ry(canvas);
                tU(canvas);
                return;
            }
            canvas.drawRoundRect(this.tU, f10, f10, this.QlQ);
            Ry(canvas);
        } else {
            canvas.drawRect(this.tU, this.QlQ);
            if (this.ACI > 0.0f) {
                canvas.drawRect(this.jC, this.QM);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.QlQ.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.QlQ.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.ISU;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.KN;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.vv.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.Ry.set(rect);
        Ry();
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int colorForState = this.vv.getColorForState(iArr, 0);
        if (this.QM.getColor() != colorForState) {
            this.QM.setColor(colorForState);
            return true;
        }
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.QlQ.setAlpha(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.QlQ.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z10) {
        this.QlQ.setDither(z10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z10) {
        this.QlQ.setFilterBitmap(z10);
        invalidateSelf();
    }

    public static Drawable Ry(Drawable drawable) {
        if (drawable != null) {
            if (drawable instanceof tU) {
                return drawable;
            }
            if (Build.VERSION.SDK_INT >= 28 && b.a(drawable)) {
                return drawable;
            }
            if (drawable instanceof LayerDrawable) {
                Drawable.ConstantState constantState = drawable.mutate().getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                for (int i10 = 0; i10 < numberOfLayers; i10++) {
                    layerDrawable.setDrawableByLayerId(layerDrawable.getId(i10), Ry(layerDrawable.getDrawable(i10)));
                }
                return layerDrawable;
            }
        }
        Bitmap tU = tU(drawable);
        return tU != null ? new tU(tU) : drawable;
    }

    private void tU(Canvas canvas) {
        float f10;
        if (tU(this.pjf) || this.f10609kj == 0.0f) {
            return;
        }
        RectF rectF = this.tU;
        float f11 = rectF.left;
        float f12 = rectF.top;
        float width = rectF.width() + f11;
        float height = f12 + this.tU.height();
        float f13 = this.f10609kj;
        float f14 = this.ACI / 2.0f;
        if (!this.pjf[0]) {
            canvas.drawLine(f11 - f14, f12, f11 + f13, f12, this.QM);
            canvas.drawLine(f11, f12 - f14, f11, f12 + f13, this.QM);
        }
        if (!this.pjf[1]) {
            canvas.drawLine((width - f13) - f14, f12, width, f12, this.QM);
            canvas.drawLine(width, f12 - f14, width, f12 + f13, this.QM);
        }
        if (this.pjf[2]) {
            f10 = f13;
        } else {
            f10 = f13;
            canvas.drawLine((width - f13) - f14, height, width + f14, height, this.QM);
            canvas.drawLine(width, height - f10, width, height, this.QM);
        }
        if (this.pjf[3]) {
            return;
        }
        canvas.drawLine(f11 - f14, height, f11 + f10, height, this.QM);
        canvas.drawLine(f11, height - f10, f11, height, this.QM);
    }

    private void Ry() {
        float width;
        float height;
        int i10 = AnonymousClass1.Ry[this.f10610ri.ordinal()];
        if (i10 == 1) {
            this.jC.set(this.Ry);
            RectF rectF = this.jC;
            float f10 = this.ACI;
            rectF.inset(f10 / 2.0f, f10 / 2.0f);
            this.BOt.reset();
            this.BOt.setTranslate((int) (((this.jC.width() - this.KN) * 0.5f) + 0.5f), (int) (((this.jC.height() - this.ISU) * 0.5f) + 0.5f));
        } else if (i10 == 2) {
            this.jC.set(this.Ry);
            RectF rectF2 = this.jC;
            float f11 = this.ACI;
            rectF2.inset(f11 / 2.0f, f11 / 2.0f);
            this.BOt.reset();
            float f12 = 0.0f;
            if (this.KN * this.jC.height() > this.jC.width() * this.ISU) {
                width = this.jC.height() / this.ISU;
                height = 0.0f;
                f12 = (this.jC.width() - (this.KN * width)) * 0.5f;
            } else {
                width = this.jC.width() / this.KN;
                height = (this.jC.height() - (this.ISU * width)) * 0.5f;
            }
            this.BOt.setScale(width, width);
            Matrix matrix = this.BOt;
            float f13 = this.ACI;
            matrix.postTranslate(((int) (f12 + 0.5f)) + (f13 / 2.0f), ((int) (height + 0.5f)) + (f13 / 2.0f));
        } else if (i10 == 3) {
            this.BOt.reset();
            float min = (((float) this.KN) > this.Ry.width() || ((float) this.ISU) > this.Ry.height()) ? Math.min(this.Ry.width() / this.KN, this.Ry.height() / this.ISU) : 1.0f;
            this.BOt.setScale(min, min);
            this.BOt.postTranslate((int) (((this.Ry.width() - (this.KN * min)) * 0.5f) + 0.5f), (int) (((this.Ry.height() - (this.ISU * min)) * 0.5f) + 0.5f));
            this.jC.set(this.zJ);
            this.BOt.mapRect(this.jC);
            RectF rectF3 = this.jC;
            float f14 = this.ACI;
            rectF3.inset(f14 / 2.0f, f14 / 2.0f);
            this.BOt.setRectToRect(this.zJ, this.jC, Matrix.ScaleToFit.FILL);
        } else if (i10 == 5) {
            this.jC.set(this.zJ);
            this.BOt.setRectToRect(this.zJ, this.Ry, Matrix.ScaleToFit.END);
            this.BOt.mapRect(this.jC);
            RectF rectF4 = this.jC;
            float f15 = this.ACI;
            rectF4.inset(f15 / 2.0f, f15 / 2.0f);
            this.BOt.setRectToRect(this.zJ, this.jC, Matrix.ScaleToFit.FILL);
        } else if (i10 == 6) {
            this.jC.set(this.zJ);
            this.BOt.setRectToRect(this.zJ, this.Ry, Matrix.ScaleToFit.START);
            this.BOt.mapRect(this.jC);
            RectF rectF5 = this.jC;
            float f16 = this.ACI;
            rectF5.inset(f16 / 2.0f, f16 / 2.0f);
            this.BOt.setRectToRect(this.zJ, this.jC, Matrix.ScaleToFit.FILL);
        } else if (i10 != 7) {
            this.jC.set(this.zJ);
            this.BOt.setRectToRect(this.zJ, this.Ry, Matrix.ScaleToFit.CENTER);
            this.BOt.mapRect(this.jC);
            RectF rectF6 = this.jC;
            float f17 = this.ACI;
            rectF6.inset(f17 / 2.0f, f17 / 2.0f);
            this.BOt.setRectToRect(this.zJ, this.jC, Matrix.ScaleToFit.FILL);
        } else {
            this.jC.set(this.Ry);
            RectF rectF7 = this.jC;
            float f18 = this.ACI;
            rectF7.inset(f18 / 2.0f, f18 / 2.0f);
            this.BOt.reset();
            this.BOt.setRectToRect(this.zJ, this.jC, Matrix.ScaleToFit.FILL);
        }
        this.tU.set(this.jC);
        this.fzd = true;
    }

    public tU tU(Shader.TileMode tileMode) {
        if (this.yN != tileMode) {
            this.yN = tileMode;
            this.fzd = true;
            invalidateSelf();
        }
        return this;
    }

    private static boolean tU(boolean[] zArr) {
        for (boolean z10 : zArr) {
            if (z10) {
                return false;
            }
        }
        return true;
    }

    private void Ry(Canvas canvas) {
        if (tU(this.pjf) || this.f10609kj == 0.0f) {
            return;
        }
        RectF rectF = this.tU;
        float f10 = rectF.left;
        float f11 = rectF.top;
        float width = rectF.width() + f10;
        float height = this.tU.height() + f11;
        float f12 = this.f10609kj;
        if (!this.pjf[0]) {
            this.jOT.set(f10, f11, f10 + f12, f11 + f12);
            canvas.drawRect(this.jOT, this.QlQ);
        }
        if (!this.pjf[1]) {
            this.jOT.set(width - f12, f11, width, f12);
            canvas.drawRect(this.jOT, this.QlQ);
        }
        if (!this.pjf[2]) {
            this.jOT.set(width - f12, height - f12, width, height);
            canvas.drawRect(this.jOT, this.QlQ);
        }
        if (this.pjf[3]) {
            return;
        }
        this.jOT.set(f10, height - f12, f12 + f10, height);
        canvas.drawRect(this.jOT, this.QlQ);
    }

    public tU Ry(float f10, float f11, float f12, float f13) {
        HashSet hashSet = new HashSet(4);
        hashSet.add(Float.valueOf(f10));
        hashSet.add(Float.valueOf(f11));
        hashSet.add(Float.valueOf(f12));
        hashSet.add(Float.valueOf(f13));
        hashSet.remove(Float.valueOf(0.0f));
        if (hashSet.size() <= 1) {
            if (!hashSet.isEmpty()) {
                float floatValue = ((Float) hashSet.iterator().next()).floatValue();
                if (!Float.isInfinite(floatValue) && !Float.isNaN(floatValue) && floatValue >= 0.0f) {
                    this.f10609kj = floatValue;
                } else {
                    throw new IllegalArgumentException("Invalid radius value: ".concat(String.valueOf(floatValue)));
                }
            } else {
                this.f10609kj = 0.0f;
            }
            boolean[] zArr = this.pjf;
            zArr[0] = f10 > 0.0f;
            zArr[1] = f11 > 0.0f;
            zArr[2] = f12 > 0.0f;
            zArr[3] = f13 > 0.0f;
            return this;
        }
        throw new IllegalArgumentException("Multiple nonzero corner radii not yet supported.");
    }

    public tU Ry(float f10) {
        this.ACI = f10;
        this.QM.setStrokeWidth(f10);
        return this;
    }

    public tU Ry(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.vv = colorStateList;
        this.QM.setColor(colorStateList.getColorForState(getState(), -16777216));
        return this;
    }

    public tU Ry(boolean z10) {
        this.FtF = z10;
        return this;
    }

    public tU Ry(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        }
        if (this.f10610ri != scaleType) {
            this.f10610ri = scaleType;
            Ry();
        }
        return this;
    }

    public tU Ry(Shader.TileMode tileMode) {
        if (this.AC != tileMode) {
            this.AC = tileMode;
            this.fzd = true;
            invalidateSelf();
        }
        return this;
    }

    private static boolean Ry(boolean[] zArr) {
        for (boolean z10 : zArr) {
            if (z10) {
                return true;
            }
        }
        return false;
    }
}

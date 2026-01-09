package com.bytedance.adsdk.ugeno.QM.LbE;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.Log;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.Ry.KN;
import com.bytedance.adsdk.ugeno.Ry.QlQ;
import com.bytedance.adsdk.ugeno.core.IAnimation;
/* loaded from: classes.dex */
public class Ry extends ImageView implements QlQ, IAnimation {
    static final /* synthetic */ boolean tU = true;
    private boolean AC;
    private Shader.TileMode ACI;
    private boolean BOt;
    private ImageView.ScaleType FtF;
    private ColorStateList ISU;
    private Drawable KN;
    private ColorFilter QM;
    private final float[] QlQ;
    private KN eJ;
    private boolean fzd;
    private float jC;
    private Drawable jOT;

    /* renamed from: kj  reason: collision with root package name */
    private int f10607kj;
    private int pjf;

    /* renamed from: ri  reason: collision with root package name */
    private com.bytedance.adsdk.ugeno.zJ f10608ri;
    private Shader.TileMode vv;
    private boolean yN;
    private float zJ;
    public static final Shader.TileMode Ry = Shader.TileMode.CLAMP;
    private static final ImageView.ScaleType[] LbE = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: com.bytedance.adsdk.ugeno.QM.LbE.Ry$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] Ry;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            Ry = iArr;
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                Ry[ImageView.ScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                Ry[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                Ry[ImageView.ScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                Ry[ImageView.ScaleType.CENTER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                Ry[ImageView.ScaleType.CENTER_CROP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                Ry[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public Ry(Context context) {
        super(context);
        this.QlQ = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.ISU = ColorStateList.valueOf(-16777216);
        this.jC = 0.0f;
        this.QM = null;
        this.BOt = false;
        this.AC = false;
        this.yN = false;
        this.fzd = false;
        Shader.TileMode tileMode = Ry;
        this.ACI = tileMode;
        this.vv = tileMode;
        this.eJ = new KN(this);
    }

    private void LbE() {
        Drawable drawable = this.jOT;
        if (drawable != null && this.BOt) {
            Drawable mutate = drawable.mutate();
            this.jOT = mutate;
            if (this.AC) {
                mutate.setColorFilter(this.QM);
            }
        }
    }

    private Drawable Ry() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i10 = this.f10607kj;
        if (i10 != 0) {
            try {
                drawable = resources.getDrawable(i10);
            } catch (Exception e10) {
                Log.w("RoundedImageView", "Unable to find resource: " + this.f10607kj, e10);
                this.f10607kj = 0;
            }
        }
        return tU.Ry(drawable);
    }

    private Drawable tU() {
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i10 = this.pjf;
        if (i10 != 0) {
            try {
                drawable = resources.getDrawable(i10);
            } catch (Exception e10) {
                Log.w("RoundedImageView", "Unable to find resource: " + this.pjf, e10);
                this.pjf = 0;
            }
        }
        return tU.Ry(drawable);
    }

    private void zJ() {
        Ry(this.jOT, this.FtF);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    public int getBorderColor() {
        return this.ISU.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        return this.ISU;
    }

    public float getBorderRadius() {
        return this.eJ.Ry();
    }

    public float getBorderWidth() {
        return this.jC;
    }

    public float getCornerRadius() {
        return getMaxCornerRadius();
    }

    public float getMaxCornerRadius() {
        float f10 = 0.0f;
        for (float f11 : this.QlQ) {
            f10 = Math.max(f11, f10);
        }
        return f10;
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.QlQ, com.bytedance.adsdk.ugeno.core.IAnimation
    public float getRipple() {
        return this.zJ;
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.QlQ
    public float getRubIn() {
        return this.eJ.getRubIn();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.FtF;
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.QlQ
    public float getShine() {
        return this.eJ.getShine();
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.QlQ
    public float getStretch() {
        return this.eJ.getStretch();
    }

    public Shader.TileMode getTileModeX() {
        return this.ACI;
    }

    public Shader.TileMode getTileModeY() {
        return this.vv;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.adsdk.ugeno.zJ zJVar = this.f10608ri;
        if (zJVar != null) {
            zJVar.ISU();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.adsdk.ugeno.zJ zJVar = this.f10608ri;
        if (zJVar != null) {
            zJVar.jC();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        com.bytedance.adsdk.ugeno.zJ zJVar = this.f10608ri;
        if (zJVar != null) {
            zJVar.Ry(canvas, this);
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        com.bytedance.adsdk.ugeno.zJ zJVar = this.f10608ri;
        if (zJVar != null) {
            zJVar.Ry(i10, i11, i12, i13);
        }
        super.onLayout(z10, i10, i11, i12, i13);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i10, int i11) {
        com.bytedance.adsdk.ugeno.zJ zJVar = this.f10608ri;
        if (zJVar != null) {
            int[] Ry2 = zJVar.Ry(i10, i11);
            super.onMeasure(Ry2[0], Ry2[1]);
            return;
        }
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        com.bytedance.adsdk.ugeno.zJ zJVar = this.f10608ri;
        if (zJVar != null) {
            zJVar.tU(i10, i11, i12, i12);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        ColorDrawable colorDrawable = new ColorDrawable(i10);
        this.KN = colorDrawable;
        setBackgroundDrawable(colorDrawable);
    }

    @Override // android.view.View
    @Deprecated
    public void setBackgroundDrawable(Drawable drawable) {
        this.KN = drawable;
        Ry(true);
        super.setBackgroundDrawable(this.KN);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        if (this.pjf != i10) {
            this.pjf = i10;
            Drawable tU2 = tU();
            this.KN = tU2;
            setBackgroundDrawable(tU2);
        }
    }

    public void setBorderColor(int i10) {
        setBorderColor(ColorStateList.valueOf(i10));
    }

    public void setBorderRadius(float f10) {
        KN kn2 = this.eJ;
        if (kn2 != null) {
            kn2.Ry(f10);
        }
    }

    public void setBorderWidth(int i10) {
        setBorderWidth(getResources().getDimension(i10));
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.QM != colorFilter) {
            this.QM = colorFilter;
            this.AC = true;
            this.BOt = true;
            LbE();
            invalidate();
        }
    }

    public void setCornerRadius(float f10) {
        Ry(f10, f10, f10, f10);
    }

    public void setCornerRadiusDimen(int i10) {
        float dimension = getResources().getDimension(i10);
        Ry(dimension, dimension, dimension, dimension);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        this.f10607kj = 0;
        this.jOT = tU.Ry(bitmap);
        zJ();
        super.setImageDrawable(this.jOT);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f10607kj = 0;
        this.jOT = tU.Ry(drawable);
        zJ();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        if (this.f10607kj != i10) {
            this.f10607kj = i10;
            this.jOT = Ry();
            zJ();
            super.setImageDrawable(this.jOT);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        setImageDrawable(getDrawable());
    }

    public void setOval(boolean z10) {
        this.yN = z10;
        zJ();
        Ry(false);
        invalidate();
    }

    @Override // com.bytedance.adsdk.ugeno.core.IAnimation
    public void setRipple(float f10) {
        this.zJ = f10;
        KN kn2 = this.eJ;
        if (kn2 != null) {
            kn2.tU(f10);
        }
        postInvalidate();
    }

    public void setRubIn(float f10) {
        KN kn2 = this.eJ;
        if (kn2 != null) {
            kn2.QlQ(f10);
        }
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (!tU && scaleType == null) {
            throw new AssertionError();
        }
        if (this.FtF != scaleType) {
            this.FtF = scaleType;
            int i10 = AnonymousClass1.Ry[scaleType.ordinal()];
            if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4) {
                super.setScaleType(ImageView.ScaleType.FIT_XY);
            } else {
                super.setScaleType(scaleType);
            }
            zJ();
            Ry(false);
            invalidate();
        }
    }

    public void setShine(float f10) {
        KN kn2 = this.eJ;
        if (kn2 != null) {
            kn2.zJ(f10);
        }
    }

    public void setStretch(float f10) {
        KN kn2 = this.eJ;
        if (kn2 != null) {
            kn2.LbE(f10);
        }
    }

    public void setTileModeX(Shader.TileMode tileMode) {
        if (this.ACI == tileMode) {
            return;
        }
        this.ACI = tileMode;
        zJ();
        Ry(false);
        invalidate();
    }

    public void setTileModeY(Shader.TileMode tileMode) {
        if (this.vv == tileMode) {
            return;
        }
        this.vv = tileMode;
        zJ();
        Ry(false);
        invalidate();
    }

    public void setBorderColor(ColorStateList colorStateList) {
        if (this.ISU.equals(colorStateList)) {
            return;
        }
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(-16777216);
        }
        this.ISU = colorStateList;
        zJ();
        Ry(false);
        if (this.jC > 0.0f) {
            invalidate();
        }
    }

    public void setBorderWidth(float f10) {
        if (this.jC == f10) {
            return;
        }
        this.jC = f10;
        zJ();
        Ry(false);
        invalidate();
    }

    private void Ry(boolean z10) {
        if (this.fzd) {
            if (z10) {
                this.KN = tU.Ry(this.KN);
            }
            Ry(this.KN, ImageView.ScaleType.FIT_XY);
        }
    }

    private void Ry(Drawable drawable, ImageView.ScaleType scaleType) {
        if (drawable == null) {
            return;
        }
        if (drawable instanceof tU) {
            tU tUVar = (tU) drawable;
            tUVar.Ry(scaleType).Ry(this.jC).Ry(this.ISU).Ry(this.yN).Ry(this.ACI).tU(this.vv);
            float[] fArr = this.QlQ;
            if (fArr != null) {
                tUVar.Ry(fArr[0], fArr[1], fArr[2], fArr[3]);
            }
            LbE();
        } else if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i10 = 0; i10 < numberOfLayers; i10++) {
                Ry(layerDrawable.getDrawable(i10), scaleType);
            }
        }
    }

    public void Ry(float f10, float f11, float f12, float f13) {
        float[] fArr = this.QlQ;
        if (fArr[0] == f10 && fArr[1] == f11 && fArr[2] == f13 && fArr[3] == f12) {
            return;
        }
        fArr[0] = f10;
        fArr[1] = f11;
        fArr[3] = f12;
        fArr[2] = f13;
        zJ();
        Ry(false);
        invalidate();
    }

    public void Ry(com.bytedance.adsdk.ugeno.zJ zJVar) {
        this.f10608ri = zJVar;
    }
}

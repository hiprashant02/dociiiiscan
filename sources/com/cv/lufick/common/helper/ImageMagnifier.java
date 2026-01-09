package com.cv.lufick.common.helper;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
/* loaded from: classes2.dex */
public class ImageMagnifier extends AppCompatImageView {

    /* renamed from: a  reason: collision with root package name */
    private PointF f13259a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f13260b;

    /* renamed from: c  reason: collision with root package name */
    private Matrix f13261c;

    /* renamed from: d  reason: collision with root package name */
    private Paint f13262d;

    /* renamed from: e  reason: collision with root package name */
    private int f13263e;

    /* renamed from: f  reason: collision with root package name */
    Matrix f13264f;

    /* renamed from: g  reason: collision with root package name */
    public ShapeDrawable f13265g;

    /* renamed from: h  reason: collision with root package name */
    private float f13266h;

    /* renamed from: i  reason: collision with root package name */
    private float f13267i;

    /* renamed from: j  reason: collision with root package name */
    private float f13268j;

    /* renamed from: k  reason: collision with root package name */
    private float f13269k;

    /* renamed from: l  reason: collision with root package name */
    private Matrix f13270l;

    /* renamed from: m  reason: collision with root package name */
    private Paint f13271m;

    /* renamed from: n  reason: collision with root package name */
    private Paint f13272n;

    /* renamed from: o  reason: collision with root package name */
    public ImageView f13273o;

    /* renamed from: p  reason: collision with root package name */
    int f13274p;

    /* renamed from: q  reason: collision with root package name */
    float f13275q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f13276r;

    /* renamed from: s  reason: collision with root package name */
    int f13277s;

    /* renamed from: t  reason: collision with root package name */
    public float f13278t;

    public ImageMagnifier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13260b = false;
        this.f13263e = 100;
        this.f13264f = new Matrix();
        this.f13270l = new Matrix();
        g();
    }

    public static double e(float f10, float f11, float f12, float f13) {
        return Math.sqrt(Math.pow(f10 - f12, 2.0d) + Math.pow(f11 - f13, 2.0d));
    }

    private void f() {
        getDrawablePosition();
        Bitmap createBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawColor(-16777216);
        Bitmap bitmap = getBitmap();
        float f10 = this.f13268j;
        float f11 = this.f13269k;
        canvas.drawBitmap(bitmap, (Rect) null, new RectF(f10 + 0.1f, f11 + 0.1f, (this.f13266h + f10) - 0.1f, (this.f13267i + f11) - 0.1f), (Paint) null);
        canvas.save();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(createBitmap, tileMode, tileMode);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        this.f13265g = shapeDrawable;
        shapeDrawable.getPaint().setShader(bitmapShader);
        this.f13265g.getPaint().setAntiAlias(true);
        this.f13265g.getPaint().setColor(-16777216);
        Paint paint = new Paint(1);
        this.f13271m = paint;
        paint.setColor(com.lufick.globalappsmodule.theme.b.f30219c);
        this.f13271m.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint(1);
        this.f13272n = paint2;
        paint2.setColor(com.lufick.globalappsmodule.theme.b.f30219c);
        this.f13272n.setStyle(Paint.Style.FILL);
        this.f13272n.setStrokeWidth(rh.b.b(2).a(c.d()));
    }

    private void g() {
        this.f13259a = new PointF(0.0f, 0.0f);
        this.f13261c = new Matrix();
        this.f13262d = new Paint();
        setLayerType(2, null);
        this.f13276r = true;
        this.f13274p = rh.b.b(3).a(c.d());
        this.f13275q = rh.b.b(8).a(c.d());
        this.f13277s = rh.b.b(4).a(c.d());
    }

    private void getDrawablePosition() {
        Drawable drawable = this.f13273o.getDrawable();
        if (drawable != null) {
            float[] fArr = new float[9];
            this.f13273o.getImageMatrix().getValues(fArr);
            float f10 = fArr[0];
            float f11 = fArr[4];
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            this.f13266h = intrinsicWidth * f10;
            this.f13267i = intrinsicHeight * f11;
            this.f13268j = (getWidth() - this.f13266h) / 2.0f;
            this.f13269k = (getHeight() - this.f13267i) / 2.0f;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000f, code lost:
        if (r2 != 3) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean c(int r2, float r3, float r4) {
        /*
            r1 = this;
            android.graphics.PointF r0 = r1.f13259a
            r0.x = r3
            r0.y = r4
            r3 = 1
            if (r2 == 0) goto L19
            if (r2 == r3) goto L12
            r4 = 2
            if (r2 == r4) goto L19
            r4 = 3
            if (r2 == r4) goto L12
            goto L1e
        L12:
            r2 = 0
            r1.f13260b = r2
            r1.invalidate()
            goto L1e
        L19:
            r1.f13260b = r3
            r1.invalidate()
        L1e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.lufick.common.helper.ImageMagnifier.c(int, float, float):boolean");
    }

    public void d(Canvas canvas) {
        float f10;
        try {
            if (this.f13265g == null) {
                f();
            }
            float min = Math.min(getWidth(), getHeight()) / 6;
            ShapeDrawable shapeDrawable = this.f13265g;
            int i10 = this.f13277s;
            int i11 = ((int) min) * 2;
            shapeDrawable.setBounds(i10, i10, i11 - i10, i11 - i10);
            PointF pointF = this.f13259a;
            if (e(pointF.x, pointF.y, 0.0f, 0.0f) < min * 2.5d) {
                ShapeDrawable shapeDrawable2 = this.f13265g;
                int i12 = this.f13277s;
                int width = getWidth();
                int i13 = this.f13277s;
                shapeDrawable2.setBounds((getWidth() - i11) + i12, i12, width - i13, i11 - i13);
                f10 = getWidth() - min;
            } else {
                f10 = min;
            }
            canvas.drawCircle(f10, min, min, this.f13271m);
            Matrix matrix = this.f13270l;
            int i14 = this.f13274p;
            PointF pointF2 = this.f13259a;
            matrix.setTranslate((min - (i14 / 2.0f)) - pointF2.x, (min - (i14 / 2.0f)) - pointF2.y);
            this.f13270l.postScale(2.0f, 2.0f, min, min);
            Matrix matrix2 = this.f13270l;
            float f11 = this.f13278t;
            int i15 = this.f13277s;
            matrix2.postRotate(f11, min - i15, min - i15);
            this.f13265g.getPaint().getShader().setLocalMatrix(this.f13270l);
            this.f13265g.draw(canvas);
            float f12 = this.f13275q;
            canvas.drawLine(f10, min - (f12 * 3.0f), f10, min + (f12 * 3.0f), this.f13272n);
            float f13 = this.f13275q;
            canvas.drawLine(f10 - (f13 * 3.0f), min, f10 + (f13 * 3.0f), min, this.f13272n);
        } catch (Exception e10) {
            if (this.f13276r) {
                o6.a.h(e10);
                this.f13276r = false;
            }
            Log.e("Error : ", e10.getMessage());
        }
    }

    public Bitmap getBitmap() {
        Drawable drawable = this.f13273o.getDrawable();
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f13273o != null && this.f13260b) {
            d(canvas);
        }
    }
}

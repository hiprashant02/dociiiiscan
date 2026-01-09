package com.theartofdev.edmodo.cropper;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.theartofdev.edmodo.cropper.CropImageView;
import java.util.Arrays;
/* loaded from: classes4.dex */
public class CropOverlayView extends View {
    private final Rect A;
    private boolean B;

    /* renamed from: a  reason: collision with root package name */
    private ScaleGestureDetector f40749a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f40750b;

    /* renamed from: c  reason: collision with root package name */
    private final f f40751c;

    /* renamed from: d  reason: collision with root package name */
    private b f40752d;

    /* renamed from: e  reason: collision with root package name */
    private final RectF f40753e;

    /* renamed from: f  reason: collision with root package name */
    private Paint f40754f;

    /* renamed from: g  reason: collision with root package name */
    private Paint f40755g;

    /* renamed from: h  reason: collision with root package name */
    private Paint f40756h;

    /* renamed from: i  reason: collision with root package name */
    private Paint f40757i;

    /* renamed from: j  reason: collision with root package name */
    private Path f40758j;

    /* renamed from: k  reason: collision with root package name */
    private final float[] f40759k;

    /* renamed from: l  reason: collision with root package name */
    private final RectF f40760l;

    /* renamed from: m  reason: collision with root package name */
    private int f40761m;

    /* renamed from: n  reason: collision with root package name */
    private int f40762n;

    /* renamed from: o  reason: collision with root package name */
    private float f40763o;

    /* renamed from: p  reason: collision with root package name */
    private float f40764p;

    /* renamed from: q  reason: collision with root package name */
    private float f40765q;

    /* renamed from: r  reason: collision with root package name */
    private float f40766r;

    /* renamed from: s  reason: collision with root package name */
    private float f40767s;

    /* renamed from: t  reason: collision with root package name */
    private CropWindowMoveHandler f40768t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f40769u;

    /* renamed from: v  reason: collision with root package name */
    private int f40770v;

    /* renamed from: w  reason: collision with root package name */
    private int f40771w;

    /* renamed from: x  reason: collision with root package name */
    private float f40772x;

    /* renamed from: y  reason: collision with root package name */
    private CropImageView.Guidelines f40773y;

    /* renamed from: z  reason: collision with root package name */
    private CropImageView.CropShape f40774z;

    /* loaded from: classes4.dex */
    public interface b {
        void a(boolean z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public class c extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        private c() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            RectF h10 = CropOverlayView.this.f40751c.h();
            float focusX = scaleGestureDetector.getFocusX();
            float focusY = scaleGestureDetector.getFocusY();
            float currentSpanY = scaleGestureDetector.getCurrentSpanY() / 2.0f;
            float currentSpanX = scaleGestureDetector.getCurrentSpanX() / 2.0f;
            float f10 = focusY - currentSpanY;
            float f11 = focusX - currentSpanX;
            float f12 = focusX + currentSpanX;
            float f13 = focusY + currentSpanY;
            if (f11 < f12 && f10 <= f13 && f11 >= 0.0f && f12 <= CropOverlayView.this.f40751c.c() && f10 >= 0.0f && f13 <= CropOverlayView.this.f40751c.b()) {
                h10.set(f11, f10, f12, f13);
                CropOverlayView.this.f40751c.r(h10);
                CropOverlayView.this.invalidate();
                return true;
            }
            return true;
        }
    }

    public CropOverlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f40751c = new f();
        this.f40753e = new RectF();
        this.f40758j = new Path();
        this.f40759k = new float[8];
        this.f40760l = new RectF();
        this.f40772x = this.f40770v / this.f40771w;
        this.A = new Rect();
    }

    private boolean b(RectF rectF) {
        float f10;
        float f11;
        float f12;
        float u10 = com.theartofdev.edmodo.cropper.c.u(this.f40759k);
        float w10 = com.theartofdev.edmodo.cropper.c.w(this.f40759k);
        float v10 = com.theartofdev.edmodo.cropper.c.v(this.f40759k);
        float p10 = com.theartofdev.edmodo.cropper.c.p(this.f40759k);
        if (!n()) {
            this.f40760l.set(u10, w10, v10, p10);
            return false;
        }
        float[] fArr = this.f40759k;
        float f13 = fArr[0];
        float f14 = fArr[1];
        float f15 = fArr[4];
        float f16 = fArr[5];
        float f17 = fArr[6];
        float f18 = fArr[7];
        if (f18 < f14) {
            float f19 = fArr[3];
            if (f14 < f19) {
                float f20 = fArr[2];
                f14 = f16;
                f11 = f17;
                f16 = f19;
                f10 = f18;
                f15 = f20;
                f13 = f15;
            } else {
                f13 = fArr[2];
                f11 = f15;
                f15 = f13;
                f16 = f14;
                f14 = f19;
                f10 = f16;
            }
        } else {
            f10 = fArr[3];
            if (f14 > f10) {
                f11 = fArr[2];
                f15 = f17;
                f16 = f18;
            } else {
                f11 = f13;
                f10 = f14;
                f13 = f17;
                f14 = f18;
            }
        }
        float f21 = (f14 - f10) / (f13 - f11);
        float f22 = (-1.0f) / f21;
        float f23 = f10 - (f21 * f11);
        float f24 = f10 - (f11 * f22);
        float f25 = f16 - (f21 * f15);
        float f26 = f16 - (f15 * f22);
        float centerY = rectF.centerY() - rectF.top;
        float centerX = rectF.centerX();
        float f27 = rectF.left;
        float f28 = centerY / (centerX - f27);
        float f29 = -f28;
        float f30 = rectF.top;
        float f31 = f30 - (f27 * f28);
        float f32 = rectF.right;
        float f33 = f30 - (f29 * f32);
        float f34 = f21 - f28;
        float f35 = (f31 - f23) / f34;
        if (f35 < f32) {
            f12 = f35;
        } else {
            f12 = u10;
        }
        float max = Math.max(u10, f12);
        float f36 = (f31 - f24) / (f22 - f28);
        if (f36 >= rectF.right) {
            f36 = max;
        }
        float max2 = Math.max(max, f36);
        float f37 = f22 - f29;
        float f38 = (f33 - f26) / f37;
        if (f38 >= rectF.right) {
            f38 = max2;
        }
        float max3 = Math.max(max2, f38);
        float f39 = (f33 - f24) / f37;
        if (f39 <= rectF.left) {
            f39 = v10;
        }
        float min = Math.min(v10, f39);
        float f40 = (f33 - f25) / (f21 - f29);
        if (f40 <= rectF.left) {
            f40 = min;
        }
        float min2 = Math.min(min, f40);
        float f41 = (f31 - f25) / f34;
        if (f41 <= rectF.left) {
            f41 = min2;
        }
        float min3 = Math.min(min2, f41);
        float max4 = Math.max(w10, Math.max((f21 * max3) + f23, (f22 * min3) + f24));
        float min4 = Math.min(p10, Math.min((f22 * max3) + f26, (f21 * min3) + f25));
        RectF rectF2 = this.f40760l;
        rectF2.left = max3;
        rectF2.top = max4;
        rectF2.right = min3;
        rectF2.bottom = min4;
        return true;
    }

    private void c(boolean z10) {
        try {
            b bVar = this.f40752d;
            if (bVar != null) {
                bVar.a(z10);
            }
        } catch (Exception e10) {
            Log.e("AIC", "Exception in crop window changed", e10);
        }
    }

    private void d(Canvas canvas) {
        RectF h10 = this.f40751c.h();
        float max = Math.max(com.theartofdev.edmodo.cropper.c.u(this.f40759k), 0.0f);
        float max2 = Math.max(com.theartofdev.edmodo.cropper.c.w(this.f40759k), 0.0f);
        float min = Math.min(com.theartofdev.edmodo.cropper.c.v(this.f40759k), getWidth());
        float min2 = Math.min(com.theartofdev.edmodo.cropper.c.p(this.f40759k), getHeight());
        if (this.f40774z == CropImageView.CropShape.RECTANGLE) {
            if (n()) {
                this.f40758j.reset();
                Path path = this.f40758j;
                float[] fArr = this.f40759k;
                path.moveTo(fArr[0], fArr[1]);
                Path path2 = this.f40758j;
                float[] fArr2 = this.f40759k;
                path2.lineTo(fArr2[2], fArr2[3]);
                Path path3 = this.f40758j;
                float[] fArr3 = this.f40759k;
                path3.lineTo(fArr3[4], fArr3[5]);
                Path path4 = this.f40758j;
                float[] fArr4 = this.f40759k;
                path4.lineTo(fArr4[6], fArr4[7]);
                this.f40758j.close();
                canvas.save();
                canvas.clipPath(this.f40758j, Region.Op.INTERSECT);
                canvas.clipRect(h10, Region.Op.XOR);
                canvas.drawRect(max, max2, min, min2, this.f40757i);
                canvas.restore();
                return;
            }
            canvas.drawRect(max, max2, min, h10.top, this.f40757i);
            canvas.drawRect(max, h10.bottom, min, min2, this.f40757i);
            canvas.drawRect(max, h10.top, h10.left, h10.bottom, this.f40757i);
            canvas.drawRect(h10.right, h10.top, min, h10.bottom, this.f40757i);
            return;
        }
        this.f40758j.reset();
        this.f40753e.set(h10.left, h10.top, h10.right, h10.bottom);
        this.f40758j.addOval(this.f40753e, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.f40758j, Region.Op.XOR);
        canvas.drawRect(max, max2, min, min2, this.f40757i);
        canvas.restore();
    }

    private void e(Canvas canvas) {
        Paint paint = this.f40754f;
        if (paint != null) {
            float strokeWidth = paint.getStrokeWidth();
            RectF h10 = this.f40751c.h();
            float f10 = strokeWidth / 2.0f;
            h10.inset(f10, f10);
            if (this.f40774z == CropImageView.CropShape.RECTANGLE) {
                canvas.drawRect(h10, this.f40754f);
            } else {
                canvas.drawOval(h10, this.f40754f);
            }
        }
    }

    private void f(Canvas canvas) {
        float f10;
        if (this.f40755g != null) {
            Paint paint = this.f40754f;
            float f11 = 0.0f;
            if (paint != null) {
                f10 = paint.getStrokeWidth();
            } else {
                f10 = 0.0f;
            }
            float strokeWidth = this.f40755g.getStrokeWidth();
            float f12 = strokeWidth / 2.0f;
            if (this.f40774z == CropImageView.CropShape.RECTANGLE) {
                f11 = this.f40763o;
            }
            float f13 = f11 + f12;
            RectF h10 = this.f40751c.h();
            h10.inset(f13, f13);
            float f14 = (strokeWidth - f10) / 2.0f;
            float f15 = f12 + f14;
            float f16 = h10.left;
            float f17 = h10.top;
            canvas.drawLine(f16 - f14, f17 - f15, f16 - f14, f17 + this.f40764p, this.f40755g);
            float f18 = h10.left;
            float f19 = h10.top;
            canvas.drawLine(f18 - f15, f19 - f14, f18 + this.f40764p, f19 - f14, this.f40755g);
            float f20 = h10.right;
            float f21 = h10.top;
            canvas.drawLine(f20 + f14, f21 - f15, f20 + f14, f21 + this.f40764p, this.f40755g);
            float f22 = h10.right;
            float f23 = h10.top;
            canvas.drawLine(f22 + f15, f23 - f14, f22 - this.f40764p, f23 - f14, this.f40755g);
            float f24 = h10.left;
            float f25 = h10.bottom;
            canvas.drawLine(f24 - f14, f25 + f15, f24 - f14, f25 - this.f40764p, this.f40755g);
            float f26 = h10.left;
            float f27 = h10.bottom;
            canvas.drawLine(f26 - f15, f27 + f14, f26 + this.f40764p, f27 + f14, this.f40755g);
            float f28 = h10.right;
            float f29 = h10.bottom;
            canvas.drawLine(f28 + f14, f29 + f15, f28 + f14, f29 - this.f40764p, this.f40755g);
            float f30 = h10.right;
            float f31 = h10.bottom;
            canvas.drawLine(f30 + f15, f31 + f14, f30 - this.f40764p, f31 + f14, this.f40755g);
        }
    }

    private void g(Canvas canvas) {
        float f10;
        if (this.f40756h != null) {
            Paint paint = this.f40754f;
            if (paint != null) {
                f10 = paint.getStrokeWidth();
            } else {
                f10 = 0.0f;
            }
            RectF h10 = this.f40751c.h();
            h10.inset(f10, f10);
            float width = h10.width() / 3.0f;
            float height = h10.height() / 3.0f;
            if (this.f40774z == CropImageView.CropShape.OVAL) {
                float width2 = (h10.width() / 2.0f) - f10;
                float height2 = (h10.height() / 2.0f) - f10;
                float f11 = h10.left + width;
                float f12 = h10.right - width;
                float sin = (float) (height2 * Math.sin(Math.acos((width2 - width) / width2)));
                canvas.drawLine(f11, (h10.top + height2) - sin, f11, (h10.bottom - height2) + sin, this.f40756h);
                canvas.drawLine(f12, (h10.top + height2) - sin, f12, (h10.bottom - height2) + sin, this.f40756h);
                float f13 = h10.top + height;
                float f14 = h10.bottom - height;
                float cos = (float) (width2 * Math.cos(Math.asin((height2 - height) / height2)));
                canvas.drawLine((h10.left + width2) - cos, f13, (h10.right - width2) + cos, f13, this.f40756h);
                canvas.drawLine((h10.left + width2) - cos, f14, (h10.right - width2) + cos, f14, this.f40756h);
                return;
            }
            float f15 = h10.left + width;
            float f16 = h10.right - width;
            canvas.drawLine(f15, h10.top, f15, h10.bottom, this.f40756h);
            canvas.drawLine(f16, h10.top, f16, h10.bottom, this.f40756h);
            float f17 = h10.top + height;
            float f18 = h10.bottom - height;
            canvas.drawLine(h10.left, f17, h10.right, f17, this.f40756h);
            canvas.drawLine(h10.left, f18, h10.right, f18, this.f40756h);
        }
    }

    private void h(RectF rectF) {
        if (rectF.width() < this.f40751c.e()) {
            float e10 = (this.f40751c.e() - rectF.width()) / 2.0f;
            rectF.left -= e10;
            rectF.right += e10;
        }
        if (rectF.height() < this.f40751c.d()) {
            float d10 = (this.f40751c.d() - rectF.height()) / 2.0f;
            rectF.top -= d10;
            rectF.bottom += d10;
        }
        if (rectF.width() > this.f40751c.c()) {
            float width = (rectF.width() - this.f40751c.c()) / 2.0f;
            rectF.left += width;
            rectF.right -= width;
        }
        if (rectF.height() > this.f40751c.b()) {
            float height = (rectF.height() - this.f40751c.b()) / 2.0f;
            rectF.top += height;
            rectF.bottom -= height;
        }
        b(rectF);
        if (this.f40760l.width() > 0.0f && this.f40760l.height() > 0.0f) {
            float max = Math.max(this.f40760l.left, 0.0f);
            float max2 = Math.max(this.f40760l.top, 0.0f);
            float min = Math.min(this.f40760l.right, getWidth());
            float min2 = Math.min(this.f40760l.bottom, getHeight());
            if (rectF.left < max) {
                rectF.left = max;
            }
            if (rectF.top < max2) {
                rectF.top = max2;
            }
            if (rectF.right > min) {
                rectF.right = min;
            }
            if (rectF.bottom > min2) {
                rectF.bottom = min2;
            }
        }
        if (this.f40769u && Math.abs(rectF.width() - (rectF.height() * this.f40772x)) > 0.1d) {
            if (rectF.width() > rectF.height() * this.f40772x) {
                float abs = Math.abs((rectF.height() * this.f40772x) - rectF.width()) / 2.0f;
                rectF.left += abs;
                rectF.right -= abs;
                return;
            }
            float abs2 = Math.abs((rectF.width() / this.f40772x) - rectF.height()) / 2.0f;
            rectF.top += abs2;
            rectF.bottom -= abs2;
        }
    }

    private static Paint j(int i10) {
        Paint paint = new Paint();
        paint.setColor(i10);
        return paint;
    }

    private static Paint k(float f10, int i10) {
        if (f10 > 0.0f) {
            Paint paint = new Paint();
            paint.setColor(i10);
            paint.setStrokeWidth(f10);
            paint.setStyle(Paint.Style.STROKE);
            paint.setAntiAlias(true);
            return paint;
        }
        return null;
    }

    private void l() {
        float max = Math.max(com.theartofdev.edmodo.cropper.c.u(this.f40759k), 0.0f);
        float max2 = Math.max(com.theartofdev.edmodo.cropper.c.w(this.f40759k), 0.0f);
        float min = Math.min(com.theartofdev.edmodo.cropper.c.v(this.f40759k), getWidth());
        float min2 = Math.min(com.theartofdev.edmodo.cropper.c.p(this.f40759k), getHeight());
        if (min > max && min2 > max2) {
            RectF rectF = new RectF();
            this.B = true;
            float f10 = this.f40765q;
            float f11 = min - max;
            float f12 = f10 * f11;
            float f13 = min2 - max2;
            float f14 = f10 * f13;
            if (this.A.width() > 0 && this.A.height() > 0) {
                rectF.left = (this.A.left / this.f40751c.k()) + max;
                rectF.top = (this.A.top / this.f40751c.j()) + max2;
                rectF.right = rectF.left + (this.A.width() / this.f40751c.k());
                rectF.bottom = rectF.top + (this.A.height() / this.f40751c.j());
                rectF.left = Math.max(max, rectF.left);
                rectF.top = Math.max(max2, rectF.top);
                rectF.right = Math.min(min, rectF.right);
                rectF.bottom = Math.min(min2, rectF.bottom);
            } else if (this.f40769u && min > max && min2 > max2) {
                if (f11 / f13 > this.f40772x) {
                    rectF.top = max2 + f14;
                    rectF.bottom = min2 - f14;
                    float width = getWidth() / 2.0f;
                    this.f40772x = this.f40770v / this.f40771w;
                    float max3 = Math.max(this.f40751c.e(), rectF.height() * this.f40772x) / 2.0f;
                    rectF.left = width - max3;
                    rectF.right = width + max3;
                } else {
                    rectF.left = max + f12;
                    rectF.right = min - f12;
                    float height = getHeight() / 2.0f;
                    float max4 = Math.max(this.f40751c.d(), rectF.width() / this.f40772x) / 2.0f;
                    rectF.top = height - max4;
                    rectF.bottom = height + max4;
                }
            } else {
                rectF.left = max + f12;
                rectF.top = max2 + f14;
                rectF.right = min - f12;
                rectF.bottom = min2 - f14;
            }
            h(rectF);
            this.f40751c.r(rectF);
        }
    }

    private boolean n() {
        float[] fArr = this.f40759k;
        if (fArr[0] == fArr[6] || fArr[1] == fArr[7]) {
            return false;
        }
        return true;
    }

    private void o(float f10, float f11) {
        CropWindowMoveHandler f12 = this.f40751c.f(f10, f11, this.f40766r, this.f40774z);
        this.f40768t = f12;
        if (f12 != null) {
            invalidate();
        }
    }

    private void p(float f10, float f11) {
        if (this.f40768t != null) {
            float f12 = this.f40767s;
            RectF h10 = this.f40751c.h();
            if (b(h10)) {
                f12 = 0.0f;
            }
            this.f40768t.m(h10, f10, f11, this.f40760l, this.f40761m, this.f40762n, f12, this.f40769u, this.f40772x);
            this.f40751c.r(h10);
            c(true);
            invalidate();
        }
    }

    private void q() {
        if (this.f40768t != null) {
            this.f40768t = null;
            c(false);
            invalidate();
        }
    }

    public int getAspectRatioX() {
        return this.f40770v;
    }

    public int getAspectRatioY() {
        return this.f40771w;
    }

    public CropImageView.CropShape getCropShape() {
        return this.f40774z;
    }

    public RectF getCropWindowRect() {
        return this.f40751c.h();
    }

    public CropImageView.Guidelines getGuidelines() {
        return this.f40773y;
    }

    public Rect getInitialCropWindowRect() {
        return this.A;
    }

    public void i() {
        RectF cropWindowRect = getCropWindowRect();
        h(cropWindowRect);
        this.f40751c.r(cropWindowRect);
    }

    public boolean m() {
        return this.f40769u;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d(canvas);
        if (this.f40751c.s()) {
            CropImageView.Guidelines guidelines = this.f40773y;
            if (guidelines == CropImageView.Guidelines.ON) {
                g(canvas);
            } else if (guidelines == CropImageView.Guidelines.ON_TOUCH && this.f40768t != null) {
                g(canvas);
            }
        }
        e(canvas);
        f(canvas);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        if (this.f40750b) {
            this.f40749a.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        return false;
                    }
                } else {
                    p(motionEvent.getX(), motionEvent.getY());
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            }
            getParent().requestDisallowInterceptTouchEvent(false);
            q();
            return true;
        }
        o(motionEvent.getX(), motionEvent.getY());
        return true;
    }

    public void r() {
        if (this.B) {
            setCropWindowRect(com.theartofdev.edmodo.cropper.c.f40820b);
            l();
            invalidate();
        }
    }

    public void s(float[] fArr, int i10, int i11) {
        if (fArr == null || !Arrays.equals(this.f40759k, fArr)) {
            if (fArr == null) {
                Arrays.fill(this.f40759k, 0.0f);
            } else {
                System.arraycopy(fArr, 0, this.f40759k, 0, fArr.length);
            }
            this.f40761m = i10;
            this.f40762n = i11;
            RectF h10 = this.f40751c.h();
            if (h10.width() == 0.0f || h10.height() == 0.0f) {
                l();
            }
        }
    }

    public void setAspectRatioX(int i10) {
        if (i10 > 0) {
            if (this.f40770v != i10) {
                this.f40770v = i10;
                this.f40772x = i10 / this.f40771w;
                if (this.B) {
                    l();
                    invalidate();
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Cannot set aspect ratio value to a number less than or equal to 0.");
    }

    public void setAspectRatioY(int i10) {
        if (i10 > 0) {
            if (this.f40771w != i10) {
                this.f40771w = i10;
                this.f40772x = this.f40770v / i10;
                if (this.B) {
                    l();
                    invalidate();
                    return;
                }
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Cannot set aspect ratio value to a number less than or equal to 0.");
    }

    public void setCropShape(CropImageView.CropShape cropShape) {
        if (this.f40774z != cropShape) {
            this.f40774z = cropShape;
            invalidate();
        }
    }

    public void setCropWindowChangeListener(b bVar) {
        this.f40752d = bVar;
    }

    public void setCropWindowRect(RectF rectF) {
        this.f40751c.r(rectF);
    }

    public void setFixedAspectRatio(boolean z10) {
        if (this.f40769u != z10) {
            this.f40769u = z10;
            if (this.B) {
                l();
                invalidate();
            }
        }
    }

    public void setGuidelines(CropImageView.Guidelines guidelines) {
        if (this.f40773y != guidelines) {
            this.f40773y = guidelines;
            if (this.B) {
                invalidate();
            }
        }
    }

    public void setInitialAttributeValues(e eVar) {
        this.f40751c.q(eVar);
        setCropShape(eVar.f40841a);
        setSnapRadius(eVar.f40842b);
        setGuidelines(eVar.f40844d);
        setFixedAspectRatio(eVar.f40852l);
        setAspectRatioX(eVar.f40853m);
        setAspectRatioY(eVar.f40854n);
        u(eVar.f40849i);
        this.f40766r = eVar.f40843c;
        this.f40765q = eVar.f40851k;
        this.f40754f = k(eVar.f40855o, eVar.f40856p);
        this.f40763o = eVar.f40858r;
        this.f40764p = eVar.f40859s;
        this.f40755g = k(eVar.f40857q, eVar.f40860t);
        this.f40756h = k(eVar.f40861u, eVar.f40862v);
        this.f40757i = j(eVar.f40863w);
    }

    public void setInitialCropWindowRect(Rect rect) {
        Rect rect2 = this.A;
        if (rect == null) {
            rect = com.theartofdev.edmodo.cropper.c.f40819a;
        }
        rect2.set(rect);
        if (this.B) {
            l();
            invalidate();
            c(false);
        }
    }

    public void setSnapRadius(float f10) {
        this.f40767s = f10;
    }

    public void t(float f10, float f11, float f12, float f13) {
        this.f40751c.p(f10, f11, f12, f13);
    }

    public boolean u(boolean z10) {
        if (this.f40750b != z10) {
            this.f40750b = z10;
            if (z10 && this.f40749a == null) {
                this.f40749a = new ScaleGestureDetector(getContext(), new c());
                return true;
            }
            return true;
        }
        return false;
    }
}

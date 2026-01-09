package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.cv.docscanner.R$styleable;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.b;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import dh.c;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes2.dex */
public class SeekSlider extends b {
    private static final int A = Color.argb((int) LoaderCallbackInterface.INIT_FAILED, 51, 181, 229);

    /* renamed from: f  reason: collision with root package name */
    private int f14495f;

    /* renamed from: g  reason: collision with root package name */
    private Bitmap f14496g;

    /* renamed from: h  reason: collision with root package name */
    private Bitmap f14497h;

    /* renamed from: i  reason: collision with root package name */
    private final int f14498i;

    /* renamed from: j  reason: collision with root package name */
    private final int f14499j;

    /* renamed from: k  reason: collision with root package name */
    private final float f14500k;

    /* renamed from: l  reason: collision with root package name */
    private final float f14501l;

    /* renamed from: m  reason: collision with root package name */
    private final float f14502m;

    /* renamed from: n  reason: collision with root package name */
    private final float f14503n;

    /* renamed from: o  reason: collision with root package name */
    private float f14504o;

    /* renamed from: p  reason: collision with root package name */
    private float f14505p;

    /* renamed from: q  reason: collision with root package name */
    private Paint f14506q;

    /* renamed from: r  reason: collision with root package name */
    private int f14507r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f14508s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f14509t;

    /* renamed from: u  reason: collision with root package name */
    private float f14510u;

    /* renamed from: v  reason: collision with root package name */
    private a f14511v;

    /* renamed from: w  reason: collision with root package name */
    private float f14512w;

    /* renamed from: x  reason: collision with root package name */
    private int f14513x;

    /* renamed from: y  reason: collision with root package name */
    private int f14514y;

    /* renamed from: z  reason: collision with root package name */
    final RectF f14515z;

    /* loaded from: classes2.dex */
    public interface a {
        void b(SeekSlider seekSlider, float f10);

        void c(SeekSlider seekSlider, float f10);
    }

    public SeekSlider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private float A(float f10) {
        float f11 = this.f14505p;
        float f12 = this.f14504o;
        if (0.0f == f11 - f12) {
            return 0.0f;
        }
        return (f10 - f12) / (f11 - f12);
    }

    private void n() {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
    }

    public static Bitmap o(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap a10 = l7.a.c().a(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(a10);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return a10;
    }

    private void p(float f10, boolean z10, Canvas canvas) {
        Bitmap bitmap;
        if (z10) {
            bitmap = this.f14497h;
        } else {
            bitmap = this.f14496g;
        }
        canvas.drawBitmap(bitmap, f10 - this.f14500k, (canvas.getHeight() * 0.5f) - this.f14501l, this.f14506q);
    }

    private boolean q(float f10) {
        return r(f10, this.f14510u);
    }

    private boolean r(float f10, float f11) {
        if (Math.abs(f10 - s(f11)) <= this.f14500k) {
            return true;
        }
        return false;
    }

    private float s(float f10) {
        int round = Math.round(getWidth() - (this.f14503n * 2.0f));
        float A2 = A(0.0f);
        float f11 = round;
        float f12 = f11 * A2;
        float f13 = f10 - A2;
        if (f13 > 0.0f) {
            float f14 = f13 / (1.0f - A2);
            int i10 = this.f14495f;
            return (f14 * ((f11 - f12) - i10)) + this.f14503n + f12 + i10;
        } else if (f13 < 0.0f && A2 > 0.0f) {
            int i11 = this.f14495f;
            return ((((f13 / A2) * (f12 - i11)) + this.f14503n) + f12) - i11;
        } else {
            return f12 + this.f14503n;
        }
    }

    private void setNormalizedValue(float f10) {
        this.f14510u = Math.max(0.0f, f10);
        invalidate();
    }

    private float t(float f10) {
        float f11 = this.f14504o;
        return f11 + (f10 * (this.f14505p - f11));
    }

    private void u(MotionEvent motionEvent) {
        int i10;
        int action = (motionEvent.getAction() & 65280) >> 8;
        if (motionEvent.getPointerId(action) == this.f14513x) {
            if (action == 0) {
                i10 = 1;
            } else {
                i10 = 0;
            }
            this.f14512w = motionEvent.getX(i10);
            this.f14513x = motionEvent.getPointerId(i10);
        }
    }

    private float x(float f10) {
        float f11;
        float f12;
        float width = getWidth();
        float f13 = this.f14503n;
        if (width <= f13 * 2.0f) {
            return 0.0f;
        }
        int round = Math.round(width - (f13 * 2.0f));
        float f14 = f10 - this.f14503n;
        float A2 = A(0.0f);
        float f15 = round;
        float f16 = f15 * A2;
        float f17 = f14 - f16;
        float abs = Math.abs(f17);
        int i10 = this.f14495f;
        if (abs < i10) {
            return A2;
        }
        if (f17 > 0.0f) {
            f11 = -i10;
        } else {
            f11 = i10;
        }
        float f18 = f17 + f11;
        if (f18 > 0.0f) {
            f12 = (f18 / ((f15 - f16) - i10)) * (1.0f - A2);
        } else {
            f12 = (f18 / (f16 - i10)) * A2;
        }
        return Math.min(1.0f, Math.max(0.0f, f12 + A2));
    }

    private void z(MotionEvent motionEvent) {
        setNormalizedValue(x(motionEvent.getX(motionEvent.findPointerIndex(this.f14513x))));
    }

    protected void finalize() {
        l7.a.c().e(this.f14496g).e(this.f14497h);
        this.f14496g = null;
        this.f14497h = null;
    }

    public float getPercentageProgress() {
        return this.f14510u;
    }

    public float getValue() {
        return t(this.f14510u);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f14515z.set(this.f14503n, (getHeight() - this.f14502m) * 0.5f, getWidth() - this.f14503n, (getHeight() + this.f14502m) * 0.5f);
        this.f14506q.setColor(this.f14499j);
        canvas.drawRect(this.f14515z, this.f14506q);
        if (s(A(0.0f)) < s(this.f14510u)) {
            this.f14515z.left = s(A(0.0f));
            this.f14515z.right = s(this.f14510u);
        } else {
            this.f14515z.right = s(A(0.0f));
            this.f14515z.left = s(this.f14510u);
        }
        this.f14506q.setColor(this.f14498i);
        canvas.drawRect(this.f14515z, this.f14506q);
        p(s(this.f14510u), this.f14509t, canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int i12;
        if (View.MeasureSpec.getMode(i10) != 0) {
            i12 = View.MeasureSpec.getSize(i10);
        } else {
            i12 = 200;
        }
        int height = this.f14496g.getHeight();
        if (View.MeasureSpec.getMode(i11) != 0) {
            height = Math.min(height, View.MeasureSpec.getSize(i11));
        }
        setMeasuredDimension(i12, height);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        int action = motionEvent.getAction() & LoaderCallbackInterface.INIT_FAILED;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (action != 5) {
                            if (action == 6) {
                                u(motionEvent);
                                invalidate();
                            }
                        } else {
                            int pointerCount = motionEvent.getPointerCount() - 1;
                            this.f14512w = motionEvent.getX(pointerCount);
                            this.f14513x = motionEvent.getPointerId(pointerCount);
                            invalidate();
                        }
                    } else {
                        if (this.f14508s) {
                            w();
                            setPressed(false);
                        }
                        invalidate();
                    }
                } else if (this.f14509t) {
                    if (this.f14508s) {
                        z(motionEvent);
                    } else if (Math.abs(motionEvent.getX(motionEvent.findPointerIndex(this.f14513x)) - this.f14512w) > this.f14507r) {
                        setPressed(true);
                        invalidate();
                        v();
                        z(motionEvent);
                        n();
                    }
                    a aVar = this.f14511v;
                    if (aVar != null) {
                        aVar.b(this, t(this.f14510u));
                    }
                }
            } else {
                if (this.f14508s) {
                    z(motionEvent);
                    w();
                    setPressed(false);
                } else {
                    v();
                    z(motionEvent);
                    w();
                }
                this.f14509t = false;
                invalidate();
                if (this.f14511v != null) {
                    float t10 = t(this.f14510u);
                    this.f14511v.b(this, t10);
                    this.f14511v.c(this, t10);
                }
            }
        } else {
            int pointerId = motionEvent.getPointerId(motionEvent.getPointerCount() - 1);
            this.f14513x = pointerId;
            float x10 = motionEvent.getX(motionEvent.findPointerIndex(pointerId));
            this.f14512w = x10;
            boolean q10 = q(x10);
            this.f14509t = q10;
            if (!q10) {
                return super.onTouchEvent(motionEvent);
            }
            setPressed(true);
            invalidate();
            v();
            z(motionEvent);
            n();
        }
        return true;
    }

    public void setMax(float f10) {
        this.f14505p = f10;
    }

    public void setMin(float f10) {
        this.f14504o = f10;
    }

    public void setOnSeekBarChangeListener(a aVar) {
        this.f14511v = aVar;
    }

    public void setPercentageProgress(float f10) {
        this.f14510u = f10;
    }

    public void setSteps(int i10) {
        this.f14514y = i10;
    }

    public void setValue(float f10) {
        this.f14510u = A(f10);
        invalidate();
    }

    void v() {
        this.f14508s = true;
    }

    void w() {
        this.f14508s = false;
    }

    public void y(float f10, float f11) {
        this.f14504o = f10;
        this.f14505p = f11;
    }

    public SeekSlider(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f14495f = Math.round(this.f14161d * 10.0f);
        this.f14506q = new Paint(1);
        this.f14510u = 0.0f;
        this.f14513x = LoaderCallbackInterface.INIT_FAILED;
        this.f14514y = -1;
        this.f14515z = new RectF();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SeekSlider, i10, 0);
        c k10 = k2.d(CommunityMaterial.Icon.cmd_circle, 32, 5).k(w4.P());
        this.f14496g = o(k10);
        this.f14497h = o(k10);
        this.f14504o = obtainStyledAttributes.getFloat(1, -100.0f);
        this.f14505p = obtainStyledAttributes.getFloat(0, 100.0f);
        this.f14499j = obtainStyledAttributes.getColor(2, -7829368);
        this.f14498i = obtainStyledAttributes.getColor(3, A);
        obtainStyledAttributes.recycle();
        float width = this.f14496g.getWidth() * 0.5f;
        this.f14500k = width;
        this.f14501l = this.f14496g.getHeight() * 0.5f;
        this.f14502m = this.f14161d * 3.0f;
        this.f14503n = width;
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.f14507r = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        setLayerType(2, null);
    }
}

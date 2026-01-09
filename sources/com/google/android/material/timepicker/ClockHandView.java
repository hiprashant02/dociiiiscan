package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.g1;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.u;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes3.dex */
public class ClockHandView extends View {

    /* renamed from: a */
    private final int f18045a;

    /* renamed from: b */
    private final TimeInterpolator f18046b;

    /* renamed from: c */
    private final ValueAnimator f18047c;

    /* renamed from: d */
    private boolean f18048d;

    /* renamed from: e */
    private float f18049e;

    /* renamed from: f */
    private float f18050f;

    /* renamed from: g */
    private boolean f18051g;

    /* renamed from: h */
    private final int f18052h;

    /* renamed from: i */
    private boolean f18053i;

    /* renamed from: j */
    private final List<b> f18054j;

    /* renamed from: k */
    private final int f18055k;

    /* renamed from: l */
    private final float f18056l;

    /* renamed from: m */
    private final Paint f18057m;

    /* renamed from: n */
    private final RectF f18058n;

    /* renamed from: o */
    private final int f18059o;

    /* renamed from: p */
    private float f18060p;

    /* renamed from: q */
    private boolean f18061q;

    /* renamed from: r */
    private double f18062r;

    /* renamed from: s */
    private int f18063s;

    /* renamed from: t */
    private int f18064t;

    /* loaded from: classes3.dex */
    public class a extends AnimatorListenerAdapter {
        a() {
            ClockHandView.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void a(float f10, boolean z10);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialClockStyle);
    }

    private void c(float f10, float f11) {
        int i10 = 2;
        if (fb.a.a(getWidth() / 2, getHeight() / 2, f10, f11) > h(2) + u.b(getContext(), 12)) {
            i10 = 1;
        }
        this.f18064t = i10;
    }

    private void d(Canvas canvas) {
        int h10;
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f10 = width;
        float h11 = h(this.f18064t);
        float f11 = height;
        this.f18057m.setStrokeWidth(0.0f);
        canvas.drawCircle((((float) Math.cos(this.f18062r)) * h11) + f10, (h11 * ((float) Math.sin(this.f18062r))) + f11, this.f18055k, this.f18057m);
        double sin = Math.sin(this.f18062r);
        double cos = Math.cos(this.f18062r);
        this.f18057m.setStrokeWidth(this.f18059o);
        canvas.drawLine(f10, f11, width + ((int) (cos * r7)), height + ((int) (r7 * sin)), this.f18057m);
        canvas.drawCircle(f10, f11, this.f18056l, this.f18057m);
    }

    private int f(float f10, float f11) {
        int degrees = ((int) Math.toDegrees(Math.atan2(f11 - (getHeight() / 2), f10 - (getWidth() / 2)))) + 90;
        if (degrees < 0) {
            return degrees + 360;
        }
        return degrees;
    }

    private int h(int i10) {
        if (i10 == 2) {
            return Math.round(this.f18063s * 0.66f);
        }
        return this.f18063s;
    }

    private Pair<Float, Float> j(float f10) {
        float g10 = g();
        if (Math.abs(g10 - f10) > 180.0f) {
            if (g10 > 180.0f && f10 < 180.0f) {
                f10 += 360.0f;
            }
            if (g10 < 180.0f && f10 > 180.0f) {
                g10 += 360.0f;
            }
        }
        return new Pair<>(Float.valueOf(g10), Float.valueOf(f10));
    }

    private boolean k(float f10, float f11, boolean z10, boolean z11, boolean z12) {
        boolean z13;
        float f12 = f(f10, f11);
        boolean z14 = false;
        if (g() != f12) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (z11 && z13) {
            return true;
        }
        if (!z13 && !z10) {
            return false;
        }
        if (z12 && this.f18048d) {
            z14 = true;
        }
        o(f12, z14);
        return true;
    }

    public /* synthetic */ void l(ValueAnimator valueAnimator) {
        p(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }

    private void p(float f10, boolean z10) {
        float f11 = f10 % 360.0f;
        this.f18060p = f11;
        this.f18062r = Math.toRadians(f11 - 90.0f);
        float h10 = h(this.f18064t);
        float width = (getWidth() / 2) + (((float) Math.cos(this.f18062r)) * h10);
        float height = (getHeight() / 2) + (h10 * ((float) Math.sin(this.f18062r)));
        RectF rectF = this.f18058n;
        int i10 = this.f18055k;
        rectF.set(width - i10, height - i10, width + i10, height + i10);
        for (b bVar : this.f18054j) {
            bVar.a(f11, z10);
        }
        invalidate();
    }

    public void b(b bVar) {
        this.f18054j.add(bVar);
    }

    public RectF e() {
        return this.f18058n;
    }

    public float g() {
        return this.f18060p;
    }

    public int i() {
        return this.f18055k;
    }

    public void m(int i10) {
        this.f18063s = i10;
        invalidate();
    }

    public void n(float f10) {
        o(f10, false);
    }

    public void o(float f10, boolean z10) {
        ValueAnimator valueAnimator = this.f18047c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z10) {
            p(f10, false);
            return;
        }
        Pair<Float, Float> j10 = j(f10);
        this.f18047c.setFloatValues(((Float) j10.first).floatValue(), ((Float) j10.second).floatValue());
        this.f18047c.setDuration(this.f18045a);
        this.f18047c.setInterpolator(this.f18046b);
        this.f18047c.addUpdateListener(new com.google.android.material.timepicker.a(this));
        this.f18047c.addListener(new a());
        this.f18047c.start();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (!this.f18047c.isRunning()) {
            n(g());
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        int actionMasked = motionEvent.getActionMasked();
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        if (actionMasked != 0) {
            if (actionMasked != 1 && actionMasked != 2) {
                z11 = false;
                z10 = false;
                z12 = false;
            } else {
                int i10 = (int) (x10 - this.f18049e);
                int i11 = (int) (y10 - this.f18050f);
                if ((i10 * i10) + (i11 * i11) > this.f18052h) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                this.f18051g = z13;
                z11 = this.f18061q;
                if (actionMasked == 1) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (this.f18053i) {
                    c(x10, y10);
                }
                z12 = z14;
                z10 = false;
            }
        } else {
            this.f18049e = x10;
            this.f18050f = y10;
            this.f18051g = true;
            this.f18061q = false;
            z10 = true;
            z11 = false;
            z12 = false;
        }
        this.f18061q |= k(x10, y10, z11, z10, z12);
        return true;
    }

    public void q(boolean z10) {
        if (this.f18053i && !z10) {
            this.f18064t = 1;
        }
        this.f18053i = z10;
        invalidate();
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f18047c = new ValueAnimator();
        this.f18054j = new ArrayList();
        Paint paint = new Paint();
        this.f18057m = paint;
        this.f18058n = new RectF();
        this.f18064t = 1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ClockHandView, i10, R$style.Widget_MaterialComponents_TimePicker_Clock);
        this.f18045a = gb.a.f(context, R$attr.motionDurationLong2, 200);
        this.f18046b = gb.a.g(context, R$attr.motionEasingEmphasizedInterpolator, ta.a.f52952b);
        this.f18063s = obtainStyledAttributes.getDimensionPixelSize(R$styleable.ClockHandView_materialCircleRadius, 0);
        this.f18055k = obtainStyledAttributes.getDimensionPixelSize(R$styleable.ClockHandView_selectorSize, 0);
        Resources resources = getResources();
        this.f18059o = resources.getDimensionPixelSize(R$dimen.material_clock_hand_stroke_width);
        this.f18056l = resources.getDimensionPixelSize(R$dimen.material_clock_hand_center_dot_radius);
        int color = obtainStyledAttributes.getColor(R$styleable.ClockHandView_clockHandColor, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        n(0.0f);
        this.f18052h = ViewConfiguration.get(context).getScaledTouchSlop();
        g1.A0(this, 2);
        obtainStyledAttributes.recycle();
    }
}

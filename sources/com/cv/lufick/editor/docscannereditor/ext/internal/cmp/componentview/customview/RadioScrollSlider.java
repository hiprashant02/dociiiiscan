package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.cv.lufick.common.helper.w4;
import com.lufick.globalappsmodule.theme.b;
import g7.c;
import l7.c;
/* loaded from: classes2.dex */
public class RadioScrollSlider extends AppCompatTextView {

    /* renamed from: m  reason: collision with root package name */
    public static int f14471m;

    /* renamed from: n  reason: collision with root package name */
    public static int f14472n;

    /* renamed from: o  reason: collision with root package name */
    public static int f14473o;

    /* renamed from: p  reason: collision with root package name */
    public static float f14474p;

    /* renamed from: q  reason: collision with root package name */
    public static float f14475q;

    /* renamed from: r  reason: collision with root package name */
    public static float f14476r;

    /* renamed from: s  reason: collision with root package name */
    public static float f14477s;

    /* renamed from: t  reason: collision with root package name */
    public static float f14478t;

    /* renamed from: u  reason: collision with root package name */
    public static int f14479u;

    /* renamed from: v  reason: collision with root package name */
    public static int f14480v;

    /* renamed from: w  reason: collision with root package name */
    public static int f14481w;

    /* renamed from: a  reason: collision with root package name */
    private RectF f14482a;

    /* renamed from: b  reason: collision with root package name */
    private float f14483b;

    /* renamed from: c  reason: collision with root package name */
    private a f14484c;

    /* renamed from: d  reason: collision with root package name */
    private Paint f14485d;

    /* renamed from: e  reason: collision with root package name */
    private Paint f14486e;

    /* renamed from: f  reason: collision with root package name */
    private Paint f14487f;

    /* renamed from: g  reason: collision with root package name */
    private LinearGradient f14488g;

    /* renamed from: h  reason: collision with root package name */
    private float f14489h;

    /* renamed from: i  reason: collision with root package name */
    private RectF f14490i;

    /* renamed from: j  reason: collision with root package name */
    private float f14491j;

    /* renamed from: k  reason: collision with root package name */
    private float f14492k;

    /* renamed from: l  reason: collision with root package name */
    private float f14493l;

    /* loaded from: classes2.dex */
    public interface a {
        void d(RadioScrollSlider radioScrollSlider, float f10, boolean z10);
    }

    public RadioScrollSlider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
        canvas.saveLayer(this.f14482a, null, 31);
        e(canvas, this.f14482a.centerY(), this.f14482a.width(), this.f14483b);
        canvas.drawRect(this.f14482a, this.f14487f);
        canvas.drawRect(this.f14490i, this.f14486e);
        canvas.restore();
        super.dispatchDraw(canvas);
    }

    protected void e(Canvas canvas, float f10, float f11, float f12) {
        float f13 = f14474p;
        float f14 = this.f14489h;
        c J = c.J(0.0f, 0.0f, f13 * f14, f14475q * f14);
        float f15 = f14474p;
        float f16 = this.f14489h;
        c J2 = c.J(0.0f, 0.0f, f15 * f16, (f14475q + 2.0f) * f16);
        float f17 = (f11 / (f14476r * this.f14489h)) / 2.0f;
        float f18 = f12 - f17;
        float f19 = f12 + f17;
        int ceil = (int) Math.ceil(f19);
        for (int floor = (int) Math.floor(f18); floor < ceil; floor++) {
            float f20 = floor;
            if (f20 >= this.f14492k && f20 <= this.f14491j) {
                float f21 = (f20 - f18) * f14476r * this.f14489h;
                if (floor == 0) {
                    this.f14485d.setColor(f14480v);
                    float f22 = f14478t;
                    float f23 = this.f14489h;
                    c J3 = c.J(f21, f10 - ((f22 / 2.0f) * f23), (f14477s * f23) + f21, (f22 * f23) + f10);
                    canvas.drawRect(J3, this.f14485d);
                    J3.N();
                } else if (floor % 5 == 0) {
                    this.f14485d.setColor(f14481w);
                    J2.offsetTo(f21, f10 - (((f14474p + 2.0f) / 2.0f) * this.f14489h));
                    canvas.drawRect(J2, this.f14485d);
                } else {
                    this.f14485d.setColor(f14479u);
                    J.offsetTo(f21, f10 - ((f14474p / 2.0f) * this.f14489h));
                    canvas.drawRect(J, this.f14485d);
                }
            }
        }
        J.N();
        J2.N();
    }

    public void f() {
        f14471m = 0;
        f14472n = 0;
        f14473o = -16777216;
        f14474p = 2.0f;
        f14475q = 12.0f;
        f14476r = 2.0f * 5.0f;
        f14477s = 3.0f;
        f14478t = 15.0f;
        f14479u = b.f30222f;
        f14480v = w4.P();
        f14481w = b.f30222f;
    }

    protected void g(float f10, boolean z10) {
        this.f14483b = Math.max(Math.min(f10, this.f14491j), this.f14492k);
        h();
        invalidate();
        a aVar = this.f14484c;
        if (aVar != null) {
            aVar.d(this, this.f14483b, z10);
        }
    }

    public float getMax() {
        return this.f14491j;
    }

    public float getMin() {
        return this.f14492k;
    }

    public float getValue() {
        return this.f14483b;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        float f10 = i10;
        this.f14482a.set(0.0f, 0.0f, f10, i11);
        int i14 = f14472n;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, f10, 0.0f, new int[]{i14, f14473o, i14}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
        this.f14488g = linearGradient;
        this.f14487f.setShader(linearGradient);
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        l7.c p10 = l7.c.p(motionEvent);
        if (p10.n()) {
            this.f14493l = this.f14483b;
        } else {
            c.a j10 = p10.j();
            g(this.f14493l - (j10.f48336d / (f14476r * this.f14489h)), true);
            j10.c();
        }
        p10.s();
        return true;
    }

    public void setChangeListener(a aVar) {
        this.f14484c = aVar;
    }

    public void setMax(float f10) {
        this.f14491j = f10;
    }

    public void setMin(float f10) {
        this.f14492k = f10;
    }

    public void setValue(float f10) {
        g(f10, false);
    }

    public RadioScrollSlider(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f();
        this.f14482a = new RectF();
        this.f14483b = 0.0f;
        this.f14489h = 1.0f;
        this.f14490i = new RectF();
        this.f14491j = 360.0f;
        this.f14492k = -360.0f;
        this.f14493l = 0.0f;
        Paint paint = new Paint();
        this.f14485d = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f14485d.setColor(f14479u);
        this.f14485d.setStrokeWidth(this.f14489h * f14474p);
        Paint paint2 = new Paint();
        this.f14486e = paint2;
        paint2.setColor(f14471m);
        this.f14486e.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        Paint paint3 = new Paint();
        this.f14487f = paint3;
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.f14489h = getResources().getDisplayMetrics().density;
        setGravity(17);
        h();
    }

    protected void h() {
    }
}

package androidx.swiperefreshlayout.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.core.util.i;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: CircularProgressDrawable.java */
/* loaded from: classes.dex */
public class b extends Drawable implements Animatable {

    /* renamed from: g  reason: collision with root package name */
    private static final Interpolator f6644g = new LinearInterpolator();

    /* renamed from: h  reason: collision with root package name */
    private static final Interpolator f6645h = new g1.b();

    /* renamed from: i  reason: collision with root package name */
    private static final int[] f6646i = {-16777216};

    /* renamed from: a  reason: collision with root package name */
    private final c f6647a;

    /* renamed from: b  reason: collision with root package name */
    private float f6648b;

    /* renamed from: c  reason: collision with root package name */
    private Resources f6649c;

    /* renamed from: d  reason: collision with root package name */
    private Animator f6650d;

    /* renamed from: e  reason: collision with root package name */
    float f6651e;

    /* renamed from: f  reason: collision with root package name */
    boolean f6652f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CircularProgressDrawable.java */
    /* loaded from: classes.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f6653a;

        a(c cVar) {
            this.f6653a = cVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            b.this.o(floatValue, this.f6653a);
            b.this.b(floatValue, this.f6653a, false);
            b.this.invalidateSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CircularProgressDrawable.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        final RectF f6657a = new RectF();

        /* renamed from: b  reason: collision with root package name */
        final Paint f6658b;

        /* renamed from: c  reason: collision with root package name */
        final Paint f6659c;

        /* renamed from: d  reason: collision with root package name */
        final Paint f6660d;

        /* renamed from: e  reason: collision with root package name */
        float f6661e;

        /* renamed from: f  reason: collision with root package name */
        float f6662f;

        /* renamed from: g  reason: collision with root package name */
        float f6663g;

        /* renamed from: h  reason: collision with root package name */
        float f6664h;

        /* renamed from: i  reason: collision with root package name */
        int[] f6665i;

        /* renamed from: j  reason: collision with root package name */
        int f6666j;

        /* renamed from: k  reason: collision with root package name */
        float f6667k;

        /* renamed from: l  reason: collision with root package name */
        float f6668l;

        /* renamed from: m  reason: collision with root package name */
        float f6669m;

        /* renamed from: n  reason: collision with root package name */
        boolean f6670n;

        /* renamed from: o  reason: collision with root package name */
        Path f6671o;

        /* renamed from: p  reason: collision with root package name */
        float f6672p;

        /* renamed from: q  reason: collision with root package name */
        float f6673q;

        /* renamed from: r  reason: collision with root package name */
        int f6674r;

        /* renamed from: s  reason: collision with root package name */
        int f6675s;

        /* renamed from: t  reason: collision with root package name */
        int f6676t;

        /* renamed from: u  reason: collision with root package name */
        int f6677u;

        c() {
            Paint paint = new Paint();
            this.f6658b = paint;
            Paint paint2 = new Paint();
            this.f6659c = paint2;
            Paint paint3 = new Paint();
            this.f6660d = paint3;
            this.f6661e = 0.0f;
            this.f6662f = 0.0f;
            this.f6663g = 0.0f;
            this.f6664h = 5.0f;
            this.f6672p = 1.0f;
            this.f6676t = LoaderCallbackInterface.INIT_FAILED;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        void A() {
            this.f6667k = this.f6661e;
            this.f6668l = this.f6662f;
            this.f6669m = this.f6663g;
        }

        void a(Canvas canvas, Rect rect) {
            RectF rectF = this.f6657a;
            float f10 = this.f6673q;
            float f11 = (this.f6664h / 2.0f) + f10;
            if (f10 <= 0.0f) {
                f11 = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.f6674r * this.f6672p) / 2.0f, this.f6664h / 2.0f);
            }
            rectF.set(rect.centerX() - f11, rect.centerY() - f11, rect.centerX() + f11, rect.centerY() + f11);
            float f12 = this.f6661e;
            float f13 = this.f6663g;
            float f14 = (f12 + f13) * 360.0f;
            float f15 = ((this.f6662f + f13) * 360.0f) - f14;
            this.f6658b.setColor(this.f6677u);
            this.f6658b.setAlpha(this.f6676t);
            float f16 = this.f6664h / 2.0f;
            rectF.inset(f16, f16);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f6660d);
            float f17 = -f16;
            rectF.inset(f17, f17);
            canvas.drawArc(rectF, f14, f15, false, this.f6658b);
            b(canvas, f14, f15, rectF);
        }

        void b(Canvas canvas, float f10, float f11, RectF rectF) {
            if (this.f6670n) {
                Path path = this.f6671o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f6671o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                this.f6671o.moveTo(0.0f, 0.0f);
                this.f6671o.lineTo(this.f6674r * this.f6672p, 0.0f);
                Path path3 = this.f6671o;
                float f12 = this.f6672p;
                path3.lineTo((this.f6674r * f12) / 2.0f, this.f6675s * f12);
                this.f6671o.offset(((Math.min(rectF.width(), rectF.height()) / 2.0f) + rectF.centerX()) - ((this.f6674r * this.f6672p) / 2.0f), rectF.centerY() + (this.f6664h / 2.0f));
                this.f6671o.close();
                this.f6659c.setColor(this.f6677u);
                this.f6659c.setAlpha(this.f6676t);
                canvas.save();
                canvas.rotate(f10 + f11, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f6671o, this.f6659c);
                canvas.restore();
            }
        }

        int c() {
            return this.f6676t;
        }

        float d() {
            return this.f6662f;
        }

        int e() {
            return this.f6665i[f()];
        }

        int f() {
            return (this.f6666j + 1) % this.f6665i.length;
        }

        float g() {
            return this.f6661e;
        }

        int h() {
            return this.f6665i[this.f6666j];
        }

        float i() {
            return this.f6668l;
        }

        float j() {
            return this.f6669m;
        }

        float k() {
            return this.f6667k;
        }

        void l() {
            t(f());
        }

        void m() {
            this.f6667k = 0.0f;
            this.f6668l = 0.0f;
            this.f6669m = 0.0f;
            y(0.0f);
            v(0.0f);
            w(0.0f);
        }

        void n(int i10) {
            this.f6676t = i10;
        }

        void o(float f10, float f11) {
            this.f6674r = (int) f10;
            this.f6675s = (int) f11;
        }

        void p(float f10) {
            if (f10 != this.f6672p) {
                this.f6672p = f10;
            }
        }

        void q(float f10) {
            this.f6673q = f10;
        }

        void r(int i10) {
            this.f6677u = i10;
        }

        void s(ColorFilter colorFilter) {
            this.f6658b.setColorFilter(colorFilter);
        }

        void t(int i10) {
            this.f6666j = i10;
            this.f6677u = this.f6665i[i10];
        }

        void u(int[] iArr) {
            this.f6665i = iArr;
            t(0);
        }

        void v(float f10) {
            this.f6662f = f10;
        }

        void w(float f10) {
            this.f6663g = f10;
        }

        void x(boolean z10) {
            if (this.f6670n != z10) {
                this.f6670n = z10;
            }
        }

        void y(float f10) {
            this.f6661e = f10;
        }

        void z(float f10) {
            this.f6664h = f10;
            this.f6658b.setStrokeWidth(f10);
        }
    }

    public b(Context context) {
        this.f6649c = ((Context) i.g(context)).getResources();
        c cVar = new c();
        this.f6647a = cVar;
        cVar.u(f6646i);
        l(2.5f);
        n();
    }

    private void a(float f10, c cVar) {
        o(f10, cVar);
        cVar.y(cVar.k() + (((cVar.i() - 0.01f) - cVar.k()) * f10));
        cVar.v(cVar.i());
        cVar.w(cVar.j() + ((((float) (Math.floor(cVar.j() / 0.8f) + 1.0d)) - cVar.j()) * f10));
    }

    private int c(float f10, int i10, int i11) {
        int i12 = (i10 >> 24) & LoaderCallbackInterface.INIT_FAILED;
        int i13 = (i10 >> 16) & LoaderCallbackInterface.INIT_FAILED;
        int i14 = (i10 >> 8) & LoaderCallbackInterface.INIT_FAILED;
        int i15 = i10 & LoaderCallbackInterface.INIT_FAILED;
        return ((i12 + ((int) ((((i11 >> 24) & LoaderCallbackInterface.INIT_FAILED) - i12) * f10))) << 24) | ((i13 + ((int) ((((i11 >> 16) & LoaderCallbackInterface.INIT_FAILED) - i13) * f10))) << 16) | ((i14 + ((int) ((((i11 >> 8) & LoaderCallbackInterface.INIT_FAILED) - i14) * f10))) << 8) | (i15 + ((int) (f10 * ((i11 & LoaderCallbackInterface.INIT_FAILED) - i15))));
    }

    private void i(float f10) {
        this.f6648b = f10;
    }

    private void j(float f10, float f11, float f12, float f13) {
        c cVar = this.f6647a;
        float f14 = this.f6649c.getDisplayMetrics().density;
        cVar.z(f11 * f14);
        cVar.q(f10 * f14);
        cVar.t(0);
        cVar.o(f12 * f14, f13 * f14);
    }

    private void n() {
        c cVar = this.f6647a;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new a(cVar));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(f6644g);
        ofFloat.addListener(new C0096b(cVar));
        this.f6650d = ofFloat;
    }

    void b(float f10, c cVar, boolean z10) {
        float interpolation;
        float f11;
        if (this.f6652f) {
            a(f10, cVar);
        } else if (f10 != 1.0f || z10) {
            float j10 = cVar.j();
            if (f10 < 0.5f) {
                interpolation = cVar.k();
                f11 = (f6645h.getInterpolation(f10 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float k10 = cVar.k() + 0.79f;
                interpolation = k10 - (((1.0f - f6645h.getInterpolation((f10 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                f11 = k10;
            }
            cVar.y(interpolation);
            cVar.v(f11);
            cVar.w(j10 + (0.20999998f * f10));
            i((f10 + this.f6651e) * 216.0f);
        }
    }

    public void d(boolean z10) {
        this.f6647a.x(z10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f6648b, bounds.exactCenterX(), bounds.exactCenterY());
        this.f6647a.a(canvas, bounds);
        canvas.restore();
    }

    public void e(float f10) {
        this.f6647a.p(f10);
        invalidateSelf();
    }

    public void f(float f10) {
        this.f6647a.q(f10);
        invalidateSelf();
    }

    public void g(int... iArr) {
        this.f6647a.u(iArr);
        this.f6647a.t(0);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f6647a.c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public void h(float f10) {
        this.f6647a.w(f10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f6650d.isRunning();
    }

    public void k(float f10, float f11) {
        this.f6647a.y(f10);
        this.f6647a.v(f11);
        invalidateSelf();
    }

    public void l(float f10) {
        this.f6647a.z(f10);
        invalidateSelf();
    }

    public void m(int i10) {
        if (i10 == 0) {
            j(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            j(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    void o(float f10, c cVar) {
        if (f10 > 0.75f) {
            cVar.r(c((f10 - 0.75f) / 0.25f, cVar.h(), cVar.e()));
        } else {
            cVar.r(cVar.h());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f6647a.n(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f6647a.s(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f6650d.cancel();
        this.f6647a.A();
        if (this.f6647a.d() != this.f6647a.g()) {
            this.f6652f = true;
            this.f6650d.setDuration(666L);
            this.f6650d.start();
            return;
        }
        this.f6647a.t(0);
        this.f6647a.m();
        this.f6650d.setDuration(1332L);
        this.f6650d.start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f6650d.cancel();
        i(0.0f);
        this.f6647a.x(false);
        this.f6647a.t(0);
        this.f6647a.m();
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CircularProgressDrawable.java */
    /* renamed from: androidx.swiperefreshlayout.widget.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0096b implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f6655a;

        C0096b(c cVar) {
            this.f6655a = cVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            b.this.b(1.0f, this.f6655a, true);
            this.f6655a.A();
            this.f6655a.l();
            b bVar = b.this;
            if (bVar.f6652f) {
                bVar.f6652f = false;
                animator.cancel();
                animator.setDuration(1332L);
                animator.start();
                this.f6655a.x(false);
                return;
            }
            bVar.f6651e += 1.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            b.this.f6651e = 0.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }
    }
}

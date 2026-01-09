package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.core.view.g1;
import androidx.recyclerview.widget.RecyclerView;
import org.opencv.android.LoaderCallbackInterface;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FastScroller.java */
/* loaded from: classes.dex */
public class j extends RecyclerView.n implements RecyclerView.s {
    private static final int[] D = {16842919};
    private static final int[] E = new int[0];
    int A;
    private final Runnable B;
    private final RecyclerView.t C;

    /* renamed from: a  reason: collision with root package name */
    private final int f6390a;

    /* renamed from: b  reason: collision with root package name */
    private final int f6391b;

    /* renamed from: c  reason: collision with root package name */
    final StateListDrawable f6392c;

    /* renamed from: d  reason: collision with root package name */
    final Drawable f6393d;

    /* renamed from: e  reason: collision with root package name */
    private final int f6394e;

    /* renamed from: f  reason: collision with root package name */
    private final int f6395f;

    /* renamed from: g  reason: collision with root package name */
    private final StateListDrawable f6396g;

    /* renamed from: h  reason: collision with root package name */
    private final Drawable f6397h;

    /* renamed from: i  reason: collision with root package name */
    private final int f6398i;

    /* renamed from: j  reason: collision with root package name */
    private final int f6399j;

    /* renamed from: k  reason: collision with root package name */
    int f6400k;

    /* renamed from: l  reason: collision with root package name */
    int f6401l;

    /* renamed from: m  reason: collision with root package name */
    float f6402m;

    /* renamed from: n  reason: collision with root package name */
    int f6403n;

    /* renamed from: o  reason: collision with root package name */
    int f6404o;

    /* renamed from: p  reason: collision with root package name */
    float f6405p;

    /* renamed from: s  reason: collision with root package name */
    private RecyclerView f6408s;

    /* renamed from: z  reason: collision with root package name */
    final ValueAnimator f6415z;

    /* renamed from: q  reason: collision with root package name */
    private int f6406q = 0;

    /* renamed from: r  reason: collision with root package name */
    private int f6407r = 0;

    /* renamed from: t  reason: collision with root package name */
    private boolean f6409t = false;

    /* renamed from: u  reason: collision with root package name */
    private boolean f6410u = false;

    /* renamed from: v  reason: collision with root package name */
    private int f6411v = 0;

    /* renamed from: w  reason: collision with root package name */
    private int f6412w = 0;

    /* renamed from: x  reason: collision with root package name */
    private final int[] f6413x = new int[2];

    /* renamed from: y  reason: collision with root package name */
    private final int[] f6414y = new int[2];

    /* compiled from: FastScroller.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.m(500);
        }
    }

    /* compiled from: FastScroller.java */
    /* loaded from: classes.dex */
    class b extends RecyclerView.t {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void b(RecyclerView recyclerView, int i10, int i11) {
            j.this.x(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    /* compiled from: FastScroller.java */
    /* loaded from: classes.dex */
    private class c extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private boolean f6418a = false;

        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f6418a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f6418a) {
                this.f6418a = false;
            } else if (((Float) j.this.f6415z.getAnimatedValue()).floatValue() == 0.0f) {
                j jVar = j.this;
                jVar.A = 0;
                jVar.u(0);
            } else {
                j jVar2 = j.this;
                jVar2.A = 2;
                jVar2.r();
            }
        }
    }

    /* compiled from: FastScroller.java */
    /* loaded from: classes.dex */
    private class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            j.this.f6392c.setAlpha(floatValue);
            j.this.f6393d.setAlpha(floatValue);
            j.this.r();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i10, int i11, int i12) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f6415z = ofFloat;
        this.A = 0;
        this.B = new a();
        this.C = new b();
        this.f6392c = stateListDrawable;
        this.f6393d = drawable;
        this.f6396g = stateListDrawable2;
        this.f6397h = drawable2;
        this.f6394e = Math.max(i10, stateListDrawable.getIntrinsicWidth());
        this.f6395f = Math.max(i10, drawable.getIntrinsicWidth());
        this.f6398i = Math.max(i10, stateListDrawable2.getIntrinsicWidth());
        this.f6399j = Math.max(i10, drawable2.getIntrinsicWidth());
        this.f6390a = i11;
        this.f6391b = i12;
        stateListDrawable.setAlpha(LoaderCallbackInterface.INIT_FAILED);
        drawable.setAlpha(LoaderCallbackInterface.INIT_FAILED);
        ofFloat.addListener(new c());
        ofFloat.addUpdateListener(new d());
        f(recyclerView);
    }

    private void g() {
        this.f6408s.removeCallbacks(this.B);
    }

    private void h() {
        this.f6408s.h1(this);
        this.f6408s.j1(this);
        this.f6408s.k1(this.C);
        g();
    }

    private void i(Canvas canvas) {
        int i10 = this.f6407r;
        int i11 = this.f6398i;
        int i12 = i10 - i11;
        int i13 = this.f6404o;
        int i14 = this.f6403n;
        int i15 = i13 - (i14 / 2);
        this.f6396g.setBounds(0, 0, i14, i11);
        this.f6397h.setBounds(0, 0, this.f6406q, this.f6399j);
        canvas.translate(0.0f, i12);
        this.f6397h.draw(canvas);
        canvas.translate(i15, 0.0f);
        this.f6396g.draw(canvas);
        canvas.translate(-i15, -i12);
    }

    private void j(Canvas canvas) {
        int i10 = this.f6406q;
        int i11 = this.f6394e;
        int i12 = i10 - i11;
        int i13 = this.f6401l;
        int i14 = this.f6400k;
        int i15 = i13 - (i14 / 2);
        this.f6392c.setBounds(0, 0, i11, i14);
        this.f6393d.setBounds(0, 0, this.f6395f, this.f6407r);
        if (o()) {
            this.f6393d.draw(canvas);
            canvas.translate(this.f6394e, i15);
            canvas.scale(-1.0f, 1.0f);
            this.f6392c.draw(canvas);
            canvas.scale(-1.0f, 1.0f);
            canvas.translate(-this.f6394e, -i15);
            return;
        }
        canvas.translate(i12, 0.0f);
        this.f6393d.draw(canvas);
        canvas.translate(0.0f, i15);
        this.f6392c.draw(canvas);
        canvas.translate(-i12, -i15);
    }

    private int[] k() {
        int[] iArr = this.f6414y;
        int i10 = this.f6391b;
        iArr[0] = i10;
        iArr[1] = this.f6406q - i10;
        return iArr;
    }

    private int[] l() {
        int[] iArr = this.f6413x;
        int i10 = this.f6391b;
        iArr[0] = i10;
        iArr[1] = this.f6407r - i10;
        return iArr;
    }

    private void n(float f10) {
        int[] k10 = k();
        float max = Math.max(k10[0], Math.min(k10[1], f10));
        if (Math.abs(this.f6404o - max) < 2.0f) {
            return;
        }
        int t10 = t(this.f6405p, max, k10, this.f6408s.computeHorizontalScrollRange(), this.f6408s.computeHorizontalScrollOffset(), this.f6406q);
        if (t10 != 0) {
            this.f6408s.scrollBy(t10, 0);
        }
        this.f6405p = max;
    }

    private boolean o() {
        if (g1.B(this.f6408s) == 1) {
            return true;
        }
        return false;
    }

    private void s(int i10) {
        g();
        this.f6408s.postDelayed(this.B, i10);
    }

    private int t(float f10, float f11, int[] iArr, int i10, int i11, int i12) {
        int i13 = iArr[1] - iArr[0];
        if (i13 == 0) {
            return 0;
        }
        int i14 = i10 - i12;
        int i15 = (int) (((f11 - f10) / i13) * i14);
        int i16 = i11 + i15;
        if (i16 >= i14 || i16 < 0) {
            return 0;
        }
        return i15;
    }

    private void v() {
        this.f6408s.h(this);
        this.f6408s.k(this);
        this.f6408s.l(this.C);
    }

    private void y(float f10) {
        int[] l10 = l();
        float max = Math.max(l10[0], Math.min(l10[1], f10));
        if (Math.abs(this.f6401l - max) < 2.0f) {
            return;
        }
        int t10 = t(this.f6402m, max, l10, this.f6408s.computeVerticalScrollRange(), this.f6408s.computeVerticalScrollOffset(), this.f6407r);
        if (t10 != 0) {
            this.f6408s.scrollBy(0, t10);
        }
        this.f6402m = max;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f6411v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean q10 = q(motionEvent.getX(), motionEvent.getY());
            boolean p10 = p(motionEvent.getX(), motionEvent.getY());
            if (q10 || p10) {
                if (p10) {
                    this.f6412w = 1;
                    this.f6405p = (int) motionEvent.getX();
                } else if (q10) {
                    this.f6412w = 2;
                    this.f6402m = (int) motionEvent.getY();
                }
                u(2);
            }
        } else if (motionEvent.getAction() == 1 && this.f6411v == 2) {
            this.f6402m = 0.0f;
            this.f6405p = 0.0f;
            u(1);
            this.f6412w = 0;
        } else if (motionEvent.getAction() == 2 && this.f6411v == 2) {
            w();
            if (this.f6412w == 1) {
                n(motionEvent.getX());
            }
            if (this.f6412w == 2) {
                y(motionEvent.getY());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public boolean c(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i10 = this.f6411v;
        if (i10 == 1) {
            boolean q10 = q(motionEvent.getX(), motionEvent.getY());
            boolean p10 = p(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!q10 && !p10) {
                return false;
            }
            if (p10) {
                this.f6412w = 1;
                this.f6405p = (int) motionEvent.getX();
            } else if (q10) {
                this.f6412w = 2;
                this.f6402m = (int) motionEvent.getY();
            }
            u(2);
        } else if (i10 != 2) {
            return false;
        }
        return true;
    }

    public void f(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f6408s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            h();
        }
        this.f6408s = recyclerView;
        if (recyclerView != null) {
            v();
        }
    }

    void m(int i10) {
        int i11 = this.A;
        if (i11 != 1) {
            if (i11 != 2) {
                return;
            }
        } else {
            this.f6415z.cancel();
        }
        this.A = 3;
        ValueAnimator valueAnimator = this.f6415z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f6415z.setDuration(i10);
        this.f6415z.start();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
        if (this.f6406q == this.f6408s.getWidth() && this.f6407r == this.f6408s.getHeight()) {
            if (this.A != 0) {
                if (this.f6409t) {
                    j(canvas);
                }
                if (this.f6410u) {
                    i(canvas);
                    return;
                }
                return;
            }
            return;
        }
        this.f6406q = this.f6408s.getWidth();
        this.f6407r = this.f6408s.getHeight();
        u(0);
    }

    boolean p(float f10, float f11) {
        if (f11 >= this.f6407r - this.f6398i) {
            int i10 = this.f6404o;
            int i11 = this.f6403n;
            if (f10 >= i10 - (i11 / 2) && f10 <= i10 + (i11 / 2)) {
                return true;
            }
        }
        return false;
    }

    boolean q(float f10, float f11) {
        if (!o() ? f10 >= this.f6406q - this.f6394e : f10 <= this.f6394e) {
            int i10 = this.f6401l;
            int i11 = this.f6400k;
            if (f11 >= i10 - (i11 / 2) && f11 <= i10 + (i11 / 2)) {
                return true;
            }
        }
        return false;
    }

    void r() {
        this.f6408s.invalidate();
    }

    void u(int i10) {
        if (i10 == 2 && this.f6411v != 2) {
            this.f6392c.setState(D);
            g();
        }
        if (i10 == 0) {
            r();
        } else {
            w();
        }
        if (this.f6411v == 2 && i10 != 2) {
            this.f6392c.setState(E);
            s(1200);
        } else if (i10 == 1) {
            s(1500);
        }
        this.f6411v = i10;
    }

    public void w() {
        int i10 = this.A;
        if (i10 != 0) {
            if (i10 == 3) {
                this.f6415z.cancel();
            } else {
                return;
            }
        }
        this.A = 1;
        ValueAnimator valueAnimator = this.f6415z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f6415z.setDuration(500L);
        this.f6415z.setStartDelay(0L);
        this.f6415z.start();
    }

    void x(int i10, int i11) {
        boolean z10;
        boolean z11;
        int computeVerticalScrollRange = this.f6408s.computeVerticalScrollRange();
        int i12 = this.f6407r;
        if (computeVerticalScrollRange - i12 > 0 && i12 >= this.f6390a) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f6409t = z10;
        int computeHorizontalScrollRange = this.f6408s.computeHorizontalScrollRange();
        int i13 = this.f6406q;
        if (computeHorizontalScrollRange - i13 > 0 && i13 >= this.f6390a) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f6410u = z11;
        boolean z12 = this.f6409t;
        if (!z12 && !z11) {
            if (this.f6411v != 0) {
                u(0);
                return;
            }
            return;
        }
        if (z12) {
            float f10 = i12;
            this.f6401l = (int) ((f10 * (i11 + (f10 / 2.0f))) / computeVerticalScrollRange);
            this.f6400k = Math.min(i12, (i12 * i12) / computeVerticalScrollRange);
        }
        if (this.f6410u) {
            float f11 = i13;
            this.f6404o = (int) ((f11 * (i10 + (f11 / 2.0f))) / computeHorizontalScrollRange);
            this.f6403n = Math.min(i13, (i13 * i13) / computeHorizontalScrollRange);
        }
        int i14 = this.f6411v;
        if (i14 == 0 || i14 == 1) {
            u(1);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public void e(boolean z10) {
    }
}

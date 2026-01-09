package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.view.g1;
/* compiled from: AutoScrollHelper.java */
/* loaded from: classes.dex */
public abstract class a implements View.OnTouchListener {

    /* renamed from: r  reason: collision with root package name */
    private static final int f5032r = ViewConfiguration.getTapTimeout();

    /* renamed from: c  reason: collision with root package name */
    final View f5035c;

    /* renamed from: d  reason: collision with root package name */
    private Runnable f5036d;

    /* renamed from: g  reason: collision with root package name */
    private int f5039g;

    /* renamed from: h  reason: collision with root package name */
    private int f5040h;

    /* renamed from: l  reason: collision with root package name */
    private boolean f5044l;

    /* renamed from: m  reason: collision with root package name */
    boolean f5045m;

    /* renamed from: n  reason: collision with root package name */
    boolean f5046n;

    /* renamed from: o  reason: collision with root package name */
    boolean f5047o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f5048p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f5049q;

    /* renamed from: a  reason: collision with root package name */
    final C0065a f5033a = new C0065a();

    /* renamed from: b  reason: collision with root package name */
    private final Interpolator f5034b = new AccelerateInterpolator();

    /* renamed from: e  reason: collision with root package name */
    private float[] f5037e = {0.0f, 0.0f};

    /* renamed from: f  reason: collision with root package name */
    private float[] f5038f = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: i  reason: collision with root package name */
    private float[] f5041i = {0.0f, 0.0f};

    /* renamed from: j  reason: collision with root package name */
    private float[] f5042j = {0.0f, 0.0f};

    /* renamed from: k  reason: collision with root package name */
    private float[] f5043k = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AutoScrollHelper.java */
    /* renamed from: androidx.core.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0065a {

        /* renamed from: a  reason: collision with root package name */
        private int f5050a;

        /* renamed from: b  reason: collision with root package name */
        private int f5051b;

        /* renamed from: c  reason: collision with root package name */
        private float f5052c;

        /* renamed from: d  reason: collision with root package name */
        private float f5053d;

        /* renamed from: j  reason: collision with root package name */
        private float f5059j;

        /* renamed from: k  reason: collision with root package name */
        private int f5060k;

        /* renamed from: e  reason: collision with root package name */
        private long f5054e = Long.MIN_VALUE;

        /* renamed from: i  reason: collision with root package name */
        private long f5058i = -1;

        /* renamed from: f  reason: collision with root package name */
        private long f5055f = 0;

        /* renamed from: g  reason: collision with root package name */
        private int f5056g = 0;

        /* renamed from: h  reason: collision with root package name */
        private int f5057h = 0;

        C0065a() {
        }

        private float e(long j10) {
            long j11 = this.f5054e;
            if (j10 < j11) {
                return 0.0f;
            }
            long j12 = this.f5058i;
            if (j12 >= 0 && j10 >= j12) {
                float f10 = this.f5059j;
                return (1.0f - f10) + (f10 * a.e(((float) (j10 - j12)) / this.f5060k, 0.0f, 1.0f));
            }
            return a.e(((float) (j10 - j11)) / this.f5050a, 0.0f, 1.0f) * 0.5f;
        }

        private float g(float f10) {
            return ((-4.0f) * f10 * f10) + (f10 * 4.0f);
        }

        public void a() {
            if (this.f5055f != 0) {
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float g10 = g(e(currentAnimationTimeMillis));
                this.f5055f = currentAnimationTimeMillis;
                float f10 = ((float) (currentAnimationTimeMillis - this.f5055f)) * g10;
                this.f5056g = (int) (this.f5052c * f10);
                this.f5057h = (int) (f10 * this.f5053d);
                return;
            }
            throw new RuntimeException("Cannot compute scroll delta before calling start()");
        }

        public int b() {
            return this.f5056g;
        }

        public int c() {
            return this.f5057h;
        }

        public int d() {
            float f10 = this.f5052c;
            return (int) (f10 / Math.abs(f10));
        }

        public int f() {
            float f10 = this.f5053d;
            return (int) (f10 / Math.abs(f10));
        }

        public boolean h() {
            if (this.f5058i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f5058i + this.f5060k) {
                return true;
            }
            return false;
        }

        public void i() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f5060k = a.f((int) (currentAnimationTimeMillis - this.f5054e), 0, this.f5051b);
            this.f5059j = e(currentAnimationTimeMillis);
            this.f5058i = currentAnimationTimeMillis;
        }

        public void j(int i10) {
            this.f5051b = i10;
        }

        public void k(int i10) {
            this.f5050a = i10;
        }

        public void l(float f10, float f11) {
            this.f5052c = f10;
            this.f5053d = f11;
        }

        public void m() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f5054e = currentAnimationTimeMillis;
            this.f5058i = -1L;
            this.f5055f = currentAnimationTimeMillis;
            this.f5059j = 0.5f;
            this.f5056g = 0;
            this.f5057h = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AutoScrollHelper.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (!aVar.f5047o) {
                return;
            }
            if (aVar.f5045m) {
                aVar.f5045m = false;
                aVar.f5033a.m();
            }
            C0065a c0065a = a.this.f5033a;
            if (!c0065a.h() && a.this.u()) {
                a aVar2 = a.this;
                if (aVar2.f5046n) {
                    aVar2.f5046n = false;
                    aVar2.c();
                }
                c0065a.a();
                a.this.j(c0065a.b(), c0065a.c());
                g1.h0(a.this.f5035c, this);
                return;
            }
            a.this.f5047o = false;
        }
    }

    public a(View view) {
        this.f5035c = view;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = (int) ((1575.0f * f10) + 0.5f);
        o(f11, f11);
        float f12 = (int) ((f10 * 315.0f) + 0.5f);
        p(f12, f12);
        l(1);
        n(Float.MAX_VALUE, Float.MAX_VALUE);
        s(0.2f, 0.2f);
        t(1.0f, 1.0f);
        k(f5032r);
        r(500);
        q(500);
    }

    private float d(int i10, float f10, float f11, float f12) {
        float h10 = h(this.f5037e[i10], f11, this.f5038f[i10], f10);
        int i11 = (h10 > 0.0f ? 1 : (h10 == 0.0f ? 0 : -1));
        if (i11 == 0) {
            return 0.0f;
        }
        float f13 = this.f5041i[i10];
        float f14 = this.f5042j[i10];
        float f15 = this.f5043k[i10];
        float f16 = f13 * f12;
        if (i11 > 0) {
            return e(h10 * f16, f14, f15);
        }
        return -e((-h10) * f16, f14, f15);
    }

    static float e(float f10, float f11, float f12) {
        if (f10 > f12) {
            return f12;
        }
        if (f10 < f11) {
            return f11;
        }
        return f10;
    }

    static int f(int i10, int i11, int i12) {
        if (i10 > i12) {
            return i12;
        }
        if (i10 < i11) {
            return i11;
        }
        return i10;
    }

    private float g(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        int i10 = this.f5039g;
        if (i10 != 0 && i10 != 1) {
            if (i10 == 2 && f10 < 0.0f) {
                return f10 / (-f11);
            }
        } else if (f10 < f11) {
            if (f10 >= 0.0f) {
                return 1.0f - (f10 / f11);
            }
            if (this.f5047o && i10 == 1) {
                return 1.0f;
            }
        }
        return 0.0f;
    }

    private float h(float f10, float f11, float f12, float f13) {
        float interpolation;
        float e10 = e(f10 * f11, 0.0f, f12);
        float g10 = g(f11 - f13, e10) - g(f13, e10);
        if (g10 < 0.0f) {
            interpolation = -this.f5034b.getInterpolation(-g10);
        } else if (g10 <= 0.0f) {
            return 0.0f;
        } else {
            interpolation = this.f5034b.getInterpolation(g10);
        }
        return e(interpolation, -1.0f, 1.0f);
    }

    private void i() {
        if (this.f5045m) {
            this.f5047o = false;
        } else {
            this.f5033a.i();
        }
    }

    private void v() {
        int i10;
        if (this.f5036d == null) {
            this.f5036d = new b();
        }
        this.f5047o = true;
        this.f5045m = true;
        if (!this.f5044l && (i10 = this.f5040h) > 0) {
            g1.i0(this.f5035c, this.f5036d, i10);
        } else {
            this.f5036d.run();
        }
        this.f5044l = true;
    }

    public abstract boolean a(int i10);

    public abstract boolean b(int i10);

    void c() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f5035c.onTouchEvent(obtain);
        obtain.recycle();
    }

    public abstract void j(int i10, int i11);

    public a k(int i10) {
        this.f5040h = i10;
        return this;
    }

    public a l(int i10) {
        this.f5039g = i10;
        return this;
    }

    public a m(boolean z10) {
        if (this.f5048p && !z10) {
            i();
        }
        this.f5048p = z10;
        return this;
    }

    public a n(float f10, float f11) {
        float[] fArr = this.f5038f;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    public a o(float f10, float f11) {
        float[] fArr = this.f5043k;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0013, code lost:
        if (r0 != 3) goto L12;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            boolean r0 = r5.f5048p
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r7.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1a
            if (r0 == r2) goto L16
            r3 = 2
            if (r0 == r3) goto L1e
            r6 = 3
            if (r0 == r6) goto L16
            goto L58
        L16:
            r5.i()
            goto L58
        L1a:
            r5.f5046n = r2
            r5.f5044l = r1
        L1e:
            float r0 = r7.getX()
            int r3 = r6.getWidth()
            float r3 = (float) r3
            android.view.View r4 = r5.f5035c
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r0 = r5.d(r1, r0, r3, r4)
            float r7 = r7.getY()
            int r6 = r6.getHeight()
            float r6 = (float) r6
            android.view.View r3 = r5.f5035c
            int r3 = r3.getHeight()
            float r3 = (float) r3
            float r6 = r5.d(r2, r7, r6, r3)
            androidx.core.widget.a$a r7 = r5.f5033a
            r7.l(r0, r6)
            boolean r6 = r5.f5047o
            if (r6 != 0) goto L58
            boolean r6 = r5.u()
            if (r6 == 0) goto L58
            r5.v()
        L58:
            boolean r6 = r5.f5049q
            if (r6 == 0) goto L61
            boolean r6 = r5.f5047o
            if (r6 == 0) goto L61
            r1 = r2
        L61:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.a.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public a p(float f10, float f11) {
        float[] fArr = this.f5042j;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    public a q(int i10) {
        this.f5033a.j(i10);
        return this;
    }

    public a r(int i10) {
        this.f5033a.k(i10);
        return this;
    }

    public a s(float f10, float f11) {
        float[] fArr = this.f5037e;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    public a t(float f10, float f11) {
        float[] fArr = this.f5041i;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    boolean u() {
        C0065a c0065a = this.f5033a;
        int f10 = c0065a.f();
        int d10 = c0065a.d();
        if ((f10 != 0 && b(f10)) || (d10 != 0 && a(d10))) {
            return true;
        }
        return false;
    }
}

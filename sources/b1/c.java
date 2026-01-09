package b1;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.core.view.g1;
import java.util.Arrays;
/* compiled from: ViewDragHelper.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: x  reason: collision with root package name */
    private static final Interpolator f7504x = new a();

    /* renamed from: a  reason: collision with root package name */
    private int f7505a;

    /* renamed from: b  reason: collision with root package name */
    private int f7506b;

    /* renamed from: d  reason: collision with root package name */
    private float[] f7508d;

    /* renamed from: e  reason: collision with root package name */
    private float[] f7509e;

    /* renamed from: f  reason: collision with root package name */
    private float[] f7510f;

    /* renamed from: g  reason: collision with root package name */
    private float[] f7511g;

    /* renamed from: h  reason: collision with root package name */
    private int[] f7512h;

    /* renamed from: i  reason: collision with root package name */
    private int[] f7513i;

    /* renamed from: j  reason: collision with root package name */
    private int[] f7514j;

    /* renamed from: k  reason: collision with root package name */
    private int f7515k;

    /* renamed from: l  reason: collision with root package name */
    private VelocityTracker f7516l;

    /* renamed from: m  reason: collision with root package name */
    private float f7517m;

    /* renamed from: n  reason: collision with root package name */
    private float f7518n;

    /* renamed from: o  reason: collision with root package name */
    private int f7519o;

    /* renamed from: p  reason: collision with root package name */
    private final int f7520p;

    /* renamed from: q  reason: collision with root package name */
    private int f7521q;

    /* renamed from: r  reason: collision with root package name */
    private OverScroller f7522r;

    /* renamed from: s  reason: collision with root package name */
    private final AbstractC0113c f7523s;

    /* renamed from: t  reason: collision with root package name */
    private View f7524t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f7525u;

    /* renamed from: v  reason: collision with root package name */
    private final ViewGroup f7526v;

    /* renamed from: c  reason: collision with root package name */
    private int f7507c = -1;

    /* renamed from: w  reason: collision with root package name */
    private final Runnable f7527w = new b();

    /* compiled from: ViewDragHelper.java */
    /* loaded from: classes.dex */
    class a implements Interpolator {
        a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* compiled from: ViewDragHelper.java */
    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.K(0);
        }
    }

    private c(Context context, ViewGroup viewGroup, AbstractC0113c abstractC0113c) {
        if (viewGroup != null) {
            if (abstractC0113c != null) {
                this.f7526v = viewGroup;
                this.f7523s = abstractC0113c;
                ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
                int i10 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
                this.f7520p = i10;
                this.f7519o = i10;
                this.f7506b = viewConfiguration.getScaledTouchSlop();
                this.f7517m = viewConfiguration.getScaledMaximumFlingVelocity();
                this.f7518n = viewConfiguration.getScaledMinimumFlingVelocity();
                this.f7522r = new OverScroller(context, f7504x);
                return;
            }
            throw new IllegalArgumentException("Callback may not be null");
        }
        throw new IllegalArgumentException("Parent view may not be null");
    }

    private boolean D(int i10) {
        if (!C(i10)) {
            Log.e("ViewDragHelper", "Ignoring pointerId=" + i10 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
            return false;
        }
        return true;
    }

    private void G() {
        this.f7516l.computeCurrentVelocity(1000, this.f7517m);
        p(g(this.f7516l.getXVelocity(this.f7507c), this.f7518n, this.f7517m), g(this.f7516l.getYVelocity(this.f7507c), this.f7518n, this.f7517m));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [b1.c$c] */
    private void H(float f10, float f11, int i10) {
        boolean c10 = c(f10, f11, i10, 1);
        boolean z10 = c10;
        if (c(f11, f10, i10, 4)) {
            z10 = c10 | true;
        }
        boolean z11 = z10;
        if (c(f10, f11, i10, 2)) {
            z11 = (z10 ? 1 : 0) | true;
        }
        ?? r02 = z11;
        if (c(f11, f10, i10, 8)) {
            r02 = (z11 ? 1 : 0) | true;
        }
        if (r02 != 0) {
            int[] iArr = this.f7513i;
            iArr[i10] = iArr[i10] | r02;
            this.f7523s.f(r02, i10);
        }
    }

    private void I(float f10, float f11, int i10) {
        s(i10);
        float[] fArr = this.f7508d;
        this.f7510f[i10] = f10;
        fArr[i10] = f10;
        float[] fArr2 = this.f7509e;
        this.f7511g[i10] = f11;
        fArr2[i10] = f11;
        this.f7512h[i10] = y((int) f10, (int) f11);
        this.f7515k |= 1 << i10;
    }

    private void J(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            int pointerId = motionEvent.getPointerId(i10);
            if (D(pointerId)) {
                float x10 = motionEvent.getX(i10);
                float y10 = motionEvent.getY(i10);
                this.f7510f[pointerId] = x10;
                this.f7511g[pointerId] = y10;
            }
        }
    }

    private boolean c(float f10, float f11, int i10, int i11) {
        float abs = Math.abs(f10);
        float abs2 = Math.abs(f11);
        if ((this.f7512h[i10] & i11) != i11 || (this.f7521q & i11) == 0 || (this.f7514j[i10] & i11) == i11 || (this.f7513i[i10] & i11) == i11) {
            return false;
        }
        int i12 = this.f7506b;
        if (abs <= i12 && abs2 <= i12) {
            return false;
        }
        if (abs < abs2 * 0.5f && this.f7523s.g(i11)) {
            int[] iArr = this.f7514j;
            iArr[i10] = iArr[i10] | i11;
            return false;
        } else if ((this.f7513i[i10] & i11) != 0 || abs <= this.f7506b) {
            return false;
        } else {
            return true;
        }
    }

    private boolean f(View view, float f10, float f11) {
        boolean z10;
        boolean z11;
        if (view == null) {
            return false;
        }
        if (this.f7523s.d(view) > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f7523s.e(view) > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z10 && z11) {
            int i10 = this.f7506b;
            if ((f10 * f10) + (f11 * f11) <= i10 * i10) {
                return false;
            }
            return true;
        } else if (z10) {
            if (Math.abs(f10) <= this.f7506b) {
                return false;
            }
            return true;
        } else if (!z11 || Math.abs(f11) <= this.f7506b) {
            return false;
        } else {
            return true;
        }
    }

    private float g(float f10, float f11, float f12) {
        float abs = Math.abs(f10);
        if (abs < f11) {
            return 0.0f;
        }
        if (abs > f12) {
            if (f10 <= 0.0f) {
                return -f12;
            }
            return f12;
        }
        return f10;
    }

    private int h(int i10, int i11, int i12) {
        int abs = Math.abs(i10);
        if (abs < i11) {
            return 0;
        }
        if (abs > i12) {
            if (i10 <= 0) {
                return -i12;
            }
            return i12;
        }
        return i10;
    }

    private void i() {
        float[] fArr = this.f7508d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f7509e, 0.0f);
        Arrays.fill(this.f7510f, 0.0f);
        Arrays.fill(this.f7511g, 0.0f);
        Arrays.fill(this.f7512h, 0);
        Arrays.fill(this.f7513i, 0);
        Arrays.fill(this.f7514j, 0);
        this.f7515k = 0;
    }

    private void j(int i10) {
        if (this.f7508d != null && C(i10)) {
            this.f7508d[i10] = 0.0f;
            this.f7509e[i10] = 0.0f;
            this.f7510f[i10] = 0.0f;
            this.f7511g[i10] = 0.0f;
            this.f7512h[i10] = 0;
            this.f7513i[i10] = 0;
            this.f7514j[i10] = 0;
            this.f7515k = (~(1 << i10)) & this.f7515k;
        }
    }

    private int k(int i10, int i11, int i12) {
        int abs;
        if (i10 == 0) {
            return 0;
        }
        int width = this.f7526v.getWidth();
        float f10 = width / 2;
        float q10 = f10 + (q(Math.min(1.0f, Math.abs(i10) / width)) * f10);
        int abs2 = Math.abs(i11);
        if (abs2 > 0) {
            abs = Math.round(Math.abs(q10 / abs2) * 1000.0f) * 4;
        } else {
            abs = (int) (((Math.abs(i10) / i12) + 1.0f) * 256.0f);
        }
        return Math.min(abs, 600);
    }

    private int l(View view, int i10, int i11, int i12, int i13) {
        float f10;
        float f11;
        float f12;
        float f13;
        int h10 = h(i12, (int) this.f7518n, (int) this.f7517m);
        int h11 = h(i13, (int) this.f7518n, (int) this.f7517m);
        int abs = Math.abs(i10);
        int abs2 = Math.abs(i11);
        int abs3 = Math.abs(h10);
        int abs4 = Math.abs(h11);
        int i14 = abs3 + abs4;
        int i15 = abs + abs2;
        if (h10 != 0) {
            f10 = abs3;
            f11 = i14;
        } else {
            f10 = abs;
            f11 = i15;
        }
        float f14 = f10 / f11;
        if (h11 != 0) {
            f12 = abs4;
            f13 = i14;
        } else {
            f12 = abs2;
            f13 = i15;
        }
        return (int) ((k(i10, h10, this.f7523s.d(view)) * f14) + (k(i11, h11, this.f7523s.e(view)) * (f12 / f13)));
    }

    public static c n(ViewGroup viewGroup, float f10, AbstractC0113c abstractC0113c) {
        c o10 = o(viewGroup, abstractC0113c);
        o10.f7506b = (int) (o10.f7506b * (1.0f / f10));
        return o10;
    }

    public static c o(ViewGroup viewGroup, AbstractC0113c abstractC0113c) {
        return new c(viewGroup.getContext(), viewGroup, abstractC0113c);
    }

    private void p(float f10, float f11) {
        this.f7525u = true;
        this.f7523s.l(this.f7524t, f10, f11);
        this.f7525u = false;
        if (this.f7505a == 1) {
            K(0);
        }
    }

    private float q(float f10) {
        return (float) Math.sin((f10 - 0.5f) * 0.47123894f);
    }

    private void r(int i10, int i11, int i12, int i13) {
        int left = this.f7524t.getLeft();
        int top = this.f7524t.getTop();
        if (i12 != 0) {
            i10 = this.f7523s.a(this.f7524t, i10, i12);
            g1.Z(this.f7524t, i10 - left);
        }
        int i14 = i10;
        if (i13 != 0) {
            i11 = this.f7523s.b(this.f7524t, i11, i13);
            g1.a0(this.f7524t, i11 - top);
        }
        int i15 = i11;
        if (i12 != 0 || i13 != 0) {
            this.f7523s.k(this.f7524t, i14, i15, i14 - left, i15 - top);
        }
    }

    private void s(int i10) {
        float[] fArr = this.f7508d;
        if (fArr == null || fArr.length <= i10) {
            int i11 = i10 + 1;
            float[] fArr2 = new float[i11];
            float[] fArr3 = new float[i11];
            float[] fArr4 = new float[i11];
            float[] fArr5 = new float[i11];
            int[] iArr = new int[i11];
            int[] iArr2 = new int[i11];
            int[] iArr3 = new int[i11];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f7509e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f7510f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f7511g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f7512h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f7513i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f7514j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f7508d = fArr2;
            this.f7509e = fArr3;
            this.f7510f = fArr4;
            this.f7511g = fArr5;
            this.f7512h = iArr;
            this.f7513i = iArr2;
            this.f7514j = iArr3;
        }
    }

    private boolean u(int i10, int i11, int i12, int i13) {
        int left = this.f7524t.getLeft();
        int top = this.f7524t.getTop();
        int i14 = i10 - left;
        int i15 = i11 - top;
        if (i14 == 0 && i15 == 0) {
            this.f7522r.abortAnimation();
            K(0);
            return false;
        }
        this.f7522r.startScroll(left, top, i14, i15, l(this.f7524t, i14, i15, i12, i13));
        K(2);
        return true;
    }

    private int y(int i10, int i11) {
        int i12;
        if (i10 < this.f7526v.getLeft() + this.f7519o) {
            i12 = 1;
        } else {
            i12 = 0;
        }
        if (i11 < this.f7526v.getTop() + this.f7519o) {
            i12 |= 4;
        }
        if (i10 > this.f7526v.getRight() - this.f7519o) {
            i12 |= 2;
        }
        if (i11 > this.f7526v.getBottom() - this.f7519o) {
            return i12 | 8;
        }
        return i12;
    }

    public int A() {
        return this.f7505a;
    }

    public boolean B(int i10, int i11) {
        return E(this.f7524t, i10, i11);
    }

    public boolean C(int i10) {
        if (((1 << i10) & this.f7515k) != 0) {
            return true;
        }
        return false;
    }

    public boolean E(View view, int i10, int i11) {
        if (view == null || i10 < view.getLeft() || i10 >= view.getRight() || i11 < view.getTop() || i11 >= view.getBottom()) {
            return false;
        }
        return true;
    }

    public void F(MotionEvent motionEvent) {
        int i10;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f7516l == null) {
            this.f7516l = VelocityTracker.obtain();
        }
        this.f7516l.addMovement(motionEvent);
        int i11 = 0;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                int pointerId = motionEvent.getPointerId(actionIndex);
                                if (this.f7505a == 1 && pointerId == this.f7507c) {
                                    int pointerCount = motionEvent.getPointerCount();
                                    while (true) {
                                        if (i11 < pointerCount) {
                                            int pointerId2 = motionEvent.getPointerId(i11);
                                            if (pointerId2 != this.f7507c) {
                                                View t10 = t((int) motionEvent.getX(i11), (int) motionEvent.getY(i11));
                                                View view = this.f7524t;
                                                if (t10 == view && R(view, pointerId2)) {
                                                    i10 = this.f7507c;
                                                    break;
                                                }
                                            }
                                            i11++;
                                        } else {
                                            i10 = -1;
                                            break;
                                        }
                                    }
                                    if (i10 == -1) {
                                        G();
                                    }
                                }
                                j(pointerId);
                                return;
                            }
                            return;
                        }
                        int pointerId3 = motionEvent.getPointerId(actionIndex);
                        float x10 = motionEvent.getX(actionIndex);
                        float y10 = motionEvent.getY(actionIndex);
                        I(x10, y10, pointerId3);
                        if (this.f7505a == 0) {
                            R(t((int) x10, (int) y10), pointerId3);
                            int i12 = this.f7512h[pointerId3];
                            int i13 = this.f7521q;
                            if ((i12 & i13) != 0) {
                                this.f7523s.h(i12 & i13, pointerId3);
                                return;
                            }
                            return;
                        } else if (B((int) x10, (int) y10)) {
                            R(this.f7524t, pointerId3);
                            return;
                        } else {
                            return;
                        }
                    }
                    if (this.f7505a == 1) {
                        p(0.0f, 0.0f);
                    }
                    a();
                    return;
                } else if (this.f7505a == 1) {
                    if (D(this.f7507c)) {
                        int findPointerIndex = motionEvent.findPointerIndex(this.f7507c);
                        float x11 = motionEvent.getX(findPointerIndex);
                        float y11 = motionEvent.getY(findPointerIndex);
                        float[] fArr = this.f7510f;
                        int i14 = this.f7507c;
                        int i15 = (int) (x11 - fArr[i14]);
                        int i16 = (int) (y11 - this.f7511g[i14]);
                        r(this.f7524t.getLeft() + i15, this.f7524t.getTop() + i16, i15, i16);
                        J(motionEvent);
                        return;
                    }
                    return;
                } else {
                    int pointerCount2 = motionEvent.getPointerCount();
                    while (i11 < pointerCount2) {
                        int pointerId4 = motionEvent.getPointerId(i11);
                        if (D(pointerId4)) {
                            float x12 = motionEvent.getX(i11);
                            float y12 = motionEvent.getY(i11);
                            float f10 = x12 - this.f7508d[pointerId4];
                            float f11 = y12 - this.f7509e[pointerId4];
                            H(f10, f11, pointerId4);
                            if (this.f7505a != 1) {
                                View t11 = t((int) x12, (int) y12);
                                if (f(t11, f10, f11) && R(t11, pointerId4)) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        i11++;
                    }
                    J(motionEvent);
                    return;
                }
            }
            if (this.f7505a == 1) {
                G();
            }
            a();
            return;
        }
        float x13 = motionEvent.getX();
        float y13 = motionEvent.getY();
        int pointerId5 = motionEvent.getPointerId(0);
        View t12 = t((int) x13, (int) y13);
        I(x13, y13, pointerId5);
        R(t12, pointerId5);
        int i17 = this.f7512h[pointerId5];
        int i18 = this.f7521q;
        if ((i17 & i18) != 0) {
            this.f7523s.h(i17 & i18, pointerId5);
        }
    }

    void K(int i10) {
        this.f7526v.removeCallbacks(this.f7527w);
        if (this.f7505a != i10) {
            this.f7505a = i10;
            this.f7523s.j(i10);
            if (this.f7505a == 0) {
                this.f7524t = null;
            }
        }
    }

    public void L(int i10) {
        this.f7519o = i10;
    }

    public void M(int i10) {
        this.f7521q = i10;
    }

    public void N(float f10) {
        this.f7518n = f10;
    }

    public boolean O(int i10, int i11) {
        if (this.f7525u) {
            return u(i10, i11, (int) this.f7516l.getXVelocity(this.f7507c), (int) this.f7516l.getYVelocity(this.f7507c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00dd, code lost:
        if (r12 != r11) goto L58;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean P(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.c.P(android.view.MotionEvent):boolean");
    }

    public boolean Q(View view, int i10, int i11) {
        this.f7524t = view;
        this.f7507c = -1;
        boolean u10 = u(i10, i11, 0, 0);
        if (!u10 && this.f7505a == 0 && this.f7524t != null) {
            this.f7524t = null;
        }
        return u10;
    }

    boolean R(View view, int i10) {
        if (view == this.f7524t && this.f7507c == i10) {
            return true;
        }
        if (view != null && this.f7523s.m(view, i10)) {
            this.f7507c = i10;
            b(view, i10);
            return true;
        }
        return false;
    }

    public void a() {
        this.f7507c = -1;
        i();
        VelocityTracker velocityTracker = this.f7516l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f7516l = null;
        }
    }

    public void b(View view, int i10) {
        if (view.getParent() == this.f7526v) {
            this.f7524t = view;
            this.f7507c = i10;
            this.f7523s.i(view, i10);
            K(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f7526v + ")");
    }

    public boolean d(int i10) {
        int length = this.f7508d.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (e(i10, i11)) {
                return true;
            }
        }
        return false;
    }

    public boolean e(int i10, int i11) {
        boolean z10;
        boolean z11;
        if (!C(i11)) {
            return false;
        }
        if ((i10 & 1) == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if ((i10 & 2) == 2) {
            z11 = true;
        } else {
            z11 = false;
        }
        float f10 = this.f7510f[i11] - this.f7508d[i11];
        float f11 = this.f7511g[i11] - this.f7509e[i11];
        if (z10 && z11) {
            int i12 = this.f7506b;
            if ((f10 * f10) + (f11 * f11) <= i12 * i12) {
                return false;
            }
            return true;
        } else if (z10) {
            if (Math.abs(f10) <= this.f7506b) {
                return false;
            }
            return true;
        } else if (!z11 || Math.abs(f11) <= this.f7506b) {
            return false;
        } else {
            return true;
        }
    }

    public boolean m(boolean z10) {
        if (this.f7505a == 2) {
            boolean computeScrollOffset = this.f7522r.computeScrollOffset();
            int currX = this.f7522r.getCurrX();
            int currY = this.f7522r.getCurrY();
            int left = currX - this.f7524t.getLeft();
            int top = currY - this.f7524t.getTop();
            if (left != 0) {
                g1.Z(this.f7524t, left);
            }
            if (top != 0) {
                g1.a0(this.f7524t, top);
            }
            if (left != 0 || top != 0) {
                this.f7523s.k(this.f7524t, currX, currY, left, top);
            }
            if (computeScrollOffset && currX == this.f7522r.getFinalX() && currY == this.f7522r.getFinalY()) {
                this.f7522r.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                if (z10) {
                    this.f7526v.post(this.f7527w);
                } else {
                    K(0);
                }
            }
        }
        if (this.f7505a != 2) {
            return false;
        }
        return true;
    }

    public View t(int i10, int i11) {
        for (int childCount = this.f7526v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f7526v.getChildAt(this.f7523s.c(childCount));
            if (i10 >= childAt.getLeft() && i10 < childAt.getRight() && i11 >= childAt.getTop() && i11 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public View v() {
        return this.f7524t;
    }

    public int w() {
        return this.f7520p;
    }

    public int x() {
        return this.f7519o;
    }

    public int z() {
        return this.f7506b;
    }

    /* compiled from: ViewDragHelper.java */
    /* renamed from: b1.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0113c {
        public abstract int a(View view, int i10, int i11);

        public abstract int b(View view, int i10, int i11);

        public int d(View view) {
            return 0;
        }

        public int e(View view) {
            return 0;
        }

        public boolean g(int i10) {
            return false;
        }

        public abstract void j(int i10);

        public abstract void k(View view, int i10, int i11, int i12, int i13);

        public abstract void l(View view, float f10, float f11);

        public abstract boolean m(View view, int i10);

        public int c(int i10) {
            return i10;
        }

        public void f(int i10, int i11) {
        }

        public void h(int i10, int i11) {
        }

        public void i(View view, int i10) {
        }
    }
}

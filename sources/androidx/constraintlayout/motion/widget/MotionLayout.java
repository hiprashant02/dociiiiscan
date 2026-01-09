package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.constraintlayout.motion.widget.k;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.y0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes.dex */
public class MotionLayout extends ConstraintLayout implements y0 {

    /* renamed from: u0  reason: collision with root package name */
    public static boolean f4023u0;
    float A;
    private int B;
    int C;
    private int D;
    private boolean E;
    HashMap<View, g> F;
    private long G;
    private float H;
    float I;
    float J;
    private long K;
    float L;
    private boolean M;
    boolean N;
    private d O;
    int P;
    private boolean Q;
    private androidx.constraintlayout.motion.widget.b R;
    boolean S;
    float T;
    float U;
    long V;
    float W;

    /* renamed from: a0  reason: collision with root package name */
    private boolean f4024a0;

    /* renamed from: b0  reason: collision with root package name */
    private ArrayList<h> f4025b0;

    /* renamed from: c0  reason: collision with root package name */
    private ArrayList<h> f4026c0;

    /* renamed from: d0  reason: collision with root package name */
    private ArrayList<h> f4027d0;

    /* renamed from: e0  reason: collision with root package name */
    private CopyOnWriteArrayList<d> f4028e0;

    /* renamed from: f0  reason: collision with root package name */
    private int f4029f0;

    /* renamed from: g0  reason: collision with root package name */
    private float f4030g0;

    /* renamed from: h0  reason: collision with root package name */
    boolean f4031h0;

    /* renamed from: i0  reason: collision with root package name */
    protected boolean f4032i0;

    /* renamed from: j0  reason: collision with root package name */
    float f4033j0;

    /* renamed from: k0  reason: collision with root package name */
    private boolean f4034k0;

    /* renamed from: l0  reason: collision with root package name */
    private c f4035l0;

    /* renamed from: m0  reason: collision with root package name */
    private Runnable f4036m0;

    /* renamed from: n0  reason: collision with root package name */
    private int[] f4037n0;

    /* renamed from: o0  reason: collision with root package name */
    int f4038o0;

    /* renamed from: p0  reason: collision with root package name */
    private int f4039p0;

    /* renamed from: q0  reason: collision with root package name */
    private boolean f4040q0;

    /* renamed from: r0  reason: collision with root package name */
    TransitionState f4041r0;

    /* renamed from: s0  reason: collision with root package name */
    private boolean f4042s0;

    /* renamed from: t0  reason: collision with root package name */
    ArrayList<Integer> f4043t0;

    /* renamed from: y  reason: collision with root package name */
    Interpolator f4044y;

    /* renamed from: z  reason: collision with root package name */
    Interpolator f4045z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public enum TransitionState {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MotionLayout.this.f4035l0.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f4047a;

        static {
            int[] iArr = new int[TransitionState.values().length];
            f4047a = iArr;
            try {
                iArr[TransitionState.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4047a[TransitionState.SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4047a[TransitionState.MOVING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4047a[TransitionState.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c {

        /* renamed from: a  reason: collision with root package name */
        float f4048a = Float.NaN;

        /* renamed from: b  reason: collision with root package name */
        float f4049b = Float.NaN;

        /* renamed from: c  reason: collision with root package name */
        int f4050c = -1;

        /* renamed from: d  reason: collision with root package name */
        int f4051d = -1;

        /* renamed from: e  reason: collision with root package name */
        final String f4052e = "motion.progress";

        /* renamed from: f  reason: collision with root package name */
        final String f4053f = "motion.velocity";

        /* renamed from: g  reason: collision with root package name */
        final String f4054g = "motion.StartState";

        /* renamed from: h  reason: collision with root package name */
        final String f4055h = "motion.EndState";

        c() {
        }

        void a() {
            int i10 = this.f4050c;
            if (i10 != -1 || this.f4051d != -1) {
                if (i10 == -1) {
                    MotionLayout.this.O(this.f4051d);
                } else {
                    int i11 = this.f4051d;
                    if (i11 == -1) {
                        MotionLayout.this.L(i10, -1, -1);
                    } else {
                        MotionLayout.this.M(i10, i11);
                    }
                }
                MotionLayout.this.setState(TransitionState.SETUP);
            }
            if (Float.isNaN(this.f4049b)) {
                if (Float.isNaN(this.f4048a)) {
                    return;
                }
                MotionLayout.this.setProgress(this.f4048a);
                return;
            }
            MotionLayout.this.K(this.f4048a, this.f4049b);
            this.f4048a = Float.NaN;
            this.f4049b = Float.NaN;
            this.f4050c = -1;
            this.f4051d = -1;
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.f4048a);
            bundle.putFloat("motion.velocity", this.f4049b);
            bundle.putInt("motion.StartState", this.f4050c);
            bundle.putInt("motion.EndState", this.f4051d);
            return bundle;
        }

        public void c() {
            this.f4051d = MotionLayout.this.D;
            this.f4050c = MotionLayout.this.B;
            this.f4049b = MotionLayout.this.getVelocity();
            this.f4048a = MotionLayout.this.getProgress();
        }

        public void d(int i10) {
            this.f4051d = i10;
        }

        public void e(float f10) {
            this.f4048a = f10;
        }

        public void f(int i10) {
            this.f4050c = i10;
        }

        public void g(Bundle bundle) {
            this.f4048a = bundle.getFloat("motion.progress");
            this.f4049b = bundle.getFloat("motion.velocity");
            this.f4050c = bundle.getInt("motion.StartState");
            this.f4051d = bundle.getInt("motion.EndState");
        }

        public void h(float f10) {
            this.f4049b = f10;
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        void a(MotionLayout motionLayout, int i10, int i11, float f10);

        void b(MotionLayout motionLayout, int i10);

        void c(MotionLayout motionLayout, int i10, int i11);
    }

    private void G() {
        CopyOnWriteArrayList<d> copyOnWriteArrayList;
        if ((this.O != null || ((copyOnWriteArrayList = this.f4028e0) != null && !copyOnWriteArrayList.isEmpty())) && this.f4030g0 != this.I) {
            if (this.f4029f0 != -1) {
                d dVar = this.O;
                if (dVar != null) {
                    dVar.c(this, this.B, this.D);
                }
                CopyOnWriteArrayList<d> copyOnWriteArrayList2 = this.f4028e0;
                if (copyOnWriteArrayList2 != null) {
                    Iterator<d> it2 = copyOnWriteArrayList2.iterator();
                    while (it2.hasNext()) {
                        it2.next().c(this, this.B, this.D);
                    }
                }
                this.f4031h0 = true;
            }
            this.f4029f0 = -1;
            float f10 = this.I;
            this.f4030g0 = f10;
            d dVar2 = this.O;
            if (dVar2 != null) {
                dVar2.a(this, this.B, this.D, f10);
            }
            CopyOnWriteArrayList<d> copyOnWriteArrayList3 = this.f4028e0;
            if (copyOnWriteArrayList3 != null) {
                Iterator<d> it3 = copyOnWriteArrayList3.iterator();
                while (it3.hasNext()) {
                    it3.next().a(this, this.B, this.D, this.I);
                }
            }
            this.f4031h0 = true;
        }
    }

    private void J() {
        CopyOnWriteArrayList<d> copyOnWriteArrayList;
        if (this.O == null && ((copyOnWriteArrayList = this.f4028e0) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        this.f4031h0 = false;
        Iterator<Integer> it2 = this.f4043t0.iterator();
        while (it2.hasNext()) {
            Integer next = it2.next();
            d dVar = this.O;
            if (dVar != null) {
                dVar.b(this, next.intValue());
            }
            CopyOnWriteArrayList<d> copyOnWriteArrayList2 = this.f4028e0;
            if (copyOnWriteArrayList2 != null) {
                Iterator<d> it3 = copyOnWriteArrayList2.iterator();
                while (it3.hasNext()) {
                    it3.next().b(this, next.intValue());
                }
            }
        }
        this.f4043t0.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    void F(boolean z10) {
        float f10;
        boolean z11;
        boolean z12;
        float interpolation;
        boolean z13;
        boolean z14;
        int i10;
        float interpolation2;
        boolean z15;
        boolean z16;
        if (this.K == -1) {
            this.K = getNanoTime();
        }
        float f11 = this.J;
        if (f11 > 0.0f && f11 < 1.0f) {
            this.C = -1;
        }
        if (!this.f4024a0 && (!this.N || (!z10 && this.L == f11))) {
            z14 = true;
        } else {
            float signum = Math.signum(this.L - f11);
            long nanoTime = getNanoTime();
            Interpolator interpolator = this.f4044y;
            if (!(interpolator instanceof i)) {
                f10 = ((((float) (nanoTime - this.K)) * signum) * 1.0E-9f) / this.H;
            } else {
                f10 = 0.0f;
            }
            float f12 = this.J + f10;
            if (this.M) {
                f12 = this.L;
            }
            int i11 = (signum > 0.0f ? 1 : (signum == 0.0f ? 0 : -1));
            if ((i11 > 0 && f12 >= this.L) || (signum <= 0.0f && f12 <= this.L)) {
                f12 = this.L;
                this.N = false;
                z11 = true;
            } else {
                z11 = false;
            }
            this.J = f12;
            this.I = f12;
            this.K = nanoTime;
            if (interpolator != null && !z11) {
                if (this.Q) {
                    interpolation2 = interpolator.getInterpolation(((float) (nanoTime - this.G)) * 1.0E-9f);
                    Interpolator interpolator2 = this.f4044y;
                    interpolator2.getClass();
                    this.J = interpolation2;
                    this.K = nanoTime;
                    if (interpolator2 instanceof i) {
                        float a10 = ((i) interpolator2).a();
                        this.A = a10;
                        int i12 = ((Math.abs(a10) * this.H) > 1.0E-5f ? 1 : ((Math.abs(a10) * this.H) == 1.0E-5f ? 0 : -1));
                        if (a10 > 0.0f && interpolation2 >= 1.0f) {
                            this.J = 1.0f;
                            z15 = false;
                            this.N = false;
                            interpolation2 = 1.0f;
                        } else {
                            z15 = false;
                        }
                        if (a10 < 0.0f && interpolation2 <= 0.0f) {
                            this.J = 0.0f;
                            this.N = z15;
                            f12 = 0.0f;
                        }
                    }
                } else {
                    interpolation2 = interpolator.getInterpolation(f12);
                    Interpolator interpolator3 = this.f4044y;
                    if (interpolator3 instanceof i) {
                        this.A = ((i) interpolator3).a();
                    } else {
                        this.A = ((interpolator3.getInterpolation(f12 + f10) - interpolation2) * signum) / f10;
                    }
                }
                f12 = interpolation2;
            } else {
                this.A = f10;
            }
            if (Math.abs(this.A) > 1.0E-5f) {
                setState(TransitionState.MOVING);
            }
            if ((i11 > 0 && f12 >= this.L) || (signum <= 0.0f && f12 <= this.L)) {
                f12 = this.L;
                this.N = false;
            }
            if (f12 < 1.0f && f12 > 0.0f) {
                z12 = 0;
            } else {
                z12 = 0;
                this.N = false;
                setState(TransitionState.FINISHED);
            }
            int childCount = getChildCount();
            this.f4024a0 = z12;
            long nanoTime2 = getNanoTime();
            this.f4033j0 = f12;
            Interpolator interpolator4 = this.f4045z;
            if (interpolator4 == null) {
                interpolation = f12;
            } else {
                interpolation = interpolator4.getInterpolation(f12);
            }
            Interpolator interpolator5 = this.f4045z;
            if (interpolator5 != null) {
                float interpolation3 = interpolator5.getInterpolation((signum / this.H) + f12);
                this.A = interpolation3;
                this.A = interpolation3 - this.f4045z.getInterpolation(f12);
            }
            for (int i13 = z12; i13 < childCount; i13++) {
                View childAt = getChildAt(i13);
                g gVar = this.F.get(childAt);
                if (gVar != null) {
                    this.f4024a0 |= gVar.c(childAt, interpolation, nanoTime2, null);
                }
            }
            if ((i11 > 0 && f12 >= this.L) || (signum <= 0.0f && f12 <= this.L)) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (!this.f4024a0 && !this.N && z13) {
                setState(TransitionState.FINISHED);
            }
            if (this.f4032i0) {
                requestLayout();
            }
            z14 = true;
            boolean z17 = this.f4024a0 | (!z13);
            this.f4024a0 = z17;
            if (f12 <= 0.0f && (i10 = this.B) != -1 && this.C != i10) {
                this.C = i10;
                throw null;
            }
            if (f12 >= 1.0d) {
                int i14 = this.C;
                int i15 = this.D;
                if (i14 != i15) {
                    this.C = i15;
                    throw null;
                }
            }
            if (!z17 && !this.N) {
                if ((i11 > 0 && f12 == 1.0f) || (signum < 0.0f && f12 == 0.0f)) {
                    setState(TransitionState.FINISHED);
                }
            } else {
                invalidate();
            }
            if (!this.f4024a0 && !this.N && ((i11 > 0 && f12 == 1.0f) || (signum < 0.0f && f12 == 0.0f))) {
                I();
            }
        }
        float f13 = this.J;
        if (f13 >= 1.0f) {
            int i16 = this.C;
            int i17 = this.D;
            if (i16 == i17) {
                z14 = false;
            }
            this.C = i17;
        } else if (f13 <= 0.0f) {
            int i18 = this.C;
            int i19 = this.B;
            if (i18 == i19) {
                z14 = false;
            }
            this.C = i19;
        } else {
            z16 = false;
            this.f4042s0 |= z16;
            if (z16 && !this.f4034k0) {
                requestLayout();
            }
            this.I = this.J;
        }
        z16 = z14;
        this.f4042s0 |= z16;
        if (z16) {
            requestLayout();
        }
        this.I = this.J;
    }

    protected void H() {
        int i10;
        CopyOnWriteArrayList<d> copyOnWriteArrayList;
        if ((this.O != null || ((copyOnWriteArrayList = this.f4028e0) != null && !copyOnWriteArrayList.isEmpty())) && this.f4029f0 == -1) {
            this.f4029f0 = this.C;
            if (!this.f4043t0.isEmpty()) {
                ArrayList<Integer> arrayList = this.f4043t0;
                i10 = arrayList.get(arrayList.size() - 1).intValue();
            } else {
                i10 = -1;
            }
            int i11 = this.C;
            if (i10 != i11 && i11 != -1) {
                this.f4043t0.add(Integer.valueOf(i11));
            }
        }
        J();
        Runnable runnable = this.f4036m0;
        if (runnable != null) {
            runnable.run();
        }
        int[] iArr = this.f4037n0;
        if (iArr != null && this.f4038o0 > 0) {
            O(iArr[0]);
            int[] iArr2 = this.f4037n0;
            System.arraycopy(iArr2, 1, iArr2, 0, iArr2.length - 1);
            this.f4038o0--;
        }
    }

    public void K(float f10, float f11) {
        if (!isAttachedToWindow()) {
            if (this.f4035l0 == null) {
                this.f4035l0 = new c();
            }
            this.f4035l0.e(f10);
            this.f4035l0.h(f11);
            return;
        }
        setProgress(f10);
        setState(TransitionState.MOVING);
        this.A = f11;
        float f12 = 0.0f;
        int i10 = (f11 > 0.0f ? 1 : (f11 == 0.0f ? 0 : -1));
        if (i10 != 0) {
            if (i10 > 0) {
                f12 = 1.0f;
            }
            E(f12);
        } else if (f10 != 0.0f && f10 != 1.0f) {
            if (f10 > 0.5f) {
                f12 = 1.0f;
            }
            E(f12);
        }
    }

    public void L(int i10, int i11, int i12) {
        setState(TransitionState.SETUP);
        this.C = i10;
        this.B = -1;
        this.D = -1;
        androidx.constraintlayout.widget.b bVar = this.f4138k;
        if (bVar != null) {
            bVar.d(i10, i11, i12);
        }
    }

    public void M(int i10, int i11) {
        if (!isAttachedToWindow()) {
            if (this.f4035l0 == null) {
                this.f4035l0 = new c();
            }
            this.f4035l0.f(i10);
            this.f4035l0.d(i11);
        }
    }

    public void N() {
        E(1.0f);
        this.f4036m0 = null;
    }

    public void O(int i10) {
        if (!isAttachedToWindow()) {
            if (this.f4035l0 == null) {
                this.f4035l0 = new c();
            }
            this.f4035l0.d(i10);
            return;
        }
        P(i10, -1, -1);
    }

    public void P(int i10, int i11, int i12) {
        Q(i10, i11, i12, -1);
    }

    public void Q(int i10, int i11, int i12, int i13) {
        int i14 = this.C;
        if (i14 == i10) {
            return;
        }
        if (this.B == i10) {
            E(0.0f);
            if (i13 > 0) {
                this.H = i13 / 1000.0f;
            }
        } else if (this.D == i10) {
            E(1.0f);
            if (i13 > 0) {
                this.H = i13 / 1000.0f;
            }
        } else {
            this.D = i10;
            if (i14 != -1) {
                M(i14, i10);
                E(1.0f);
                this.J = 0.0f;
                N();
                if (i13 > 0) {
                    this.H = i13 / 1000.0f;
                    return;
                }
                return;
            }
            this.Q = false;
            this.L = 1.0f;
            this.I = 0.0f;
            this.J = 0.0f;
            this.K = getNanoTime();
            this.G = getNanoTime();
            this.M = false;
            this.f4044y = null;
            if (i13 == -1) {
                throw null;
            }
            this.B = -1;
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        ArrayList<h> arrayList = this.f4027d0;
        if (arrayList != null) {
            Iterator<h> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().w(canvas);
            }
        }
        F(false);
        super.dispatchDraw(canvas);
    }

    public int[] getConstraintSetIds() {
        return null;
    }

    public int getCurrentState() {
        return this.C;
    }

    public ArrayList<k.a> getDefinedTransitions() {
        return null;
    }

    public androidx.constraintlayout.motion.widget.b getDesignTool() {
        if (this.R == null) {
            this.R = new androidx.constraintlayout.motion.widget.b(this);
        }
        return this.R;
    }

    public int getEndState() {
        return this.D;
    }

    protected long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.J;
    }

    public k getScene() {
        return null;
    }

    public int getStartState() {
        return this.B;
    }

    public float getTargetPosition() {
        return this.L;
    }

    public Bundle getTransitionState() {
        if (this.f4035l0 == null) {
            this.f4035l0 = new c();
        }
        this.f4035l0.c();
        return this.f4035l0.b();
    }

    public long getTransitionTimeMs() {
        return this.H * 1000.0f;
    }

    public float getVelocity() {
        return this.A;
    }

    @Override // androidx.core.view.x0
    public void i(View view, View view2, int i10, int i11) {
        this.V = getNanoTime();
        this.W = 0.0f;
        this.T = 0.0f;
        this.U = 0.0f;
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return super.isAttachedToWindow();
    }

    @Override // androidx.core.view.y0
    public void m(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (this.S || i10 != 0 || i11 != 0) {
            iArr[0] = iArr[0] + i12;
            iArr[1] = iArr[1] + i13;
        }
        this.S = false;
    }

    @Override // androidx.core.view.x0
    public boolean o(View view, View view2, int i10, int i11) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            this.f4039p0 = display.getRotation();
        }
        I();
        c cVar = this.f4035l0;
        if (cVar != null) {
            if (this.f4040q0) {
                post(new a());
            } else {
                cVar.a();
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        this.f4034k0 = true;
        try {
            super.onLayout(z10, i10, i11, i12, i13);
        } finally {
            this.f4034k0 = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof h) {
            h hVar = (h) view;
            if (this.f4028e0 == null) {
                this.f4028e0 = new CopyOnWriteArrayList<>();
            }
            this.f4028e0.add(hVar);
            if (hVar.v()) {
                if (this.f4025b0 == null) {
                    this.f4025b0 = new ArrayList<>();
                }
                this.f4025b0.add(hVar);
            }
            if (hVar.u()) {
                if (this.f4026c0 == null) {
                    this.f4026c0 = new ArrayList<>();
                }
                this.f4026c0.add(hVar);
            }
            if (hVar.t()) {
                if (this.f4027d0 == null) {
                    this.f4027d0 = new ArrayList<>();
                }
                this.f4027d0.add(hVar);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<h> arrayList = this.f4025b0;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<h> arrayList2 = this.f4026c0;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (!this.f4032i0) {
            int i10 = this.C;
        }
        super.requestLayout();
    }

    public void setDebugMode(int i10) {
        this.P = i10;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z10) {
        this.f4040q0 = z10;
    }

    public void setInteractionEnabled(boolean z10) {
        this.E = z10;
    }

    public void setInterpolatedProgress(float f10) {
        setProgress(f10);
    }

    public void setOnHide(float f10) {
        ArrayList<h> arrayList = this.f4026c0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f4026c0.get(i10).setProgress(f10);
            }
        }
    }

    public void setOnShow(float f10) {
        ArrayList<h> arrayList = this.f4025b0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f4025b0.get(i10).setProgress(f10);
            }
        }
    }

    public void setProgress(float f10) {
        int i10 = (f10 > 0.0f ? 1 : (f10 == 0.0f ? 0 : -1));
        if (i10 < 0 || f10 > 1.0f) {
            Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
        }
        if (!isAttachedToWindow()) {
            if (this.f4035l0 == null) {
                this.f4035l0 = new c();
            }
            this.f4035l0.e(f10);
        } else if (i10 <= 0) {
            if (this.J == 1.0f && this.C == this.D) {
                setState(TransitionState.MOVING);
            }
            this.C = this.B;
            if (this.J == 0.0f) {
                setState(TransitionState.FINISHED);
            }
        } else if (f10 >= 1.0f) {
            if (this.J == 0.0f && this.C == this.B) {
                setState(TransitionState.MOVING);
            }
            this.C = this.D;
            if (this.J == 1.0f) {
                setState(TransitionState.FINISHED);
            }
        } else {
            this.C = -1;
            setState(TransitionState.MOVING);
        }
    }

    public void setScene(k kVar) {
        r();
        throw null;
    }

    void setStartState(int i10) {
        if (!isAttachedToWindow()) {
            if (this.f4035l0 == null) {
                this.f4035l0 = new c();
            }
            this.f4035l0.f(i10);
            this.f4035l0.d(i10);
            return;
        }
        this.C = i10;
    }

    void setState(TransitionState transitionState) {
        TransitionState transitionState2 = TransitionState.FINISHED;
        if (transitionState == transitionState2 && this.C == -1) {
            return;
        }
        TransitionState transitionState3 = this.f4041r0;
        this.f4041r0 = transitionState;
        TransitionState transitionState4 = TransitionState.MOVING;
        if (transitionState3 == transitionState4 && transitionState == transitionState4) {
            G();
        }
        int i10 = b.f4047a[transitionState3.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 == 3 && transitionState == transitionState2) {
                H();
                return;
            }
            return;
        }
        if (transitionState == transitionState4) {
            G();
        }
        if (transitionState == transitionState2) {
            H();
        }
    }

    public void setTransition(int i10) {
    }

    public void setTransitionDuration(int i10) {
        Log.e("MotionLayout", "MotionScene not defined");
    }

    public void setTransitionListener(d dVar) {
        this.O = dVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.f4035l0 == null) {
            this.f4035l0 = new c();
        }
        this.f4035l0.g(bundle);
        if (isAttachedToWindow()) {
            this.f4035l0.a();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    protected void t(int i10) {
        this.f4138k = null;
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return androidx.constraintlayout.motion.widget.a.a(context, this.B) + "->" + androidx.constraintlayout.motion.widget.a.a(context, this.D) + " (pos:" + this.J + " Dpos/Dt:" + this.A;
    }

    protected void setTransition(k.a aVar) {
        throw null;
    }

    void I() {
    }

    void E(float f10) {
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
    }

    @Override // androidx.core.view.x0
    public void j(View view, int i10) {
    }

    @Override // androidx.core.view.x0
    public void k(View view, int i10, int i11, int[] iArr, int i12) {
    }

    @Override // androidx.core.view.x0
    public void n(View view, int i10, int i11, int i12, int i13, int i14) {
    }
}

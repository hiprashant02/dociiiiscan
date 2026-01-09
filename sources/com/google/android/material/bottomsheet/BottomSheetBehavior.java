package com.google.android.material.bottomsheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.accessibility.b0;
import androidx.core.view.accessibility.y;
import androidx.core.view.g1;
import b1.c;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.u;
import com.google.api.client.googleapis.media.MediaHttpUploader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kb.k;
/* loaded from: classes3.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* renamed from: h0  reason: collision with root package name */
    private static final int f16841h0 = R$style.Widget_Design_BottomSheet_Modal;
    private boolean A;
    private final BottomSheetBehavior<V>.h B;
    private ValueAnimator C;
    int D;
    int E;
    int F;
    float G;
    int H;
    float I;
    boolean J;
    private boolean K;
    private boolean L;
    int M;
    int N;
    b1.c O;
    private boolean P;
    private int Q;
    private boolean R;
    private float S;
    private int T;
    int U;
    int V;
    WeakReference<V> W;
    WeakReference<View> X;
    WeakReference<View> Y;
    private final ArrayList<f> Z;

    /* renamed from: a  reason: collision with root package name */
    private int f16842a;

    /* renamed from: a0  reason: collision with root package name */
    private VelocityTracker f16843a0;

    /* renamed from: b  reason: collision with root package name */
    private boolean f16844b;

    /* renamed from: b0  reason: collision with root package name */
    int f16845b0;

    /* renamed from: c  reason: collision with root package name */
    private boolean f16846c;

    /* renamed from: c0  reason: collision with root package name */
    private int f16847c0;

    /* renamed from: d  reason: collision with root package name */
    private float f16848d;

    /* renamed from: d0  reason: collision with root package name */
    boolean f16849d0;

    /* renamed from: e  reason: collision with root package name */
    private int f16850e;

    /* renamed from: e0  reason: collision with root package name */
    private Map<View, Integer> f16851e0;

    /* renamed from: f  reason: collision with root package name */
    private int f16852f;

    /* renamed from: f0  reason: collision with root package name */
    final SparseIntArray f16853f0;

    /* renamed from: g  reason: collision with root package name */
    private boolean f16854g;

    /* renamed from: g0  reason: collision with root package name */
    private final c.AbstractC0113c f16855g0;

    /* renamed from: h  reason: collision with root package name */
    private int f16856h;

    /* renamed from: i  reason: collision with root package name */
    private int f16857i;

    /* renamed from: j  reason: collision with root package name */
    private kb.g f16858j;

    /* renamed from: k  reason: collision with root package name */
    private ColorStateList f16859k;

    /* renamed from: l  reason: collision with root package name */
    private int f16860l;

    /* renamed from: m  reason: collision with root package name */
    private int f16861m;

    /* renamed from: n  reason: collision with root package name */
    private int f16862n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f16863o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f16864p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f16865q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f16866r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f16867s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f16868t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f16869u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f16870v;

    /* renamed from: w  reason: collision with root package name */
    private int f16871w;

    /* renamed from: x  reason: collision with root package name */
    private int f16872x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f16873y;

    /* renamed from: z  reason: collision with root package name */
    private k f16874z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f16875a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f16876b;

        a(View view, int i10) {
            this.f16875a = view;
            this.f16876b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.v0(this.f16875a, this.f16876b, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f16858j != null) {
                BottomSheetBehavior.this.f16858j.c0(floatValue);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class c implements u.d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f16879a;

        c(boolean z10) {
            this.f16879a = z10;
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x0089  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x009a  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00a6  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00b4  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00c3  */
        @Override // com.google.android.material.internal.u.d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public androidx.core.view.t3 a(android.view.View r11, androidx.core.view.t3 r12, com.google.android.material.internal.u.e r13) {
            /*
                r10 = this;
                int r0 = androidx.core.view.t3.m.g()
                androidx.core.graphics.c r0 = r12.f(r0)
                int r1 = androidx.core.view.t3.m.d()
                androidx.core.graphics.c r1 = r12.f(r1)
                com.google.android.material.bottomsheet.BottomSheetBehavior r2 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r3 = r0.f4632b
                com.google.android.material.bottomsheet.BottomSheetBehavior.l(r2, r3)
                boolean r2 = com.google.android.material.internal.u.e(r11)
                int r3 = r11.getPaddingBottom()
                int r4 = r11.getPaddingLeft()
                int r5 = r11.getPaddingRight()
                com.google.android.material.bottomsheet.BottomSheetBehavior r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.m(r6)
                if (r6 == 0) goto L41
                com.google.android.material.bottomsheet.BottomSheetBehavior r3 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r6 = r12.i()
                com.google.android.material.bottomsheet.BottomSheetBehavior.o(r3, r6)
                int r3 = r13.f17538d
                com.google.android.material.bottomsheet.BottomSheetBehavior r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.n(r6)
                int r3 = r3 + r6
            L41:
                com.google.android.material.bottomsheet.BottomSheetBehavior r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.p(r6)
                if (r6 == 0) goto L53
                if (r2 == 0) goto L4e
                int r4 = r13.f17537c
                goto L50
            L4e:
                int r4 = r13.f17535a
            L50:
                int r6 = r0.f4631a
                int r4 = r4 + r6
            L53:
                com.google.android.material.bottomsheet.BottomSheetBehavior r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r6 = com.google.android.material.bottomsheet.BottomSheetBehavior.q(r6)
                if (r6 == 0) goto L66
                if (r2 == 0) goto L60
                int r13 = r13.f17535a
                goto L62
            L60:
                int r13 = r13.f17537c
            L62:
                int r2 = r0.f4633c
                int r5 = r13 + r2
            L66:
                android.view.ViewGroup$LayoutParams r13 = r11.getLayoutParams()
                android.view.ViewGroup$MarginLayoutParams r13 = (android.view.ViewGroup.MarginLayoutParams) r13
                com.google.android.material.bottomsheet.BottomSheetBehavior r2 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r2 = com.google.android.material.bottomsheet.BottomSheetBehavior.r(r2)
                r6 = 0
                r7 = 1
                if (r2 == 0) goto L80
                int r2 = r13.leftMargin
                int r8 = r0.f4631a
                if (r2 == r8) goto L80
                r13.leftMargin = r8
                r2 = r7
                goto L81
            L80:
                r2 = r6
            L81:
                com.google.android.material.bottomsheet.BottomSheetBehavior r8 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r8 = com.google.android.material.bottomsheet.BottomSheetBehavior.s(r8)
                if (r8 == 0) goto L92
                int r8 = r13.rightMargin
                int r9 = r0.f4633c
                if (r8 == r9) goto L92
                r13.rightMargin = r9
                r2 = r7
            L92:
                com.google.android.material.bottomsheet.BottomSheetBehavior r8 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r8 = com.google.android.material.bottomsheet.BottomSheetBehavior.b(r8)
                if (r8 == 0) goto La3
                int r8 = r13.topMargin
                int r0 = r0.f4632b
                if (r8 == r0) goto La3
                r13.topMargin = r0
                goto La4
            La3:
                r7 = r2
            La4:
                if (r7 == 0) goto La9
                r11.setLayoutParams(r13)
            La9:
                int r13 = r11.getPaddingTop()
                r11.setPadding(r4, r13, r5, r3)
                boolean r11 = r10.f16879a
                if (r11 == 0) goto Lbb
                com.google.android.material.bottomsheet.BottomSheetBehavior r11 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                int r13 = r1.f4634d
                com.google.android.material.bottomsheet.BottomSheetBehavior.c(r11, r13)
            Lbb:
                com.google.android.material.bottomsheet.BottomSheetBehavior r11 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                boolean r11 = com.google.android.material.bottomsheet.BottomSheetBehavior.m(r11)
                if (r11 != 0) goto Lc7
                boolean r11 = r10.f16879a
                if (r11 == 0) goto Lcc
            Lc7:
                com.google.android.material.bottomsheet.BottomSheetBehavior r11 = com.google.android.material.bottomsheet.BottomSheetBehavior.this
                com.google.android.material.bottomsheet.BottomSheetBehavior.d(r11, r6)
            Lcc:
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.c.a(android.view.View, androidx.core.view.t3, com.google.android.material.internal.u$e):androidx.core.view.t3");
        }
    }

    /* loaded from: classes3.dex */
    class d extends c.AbstractC0113c {

        /* renamed from: a  reason: collision with root package name */
        private long f16881a;

        d() {
        }

        private boolean n(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            if (top > (bottomSheetBehavior.V + bottomSheetBehavior.I()) / 2) {
                return true;
            }
            return false;
        }

        @Override // b1.c.AbstractC0113c
        public int a(View view, int i10, int i11) {
            return view.getLeft();
        }

        @Override // b1.c.AbstractC0113c
        public int b(View view, int i10, int i11) {
            return w0.a.b(i10, BottomSheetBehavior.this.I(), e(view));
        }

        @Override // b1.c.AbstractC0113c
        public int e(View view) {
            if (BottomSheetBehavior.this.z()) {
                return BottomSheetBehavior.this.V;
            }
            return BottomSheetBehavior.this.H;
        }

        @Override // b1.c.AbstractC0113c
        public void j(int i10) {
            if (i10 == 1 && BottomSheetBehavior.this.L) {
                BottomSheetBehavior.this.o0(1);
            }
        }

        @Override // b1.c.AbstractC0113c
        public void k(View view, int i10, int i11, int i12, int i13) {
            BottomSheetBehavior.this.E(i11);
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0034, code lost:
            if (r7.f16882b.q0(r0, (r9 * 100.0f) / r10.V) != false) goto L5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x003b, code lost:
            if (r9 > r7.f16882b.F) goto L6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0090, code lost:
            if (java.lang.Math.abs(r8.getTop() - r7.f16882b.I()) < java.lang.Math.abs(r8.getTop() - r7.f16882b.F)) goto L5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00cf, code lost:
            if (r7.f16882b.t0() == false) goto L6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00f1, code lost:
            if (java.lang.Math.abs(r9 - r7.f16882b.E) < java.lang.Math.abs(r9 - r7.f16882b.H)) goto L5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x010d, code lost:
            if (r7.f16882b.t0() != false) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x0127, code lost:
            if (r7.f16882b.t0() == false) goto L6;
         */
        @Override // b1.c.AbstractC0113c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void l(android.view.View r8, float r9, float r10) {
            /*
                Method dump skipped, instructions count: 308
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.d.l(android.view.View, float, float):void");
        }

        @Override // b1.c.AbstractC0113c
        public boolean m(View view, int i10) {
            View view2;
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i11 = bottomSheetBehavior.M;
            if (i11 == 1 || bottomSheetBehavior.f16849d0) {
                return false;
            }
            if (i11 == 3 && bottomSheetBehavior.f16845b0 == i10) {
                WeakReference<View> weakReference = bottomSheetBehavior.Y;
                if (weakReference != null) {
                    view2 = weakReference.get();
                } else {
                    view2 = null;
                }
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.f16881a = System.currentTimeMillis();
            WeakReference<V> weakReference2 = BottomSheetBehavior.this.W;
            if (weakReference2 == null || weakReference2.get() != view) {
                return false;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class e implements b0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f16883a;

        e(int i10) {
            this.f16883a = i10;
        }

        @Override // androidx.core.view.accessibility.b0
        public boolean a(View view, b0.a aVar) {
            BottomSheetBehavior.this.n0(this.f16883a);
            return true;
        }
    }

    public BottomSheetBehavior() {
        this.f16842a = 0;
        this.f16844b = true;
        this.f16846c = false;
        this.f16860l = -1;
        this.f16861m = -1;
        this.B = new h(this, null);
        this.G = 0.5f;
        this.I = -1.0f;
        this.L = true;
        this.M = 4;
        this.N = 4;
        this.S = 0.1f;
        this.Z = new ArrayList<>();
        this.f16853f0 = new SparseIntArray();
        this.f16855g0 = new d();
    }

    private void A(View view, int i10) {
        if (view == null) {
            return;
        }
        g1.j0(view, 524288);
        g1.j0(view, MediaHttpUploader.MINIMUM_CHUNK_SIZE);
        g1.j0(view, 1048576);
        int i11 = this.f16853f0.get(i10, -1);
        if (i11 != -1) {
            g1.j0(view, i11);
            this.f16853f0.delete(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0(boolean z10) {
        V v10;
        if (this.W != null) {
            v();
            if (this.M == 4 && (v10 = this.W.get()) != null) {
                if (z10) {
                    n0(4);
                } else {
                    v10.requestLayout();
                }
            }
        }
    }

    private b0 B(int i10) {
        return new e(i10);
    }

    private void C(Context context) {
        if (this.f16874z == null) {
            return;
        }
        kb.g gVar = new kb.g(this.f16874z);
        this.f16858j = gVar;
        gVar.Q(context);
        ColorStateList colorStateList = this.f16859k;
        if (colorStateList != null) {
            this.f16858j.b0(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(16842801, typedValue, true);
        this.f16858j.setTint(typedValue.data);
    }

    private void D() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.C = ofFloat;
        ofFloat.setDuration(500L);
        this.C.addUpdateListener(new b());
    }

    public static <V extends View> BottomSheetBehavior<V> G(V v10) {
        ViewGroup.LayoutParams layoutParams = v10.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.f) {
            CoordinatorLayout.c f10 = ((CoordinatorLayout.f) layoutParams).f();
            if (f10 instanceof BottomSheetBehavior) {
                return (BottomSheetBehavior) f10;
            }
            throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    private int H(int i10, int i11, int i12, int i13) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, i11, i13);
        if (i12 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode != 1073741824) {
            if (size != 0) {
                i12 = Math.min(size, i12);
            }
            return View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(size, i12), 1073741824);
    }

    private int M(int i10) {
        if (i10 != 3) {
            if (i10 != 4) {
                if (i10 != 5) {
                    if (i10 == 6) {
                        return this.F;
                    }
                    throw new IllegalArgumentException("Invalid state to get top offset: " + i10);
                }
                return this.V;
            }
            return this.H;
        }
        return I();
    }

    private float N() {
        VelocityTracker velocityTracker = this.f16843a0;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f16848d);
        return this.f16843a0.getYVelocity(this.f16845b0);
    }

    private boolean O() {
        if (this.M == 3 && (this.f16873y || I() == 0)) {
            return true;
        }
        return false;
    }

    private boolean S(V v10) {
        ViewParent parent = v10.getParent();
        if (parent != null && parent.isLayoutRequested() && g1.S(v10)) {
            return true;
        }
        return false;
    }

    private void V(View view, y.a aVar, int i10) {
        g1.l0(view, aVar, null, B(i10));
    }

    private void W() {
        this.f16845b0 = -1;
        VelocityTracker velocityTracker = this.f16843a0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f16843a0 = null;
        }
    }

    private void X(g gVar) {
        int i10 = this.f16842a;
        if (i10 == 0) {
            return;
        }
        if (i10 == -1 || (i10 & 1) == 1) {
            this.f16852f = gVar.f16886d;
        }
        if (i10 == -1 || (i10 & 2) == 2) {
            this.f16844b = gVar.f16887e;
        }
        if (i10 == -1 || (i10 & 4) == 4) {
            this.J = gVar.f16888f;
        }
        if (i10 == -1 || (i10 & 8) == 8) {
            this.K = gVar.f16889g;
        }
    }

    private void Y(V v10, Runnable runnable) {
        if (S(v10)) {
            v10.post(runnable);
        } else {
            runnable.run();
        }
    }

    private void p0(View view) {
        boolean z10;
        if (Build.VERSION.SDK_INT >= 29 && !P() && !this.f16854g) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!this.f16864p && !this.f16865q && !this.f16866r && !this.f16868t && !this.f16869u && !this.f16870v && !z10) {
            return;
        }
        u.a(view, new c(z10));
    }

    private boolean r0() {
        if (this.O != null && (this.L || this.M == 1)) {
            return true;
        }
        return false;
    }

    private int t(View view, int i10, int i11) {
        return g1.c(view, view.getResources().getString(i10), B(i11));
    }

    private void v() {
        int x10 = x();
        if (this.f16844b) {
            this.H = Math.max(this.V - x10, this.E);
        } else {
            this.H = this.V - x10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v0(View view, int i10, boolean z10) {
        boolean z11;
        int M = M(i10);
        b1.c cVar = this.O;
        if (cVar != null && (!z10 ? cVar.Q(view, view.getLeft(), M) : cVar.O(view.getLeft(), M))) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            o0(2);
            y0(i10, true);
            this.B.c(i10);
            return;
        }
        o0(i10);
    }

    private void w() {
        this.F = (int) (this.V * (1.0f - this.G));
    }

    private void w0() {
        WeakReference<V> weakReference = this.W;
        if (weakReference != null) {
            x0(weakReference.get(), 0);
        }
        WeakReference<View> weakReference2 = this.X;
        if (weakReference2 != null) {
            x0(weakReference2.get(), 1);
        }
    }

    private int x() {
        int i10;
        if (this.f16854g) {
            return Math.min(Math.max(this.f16856h, this.V - ((this.U * 9) / 16)), this.T) + this.f16871w;
        }
        if (!this.f16863o && !this.f16864p && (i10 = this.f16862n) > 0) {
            return Math.max(this.f16852f, i10 + this.f16857i);
        }
        return this.f16852f + this.f16871w;
    }

    private void x0(View view, int i10) {
        if (view == null) {
            return;
        }
        A(view, i10);
        int i11 = 6;
        if (!this.f16844b && this.M != 6) {
            this.f16853f0.put(i10, t(view, R$string.bottomsheet_action_expand_halfway, 6));
        }
        if (this.J && R() && this.M != 5) {
            V(view, y.a.f4835y, 5);
        }
        int i12 = this.M;
        if (i12 != 3) {
            if (i12 != 4) {
                if (i12 == 6) {
                    V(view, y.a.f4834x, 4);
                    V(view, y.a.f4833w, 3);
                    return;
                }
                return;
            }
            if (this.f16844b) {
                i11 = 3;
            }
            V(view, y.a.f4833w, i11);
            return;
        }
        if (this.f16844b) {
            i11 = 4;
        }
        V(view, y.a.f4834x, i11);
    }

    private float y(int i10) {
        float f10;
        float f11;
        int i11 = this.H;
        if (i10 <= i11 && i11 != I()) {
            int i12 = this.H;
            f10 = i12 - i10;
            f11 = i12 - I();
        } else {
            int i13 = this.H;
            f10 = i13 - i10;
            f11 = this.V - i13;
        }
        return f10 / f11;
    }

    private void y0(int i10, boolean z10) {
        boolean O;
        ValueAnimator valueAnimator;
        if (i10 != 2 && this.A != (O = O()) && this.f16858j != null) {
            this.A = O;
            float f10 = 0.0f;
            if (z10 && (valueAnimator = this.C) != null) {
                if (valueAnimator.isRunning()) {
                    this.C.reverse();
                    return;
                }
                if (!O) {
                    f10 = 1.0f;
                }
                this.C.setFloatValues(1.0f - f10, f10);
                this.C.start();
                return;
            }
            ValueAnimator valueAnimator2 = this.C;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.C.cancel();
            }
            kb.g gVar = this.f16858j;
            if (!this.A) {
                f10 = 1.0f;
            }
            gVar.c0(f10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean z() {
        if (Q() && R()) {
            return true;
        }
        return false;
    }

    private void z0(boolean z10) {
        Map<View, Integer> map;
        WeakReference<V> weakReference = this.W;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (!(parent instanceof CoordinatorLayout)) {
            return;
        }
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
        int childCount = coordinatorLayout.getChildCount();
        if (z10) {
            if (this.f16851e0 == null) {
                this.f16851e0 = new HashMap(childCount);
            } else {
                return;
            }
        }
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = coordinatorLayout.getChildAt(i10);
            if (childAt != this.W.get()) {
                if (z10) {
                    this.f16851e0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    if (this.f16846c) {
                        g1.A0(childAt, 4);
                    }
                } else if (this.f16846c && (map = this.f16851e0) != null && map.containsKey(childAt)) {
                    g1.A0(childAt, this.f16851e0.get(childAt).intValue());
                }
            }
        }
        if (!z10) {
            this.f16851e0 = null;
        } else if (this.f16846c) {
            this.W.get().sendAccessibilityEvent(8);
        }
    }

    void E(int i10) {
        V v10 = this.W.get();
        if (v10 != null && !this.Z.isEmpty()) {
            float y10 = y(i10);
            for (int i11 = 0; i11 < this.Z.size(); i11++) {
                this.Z.get(i11).b(v10, y10);
            }
        }
    }

    View F(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (g1.U(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View F = F(viewGroup.getChildAt(i10));
                if (F != null) {
                    return F;
                }
            }
        }
        return null;
    }

    public int I() {
        int i10;
        if (this.f16844b) {
            return this.E;
        }
        int i11 = this.D;
        if (this.f16867s) {
            i10 = 0;
        } else {
            i10 = this.f16872x;
        }
        return Math.max(i11, i10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public kb.g J() {
        return this.f16858j;
    }

    public int K() {
        if (this.f16854g) {
            return -1;
        }
        return this.f16852f;
    }

    public int L() {
        return this.M;
    }

    public boolean P() {
        return this.f16863o;
    }

    public boolean Q() {
        return this.J;
    }

    public boolean R() {
        return true;
    }

    public boolean T() {
        return true;
    }

    public void U(f fVar) {
        this.Z.remove(fVar);
    }

    @Deprecated
    public void Z(f fVar) {
        Log.w("BottomSheetBehavior", "BottomSheetBehavior now supports multiple callbacks. `setBottomSheetCallback()` removes all existing callbacks, including ones set internally by library authors, which may result in unintended behavior. This may change in the future. Please use `addBottomSheetCallback()` and `removeBottomSheetCallback()` instead to set your own callbacks.");
        this.Z.clear();
        if (fVar != null) {
            this.Z.add(fVar);
        }
    }

    public void a0(boolean z10) {
        this.L = z10;
    }

    public void b0(int i10) {
        if (i10 >= 0) {
            this.D = i10;
            y0(this.M, true);
            return;
        }
        throw new IllegalArgumentException("offset must be greater than or equal to 0");
    }

    public void c0(boolean z10) {
        int i10;
        if (this.f16844b == z10) {
            return;
        }
        this.f16844b = z10;
        if (this.W != null) {
            v();
        }
        if (this.f16844b && this.M == 6) {
            i10 = 3;
        } else {
            i10 = this.M;
        }
        o0(i10);
        y0(this.M, true);
        w0();
    }

    public void d0(boolean z10) {
        this.f16863o = z10;
    }

    public void e0(float f10) {
        if (f10 > 0.0f && f10 < 1.0f) {
            this.G = f10;
            if (this.W != null) {
                w();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
    }

    public void f0(boolean z10) {
        if (this.J != z10) {
            this.J = z10;
            if (!z10 && this.M == 5) {
                n0(4);
            }
            w0();
        }
    }

    public void g0(int i10) {
        this.f16861m = i10;
    }

    public void h0(int i10) {
        this.f16860l = i10;
    }

    public void i0(int i10) {
        j0(i10, false);
    }

    public final void j0(int i10, boolean z10) {
        boolean z11 = true;
        if (i10 == -1) {
            if (!this.f16854g) {
                this.f16854g = true;
            }
            z11 = false;
        } else {
            if (this.f16854g || this.f16852f != i10) {
                this.f16854g = false;
                this.f16852f = Math.max(0, i10);
            }
            z11 = false;
        }
        if (z11) {
            A0(z10);
        }
    }

    public void k0(int i10) {
        this.f16842a = i10;
    }

    public void l0(int i10) {
        this.f16850e = i10;
    }

    public void m0(boolean z10) {
        this.K = z10;
    }

    public void n0(int i10) {
        String str;
        int i11;
        if (i10 != 1 && i10 != 2) {
            if (!this.J && i10 == 5) {
                Log.w("BottomSheetBehavior", "Cannot set state: " + i10);
                return;
            }
            if (i10 == 6 && this.f16844b && M(i10) <= this.E) {
                i11 = 3;
            } else {
                i11 = i10;
            }
            WeakReference<V> weakReference = this.W;
            if (weakReference != null && weakReference.get() != null) {
                V v10 = this.W.get();
                Y(v10, new a(v10, i11));
                return;
            }
            o0(i10);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("STATE_");
        if (i10 == 1) {
            str = "DRAGGING";
        } else {
            str = "SETTLING";
        }
        sb2.append(str);
        sb2.append(" should not be set externally.");
        throw new IllegalArgumentException(sb2.toString());
    }

    void o0(int i10) {
        V v10;
        if (this.M == i10) {
            return;
        }
        this.M = i10;
        if (i10 == 4 || i10 == 3 || i10 == 6 || (this.J && i10 == 5)) {
            this.N = i10;
        }
        WeakReference<V> weakReference = this.W;
        if (weakReference == null || (v10 = weakReference.get()) == null) {
            return;
        }
        if (i10 == 3) {
            z0(true);
        } else if (i10 == 6 || i10 == 5 || i10 == 4) {
            z0(false);
        }
        y0(i10, true);
        for (int i11 = 0; i11 < this.Z.size(); i11++) {
            this.Z.get(i11).c(v10, i10);
        }
        w0();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void onAttachedToLayoutParams(CoordinatorLayout.f fVar) {
        super.onAttachedToLayoutParams(fVar);
        this.W = null;
        this.O = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        this.W = null;
        this.O = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        boolean z10;
        View view;
        b1.c cVar;
        if (v10.isShown() && this.L) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                W();
            }
            if (this.f16843a0 == null) {
                this.f16843a0 = VelocityTracker.obtain();
            }
            this.f16843a0.addMovement(motionEvent);
            View view2 = null;
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    this.f16849d0 = false;
                    this.f16845b0 = -1;
                    if (this.P) {
                        this.P = false;
                        return false;
                    }
                }
            } else {
                int x10 = (int) motionEvent.getX();
                this.f16847c0 = (int) motionEvent.getY();
                if (this.M != 2) {
                    WeakReference<View> weakReference = this.Y;
                    if (weakReference != null) {
                        view = weakReference.get();
                    } else {
                        view = null;
                    }
                    if (view != null && coordinatorLayout.B(view, x10, this.f16847c0)) {
                        this.f16845b0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                        this.f16849d0 = true;
                    }
                }
                if (this.f16845b0 == -1 && !coordinatorLayout.B(v10, x10, this.f16847c0)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                this.P = z10;
            }
            if (!this.P && (cVar = this.O) != null && cVar.P(motionEvent)) {
                return true;
            }
            WeakReference<View> weakReference2 = this.Y;
            if (weakReference2 != null) {
                view2 = weakReference2.get();
            }
            if (actionMasked != 2 || view2 == null || this.P || this.M == 1 || coordinatorLayout.B(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.O == null || Math.abs(this.f16847c0 - motionEvent.getY()) <= this.O.z()) {
                return false;
            }
            return true;
        }
        this.P = true;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        if (g1.y(coordinatorLayout) && !g1.y(v10)) {
            v10.setFitsSystemWindows(true);
        }
        if (this.W == null) {
            this.f16856h = coordinatorLayout.getResources().getDimensionPixelSize(R$dimen.design_bottom_sheet_peek_height_min);
            p0(v10);
            g1.M0(v10, new com.google.android.material.bottomsheet.b(v10));
            this.W = new WeakReference<>(v10);
            kb.g gVar = this.f16858j;
            if (gVar != null) {
                g1.t0(v10, gVar);
                kb.g gVar2 = this.f16858j;
                float f10 = this.I;
                if (f10 == -1.0f) {
                    f10 = g1.w(v10);
                }
                gVar2.a0(f10);
            } else {
                ColorStateList colorStateList = this.f16859k;
                if (colorStateList != null) {
                    g1.u0(v10, colorStateList);
                }
            }
            w0();
            if (g1.z(v10) == 0) {
                g1.A0(v10, 1);
            }
        }
        if (this.O == null) {
            this.O = b1.c.o(coordinatorLayout, this.f16855g0);
        }
        int top = v10.getTop();
        coordinatorLayout.I(v10, i10);
        this.U = coordinatorLayout.getWidth();
        this.V = coordinatorLayout.getHeight();
        int height = v10.getHeight();
        this.T = height;
        int i11 = this.V;
        int i12 = i11 - height;
        int i13 = this.f16872x;
        if (i12 < i13) {
            if (this.f16867s) {
                this.T = i11;
            } else {
                this.T = i11 - i13;
            }
        }
        this.E = Math.max(0, i11 - this.T);
        w();
        v();
        int i14 = this.M;
        if (i14 == 3) {
            g1.a0(v10, I());
        } else if (i14 == 6) {
            g1.a0(v10, this.F);
        } else if (this.J && i14 == 5) {
            g1.a0(v10, this.V);
        } else if (i14 == 4) {
            g1.a0(v10, this.H);
        } else if (i14 == 1 || i14 == 2) {
            g1.a0(v10, top - v10.getTop());
        }
        y0(this.M, false);
        this.Y = new WeakReference<>(F(v10));
        for (int i15 = 0; i15 < this.Z.size(); i15++) {
            this.Z.get(i15).a(v10);
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onMeasureChild(CoordinatorLayout coordinatorLayout, V v10, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v10.getLayoutParams();
        v10.measure(H(i10, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, this.f16860l, marginLayoutParams.width), H(i12, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, this.f16861m, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V v10, View view, float f10, float f11) {
        WeakReference<View> weakReference;
        if (!T() || (weakReference = this.Y) == null || view != weakReference.get()) {
            return false;
        }
        if (this.M == 3 && !super.onNestedPreFling(coordinatorLayout, v10, view, f10, f11)) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v10, View view, int i10, int i11, int[] iArr, int i12) {
        View view2;
        if (i12 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.Y;
        if (weakReference != null) {
            view2 = weakReference.get();
        } else {
            view2 = null;
        }
        if (T() && view != view2) {
            return;
        }
        int top = v10.getTop();
        int i13 = top - i11;
        if (i11 > 0) {
            if (i13 < I()) {
                int I = top - I();
                iArr[1] = I;
                g1.a0(v10, -I);
                o0(3);
            } else if (!this.L) {
                return;
            } else {
                iArr[1] = i11;
                g1.a0(v10, -i11);
                o0(1);
            }
        } else if (i11 < 0 && !view.canScrollVertically(-1)) {
            if (i13 > this.H && !z()) {
                int i14 = top - this.H;
                iArr[1] = i14;
                g1.a0(v10, -i14);
                o0(4);
            } else if (!this.L) {
                return;
            } else {
                iArr[1] = i11;
                g1.a0(v10, -i11);
                o0(1);
            }
        }
        E(v10.getTop());
        this.Q = i11;
        this.R = true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v10, Parcelable parcelable) {
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(coordinatorLayout, v10, gVar.a());
        X(gVar);
        int i10 = gVar.f16885c;
        if (i10 != 1 && i10 != 2) {
            this.M = i10;
            this.N = i10;
            return;
        }
        this.M = 4;
        this.N = 4;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, V v10) {
        return new g(super.onSaveInstanceState(coordinatorLayout, v10), (BottomSheetBehavior<?>) this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v10, View view, View view2, int i10, int i11) {
        this.Q = 0;
        this.R = false;
        if ((i10 & 2) == 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0035, code lost:
        if (r4.getTop() <= r2.F) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0065, code lost:
        if (java.lang.Math.abs(r3 - r2.E) < java.lang.Math.abs(r3 - r2.H)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x007b, code lost:
        if (t0() != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008b, code lost:
        if (java.lang.Math.abs(r3 - r1) < java.lang.Math.abs(r3 - r2.H)) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a7, code lost:
        if (java.lang.Math.abs(r3 - r2.F) < java.lang.Math.abs(r3 - r2.H)) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a9, code lost:
        r0 = 6;
     */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r3, V r4, android.view.View r5, int r6) {
        /*
            r2 = this;
            int r3 = r4.getTop()
            int r6 = r2.I()
            r0 = 3
            if (r3 != r6) goto Lf
            r2.o0(r0)
            return
        Lf:
            boolean r3 = r2.T()
            if (r3 == 0) goto L24
            java.lang.ref.WeakReference<android.view.View> r3 = r2.Y
            if (r3 == 0) goto L23
            java.lang.Object r3 = r3.get()
            if (r5 != r3) goto L23
            boolean r3 = r2.R
            if (r3 != 0) goto L24
        L23:
            return
        L24:
            int r3 = r2.Q
            r5 = 6
            if (r3 <= 0) goto L39
            boolean r3 = r2.f16844b
            if (r3 == 0) goto L2f
            goto Laa
        L2f:
            int r3 = r4.getTop()
            int r6 = r2.F
            if (r3 <= r6) goto Laa
            goto La9
        L39:
            boolean r3 = r2.J
            if (r3 == 0) goto L49
            float r3 = r2.N()
            boolean r3 = r2.s0(r4, r3)
            if (r3 == 0) goto L49
            r0 = 5
            goto Laa
        L49:
            int r3 = r2.Q
            r6 = 4
            if (r3 != 0) goto L8e
            int r3 = r4.getTop()
            boolean r1 = r2.f16844b
            if (r1 == 0) goto L68
            int r5 = r2.E
            int r5 = r3 - r5
            int r5 = java.lang.Math.abs(r5)
            int r1 = r2.H
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r5 >= r3) goto L92
            goto Laa
        L68:
            int r1 = r2.F
            if (r3 >= r1) goto L7e
            int r1 = r2.H
            int r1 = r3 - r1
            int r1 = java.lang.Math.abs(r1)
            if (r3 >= r1) goto L77
            goto Laa
        L77:
            boolean r3 = r2.t0()
            if (r3 == 0) goto La9
            goto L92
        L7e:
            int r0 = r3 - r1
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.H
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L92
            goto La9
        L8e:
            boolean r3 = r2.f16844b
            if (r3 == 0) goto L94
        L92:
            r0 = r6
            goto Laa
        L94:
            int r3 = r4.getTop()
            int r0 = r2.F
            int r0 = r3 - r0
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.H
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L92
        La9:
            r0 = r5
        Laa:
            r3 = 0
            r2.v0(r4, r0, r3)
            r2.R = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        if (!v10.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.M == 1 && actionMasked == 0) {
            return true;
        }
        if (r0()) {
            this.O.F(motionEvent);
        }
        if (actionMasked == 0) {
            W();
        }
        if (this.f16843a0 == null) {
            this.f16843a0 = VelocityTracker.obtain();
        }
        this.f16843a0.addMovement(motionEvent);
        if (r0() && actionMasked == 2 && !this.P && Math.abs(this.f16847c0 - motionEvent.getY()) > this.O.z()) {
            this.O.b(v10, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.P;
    }

    public boolean q0(long j10, float f10) {
        return false;
    }

    boolean s0(View view, float f10) {
        if (this.K) {
            return true;
        }
        if (!R() || view.getTop() < this.H) {
            return false;
        }
        if (Math.abs((view.getTop() + (f10 * this.S)) - this.H) / x() > 0.5f) {
            return true;
        }
        return false;
    }

    public boolean t0() {
        return false;
    }

    public void u(f fVar) {
        if (!this.Z.contains(fVar)) {
            this.Z.add(fVar);
        }
    }

    public boolean u0() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public class h {

        /* renamed from: a  reason: collision with root package name */
        private int f16890a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f16891b;

        /* renamed from: c  reason: collision with root package name */
        private final Runnable f16892c;

        /* loaded from: classes3.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                h.this.f16891b = false;
                b1.c cVar = BottomSheetBehavior.this.O;
                if (cVar != null && cVar.m(true)) {
                    h hVar = h.this;
                    hVar.c(hVar.f16890a);
                    return;
                }
                h hVar2 = h.this;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.M == 2) {
                    bottomSheetBehavior.o0(hVar2.f16890a);
                }
            }
        }

        private h() {
            this.f16892c = new a();
        }

        void c(int i10) {
            WeakReference<V> weakReference = BottomSheetBehavior.this.W;
            if (weakReference != null && weakReference.get() != null) {
                this.f16890a = i10;
                if (!this.f16891b) {
                    g1.h0(BottomSheetBehavior.this.W.get(), this.f16892c);
                    this.f16891b = true;
                }
            }
        }

        /* synthetic */ h(BottomSheetBehavior bottomSheetBehavior, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes3.dex */
    public static class g extends a1.a {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* renamed from: c  reason: collision with root package name */
        final int f16885c;

        /* renamed from: d  reason: collision with root package name */
        int f16886d;

        /* renamed from: e  reason: collision with root package name */
        boolean f16887e;

        /* renamed from: f  reason: collision with root package name */
        boolean f16888f;

        /* renamed from: g  reason: collision with root package name */
        boolean f16889g;

        /* loaded from: classes3.dex */
        class a implements Parcelable.ClassLoaderCreator<g> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new g(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public g[] newArray(int i10) {
                return new g[i10];
            }
        }

        public g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f16885c = parcel.readInt();
            this.f16886d = parcel.readInt();
            this.f16887e = parcel.readInt() == 1;
            this.f16888f = parcel.readInt() == 1;
            this.f16889g = parcel.readInt() == 1;
        }

        @Override // a1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f16885c);
            parcel.writeInt(this.f16886d);
            parcel.writeInt(this.f16887e ? 1 : 0);
            parcel.writeInt(this.f16888f ? 1 : 0);
            parcel.writeInt(this.f16889g ? 1 : 0);
        }

        public g(Parcelable parcelable, BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.f16885c = bottomSheetBehavior.M;
            this.f16886d = ((BottomSheetBehavior) bottomSheetBehavior).f16852f;
            this.f16887e = ((BottomSheetBehavior) bottomSheetBehavior).f16844b;
            this.f16888f = bottomSheetBehavior.J;
            this.f16889g = ((BottomSheetBehavior) bottomSheetBehavior).K;
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i10;
        this.f16842a = 0;
        this.f16844b = true;
        this.f16846c = false;
        this.f16860l = -1;
        this.f16861m = -1;
        this.B = new h(this, null);
        this.G = 0.5f;
        this.I = -1.0f;
        this.L = true;
        this.M = 4;
        this.N = 4;
        this.S = 0.1f;
        this.Z = new ArrayList<>();
        this.f16853f0 = new SparseIntArray();
        this.f16855g0 = new d();
        this.f16857i = context.getResources().getDimensionPixelSize(R$dimen.mtrl_min_touch_target_size);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BottomSheetBehavior_Layout);
        int i11 = R$styleable.BottomSheetBehavior_Layout_backgroundTint;
        if (obtainStyledAttributes.hasValue(i11)) {
            this.f16859k = hb.c.a(context, obtainStyledAttributes, i11);
        }
        if (obtainStyledAttributes.hasValue(R$styleable.BottomSheetBehavior_Layout_shapeAppearance)) {
            this.f16874z = k.e(context, attributeSet, R$attr.bottomSheetStyle, f16841h0).m();
        }
        C(context);
        D();
        this.I = obtainStyledAttributes.getDimension(R$styleable.BottomSheetBehavior_Layout_android_elevation, -1.0f);
        int i12 = R$styleable.BottomSheetBehavior_Layout_android_maxWidth;
        if (obtainStyledAttributes.hasValue(i12)) {
            h0(obtainStyledAttributes.getDimensionPixelSize(i12, -1));
        }
        int i13 = R$styleable.BottomSheetBehavior_Layout_android_maxHeight;
        if (obtainStyledAttributes.hasValue(i13)) {
            g0(obtainStyledAttributes.getDimensionPixelSize(i13, -1));
        }
        int i14 = R$styleable.BottomSheetBehavior_Layout_behavior_peekHeight;
        TypedValue peekValue = obtainStyledAttributes.peekValue(i14);
        if (peekValue != null && (i10 = peekValue.data) == -1) {
            i0(i10);
        } else {
            i0(obtainStyledAttributes.getDimensionPixelSize(i14, -1));
        }
        f0(obtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_hideable, false));
        d0(obtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_gestureInsetBottomIgnored, false));
        c0(obtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_fitToContents, true));
        m0(obtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_skipCollapsed, false));
        a0(obtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_draggable, true));
        k0(obtainStyledAttributes.getInt(R$styleable.BottomSheetBehavior_Layout_behavior_saveFlags, 0));
        e0(obtainStyledAttributes.getFloat(R$styleable.BottomSheetBehavior_Layout_behavior_halfExpandedRatio, 0.5f));
        int i15 = R$styleable.BottomSheetBehavior_Layout_behavior_expandedOffset;
        TypedValue peekValue2 = obtainStyledAttributes.peekValue(i15);
        if (peekValue2 != null && peekValue2.type == 16) {
            b0(peekValue2.data);
        } else {
            b0(obtainStyledAttributes.getDimensionPixelOffset(i15, 0));
        }
        l0(obtainStyledAttributes.getInt(R$styleable.BottomSheetBehavior_Layout_behavior_significantVelocityThreshold, 500));
        this.f16864p = obtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingBottomSystemWindowInsets, false);
        this.f16865q = obtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingLeftSystemWindowInsets, false);
        this.f16866r = obtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingRightSystemWindowInsets, false);
        this.f16867s = obtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingTopSystemWindowInsets, true);
        this.f16868t = obtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_marginLeftSystemWindowInsets, false);
        this.f16869u = obtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_marginRightSystemWindowInsets, false);
        this.f16870v = obtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_marginTopSystemWindowInsets, false);
        this.f16873y = obtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_shouldRemoveExpandedCorners, true);
        obtainStyledAttributes.recycle();
        this.f16848d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    /* loaded from: classes3.dex */
    public static abstract class f {
        public abstract void b(View view, float f10);

        public abstract void c(View view, int i10);

        void a(View view) {
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void onNestedScroll(CoordinatorLayout coordinatorLayout, V v10, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
    }
}

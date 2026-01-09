package androidx.swiperefreshlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.ListView;
import androidx.core.view.g1;
import androidx.core.view.v0;
import androidx.core.view.w0;
import androidx.core.view.x0;
import androidx.core.view.y0;
import androidx.core.view.z0;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes.dex */
public class SwipeRefreshLayout extends ViewGroup implements y0, x0, v0 {
    private static final String P = "SwipeRefreshLayout";
    private static final int[] Q = {16842766};
    int A;
    int B;
    androidx.swiperefreshlayout.widget.b C;
    private Animation D;
    private Animation E;
    private Animation F;
    private Animation G;
    private Animation H;
    boolean I;
    private int J;
    boolean K;
    private boolean L;
    private Animation.AnimationListener M;
    private final Animation N;
    private final Animation O;

    /* renamed from: a  reason: collision with root package name */
    private View f6601a;

    /* renamed from: b  reason: collision with root package name */
    j f6602b;

    /* renamed from: c  reason: collision with root package name */
    boolean f6603c;

    /* renamed from: d  reason: collision with root package name */
    private int f6604d;

    /* renamed from: e  reason: collision with root package name */
    private float f6605e;

    /* renamed from: f  reason: collision with root package name */
    private float f6606f;

    /* renamed from: g  reason: collision with root package name */
    private final z0 f6607g;

    /* renamed from: h  reason: collision with root package name */
    private final w0 f6608h;

    /* renamed from: i  reason: collision with root package name */
    private final int[] f6609i;

    /* renamed from: j  reason: collision with root package name */
    private final int[] f6610j;

    /* renamed from: k  reason: collision with root package name */
    private final int[] f6611k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f6612l;

    /* renamed from: m  reason: collision with root package name */
    private int f6613m;

    /* renamed from: n  reason: collision with root package name */
    int f6614n;

    /* renamed from: o  reason: collision with root package name */
    private float f6615o;

    /* renamed from: p  reason: collision with root package name */
    private float f6616p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f6617q;

    /* renamed from: r  reason: collision with root package name */
    private int f6618r;

    /* renamed from: s  reason: collision with root package name */
    boolean f6619s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f6620t;

    /* renamed from: u  reason: collision with root package name */
    private final DecelerateInterpolator f6621u;

    /* renamed from: v  reason: collision with root package name */
    androidx.swiperefreshlayout.widget.a f6622v;

    /* renamed from: w  reason: collision with root package name */
    private int f6623w;

    /* renamed from: x  reason: collision with root package name */
    protected int f6624x;

    /* renamed from: y  reason: collision with root package name */
    float f6625y;

    /* renamed from: z  reason: collision with root package name */
    protected int f6626z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends Animation {
        b() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(f10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends Animation {
        c() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(1.0f - f10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d extends Animation {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f6630a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f6631b;

        d(int i10, int i11) {
            this.f6630a = i10;
            this.f6631b = i11;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            androidx.swiperefreshlayout.widget.b bVar = SwipeRefreshLayout.this.C;
            int i10 = this.f6630a;
            bVar.setAlpha((int) (i10 + ((this.f6631b - i10) * f10)));
        }
    }

    /* loaded from: classes.dex */
    class f extends Animation {
        f() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            int i10;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.K) {
                i10 = swipeRefreshLayout.A - Math.abs(swipeRefreshLayout.f6626z);
            } else {
                i10 = swipeRefreshLayout.A;
            }
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            int i11 = swipeRefreshLayout2.f6624x;
            SwipeRefreshLayout.this.setTargetOffsetTopAndBottom((i11 + ((int) ((i10 - i11) * f10))) - swipeRefreshLayout2.f6622v.getTop());
            SwipeRefreshLayout.this.C.e(1.0f - f10);
        }
    }

    /* loaded from: classes.dex */
    class g extends Animation {
        g() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.q(f10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class h extends Animation {
        h() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            float f11 = swipeRefreshLayout.f6625y;
            swipeRefreshLayout.setAnimationProgress(f11 + ((-f11) * f10));
            SwipeRefreshLayout.this.q(f10);
        }
    }

    /* loaded from: classes.dex */
    public interface i {
    }

    /* loaded from: classes.dex */
    public interface j {
        void onRefresh();
    }

    public SwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6603c = false;
        this.f6605e = -1.0f;
        this.f6609i = new int[2];
        this.f6610j = new int[2];
        this.f6611k = new int[2];
        this.f6618r = -1;
        this.f6623w = -1;
        this.M = new a();
        this.N = new f();
        this.O = new g();
        this.f6604d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f6613m = getResources().getInteger(17694721);
        setWillNotDraw(false);
        this.f6621u = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.J = (int) (displayMetrics.density * 40.0f);
        d();
        setChildrenDrawingOrderEnabled(true);
        int i10 = (int) (displayMetrics.density * 64.0f);
        this.A = i10;
        this.f6605e = i10;
        this.f6607g = new z0(this);
        this.f6608h = new w0(this);
        setNestedScrollingEnabled(true);
        int i11 = -this.J;
        this.f6614n = i11;
        this.f6626z = i11;
        q(1.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Q);
        setEnabled(obtainStyledAttributes.getBoolean(0, true));
        obtainStyledAttributes.recycle();
    }

    private void A(Animation.AnimationListener animationListener) {
        this.f6622v.setVisibility(0);
        this.C.setAlpha(LoaderCallbackInterface.INIT_FAILED);
        b bVar = new b();
        this.D = bVar;
        bVar.setDuration(this.f6613m);
        if (animationListener != null) {
            this.f6622v.b(animationListener);
        }
        this.f6622v.clearAnimation();
        this.f6622v.startAnimation(this.D);
    }

    private void a(int i10, Animation.AnimationListener animationListener) {
        this.f6624x = i10;
        this.N.reset();
        this.N.setDuration(200L);
        this.N.setInterpolator(this.f6621u);
        if (animationListener != null) {
            this.f6622v.b(animationListener);
        }
        this.f6622v.clearAnimation();
        this.f6622v.startAnimation(this.N);
    }

    private void b(int i10, Animation.AnimationListener animationListener) {
        if (this.f6619s) {
            z(i10, animationListener);
            return;
        }
        this.f6624x = i10;
        this.O.reset();
        this.O.setDuration(200L);
        this.O.setInterpolator(this.f6621u);
        if (animationListener != null) {
            this.f6622v.b(animationListener);
        }
        this.f6622v.clearAnimation();
        this.f6622v.startAnimation(this.O);
    }

    private void d() {
        this.f6622v = new androidx.swiperefreshlayout.widget.a(getContext());
        androidx.swiperefreshlayout.widget.b bVar = new androidx.swiperefreshlayout.widget.b(getContext());
        this.C = bVar;
        bVar.m(1);
        this.f6622v.setImageDrawable(this.C);
        this.f6622v.setVisibility(8);
        addView(this.f6622v);
    }

    private void f() {
        if (this.f6601a == null) {
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                if (!childAt.equals(this.f6622v)) {
                    this.f6601a = childAt;
                    return;
                }
            }
        }
    }

    private void g(float f10) {
        e eVar;
        if (f10 > this.f6605e) {
            t(true, true);
            return;
        }
        this.f6603c = false;
        this.C.k(0.0f, 0.0f);
        if (!this.f6619s) {
            eVar = new e();
        } else {
            eVar = null;
        }
        b(this.f6614n, eVar);
        this.C.d(false);
    }

    private boolean h(Animation animation) {
        if (animation != null && animation.hasStarted() && !animation.hasEnded()) {
            return true;
        }
        return false;
    }

    private void p(float f10) {
        this.C.d(true);
        float min = Math.min(1.0f, Math.abs(f10 / this.f6605e));
        float max = (((float) Math.max(min - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float abs = Math.abs(f10) - this.f6605e;
        int i10 = this.B;
        if (i10 <= 0) {
            if (this.K) {
                i10 = this.A - this.f6626z;
            } else {
                i10 = this.A;
            }
        }
        float f11 = i10;
        double max2 = Math.max(0.0f, Math.min(abs, f11 * 2.0f) / f11) / 4.0f;
        float pow = ((float) (max2 - Math.pow(max2, 2.0d))) * 2.0f;
        int i11 = this.f6626z + ((int) ((f11 * min) + (f11 * pow * 2.0f)));
        if (this.f6622v.getVisibility() != 0) {
            this.f6622v.setVisibility(0);
        }
        if (!this.f6619s) {
            this.f6622v.setScaleX(1.0f);
            this.f6622v.setScaleY(1.0f);
        }
        if (this.f6619s) {
            setAnimationProgress(Math.min(1.0f, f10 / this.f6605e));
        }
        if (f10 < this.f6605e) {
            if (this.C.getAlpha() > 76 && !h(this.F)) {
                x();
            }
        } else if (this.C.getAlpha() < 255 && !h(this.G)) {
            w();
        }
        this.C.k(0.0f, Math.min(0.8f, max * 0.8f));
        this.C.e(Math.min(1.0f, max));
        this.C.h((((max * 0.4f) - 0.25f) + (pow * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(i11 - this.f6614n);
    }

    private void r(MotionEvent motionEvent) {
        int i10;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f6618r) {
            if (actionIndex == 0) {
                i10 = 1;
            } else {
                i10 = 0;
            }
            this.f6618r = motionEvent.getPointerId(i10);
        }
    }

    private void setColorViewAlpha(int i10) {
        this.f6622v.getBackground().setAlpha(i10);
        this.C.setAlpha(i10);
    }

    private void t(boolean z10, boolean z11) {
        if (this.f6603c != z10) {
            this.I = z11;
            f();
            this.f6603c = z10;
            if (z10) {
                a(this.f6614n, this.M);
            } else {
                y(this.M);
            }
        }
    }

    private Animation u(int i10, int i11) {
        d dVar = new d(i10, i11);
        dVar.setDuration(300L);
        this.f6622v.b(null);
        this.f6622v.clearAnimation();
        this.f6622v.startAnimation(dVar);
        return dVar;
    }

    private void v(float f10) {
        float f11 = this.f6616p;
        int i10 = this.f6604d;
        if (f10 - f11 > i10 && !this.f6617q) {
            this.f6615o = f11 + i10;
            this.f6617q = true;
            this.C.setAlpha(76);
        }
    }

    private void w() {
        this.G = u(this.C.getAlpha(), LoaderCallbackInterface.INIT_FAILED);
    }

    private void x() {
        this.F = u(this.C.getAlpha(), 76);
    }

    private void z(int i10, Animation.AnimationListener animationListener) {
        this.f6624x = i10;
        this.f6625y = this.f6622v.getScaleX();
        h hVar = new h();
        this.H = hVar;
        hVar.setDuration(150L);
        if (animationListener != null) {
            this.f6622v.b(animationListener);
        }
        this.f6622v.clearAnimation();
        this.f6622v.startAnimation(this.H);
    }

    public boolean c() {
        View view = this.f6601a;
        if (view instanceof ListView) {
            return androidx.core.widget.k.a((ListView) view, -1);
        }
        return view.canScrollVertically(-1);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.f6608h.a(f10, f11, z10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f6608h.b(f10, f11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return this.f6608h.c(i10, i11, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.f6608h.f(i10, i11, i12, i13, iArr);
    }

    public void e(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        if (i14 == 0) {
            this.f6608h.e(i10, i11, i12, i13, iArr, i14, iArr2);
        }
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        int i12 = this.f6623w;
        if (i12 < 0) {
            return i11;
        }
        if (i11 == i10 - 1) {
            return i12;
        }
        if (i11 >= i12) {
            return i11 + 1;
        }
        return i11;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f6607g.a();
    }

    public int getProgressCircleDiameter() {
        return this.J;
    }

    public int getProgressViewEndOffset() {
        return this.A;
    }

    public int getProgressViewStartOffset() {
        return this.f6626z;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.f6608h.j();
    }

    @Override // androidx.core.view.x0
    public void i(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f6608h.l();
    }

    @Override // androidx.core.view.x0
    public void j(View view, int i10) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // androidx.core.view.x0
    public void k(View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 0) {
            onNestedPreScroll(view, i10, i11, iArr);
        }
    }

    public boolean l() {
        return this.f6603c;
    }

    @Override // androidx.core.view.y0
    public void m(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        int i15;
        if (i14 != 0) {
            return;
        }
        int i16 = iArr[1];
        e(i10, i11, i12, i13, this.f6610j, i14, iArr);
        int i17 = i13 - (iArr[1] - i16);
        if (i17 == 0) {
            i15 = i13 + this.f6610j[1];
        } else {
            i15 = i17;
        }
        if (i15 < 0 && !c()) {
            float abs = this.f6606f + Math.abs(i15);
            this.f6606f = abs;
            p(abs);
            iArr[1] = iArr[1] + i17;
        }
    }

    @Override // androidx.core.view.x0
    public void n(View view, int i10, int i11, int i12, int i13, int i14) {
        m(view, i10, i11, i12, i13, i14, this.f6611k);
    }

    @Override // androidx.core.view.x0
    public boolean o(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            return onStartNestedScroll(view, view2, i10);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        s();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        f();
        int actionMasked = motionEvent.getActionMasked();
        if (this.f6620t && actionMasked == 0) {
            this.f6620t = false;
        }
        if (!isEnabled() || this.f6620t || c() || this.f6603c || this.f6612l) {
            return false;
        }
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked == 6) {
                            r(motionEvent);
                        }
                    }
                } else {
                    int i10 = this.f6618r;
                    if (i10 == -1) {
                        Log.e(P, "Got ACTION_MOVE event but don't have an active pointer id.");
                        return false;
                    }
                    int findPointerIndex = motionEvent.findPointerIndex(i10);
                    if (findPointerIndex < 0) {
                        return false;
                    }
                    v(motionEvent.getY(findPointerIndex));
                }
            }
            this.f6617q = false;
            this.f6618r = -1;
        } else {
            setTargetOffsetTopAndBottom(this.f6626z - this.f6622v.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.f6618r = pointerId;
            this.f6617q = false;
            int findPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (findPointerIndex2 < 0) {
                return false;
            }
            this.f6616p = motionEvent.getY(findPointerIndex2);
        }
        return this.f6617q;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f6601a == null) {
            f();
        }
        View view = this.f6601a;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.f6622v.getMeasuredWidth();
        int measuredHeight2 = this.f6622v.getMeasuredHeight();
        int i14 = measuredWidth / 2;
        int i15 = measuredWidth2 / 2;
        int i16 = this.f6614n;
        this.f6622v.layout(i14 - i15, i16, i14 + i15, measuredHeight2 + i16);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f6601a == null) {
            f();
        }
        View view = this.f6601a;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.f6622v.measure(View.MeasureSpec.makeMeasureSpec(this.J, 1073741824), View.MeasureSpec.makeMeasureSpec(this.J, 1073741824));
        this.f6623w = -1;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            if (getChildAt(i12) == this.f6622v) {
                this.f6623w = i12;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return dispatchNestedFling(f10, f11, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return dispatchNestedPreFling(f10, f11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        if (i11 > 0) {
            float f10 = this.f6606f;
            if (f10 > 0.0f) {
                float f11 = i11;
                if (f11 > f10) {
                    iArr[1] = (int) f10;
                    this.f6606f = 0.0f;
                } else {
                    this.f6606f = f10 - f11;
                    iArr[1] = i11;
                }
                p(this.f6606f);
            }
        }
        if (this.K && i11 > 0 && this.f6606f == 0.0f && Math.abs(i11 - iArr[1]) > 0) {
            this.f6622v.setVisibility(8);
        }
        int[] iArr2 = this.f6609i;
        if (dispatchNestedPreScroll(i10 - iArr[0], i11 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        m(view, i10, i11, i12, i13, 0, this.f6611k);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.f6607g.b(view, view2, i10);
        startNestedScroll(i10 & 2);
        this.f6606f = 0.0f;
        this.f6612l = true;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        k kVar = (k) parcelable;
        super.onRestoreInstanceState(kVar.getSuperState());
        setRefreshing(kVar.f6637a);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        return new k(super.onSaveInstanceState(), this.f6603c);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        if (isEnabled() && !this.f6620t && !this.f6603c && (i10 & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.f6607g.d(view);
        this.f6612l = false;
        float f10 = this.f6606f;
        if (f10 > 0.0f) {
            g(f10);
            this.f6606f = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.f6620t && actionMasked == 0) {
            this.f6620t = false;
        }
        if (!isEnabled() || this.f6620t || c() || this.f6603c || this.f6612l) {
            return false;
        }
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        return false;
                    }
                    if (actionMasked != 5) {
                        if (actionMasked == 6) {
                            r(motionEvent);
                        }
                    } else {
                        int actionIndex = motionEvent.getActionIndex();
                        if (actionIndex < 0) {
                            Log.e(P, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                            return false;
                        }
                        this.f6618r = motionEvent.getPointerId(actionIndex);
                    }
                } else {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f6618r);
                    if (findPointerIndex < 0) {
                        Log.e(P, "Got ACTION_MOVE event but have an invalid active pointer id.");
                        return false;
                    }
                    float y10 = motionEvent.getY(findPointerIndex);
                    v(y10);
                    if (this.f6617q) {
                        float f10 = (y10 - this.f6615o) * 0.5f;
                        if (f10 <= 0.0f) {
                            return false;
                        }
                        getParent().requestDisallowInterceptTouchEvent(true);
                        p(f10);
                    }
                }
            } else {
                int findPointerIndex2 = motionEvent.findPointerIndex(this.f6618r);
                if (findPointerIndex2 < 0) {
                    Log.e(P, "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.f6617q) {
                    this.f6617q = false;
                    g((motionEvent.getY(findPointerIndex2) - this.f6615o) * 0.5f);
                }
                this.f6618r = -1;
                return false;
            }
        } else {
            this.f6618r = motionEvent.getPointerId(0);
            this.f6617q = false;
        }
        return true;
    }

    void q(float f10) {
        int i10 = this.f6624x;
        setTargetOffsetTopAndBottom((i10 + ((int) ((this.f6626z - i10) * f10))) - this.f6622v.getTop());
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        ViewParent parent;
        View view = this.f6601a;
        if (view != null && !g1.U(view)) {
            if (!this.L && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(z10);
                return;
            }
            return;
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    void s() {
        this.f6622v.clearAnimation();
        this.C.stop();
        this.f6622v.setVisibility(8);
        setColorViewAlpha(LoaderCallbackInterface.INIT_FAILED);
        if (this.f6619s) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.f6626z - this.f6614n);
        }
        this.f6614n = this.f6622v.getTop();
    }

    void setAnimationProgress(float f10) {
        this.f6622v.setScaleX(f10);
        this.f6622v.setScaleY(f10);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        f();
        this.C.g(iArr);
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            iArr2[i10] = androidx.core.content.b.getColor(context, iArr[i10]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i10) {
        this.f6605e = i10;
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (!z10) {
            s();
        }
    }

    @Deprecated
    public void setLegacyRequestDisallowInterceptTouchEventEnabled(boolean z10) {
        this.L = z10;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        this.f6608h.m(z10);
    }

    public void setOnRefreshListener(j jVar) {
        this.f6602b = jVar;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i10) {
        setProgressBackgroundColorSchemeResource(i10);
    }

    public void setProgressBackgroundColorSchemeColor(int i10) {
        this.f6622v.setBackgroundColor(i10);
    }

    public void setProgressBackgroundColorSchemeResource(int i10) {
        setProgressBackgroundColorSchemeColor(androidx.core.content.b.getColor(getContext(), i10));
    }

    public void setRefreshing(boolean z10) {
        int i10;
        if (z10 && this.f6603c != z10) {
            this.f6603c = z10;
            if (!this.K) {
                i10 = this.A + this.f6626z;
            } else {
                i10 = this.A;
            }
            setTargetOffsetTopAndBottom(i10 - this.f6614n);
            this.I = false;
            A(this.M);
            return;
        }
        t(z10, false);
    }

    public void setSize(int i10) {
        if (i10 != 0 && i10 != 1) {
            return;
        }
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        if (i10 == 0) {
            this.J = (int) (displayMetrics.density * 56.0f);
        } else {
            this.J = (int) (displayMetrics.density * 40.0f);
        }
        this.f6622v.setImageDrawable(null);
        this.C.m(i10);
        this.f6622v.setImageDrawable(this.C);
    }

    public void setSlingshotDistance(int i10) {
        this.B = i10;
    }

    void setTargetOffsetTopAndBottom(int i10) {
        this.f6622v.bringToFront();
        g1.a0(this.f6622v, i10);
        this.f6614n = this.f6622v.getTop();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i10) {
        return this.f6608h.o(i10);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.f6608h.q();
    }

    void y(Animation.AnimationListener animationListener) {
        c cVar = new c();
        this.E = cVar;
        cVar.setDuration(150L);
        this.f6622v.b(animationListener);
        this.f6622v.clearAnimation();
        this.f6622v.startAnimation(this.E);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class k extends View.BaseSavedState {
        public static final Parcelable.Creator<k> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        final boolean f6637a;

        /* loaded from: classes.dex */
        class a implements Parcelable.Creator<k> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public k createFromParcel(Parcel parcel) {
                return new k(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public k[] newArray(int i10) {
                return new k[i10];
            }
        }

        k(Parcelable parcelable, boolean z10) {
            super(parcelable);
            this.f6637a = z10;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.f6637a ? (byte) 1 : (byte) 0);
        }

        k(Parcel parcel) {
            super(parcel);
            this.f6637a = parcel.readByte() != 0;
        }
    }

    /* loaded from: classes.dex */
    class a implements Animation.AnimationListener {
        a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            j jVar;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (swipeRefreshLayout.f6603c) {
                swipeRefreshLayout.C.setAlpha(LoaderCallbackInterface.INIT_FAILED);
                SwipeRefreshLayout.this.C.start();
                SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
                if (swipeRefreshLayout2.I && (jVar = swipeRefreshLayout2.f6602b) != null) {
                    jVar.onRefresh();
                }
                SwipeRefreshLayout swipeRefreshLayout3 = SwipeRefreshLayout.this;
                swipeRefreshLayout3.f6614n = swipeRefreshLayout3.f6622v.getTop();
                return;
            }
            swipeRefreshLayout.s();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e implements Animation.AnimationListener {
        e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.f6619s) {
                swipeRefreshLayout.y(null);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    public void setOnChildScrollUpCallback(i iVar) {
    }
}

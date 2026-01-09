package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import androidx.appcompat.view.menu.m;
import androidx.core.view.t3;
/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements k0, androidx.core.view.x0, androidx.core.view.y0 {
    static final int[] F = {R$attr.actionBarSize, 16842841};
    ViewPropertyAnimator A;
    final AnimatorListenerAdapter B;
    private final Runnable C;
    private final Runnable D;
    private final androidx.core.view.z0 E;

    /* renamed from: a  reason: collision with root package name */
    private int f1295a;

    /* renamed from: b  reason: collision with root package name */
    private int f1296b;

    /* renamed from: c  reason: collision with root package name */
    private ContentFrameLayout f1297c;

    /* renamed from: d  reason: collision with root package name */
    ActionBarContainer f1298d;

    /* renamed from: e  reason: collision with root package name */
    private l0 f1299e;

    /* renamed from: f  reason: collision with root package name */
    private Drawable f1300f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f1301g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f1302h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f1303i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f1304j;

    /* renamed from: k  reason: collision with root package name */
    boolean f1305k;

    /* renamed from: l  reason: collision with root package name */
    private int f1306l;

    /* renamed from: m  reason: collision with root package name */
    private int f1307m;

    /* renamed from: n  reason: collision with root package name */
    private final Rect f1308n;

    /* renamed from: o  reason: collision with root package name */
    private final Rect f1309o;

    /* renamed from: p  reason: collision with root package name */
    private final Rect f1310p;

    /* renamed from: q  reason: collision with root package name */
    private final Rect f1311q;

    /* renamed from: r  reason: collision with root package name */
    private final Rect f1312r;

    /* renamed from: s  reason: collision with root package name */
    private final Rect f1313s;

    /* renamed from: t  reason: collision with root package name */
    private final Rect f1314t;

    /* renamed from: u  reason: collision with root package name */
    private t3 f1315u;

    /* renamed from: v  reason: collision with root package name */
    private t3 f1316v;

    /* renamed from: w  reason: collision with root package name */
    private t3 f1317w;

    /* renamed from: x  reason: collision with root package name */
    private t3 f1318x;

    /* renamed from: y  reason: collision with root package name */
    private d f1319y;

    /* renamed from: z  reason: collision with root package name */
    private OverScroller f1320z;

    /* loaded from: classes.dex */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = null;
            actionBarOverlayLayout.f1305k = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = null;
            actionBarOverlayLayout.f1305k = false;
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.u();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = actionBarOverlayLayout.f1298d.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.B);
        }
    }

    /* loaded from: classes.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.u();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.A = actionBarOverlayLayout.f1298d.animate().translationY(-ActionBarOverlayLayout.this.f1298d.getHeight()).setListener(ActionBarOverlayLayout.this.B);
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        void a();

        void b();

        void c(boolean z10);

        void d();

        void e();

        void onWindowVisibilityChanged(int i10);
    }

    /* loaded from: classes.dex */
    public static class e extends ViewGroup.MarginLayoutParams {
        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(int i10, int i11) {
            super(i10, i11);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1296b = 0;
        this.f1308n = new Rect();
        this.f1309o = new Rect();
        this.f1310p = new Rect();
        this.f1311q = new Rect();
        this.f1312r = new Rect();
        this.f1313s = new Rect();
        this.f1314t = new Rect();
        t3 t3Var = t3.f4928b;
        this.f1315u = t3Var;
        this.f1316v = t3Var;
        this.f1317w = t3Var;
        this.f1318x = t3Var;
        this.B = new a();
        this.C = new b();
        this.D = new c();
        v(context);
        this.E = new androidx.core.view.z0(this);
    }

    private void A() {
        u();
        this.C.run();
    }

    private boolean B(float f10) {
        this.f1320z.fling(0, 0, 0, (int) f10, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.f1320z.getFinalY() > this.f1298d.getHeight()) {
            return true;
        }
        return false;
    }

    private void p() {
        u();
        this.D.run();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean q(android.view.View r3, android.graphics.Rect r4, boolean r5, boolean r6, boolean r7, boolean r8) {
        /*
            r2 = this;
            android.view.ViewGroup$LayoutParams r3 = r3.getLayoutParams()
            androidx.appcompat.widget.ActionBarOverlayLayout$e r3 = (androidx.appcompat.widget.ActionBarOverlayLayout.e) r3
            r0 = 1
            if (r5 == 0) goto L13
            int r5 = r3.leftMargin
            int r1 = r4.left
            if (r5 == r1) goto L13
            r3.leftMargin = r1
            r5 = r0
            goto L14
        L13:
            r5 = 0
        L14:
            if (r6 == 0) goto L1f
            int r6 = r3.topMargin
            int r1 = r4.top
            if (r6 == r1) goto L1f
            r3.topMargin = r1
            r5 = r0
        L1f:
            if (r8 == 0) goto L2a
            int r6 = r3.rightMargin
            int r8 = r4.right
            if (r6 == r8) goto L2a
            r3.rightMargin = r8
            r5 = r0
        L2a:
            if (r7 == 0) goto L35
            int r6 = r3.bottomMargin
            int r4 = r4.bottom
            if (r6 == r4) goto L35
            r3.bottomMargin = r4
            goto L36
        L35:
            r0 = r5
        L36:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.q(android.view.View, android.graphics.Rect, boolean, boolean, boolean, boolean):boolean");
    }

    private l0 t(View view) {
        if (view instanceof l0) {
            return (l0) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    private void v(Context context) {
        boolean z10;
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(F);
        boolean z11 = false;
        this.f1295a = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.f1300f = drawable;
        if (drawable == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        setWillNotDraw(z10);
        obtainStyledAttributes.recycle();
        if (context.getApplicationInfo().targetSdkVersion < 19) {
            z11 = true;
        }
        this.f1301g = z11;
        this.f1320z = new OverScroller(context);
    }

    private void x() {
        u();
        postDelayed(this.D, 600L);
    }

    private void y() {
        u();
        postDelayed(this.C, 600L);
    }

    @Override // androidx.appcompat.widget.k0
    public boolean a() {
        z();
        return this.f1299e.a();
    }

    @Override // androidx.appcompat.widget.k0
    public boolean b() {
        z();
        return this.f1299e.b();
    }

    @Override // androidx.appcompat.widget.k0
    public boolean c() {
        z();
        return this.f1299e.c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // androidx.appcompat.widget.k0
    public void d(Menu menu, m.a aVar) {
        z();
        this.f1299e.d(menu, aVar);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i10;
        super.draw(canvas);
        if (this.f1300f != null && !this.f1301g) {
            if (this.f1298d.getVisibility() == 0) {
                i10 = (int) (this.f1298d.getBottom() + this.f1298d.getTranslationY() + 0.5f);
            } else {
                i10 = 0;
            }
            this.f1300f.setBounds(0, i10, getWidth(), this.f1300f.getIntrinsicHeight() + i10);
            this.f1300f.draw(canvas);
        }
    }

    @Override // androidx.appcompat.widget.k0
    public boolean e() {
        z();
        return this.f1299e.e();
    }

    @Override // androidx.appcompat.widget.k0
    public void f() {
        z();
        this.f1299e.f();
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.k0
    public boolean g() {
        z();
        return this.f1299e.g();
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f1298d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.E.a();
    }

    public CharSequence getTitle() {
        z();
        return this.f1299e.getTitle();
    }

    @Override // androidx.appcompat.widget.k0
    public void h(int i10) {
        z();
        if (i10 != 2) {
            if (i10 != 5) {
                if (i10 == 109) {
                    setOverlayMode(true);
                    return;
                }
                return;
            }
            this.f1299e.w();
            return;
        }
        this.f1299e.p();
    }

    @Override // androidx.core.view.x0
    public void i(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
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

    @Override // androidx.appcompat.widget.k0
    public void l() {
        z();
        this.f1299e.r();
    }

    @Override // androidx.core.view.y0
    public void m(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        n(view, i10, i11, i12, i13, i14);
    }

    @Override // androidx.core.view.x0
    public void n(View view, int i10, int i11, int i12, int i13, int i14) {
        if (i14 == 0) {
            onNestedScroll(view, i10, i11, i12, i13);
        }
    }

    @Override // androidx.core.view.x0
    public boolean o(View view, View view2, int i10, int i11) {
        if (i11 == 0 && onStartNestedScroll(view, view2, i10)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        z();
        t3 x10 = t3.x(windowInsets, this);
        boolean q10 = q(this.f1298d, new Rect(x10.j(), x10.l(), x10.k(), x10.i()), true, true, false, true);
        androidx.core.view.g1.f(this, x10, this.f1308n);
        Rect rect = this.f1308n;
        t3 m10 = x10.m(rect.left, rect.top, rect.right, rect.bottom);
        this.f1315u = m10;
        boolean z10 = true;
        if (!this.f1316v.equals(m10)) {
            this.f1316v = this.f1315u;
            q10 = true;
        }
        if (!this.f1309o.equals(this.f1308n)) {
            this.f1309o.set(this.f1308n);
        } else {
            z10 = q10;
        }
        if (z10) {
            requestLayout();
        }
        return x10.a().c().b().v();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        v(getContext());
        androidx.core.view.g1.m0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i15 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i16 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i15, i16, measuredWidth + i15, measuredHeight + i16);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        boolean z10;
        int measuredHeight;
        z();
        measureChildWithMargins(this.f1298d, i10, 0, i11, 0);
        e eVar = (e) this.f1298d.getLayoutParams();
        int max = Math.max(0, this.f1298d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int max2 = Math.max(0, this.f1298d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.f1298d.getMeasuredState());
        if ((androidx.core.view.g1.L(this) & 256) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            measuredHeight = this.f1295a;
            if (this.f1303i && this.f1298d.getTabContainer() != null) {
                measuredHeight += this.f1295a;
            }
        } else {
            measuredHeight = this.f1298d.getVisibility() != 8 ? this.f1298d.getMeasuredHeight() : 0;
        }
        this.f1310p.set(this.f1308n);
        t3 t3Var = this.f1315u;
        this.f1317w = t3Var;
        if (!this.f1302h && !z10) {
            Rect rect = this.f1310p;
            rect.top += measuredHeight;
            rect.bottom += 0;
            this.f1317w = t3Var.m(0, measuredHeight, 0, 0);
        } else {
            this.f1317w = new t3.b(this.f1317w).d(androidx.core.graphics.c.b(t3Var.j(), this.f1317w.l() + measuredHeight, this.f1317w.k(), this.f1317w.i() + 0)).a();
        }
        q(this.f1297c, this.f1310p, true, true, true, true);
        if (!this.f1318x.equals(this.f1317w)) {
            t3 t3Var2 = this.f1317w;
            this.f1318x = t3Var2;
            androidx.core.view.g1.g(this.f1297c, t3Var2);
        }
        measureChildWithMargins(this.f1297c, i10, 0, i11, 0);
        e eVar2 = (e) this.f1297c.getLayoutParams();
        int max3 = Math.max(max, this.f1297c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int max4 = Math.max(max2, this.f1297c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.f1297c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(max3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i10, combineMeasuredStates2), View.resolveSizeAndState(Math.max(max4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i11, combineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (this.f1304j && z10) {
            if (B(f11)) {
                p();
            } else {
                A();
            }
            this.f1305k = true;
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        int i14 = this.f1306l + i11;
        this.f1306l = i14;
        setActionBarHideOffset(i14);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.E.b(view, view2, i10);
        this.f1306l = getActionBarHideOffset();
        u();
        d dVar = this.f1319y;
        if (dVar != null) {
            dVar.e();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        if ((i10 & 2) != 0 && this.f1298d.getVisibility() == 0) {
            return this.f1304j;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.f1304j && !this.f1305k) {
            if (this.f1306l <= this.f1298d.getHeight()) {
                y();
            } else {
                x();
            }
        }
        d dVar = this.f1319y;
        if (dVar != null) {
            dVar.b();
        }
    }

    @Override // android.view.View
    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int i10) {
        boolean z10;
        super.onWindowSystemUiVisibilityChanged(i10);
        z();
        int i11 = this.f1307m ^ i10;
        this.f1307m = i10;
        boolean z11 = false;
        if ((i10 & 4) == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if ((i10 & 256) != 0) {
            z11 = true;
        }
        d dVar = this.f1319y;
        if (dVar != null) {
            dVar.c(!z11);
            if (!z10 && z11) {
                this.f1319y.d();
            } else {
                this.f1319y.a();
            }
        }
        if ((i11 & 256) != 0 && this.f1319y != null) {
            androidx.core.view.g1.m0(this);
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        this.f1296b = i10;
        d dVar = this.f1319y;
        if (dVar != null) {
            dVar.onWindowVisibilityChanged(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: r */
    public e generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    @Override // android.view.ViewGroup
    /* renamed from: s */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    public void setActionBarHideOffset(int i10) {
        u();
        this.f1298d.setTranslationY(-Math.max(0, Math.min(i10, this.f1298d.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.f1319y = dVar;
        if (getWindowToken() != null) {
            this.f1319y.onWindowVisibilityChanged(this.f1296b);
            int i10 = this.f1307m;
            if (i10 != 0) {
                onWindowSystemUiVisibilityChanged(i10);
                androidx.core.view.g1.m0(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z10) {
        this.f1303i = z10;
    }

    public void setHideOnContentScrollEnabled(boolean z10) {
        if (z10 != this.f1304j) {
            this.f1304j = z10;
            if (!z10) {
                u();
                setActionBarHideOffset(0);
            }
        }
    }

    public void setIcon(int i10) {
        z();
        this.f1299e.setIcon(i10);
    }

    public void setLogo(int i10) {
        z();
        this.f1299e.t(i10);
    }

    public void setOverlayMode(boolean z10) {
        boolean z11;
        this.f1302h = z10;
        if (z10 && getContext().getApplicationInfo().targetSdkVersion < 19) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f1301g = z11;
    }

    @Override // androidx.appcompat.widget.k0
    public void setWindowCallback(Window.Callback callback) {
        z();
        this.f1299e.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.k0
    public void setWindowTitle(CharSequence charSequence) {
        z();
        this.f1299e.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    void u() {
        removeCallbacks(this.C);
        removeCallbacks(this.D);
        ViewPropertyAnimator viewPropertyAnimator = this.A;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public boolean w() {
        return this.f1302h;
    }

    void z() {
        if (this.f1297c == null) {
            this.f1297c = (ContentFrameLayout) findViewById(R$id.action_bar_activity_content);
            this.f1298d = (ActionBarContainer) findViewById(R$id.action_bar_container);
            this.f1299e = t(findViewById(R$id.action_bar));
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        z();
        this.f1299e.setIcon(drawable);
    }

    public void setShowingForActionMode(boolean z10) {
    }

    public void setUiOptions(int i10) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
    }
}

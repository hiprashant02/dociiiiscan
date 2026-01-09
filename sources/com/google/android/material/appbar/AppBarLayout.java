package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.a1;
import androidx.core.view.accessibility.b0;
import androidx.core.view.accessibility.y;
import androidx.core.view.g1;
import androidx.core.view.t3;
import androidx.core.view.v0;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import java.lang.ref.WeakReference;
import java.util.List;
import org.opencv.android.LoaderCallbackInterface;
/* loaded from: classes3.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.b {

    /* renamed from: y */
    private static final int f16672y = R$style.Widget_Design_AppBarLayout;

    /* renamed from: a */
    private int f16673a;

    /* renamed from: b */
    private int f16674b;

    /* renamed from: c */
    private int f16675c;

    /* renamed from: d */
    private int f16676d;

    /* renamed from: e */
    private boolean f16677e;

    /* renamed from: f */
    private int f16678f;

    /* renamed from: g */
    private t3 f16679g;

    /* renamed from: h */
    private List<b> f16680h;

    /* renamed from: i */
    private boolean f16681i;

    /* renamed from: j */
    private boolean f16682j;

    /* renamed from: k */
    private boolean f16683k;

    /* renamed from: l */
    private boolean f16684l;

    /* renamed from: m */
    private int f16685m;

    /* renamed from: n */
    private WeakReference<View> f16686n;

    /* renamed from: o */
    private final ColorStateList f16687o;

    /* renamed from: p */
    private ValueAnimator f16688p;

    /* renamed from: q */
    private ValueAnimator.AnimatorUpdateListener f16689q;

    /* renamed from: r */
    private final List<f> f16690r;

    /* renamed from: s */
    private final long f16691s;

    /* renamed from: t */
    private final TimeInterpolator f16692t;

    /* renamed from: u */
    private int[] f16693u;

    /* renamed from: v */
    private Drawable f16694v;

    /* renamed from: w */
    private final float f16695w;

    /* renamed from: x */
    private Behavior f16696x;

    /* loaded from: classes3.dex */
    public static class BaseBehavior<T extends AppBarLayout> extends com.google.android.material.appbar.e<T> {

        /* renamed from: h */
        private int f16697h;

        /* renamed from: i */
        private int f16698i;

        /* renamed from: j */
        private ValueAnimator f16699j;

        /* renamed from: k */
        private e f16700k;

        /* renamed from: l */
        private WeakReference<View> f16701l;

        /* renamed from: m */
        private boolean f16702m;

        /* loaded from: classes3.dex */
        public class a implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: a */
            final /* synthetic */ CoordinatorLayout f16703a;

            /* renamed from: b */
            final /* synthetic */ AppBarLayout f16704b;

            a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
                BaseBehavior.this = r1;
                this.f16703a = coordinatorLayout;
                this.f16704b = appBarLayout;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                BaseBehavior.this.i(this.f16703a, this.f16704b, ((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }

        /* loaded from: classes3.dex */
        public class b extends androidx.core.view.a {
            b() {
                BaseBehavior.this = r1;
            }

            @Override // androidx.core.view.a
            public void g(View view, y yVar) {
                super.g(view, yVar);
                yVar.v0(BaseBehavior.this.f16702m);
                yVar.b0(ScrollView.class.getName());
            }
        }

        /* loaded from: classes3.dex */
        public class c implements b0 {

            /* renamed from: a */
            final /* synthetic */ CoordinatorLayout f16707a;

            /* renamed from: b */
            final /* synthetic */ AppBarLayout f16708b;

            /* renamed from: c */
            final /* synthetic */ View f16709c;

            /* renamed from: d */
            final /* synthetic */ int f16710d;

            c(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10) {
                BaseBehavior.this = r1;
                this.f16707a = coordinatorLayout;
                this.f16708b = appBarLayout;
                this.f16709c = view;
                this.f16710d = i10;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.core.view.accessibility.b0
            public boolean a(View view, b0.a aVar) {
                BaseBehavior.this.onNestedPreScroll(this.f16707a, this.f16708b, this.f16709c, 0, this.f16710d, new int[]{0, 0}, 1);
                return true;
            }
        }

        /* loaded from: classes3.dex */
        public class d implements b0 {

            /* renamed from: a */
            final /* synthetic */ AppBarLayout f16712a;

            /* renamed from: b */
            final /* synthetic */ boolean f16713b;

            d(AppBarLayout appBarLayout, boolean z10) {
                BaseBehavior.this = r1;
                this.f16712a = appBarLayout;
                this.f16713b = z10;
            }

            @Override // androidx.core.view.accessibility.b0
            public boolean a(View view, b0.a aVar) {
                this.f16712a.setExpanded(this.f16713b);
                return true;
            }
        }

        public BaseBehavior() {
        }

        private int A(T t10, int i10) {
            int childCount = t10.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = t10.getChildAt(i11);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                e eVar = (e) childAt.getLayoutParams();
                if (v(eVar.c(), 32)) {
                    top -= ((LinearLayout.LayoutParams) eVar).topMargin;
                    bottom += ((LinearLayout.LayoutParams) eVar).bottomMargin;
                }
                int i12 = -i10;
                if (top <= i12 && bottom >= i12) {
                    return i11;
                }
            }
            return -1;
        }

        private View B(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (((CoordinatorLayout.f) childAt.getLayoutParams()).f() instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        private int E(T t10, int i10) {
            int abs = Math.abs(i10);
            int childCount = t10.getChildCount();
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (i12 >= childCount) {
                    break;
                }
                View childAt = t10.getChildAt(i12);
                e eVar = (e) childAt.getLayoutParams();
                Interpolator d10 = eVar.d();
                if (abs >= childAt.getTop() && abs <= childAt.getBottom()) {
                    if (d10 != null) {
                        int c10 = eVar.c();
                        if ((c10 & 1) != 0) {
                            i11 = 0 + childAt.getHeight() + ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin;
                            if ((c10 & 2) != 0) {
                                i11 -= g1.C(childAt);
                            }
                        }
                        if (g1.y(childAt)) {
                            i11 -= t10.getTopInset();
                        }
                        if (i11 > 0) {
                            float f10 = i11;
                            return Integer.signum(i10) * (childAt.getTop() + Math.round(f10 * d10.getInterpolation((abs - childAt.getTop()) / f10)));
                        }
                    }
                } else {
                    i12++;
                }
            }
            return i10;
        }

        public /* synthetic */ boolean F(View view, AppBarLayout appBarLayout, View view2, KeyEvent keyEvent) {
            x(keyEvent, view, appBarLayout);
            return false;
        }

        public /* synthetic */ boolean G(View view, AppBarLayout appBarLayout, View view2, int i10, KeyEvent keyEvent) {
            x(keyEvent, view, appBarLayout);
            return false;
        }

        private boolean T(CoordinatorLayout coordinatorLayout, T t10) {
            List<View> s10 = coordinatorLayout.s(t10);
            int size = s10.size();
            for (int i10 = 0; i10 < size; i10++) {
                CoordinatorLayout.c f10 = ((CoordinatorLayout.f) s10.get(i10).getLayoutParams()).f();
                if (f10 instanceof ScrollingViewBehavior) {
                    if (((ScrollingViewBehavior) f10).getOverlayTop() == 0) {
                        return false;
                    }
                    return true;
                }
            }
            return false;
        }

        private void U(CoordinatorLayout coordinatorLayout, T t10) {
            int topInset = t10.getTopInset() + t10.getPaddingTop();
            int f10 = f() - topInset;
            int A = A(t10, f10);
            if (A >= 0) {
                View childAt = t10.getChildAt(A);
                e eVar = (e) childAt.getLayoutParams();
                int c10 = eVar.c();
                if ((c10 & 17) == 17) {
                    int i10 = -childAt.getTop();
                    int i11 = -childAt.getBottom();
                    if (A == 0 && g1.y(t10) && g1.y(childAt)) {
                        i10 -= t10.getTopInset();
                    }
                    if (v(c10, 2)) {
                        i11 += g1.C(childAt);
                    } else if (v(c10, 5)) {
                        int C = g1.C(childAt) + i11;
                        if (f10 < C) {
                            i10 = C;
                        } else {
                            i11 = C;
                        }
                    }
                    if (v(c10, 32)) {
                        i10 += ((LinearLayout.LayoutParams) eVar).topMargin;
                        i11 -= ((LinearLayout.LayoutParams) eVar).bottomMargin;
                    }
                    q(coordinatorLayout, t10, w0.a.b(s(f10, i11, i10) + topInset, -t10.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        private void V(CoordinatorLayout coordinatorLayout, T t10) {
            View B;
            g1.j0(coordinatorLayout, y.a.f4827q.b());
            g1.j0(coordinatorLayout, y.a.f4828r.b());
            if (t10.getTotalScrollRange() == 0 || (B = B(coordinatorLayout)) == null || !w(t10)) {
                return;
            }
            if (!g1.N(coordinatorLayout)) {
                g1.p0(coordinatorLayout, new b());
            }
            this.f16702m = o(coordinatorLayout, t10, B);
        }

        private void W(CoordinatorLayout coordinatorLayout, T t10, int i10, int i11, boolean z10) {
            View z11 = z(t10, i10);
            boolean z12 = false;
            if (z11 != null) {
                int c10 = ((e) z11.getLayoutParams()).c();
                if ((c10 & 1) != 0) {
                    int C = g1.C(z11);
                    if (i11 <= 0 || (c10 & 12) == 0 ? !((c10 & 2) == 0 || (-i10) < (z11.getBottom() - C) - t10.getTopInset()) : (-i10) >= (z11.getBottom() - C) - t10.getTopInset()) {
                        z12 = true;
                    }
                }
            }
            if (t10.n()) {
                z12 = t10.z(y(coordinatorLayout));
            }
            boolean w10 = t10.w(z12);
            if (z10 || (w10 && T(coordinatorLayout, t10))) {
                t10.jumpDrawablesToCurrentState();
            }
        }

        private boolean o(CoordinatorLayout coordinatorLayout, T t10, View view) {
            boolean z10 = false;
            if (f() != (-t10.getTotalScrollRange())) {
                p(coordinatorLayout, t10, y.a.f4827q, false);
                z10 = true;
            }
            if (f() != 0) {
                if (view.canScrollVertically(-1)) {
                    int i10 = -t10.getDownNestedPreScrollRange();
                    if (i10 != 0) {
                        g1.l0(coordinatorLayout, y.a.f4828r, null, new c(coordinatorLayout, t10, view, i10));
                        return true;
                    }
                } else {
                    p(coordinatorLayout, t10, y.a.f4828r, true);
                    return true;
                }
            }
            return z10;
        }

        private void p(CoordinatorLayout coordinatorLayout, T t10, y.a aVar, boolean z10) {
            g1.l0(coordinatorLayout, aVar, null, new d(t10, z10));
        }

        private void q(CoordinatorLayout coordinatorLayout, T t10, int i10, float f10) {
            int height;
            int abs = Math.abs(f() - i10);
            float abs2 = Math.abs(f10);
            if (abs2 > 0.0f) {
                height = Math.round((abs / abs2) * 1000.0f) * 3;
            } else {
                height = (int) (((abs / t10.getHeight()) + 1.0f) * 150.0f);
            }
            r(coordinatorLayout, t10, i10, height);
        }

        private void r(CoordinatorLayout coordinatorLayout, T t10, int i10, int i11) {
            int f10 = f();
            if (f10 == i10) {
                ValueAnimator valueAnimator = this.f16699j;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f16699j.cancel();
                    return;
                }
                return;
            }
            ValueAnimator valueAnimator2 = this.f16699j;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f16699j = valueAnimator3;
                valueAnimator3.setInterpolator(ta.a.f52955e);
                this.f16699j.addUpdateListener(new a(coordinatorLayout, t10));
            } else {
                valueAnimator2.cancel();
            }
            this.f16699j.setDuration(Math.min(i11, 600));
            this.f16699j.setIntValues(f10, i10);
            this.f16699j.start();
        }

        private int s(int i10, int i11, int i12) {
            if (i10 >= (i11 + i12) / 2) {
                return i12;
            }
            return i11;
        }

        private boolean u(CoordinatorLayout coordinatorLayout, T t10, View view) {
            if (t10.j() && coordinatorLayout.getHeight() - view.getHeight() <= t10.getHeight()) {
                return true;
            }
            return false;
        }

        private static boolean v(int i10, int i11) {
            if ((i10 & i11) == i11) {
                return true;
            }
            return false;
        }

        private boolean w(AppBarLayout appBarLayout) {
            int childCount = appBarLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                if (((e) appBarLayout.getChildAt(i10).getLayoutParams()).f16723a != 0) {
                    return true;
                }
            }
            return false;
        }

        private void x(KeyEvent keyEvent, View view, AppBarLayout appBarLayout) {
            if (keyEvent.getAction() == 0 || keyEvent.getAction() == 1) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 19 && keyCode != 280 && keyCode != 92) {
                    if ((keyCode == 20 || keyCode == 281 || keyCode == 93) && view.getScrollY() > 0) {
                        appBarLayout.setExpanded(false);
                    }
                } else if (view.getScrollY() < view.getMeasuredHeight() * 0.1d) {
                    appBarLayout.setExpanded(true);
                }
            }
        }

        private View y(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if ((childAt instanceof v0) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        private static View z(AppBarLayout appBarLayout, int i10) {
            int abs = Math.abs(i10);
            int childCount = appBarLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = appBarLayout.getChildAt(i11);
                if (abs >= childAt.getTop() && abs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        @Override // com.google.android.material.appbar.e
        /* renamed from: C */
        public int d(T t10) {
            return -t10.getDownNestedScrollRange();
        }

        @Override // com.google.android.material.appbar.e
        /* renamed from: D */
        public int e(T t10) {
            return t10.getTotalScrollRange();
        }

        @Override // com.google.android.material.appbar.e
        /* renamed from: H */
        public void g(CoordinatorLayout coordinatorLayout, T t10) {
            U(coordinatorLayout, t10);
            if (t10.n()) {
                t10.w(t10.z(y(coordinatorLayout)));
            }
        }

        @Override // com.google.android.material.appbar.g, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: I */
        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, T t10, int i10) {
            boolean z10;
            int round;
            boolean onLayoutChild = super.onLayoutChild(coordinatorLayout, t10, i10);
            int pendingAction = t10.getPendingAction();
            e eVar = this.f16700k;
            if (eVar != null && (pendingAction & 8) == 0) {
                if (eVar.f16715c) {
                    i(coordinatorLayout, t10, -t10.getTotalScrollRange());
                } else if (eVar.f16716d) {
                    i(coordinatorLayout, t10, 0);
                } else {
                    View childAt = t10.getChildAt(eVar.f16717e);
                    int i11 = -childAt.getBottom();
                    if (this.f16700k.f16719g) {
                        round = g1.C(childAt) + t10.getTopInset();
                    } else {
                        round = Math.round(childAt.getHeight() * this.f16700k.f16718f);
                    }
                    i(coordinatorLayout, t10, i11 + round);
                }
            } else if (pendingAction != 0) {
                if ((pendingAction & 4) != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if ((pendingAction & 2) != 0) {
                    int i12 = -t10.getUpNestedPreScrollRange();
                    if (z10) {
                        q(coordinatorLayout, t10, i12, 0.0f);
                    } else {
                        i(coordinatorLayout, t10, i12);
                    }
                } else if ((pendingAction & 1) != 0) {
                    if (z10) {
                        q(coordinatorLayout, t10, 0, 0.0f);
                    } else {
                        i(coordinatorLayout, t10, 0);
                    }
                }
            }
            t10.s();
            this.f16700k = null;
            setTopAndBottomOffset(w0.a.b(getTopAndBottomOffset(), -t10.getTotalScrollRange(), 0));
            W(coordinatorLayout, t10, getTopAndBottomOffset(), 0, true);
            t10.q(getTopAndBottomOffset());
            V(coordinatorLayout, t10);
            View y10 = y(coordinatorLayout);
            if (y10 != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    y10.addOnUnhandledKeyEventListener(new com.google.android.material.appbar.c(this, y10, t10));
                } else {
                    y10.setOnKeyListener(new com.google.android.material.appbar.d(this, y10, t10));
                }
            }
            return onLayoutChild;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: J */
        public boolean onMeasureChild(CoordinatorLayout coordinatorLayout, T t10, int i10, int i11, int i12, int i13) {
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) t10.getLayoutParams())).height == -2) {
                coordinatorLayout.J(t10, i10, i11, View.MeasureSpec.makeMeasureSpec(0, 0), i13);
                return true;
            }
            return super.onMeasureChild(coordinatorLayout, t10, i10, i11, i12, i13);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: K */
        public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, T t10, View view, int i10, int i11, int[] iArr, int i12) {
            int i13;
            int i14;
            if (i11 != 0) {
                if (i11 < 0) {
                    i13 = -t10.getTotalScrollRange();
                    i14 = t10.getDownNestedPreScrollRange() + i13;
                } else {
                    i13 = -t10.getUpNestedPreScrollRange();
                    i14 = 0;
                }
                int i15 = i13;
                int i16 = i14;
                if (i15 != i16) {
                    iArr[1] = h(coordinatorLayout, t10, i11, i15, i16);
                }
            }
            if (t10.n()) {
                t10.w(t10.z(view));
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: L */
        public void onNestedScroll(CoordinatorLayout coordinatorLayout, T t10, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
            if (i13 < 0) {
                iArr[1] = h(coordinatorLayout, t10, i13, -t10.getDownNestedScrollRange(), 0);
            }
            if (i13 == 0) {
                V(coordinatorLayout, t10);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: M */
        public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, T t10, Parcelable parcelable) {
            if (parcelable instanceof e) {
                Q((e) parcelable, true);
                super.onRestoreInstanceState(coordinatorLayout, t10, this.f16700k.a());
                return;
            }
            super.onRestoreInstanceState(coordinatorLayout, t10, parcelable);
            this.f16700k = null;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: N */
        public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, T t10) {
            Parcelable onSaveInstanceState = super.onSaveInstanceState(coordinatorLayout, t10);
            e R = R(onSaveInstanceState, t10);
            if (R != null) {
                return R;
            }
            return onSaveInstanceState;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: O */
        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, T t10, View view, View view2, int i10, int i11) {
            boolean z10;
            ValueAnimator valueAnimator;
            if ((i10 & 2) != 0 && (t10.n() || u(coordinatorLayout, t10, view))) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 && (valueAnimator = this.f16699j) != null) {
                valueAnimator.cancel();
            }
            this.f16701l = null;
            this.f16698i = i11;
            return z10;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: P */
        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, T t10, View view, int i10) {
            if (this.f16698i == 0 || i10 == 1) {
                U(coordinatorLayout, t10);
                if (t10.n()) {
                    t10.w(t10.z(view));
                }
            }
            this.f16701l = new WeakReference<>(view);
        }

        void Q(e eVar, boolean z10) {
            if (this.f16700k == null || z10) {
                this.f16700k = eVar;
            }
        }

        e R(Parcelable parcelable, T t10) {
            boolean z10;
            boolean z11;
            int topAndBottomOffset = getTopAndBottomOffset();
            int childCount = t10.getChildCount();
            boolean z12 = false;
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = t10.getChildAt(i10);
                int bottom = childAt.getBottom() + topAndBottomOffset;
                if (childAt.getTop() + topAndBottomOffset <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = a1.a.f37b;
                    }
                    e eVar = new e(parcelable);
                    if (topAndBottomOffset == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    eVar.f16716d = z10;
                    if (!z10 && (-topAndBottomOffset) >= t10.getTotalScrollRange()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    eVar.f16715c = z11;
                    eVar.f16717e = i10;
                    if (bottom == g1.C(childAt) + t10.getTopInset()) {
                        z12 = true;
                    }
                    eVar.f16719g = z12;
                    eVar.f16718f = bottom / childAt.getHeight();
                    return eVar;
                }
            }
            return null;
        }

        @Override // com.google.android.material.appbar.e
        /* renamed from: S */
        public int j(CoordinatorLayout coordinatorLayout, T t10, int i10, int i11, int i12) {
            int i13;
            int f10 = f();
            int i14 = 0;
            if (i11 != 0 && f10 >= i11 && f10 <= i12) {
                int b10 = w0.a.b(i10, i11, i12);
                if (f10 != b10) {
                    if (t10.h()) {
                        i13 = E(t10, b10);
                    } else {
                        i13 = b10;
                    }
                    boolean topAndBottomOffset = setTopAndBottomOffset(i13);
                    int i15 = f10 - b10;
                    this.f16697h = b10 - i13;
                    int i16 = 1;
                    if (topAndBottomOffset) {
                        while (i14 < t10.getChildCount()) {
                            e eVar = (e) t10.getChildAt(i14).getLayoutParams();
                            c b11 = eVar.b();
                            if (b11 != null && (eVar.c() & 1) != 0) {
                                b11.a(t10, t10.getChildAt(i14), getTopAndBottomOffset());
                            }
                            i14++;
                        }
                    }
                    if (!topAndBottomOffset && t10.h()) {
                        coordinatorLayout.f(t10);
                    }
                    t10.q(getTopAndBottomOffset());
                    if (b10 < f10) {
                        i16 = -1;
                    }
                    W(coordinatorLayout, t10, b10, i16, false);
                    i14 = i15;
                }
            } else {
                this.f16697h = 0;
            }
            V(coordinatorLayout, t10);
            return i14;
        }

        @Override // com.google.android.material.appbar.e
        int f() {
            return getTopAndBottomOffset() + this.f16697h;
        }

        @Override // com.google.android.material.appbar.e
        /* renamed from: t */
        public boolean a(T t10) {
            WeakReference<View> weakReference = this.f16701l;
            if (weakReference == null) {
                return true;
            }
            View view = weakReference.get();
            if (view != null && view.isShown() && !view.canScrollVertically(-1)) {
                return true;
            }
            return false;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* loaded from: classes3.dex */
        public static class e extends a1.a {
            public static final Parcelable.Creator<e> CREATOR = new a();

            /* renamed from: c */
            boolean f16715c;

            /* renamed from: d */
            boolean f16716d;

            /* renamed from: e */
            int f16717e;

            /* renamed from: f */
            float f16718f;

            /* renamed from: g */
            boolean f16719g;

            /* loaded from: classes3.dex */
            class a implements Parcelable.ClassLoaderCreator<e> {
                a() {
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: a */
                public e createFromParcel(Parcel parcel) {
                    return new e(parcel, null);
                }

                @Override // android.os.Parcelable.ClassLoaderCreator
                /* renamed from: b */
                public e createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new e(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: c */
                public e[] newArray(int i10) {
                    return new e[i10];
                }
            }

            public e(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f16715c = parcel.readByte() != 0;
                this.f16716d = parcel.readByte() != 0;
                this.f16717e = parcel.readInt();
                this.f16718f = parcel.readFloat();
                this.f16719g = parcel.readByte() != 0;
            }

            @Override // a1.a, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i10) {
                super.writeToParcel(parcel, i10);
                parcel.writeByte(this.f16715c ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.f16716d ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.f16717e);
                parcel.writeFloat(this.f16718f);
                parcel.writeByte(this.f16719g ? (byte) 1 : (byte) 0);
            }

            public e(Parcelable parcelable) {
                super(parcelable);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ boolean I(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10) {
            return super.onLayoutChild(coordinatorLayout, appBarLayout, i10);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ boolean J(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i10, int i11, int i12, int i13) {
            return super.onMeasureChild(coordinatorLayout, appBarLayout, i10, i11, i12, i13);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void K(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10, int i11, int[] iArr, int i12) {
            super.onNestedPreScroll(coordinatorLayout, appBarLayout, view, i10, i11, iArr, i12);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void L(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
            super.onNestedScroll(coordinatorLayout, appBarLayout, view, i10, i11, i12, i13, i14, iArr);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void M(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            super.onRestoreInstanceState(coordinatorLayout, appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ Parcelable N(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            return super.onSaveInstanceState(coordinatorLayout, appBarLayout);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ boolean O(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i10, int i11) {
            return super.onStartNestedScroll(coordinatorLayout, appBarLayout, view, view2, i10, i11);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void P(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i10) {
            super.onStopNestedScroll(coordinatorLayout, appBarLayout, view, i10);
        }

        @Override // com.google.android.material.appbar.g
        public /* bridge */ /* synthetic */ int getLeftAndRightOffset() {
            return super.getLeftAndRightOffset();
        }

        @Override // com.google.android.material.appbar.g
        public /* bridge */ /* synthetic */ int getTopAndBottomOffset() {
            return super.getTopAndBottomOffset();
        }

        @Override // com.google.android.material.appbar.g
        public /* bridge */ /* synthetic */ boolean isHorizontalOffsetEnabled() {
            return super.isHorizontalOffsetEnabled();
        }

        @Override // com.google.android.material.appbar.g
        public /* bridge */ /* synthetic */ boolean isVerticalOffsetEnabled() {
            return super.isVerticalOffsetEnabled();
        }

        @Override // com.google.android.material.appbar.e, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.onInterceptTouchEvent(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.e, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean onTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.onTouchEvent(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.g
        public /* bridge */ /* synthetic */ void setHorizontalOffsetEnabled(boolean z10) {
            super.setHorizontalOffsetEnabled(z10);
        }

        @Override // com.google.android.material.appbar.g
        public /* bridge */ /* synthetic */ boolean setLeftAndRightOffset(int i10) {
            return super.setLeftAndRightOffset(i10);
        }

        @Override // com.google.android.material.appbar.g
        public /* bridge */ /* synthetic */ boolean setTopAndBottomOffset(int i10) {
            return super.setTopAndBottomOffset(i10);
        }

        @Override // com.google.android.material.appbar.g
        public /* bridge */ /* synthetic */ void setVerticalOffsetEnabled(boolean z10) {
            super.setVerticalOffsetEnabled(z10);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* loaded from: classes3.dex */
    public static class ScrollingViewBehavior extends com.google.android.material.appbar.f {
        public ScrollingViewBehavior() {
        }

        private static int getAppBarLayoutOffset(AppBarLayout appBarLayout) {
            CoordinatorLayout.c f10 = ((CoordinatorLayout.f) appBarLayout.getLayoutParams()).f();
            if (f10 instanceof BaseBehavior) {
                return ((BaseBehavior) f10).f();
            }
            return 0;
        }

        private void offsetChildAsNeeded(View view, View view2) {
            CoordinatorLayout.c f10 = ((CoordinatorLayout.f) view2.getLayoutParams()).f();
            if (f10 instanceof BaseBehavior) {
                g1.a0(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) f10).f16697h) + getVerticalLayoutGap()) - getOverlapPixelsForOffset(view2));
            }
        }

        private void updateLiftedStateIfNeeded(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.n()) {
                    appBarLayout.w(appBarLayout.z(view));
                }
            }
        }

        @Override // com.google.android.material.appbar.f
        /* bridge */ /* synthetic */ View findFirstDependency(List list) {
            return findFirstDependency((List<View>) list);
        }

        @Override // com.google.android.material.appbar.g
        public /* bridge */ /* synthetic */ int getLeftAndRightOffset() {
            return super.getLeftAndRightOffset();
        }

        @Override // com.google.android.material.appbar.f
        float getOverlapRatioForOffset(View view) {
            int i10;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int appBarLayoutOffset = getAppBarLayoutOffset(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + appBarLayoutOffset > downNestedPreScrollRange) && (i10 = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (appBarLayoutOffset / i10) + 1.0f;
                }
            }
            return 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.android.material.appbar.f
        public int getScrollRange(View view) {
            if (view instanceof AppBarLayout) {
                return ((AppBarLayout) view).getTotalScrollRange();
            }
            return super.getScrollRange(view);
        }

        @Override // com.google.android.material.appbar.g
        public /* bridge */ /* synthetic */ int getTopAndBottomOffset() {
            return super.getTopAndBottomOffset();
        }

        @Override // com.google.android.material.appbar.g
        public /* bridge */ /* synthetic */ boolean isHorizontalOffsetEnabled() {
            return super.isHorizontalOffsetEnabled();
        }

        @Override // com.google.android.material.appbar.g
        public /* bridge */ /* synthetic */ boolean isVerticalOffsetEnabled() {
            return super.isVerticalOffsetEnabled();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
            offsetChildAsNeeded(view, view2);
            updateLiftedStateIfNeeded(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void onDependentViewRemoved(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                g1.j0(coordinatorLayout, y.a.f4827q.b());
                g1.j0(coordinatorLayout, y.a.f4828r.b());
                g1.p0(coordinatorLayout, null);
            }
        }

        @Override // com.google.android.material.appbar.g, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i10) {
            return super.onLayoutChild(coordinatorLayout, view, i10);
        }

        @Override // com.google.android.material.appbar.f, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean onMeasureChild(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
            return super.onMeasureChild(coordinatorLayout, view, i10, i11, i12, i13);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean onRequestChildRectangleOnScreen(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z10) {
            AppBarLayout findFirstDependency = findFirstDependency(coordinatorLayout.r(view));
            if (findFirstDependency != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                Rect rect3 = this.tempRect1;
                rect3.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect3.contains(rect2)) {
                    findFirstDependency.t(false, !z10);
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.android.material.appbar.g
        public /* bridge */ /* synthetic */ void setHorizontalOffsetEnabled(boolean z10) {
            super.setHorizontalOffsetEnabled(z10);
        }

        @Override // com.google.android.material.appbar.g
        public /* bridge */ /* synthetic */ boolean setLeftAndRightOffset(int i10) {
            return super.setLeftAndRightOffset(i10);
        }

        @Override // com.google.android.material.appbar.g
        public /* bridge */ /* synthetic */ boolean setTopAndBottomOffset(int i10) {
            return super.setTopAndBottomOffset(i10);
        }

        @Override // com.google.android.material.appbar.g
        public /* bridge */ /* synthetic */ void setVerticalOffsetEnabled(boolean z10) {
            super.setVerticalOffsetEnabled(z10);
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ScrollingViewBehavior_Layout);
            setOverlayTop(obtainStyledAttributes.getDimensionPixelSize(R$styleable.ScrollingViewBehavior_Layout_behavior_overlapTop, 0));
            obtainStyledAttributes.recycle();
        }

        @Override // com.google.android.material.appbar.f
        AppBarLayout findFirstDependency(List<View> list) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = list.get(i10);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class a implements a1 {
        a() {
            AppBarLayout.this = r1;
        }

        @Override // androidx.core.view.a1
        public t3 a(View view, t3 t3Var) {
            return AppBarLayout.this.r(t3Var);
        }
    }

    /* loaded from: classes3.dex */
    public interface b<T extends AppBarLayout> {
        void a(T t10, int i10);
    }

    /* loaded from: classes3.dex */
    public static abstract class c {
        public abstract void a(AppBarLayout appBarLayout, View view, float f10);
    }

    /* loaded from: classes3.dex */
    public static class d extends c {

        /* renamed from: a */
        private final Rect f16721a = new Rect();

        /* renamed from: b */
        private final Rect f16722b = new Rect();

        private static void b(Rect rect, AppBarLayout appBarLayout, View view) {
            view.getDrawingRect(rect);
            appBarLayout.offsetDescendantRectToMyCoords(view, rect);
            rect.offset(0, -appBarLayout.getTopInset());
        }

        @Override // com.google.android.material.appbar.AppBarLayout.c
        public void a(AppBarLayout appBarLayout, View view, float f10) {
            b(this.f16721a, appBarLayout, view);
            float abs = this.f16721a.top - Math.abs(f10);
            if (abs <= 0.0f) {
                float a10 = 1.0f - w0.a.a(Math.abs(abs / this.f16721a.height()), 0.0f, 1.0f);
                float height = (-abs) - ((this.f16721a.height() * 0.3f) * (1.0f - (a10 * a10)));
                view.setTranslationY(height);
                view.getDrawingRect(this.f16722b);
                this.f16722b.offset(0, (int) (-height));
                g1.w0(view, this.f16722b);
                return;
            }
            g1.w0(view, null);
            view.setTranslationY(0.0f);
        }
    }

    /* loaded from: classes3.dex */
    public interface f {
        void a(float f10, int i10);
    }

    public AppBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.appBarLayoutStyle);
    }

    private boolean A() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        if (childAt.getVisibility() == 8 || g1.y(childAt)) {
            return false;
        }
        return true;
    }

    private void B(float f10, float f11) {
        ValueAnimator valueAnimator = this.f16688p;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f10, f11);
        this.f16688p = ofFloat;
        ofFloat.setDuration(this.f16691s);
        this.f16688p.setInterpolator(this.f16692t);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f16689q;
        if (animatorUpdateListener != null) {
            this.f16688p.addUpdateListener(animatorUpdateListener);
        }
        this.f16688p.start();
    }

    private void C() {
        setWillNotDraw(!y());
    }

    private void c() {
        WeakReference<View> weakReference = this.f16686n;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f16686n = null;
    }

    private View d(View view) {
        int i10;
        View view2;
        if (this.f16686n == null && (i10 = this.f16685m) != -1) {
            if (view != null) {
                view2 = view.findViewById(i10);
            } else {
                view2 = null;
            }
            if (view2 == null && (getParent() instanceof ViewGroup)) {
                view2 = ((ViewGroup) getParent()).findViewById(this.f16685m);
            }
            if (view2 != null) {
                this.f16686n = new WeakReference<>(view2);
            }
        }
        WeakReference<View> weakReference = this.f16686n;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    private boolean i() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (((e) getChildAt(i10).getLayoutParams()).e()) {
                return true;
            }
        }
        return false;
    }

    private void k(kb.g gVar) {
        int i10;
        if (this.f16683k) {
            i10 = LoaderCallbackInterface.INIT_FAILED;
        } else {
            i10 = 0;
        }
        gVar.setAlpha(i10);
        gVar.b0(this.f16687o);
        this.f16689q = new com.google.android.material.appbar.a(this, gVar);
    }

    private void l(Context context, kb.g gVar) {
        gVar.Q(context);
        this.f16689q = new com.google.android.material.appbar.b(this, gVar);
    }

    private void m() {
        BaseBehavior.e eVar;
        Behavior behavior = this.f16696x;
        if (behavior != null && this.f16674b != -1 && this.f16678f == 0) {
            eVar = behavior.R(a1.a.f37b, this);
        } else {
            eVar = null;
        }
        this.f16674b = -1;
        this.f16675c = -1;
        this.f16676d = -1;
        if (eVar != null) {
            this.f16696x.Q(eVar, false);
        }
    }

    public /* synthetic */ void o(kb.g gVar, ValueAnimator valueAnimator) {
        int floatValue = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
        gVar.setAlpha(floatValue);
        for (f fVar : this.f16690r) {
            if (gVar.x() != null) {
                fVar.a(0.0f, gVar.x().withAlpha(floatValue).getDefaultColor());
            }
        }
    }

    public /* synthetic */ void p(kb.g gVar, ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        gVar.a0(floatValue);
        Drawable drawable = this.f16694v;
        if (drawable instanceof kb.g) {
            ((kb.g) drawable).a0(floatValue);
        }
        for (f fVar : this.f16690r) {
            fVar.a(floatValue, gVar.A());
        }
    }

    private void u(boolean z10, boolean z11, boolean z12) {
        int i10;
        int i11;
        if (z10) {
            i10 = 1;
        } else {
            i10 = 2;
        }
        int i12 = 0;
        if (z11) {
            i11 = 4;
        } else {
            i11 = 0;
        }
        int i13 = i10 | i11;
        if (z12) {
            i12 = 8;
        }
        this.f16678f = i13 | i12;
        requestLayout();
    }

    private boolean v(boolean z10) {
        if (this.f16682j != z10) {
            this.f16682j = z10;
            refreshDrawableState();
            return true;
        }
        return false;
    }

    private boolean y() {
        if (this.f16694v != null && getTopInset() > 0) {
            return true;
        }
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (y()) {
            int save = canvas.save();
            canvas.translate(0.0f, -this.f16673a);
            this.f16694v.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f16694v;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: e */
    public e generateDefaultLayoutParams() {
        return new e(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: f */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: g */
    public e generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            return new e((LinearLayout.LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new e((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new e(layoutParams);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public CoordinatorLayout.c<AppBarLayout> getBehavior() {
        Behavior behavior = new Behavior();
        this.f16696x = behavior;
        return behavior;
    }

    int getDownNestedPreScrollRange() {
        int i10;
        int C;
        int i11 = this.f16675c;
        if (i11 != -1) {
            return i11;
        }
        int i12 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i13 = eVar.f16723a;
                if ((i13 & 5) == 5) {
                    int i14 = ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin;
                    if ((i13 & 8) != 0) {
                        C = g1.C(childAt);
                    } else if ((i13 & 2) != 0) {
                        C = measuredHeight - g1.C(childAt);
                    } else {
                        i10 = i14 + measuredHeight;
                        if (childCount == 0 && g1.y(childAt)) {
                            i10 = Math.min(i10, measuredHeight - getTopInset());
                        }
                        i12 += i10;
                    }
                    i10 = i14 + C;
                    if (childCount == 0) {
                        i10 = Math.min(i10, measuredHeight - getTopInset());
                    }
                    i12 += i10;
                } else if (i12 > 0) {
                    break;
                }
            }
        }
        int max = Math.max(0, i12);
        this.f16675c = max;
        return max;
    }

    int getDownNestedScrollRange() {
        int i10 = this.f16676d;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= childCount) {
                break;
            }
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight() + ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin;
                int i13 = eVar.f16723a;
                if ((i13 & 1) == 0) {
                    break;
                }
                i12 += measuredHeight;
                if ((i13 & 2) != 0) {
                    i12 -= g1.C(childAt);
                    break;
                }
            }
            i11++;
        }
        int max = Math.max(0, i12);
        this.f16676d = max;
        return max;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f16685m;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int C = g1.C(this);
        if (C == 0) {
            int childCount = getChildCount();
            if (childCount >= 1) {
                C = g1.C(getChildAt(childCount - 1));
            } else {
                C = 0;
            }
            if (C == 0) {
                return getHeight() / 3;
            }
        }
        return (C * 2) + topInset;
    }

    int getPendingAction() {
        return this.f16678f;
    }

    public Drawable getStatusBarForeground() {
        return this.f16694v;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    final int getTopInset() {
        t3 t3Var = this.f16679g;
        if (t3Var != null) {
            return t3Var.l();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i10 = this.f16674b;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= childCount) {
                break;
            }
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i13 = eVar.f16723a;
                if ((i13 & 1) == 0) {
                    break;
                }
                i12 += measuredHeight + ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin;
                if (i11 == 0 && g1.y(childAt)) {
                    i12 -= getTopInset();
                }
                if ((i13 & 2) != 0) {
                    i12 -= g1.C(childAt);
                    break;
                }
            }
            i11++;
        }
        int max = Math.max(0, i12);
        this.f16674b = max;
        return max;
    }

    int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    boolean h() {
        return this.f16677e;
    }

    boolean j() {
        if (getTotalScrollRange() != 0) {
            return true;
        }
        return false;
    }

    public boolean n() {
        return this.f16684l;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        kb.h.e(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int i11;
        int i12;
        if (this.f16693u == null) {
            this.f16693u = new int[4];
        }
        int[] iArr = this.f16693u;
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + iArr.length);
        boolean z10 = this.f16682j;
        int i13 = R$attr.state_liftable;
        if (!z10) {
            i13 = -i13;
        }
        iArr[0] = i13;
        if (z10 && this.f16683k) {
            i11 = R$attr.state_lifted;
        } else {
            i11 = -R$attr.state_lifted;
        }
        iArr[1] = i11;
        int i14 = R$attr.state_collapsible;
        if (!z10) {
            i14 = -i14;
        }
        iArr[2] = i14;
        if (z10 && this.f16683k) {
            i12 = R$attr.state_collapsed;
        } else {
            i12 = -R$attr.state_collapsed;
        }
        iArr[3] = i12;
        return View.mergeDrawableStates(onCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        boolean z11 = true;
        if (g1.y(this) && A()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                g1.a0(getChildAt(childCount), topInset);
            }
        }
        m();
        this.f16677e = false;
        int childCount2 = getChildCount();
        int i14 = 0;
        while (true) {
            if (i14 >= childCount2) {
                break;
            } else if (((e) getChildAt(i14).getLayoutParams()).d() != null) {
                this.f16677e = true;
                break;
            } else {
                i14++;
            }
        }
        Drawable drawable = this.f16694v;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (!this.f16681i) {
            if (!this.f16684l && !i()) {
                z11 = false;
            }
            v(z11);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        if (mode != 1073741824 && g1.y(this) && A()) {
            int measuredHeight = getMeasuredHeight();
            if (mode != Integer.MIN_VALUE) {
                if (mode == 0) {
                    measuredHeight += getTopInset();
                }
            } else {
                measuredHeight = w0.a.b(getMeasuredHeight() + getTopInset(), 0, View.MeasureSpec.getSize(i11));
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
        m();
    }

    void q(int i10) {
        this.f16673a = i10;
        if (!willNotDraw()) {
            g1.g0(this);
        }
        List<b> list = this.f16680h;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                b bVar = this.f16680h.get(i11);
                if (bVar != null) {
                    bVar.a(this, i10);
                }
            }
        }
    }

    t3 r(t3 t3Var) {
        t3 t3Var2;
        if (g1.y(this)) {
            t3Var2 = t3Var;
        } else {
            t3Var2 = null;
        }
        if (!androidx.core.util.c.a(this.f16679g, t3Var2)) {
            this.f16679g = t3Var2;
            C();
            requestLayout();
        }
        return t3Var;
    }

    void s() {
        this.f16678f = 0;
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        kb.h.d(this, f10);
    }

    public void setExpanded(boolean z10) {
        t(z10, g1.T(this));
    }

    public void setLiftOnScroll(boolean z10) {
        this.f16684l = z10;
    }

    public void setLiftOnScrollTargetView(View view) {
        this.f16685m = -1;
        if (view == null) {
            c();
        } else {
            this.f16686n = new WeakReference<>(view);
        }
    }

    public void setLiftOnScrollTargetViewId(int i10) {
        this.f16685m = i10;
        c();
    }

    public void setLiftableOverrideEnabled(boolean z10) {
        this.f16681i = z10;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i10) {
        if (i10 == 1) {
            super.setOrientation(i10);
            return;
        }
        throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
    }

    public void setStatusBarForeground(Drawable drawable) {
        boolean z10;
        Drawable drawable2 = this.f16694v;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f16694v = drawable3;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f16694v.setState(getDrawableState());
                }
                androidx.core.graphics.drawable.a.m(this.f16694v, g1.B(this));
                Drawable drawable4 = this.f16694v;
                if (getVisibility() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                drawable4.setVisible(z10, false);
                this.f16694v.setCallback(this);
            }
            C();
            g1.g0(this);
        }
    }

    public void setStatusBarForegroundColor(int i10) {
        setStatusBarForeground(new ColorDrawable(i10));
    }

    public void setStatusBarForegroundResource(int i10) {
        setStatusBarForeground(g.a.b(getContext(), i10));
    }

    @Deprecated
    public void setTargetElevation(float f10) {
        i.b(this, f10);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        boolean z10;
        super.setVisibility(i10);
        if (i10 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Drawable drawable = this.f16694v;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
    }

    public void t(boolean z10, boolean z11) {
        u(z10, z11, true);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.f16694v) {
            return false;
        }
        return true;
    }

    boolean w(boolean z10) {
        return x(z10, !this.f16681i);
    }

    boolean x(boolean z10, boolean z11) {
        float f10;
        float f11;
        if (z11 && this.f16683k != z10) {
            this.f16683k = z10;
            refreshDrawableState();
            if (this.f16684l && (getBackground() instanceof kb.g)) {
                float f12 = 0.0f;
                if (this.f16687o != null) {
                    if (z10) {
                        f11 = 0.0f;
                    } else {
                        f11 = 255.0f;
                    }
                    if (z10) {
                        f12 = 255.0f;
                    }
                    B(f11, f12);
                    return true;
                }
                if (z10) {
                    f10 = 0.0f;
                } else {
                    f10 = this.f16695w;
                }
                if (z10) {
                    f12 = this.f16695w;
                }
                B(f10, f12);
                return true;
            }
            return true;
        }
        return false;
    }

    boolean z(View view) {
        View d10 = d(view);
        if (d10 != null) {
            view = d10;
        }
        if (view != null && (view.canScrollVertically(-1) || view.getScrollY() > 0)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AppBarLayout(android.content.Context r10, android.util.AttributeSet r11, int r12) {
        /*
            r9 = this;
            int r4 = com.google.android.material.appbar.AppBarLayout.f16672y
            android.content.Context r10 = nb.a.c(r10, r11, r12, r4)
            r9.<init>(r10, r11, r12)
            r10 = -1
            r9.f16674b = r10
            r9.f16675c = r10
            r9.f16676d = r10
            r6 = 0
            r9.f16678f = r6
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r9.f16690r = r0
            android.content.Context r7 = r9.getContext()
            r0 = 1
            r9.setOrientation(r0)
            int r8 = android.os.Build.VERSION.SDK_INT
            android.view.ViewOutlineProvider r0 = r9.getOutlineProvider()
            android.view.ViewOutlineProvider r1 = android.view.ViewOutlineProvider.BACKGROUND
            if (r0 != r1) goto L2f
            com.google.android.material.appbar.i.a(r9)
        L2f:
            com.google.android.material.appbar.i.c(r9, r11, r12, r4)
            int[] r2 = com.google.android.material.R$styleable.AppBarLayout
            int[] r5 = new int[r6]
            r0 = r7
            r1 = r11
            r3 = r12
            android.content.res.TypedArray r11 = com.google.android.material.internal.s.i(r0, r1, r2, r3, r4, r5)
            int r12 = com.google.android.material.R$styleable.AppBarLayout_android_background
            android.graphics.drawable.Drawable r12 = r11.getDrawable(r12)
            androidx.core.view.g1.t0(r9, r12)
            int r12 = com.google.android.material.R$styleable.AppBarLayout_liftOnScrollColor
            android.content.res.ColorStateList r12 = hb.c.a(r7, r11, r12)
            r9.f16687o = r12
            android.graphics.drawable.Drawable r0 = r9.getBackground()
            boolean r0 = r0 instanceof android.graphics.drawable.ColorDrawable
            if (r0 == 0) goto L78
            android.graphics.drawable.Drawable r0 = r9.getBackground()
            android.graphics.drawable.ColorDrawable r0 = (android.graphics.drawable.ColorDrawable) r0
            kb.g r1 = new kb.g
            r1.<init>()
            int r0 = r0.getColor()
            android.content.res.ColorStateList r0 = android.content.res.ColorStateList.valueOf(r0)
            r1.b0(r0)
            if (r12 == 0) goto L72
            r9.k(r1)
            goto L75
        L72:
            r9.l(r7, r1)
        L75:
            androidx.core.view.g1.t0(r9, r1)
        L78:
            int r12 = com.google.android.material.R$attr.motionDurationMedium2
            android.content.res.Resources r0 = r9.getResources()
            int r1 = com.google.android.material.R$integer.app_bar_elevation_anim_duration
            int r0 = r0.getInteger(r1)
            int r12 = gb.a.f(r7, r12, r0)
            long r0 = (long) r12
            r9.f16691s = r0
            int r12 = com.google.android.material.R$attr.motionEasingStandardInterpolator
            android.animation.TimeInterpolator r0 = ta.a.f52951a
            android.animation.TimeInterpolator r12 = gb.a.g(r7, r12, r0)
            r9.f16692t = r12
            int r12 = com.google.android.material.R$styleable.AppBarLayout_expanded
            boolean r0 = r11.hasValue(r12)
            if (r0 == 0) goto La4
            boolean r12 = r11.getBoolean(r12, r6)
            r9.u(r12, r6, r6)
        La4:
            int r12 = com.google.android.material.R$styleable.AppBarLayout_elevation
            boolean r0 = r11.hasValue(r12)
            if (r0 == 0) goto Lb4
            int r12 = r11.getDimensionPixelSize(r12, r6)
            float r12 = (float) r12
            com.google.android.material.appbar.i.b(r9, r12)
        Lb4:
            r12 = 26
            if (r8 < r12) goto Ld6
            int r12 = com.google.android.material.R$styleable.AppBarLayout_android_keyboardNavigationCluster
            boolean r0 = r11.hasValue(r12)
            if (r0 == 0) goto Lc7
            boolean r12 = r11.getBoolean(r12, r6)
            r9.setKeyboardNavigationCluster(r12)
        Lc7:
            int r12 = com.google.android.material.R$styleable.AppBarLayout_android_touchscreenBlocksFocus
            boolean r0 = r11.hasValue(r12)
            if (r0 == 0) goto Ld6
            boolean r12 = r11.getBoolean(r12, r6)
            r9.setTouchscreenBlocksFocus(r12)
        Ld6:
            android.content.res.Resources r12 = r9.getResources()
            int r0 = com.google.android.material.R$dimen.design_appbar_elevation
            float r12 = r12.getDimension(r0)
            r9.f16695w = r12
            int r12 = com.google.android.material.R$styleable.AppBarLayout_liftOnScroll
            boolean r12 = r11.getBoolean(r12, r6)
            r9.f16684l = r12
            int r12 = com.google.android.material.R$styleable.AppBarLayout_liftOnScrollTargetViewId
            int r10 = r11.getResourceId(r12, r10)
            r9.f16685m = r10
            int r10 = com.google.android.material.R$styleable.AppBarLayout_statusBarForeground
            android.graphics.drawable.Drawable r10 = r11.getDrawable(r10)
            r9.setStatusBarForeground(r10)
            r11.recycle()
            com.google.android.material.appbar.AppBarLayout$a r10 = new com.google.android.material.appbar.AppBarLayout$a
            r10.<init>()
            androidx.core.view.g1.D0(r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* loaded from: classes3.dex */
    public static class e extends LinearLayout.LayoutParams {

        /* renamed from: a */
        int f16723a;

        /* renamed from: b */
        private c f16724b;

        /* renamed from: c */
        Interpolator f16725c;

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f16723a = 1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.AppBarLayout_Layout);
            this.f16723a = obtainStyledAttributes.getInt(R$styleable.AppBarLayout_Layout_layout_scrollFlags, 0);
            f(obtainStyledAttributes.getInt(R$styleable.AppBarLayout_Layout_layout_scrollEffect, 0));
            int i10 = R$styleable.AppBarLayout_Layout_layout_scrollInterpolator;
            if (obtainStyledAttributes.hasValue(i10)) {
                this.f16725c = AnimationUtils.loadInterpolator(context, obtainStyledAttributes.getResourceId(i10, 0));
            }
            obtainStyledAttributes.recycle();
        }

        private c a(int i10) {
            if (i10 != 1) {
                return null;
            }
            return new d();
        }

        public c b() {
            return this.f16724b;
        }

        public int c() {
            return this.f16723a;
        }

        public Interpolator d() {
            return this.f16725c;
        }

        boolean e() {
            int i10 = this.f16723a;
            if ((i10 & 1) == 1 && (i10 & 10) != 0) {
                return true;
            }
            return false;
        }

        public void f(int i10) {
            this.f16724b = a(i10);
        }

        public void g(int i10) {
            this.f16723a = i10;
        }

        public e(int i10, int i11) {
            super(i10, i11);
            this.f16723a = 1;
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f16723a = 1;
        }

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f16723a = 1;
        }

        public e(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f16723a = 1;
        }
    }
}

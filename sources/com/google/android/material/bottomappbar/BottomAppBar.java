package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.g1;
import com.google.android.material.R$animator;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.u;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes3.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.b {

    /* renamed from: t0 */
    private static final int f16789t0 = R$style.Widget_MaterialComponents_BottomAppBar;

    /* renamed from: u0 */
    private static final int f16790u0 = R$attr.motionDurationLong2;

    /* renamed from: v0 */
    private static final int f16791v0 = R$attr.motionEasingEmphasizedInterpolator;
    private Integer U;
    private final kb.g V;
    private Animator W;

    /* renamed from: a0 */
    private Animator f16792a0;

    /* renamed from: b0 */
    private int f16793b0;

    /* renamed from: c0 */
    private int f16794c0;

    /* renamed from: d0 */
    private int f16795d0;

    /* renamed from: e0 */
    private final int f16796e0;

    /* renamed from: f0 */
    private int f16797f0;

    /* renamed from: g0 */
    private int f16798g0;

    /* renamed from: h0 */
    private final boolean f16799h0;

    /* renamed from: i0 */
    private boolean f16800i0;

    /* renamed from: j0 */
    private int f16801j0;

    /* renamed from: k0 */
    private ArrayList<g> f16802k0;

    /* renamed from: l0 */
    private int f16803l0;

    /* renamed from: m0 */
    private boolean f16804m0;

    /* renamed from: n0 */
    private boolean f16805n0;

    /* renamed from: o0 */
    private Behavior f16806o0;

    /* renamed from: p0 */
    private int f16807p0;

    /* renamed from: q0 */
    private int f16808q0;

    /* renamed from: r0 */
    private int f16809r0;

    /* renamed from: s0 */
    AnimatorListenerAdapter f16810s0;

    /* loaded from: classes3.dex */
    public class a extends AnimatorListenerAdapter {
        a() {
            BottomAppBar.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.s0();
            BottomAppBar.this.W = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.t0();
        }
    }

    /* loaded from: classes3.dex */
    public class b extends FloatingActionButton.b {

        /* renamed from: a */
        final /* synthetic */ int f16817a;

        /* loaded from: classes3.dex */
        class a extends FloatingActionButton.b {
            a() {
                b.this = r1;
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.b
            public void b(FloatingActionButton floatingActionButton) {
                BottomAppBar.this.s0();
            }
        }

        b(int i10) {
            BottomAppBar.this = r1;
            this.f16817a = i10;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.b
        public void a(FloatingActionButton floatingActionButton) {
            floatingActionButton.setTranslationX(BottomAppBar.this.x0(this.f16817a));
            floatingActionButton.s(new a());
        }
    }

    /* loaded from: classes3.dex */
    public class c extends AnimatorListenerAdapter {
        c() {
            BottomAppBar.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.s0();
            BottomAppBar.this.f16804m0 = false;
            BottomAppBar.this.f16792a0 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.t0();
        }
    }

    /* loaded from: classes3.dex */
    public class d extends AnimatorListenerAdapter {

        /* renamed from: a */
        public boolean f16821a;

        /* renamed from: b */
        final /* synthetic */ ActionMenuView f16822b;

        /* renamed from: c */
        final /* synthetic */ int f16823c;

        /* renamed from: d */
        final /* synthetic */ boolean f16824d;

        d(ActionMenuView actionMenuView, int i10, boolean z10) {
            BottomAppBar.this = r1;
            this.f16822b = actionMenuView;
            this.f16823c = i10;
            this.f16824d = z10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f16821a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            boolean z10;
            if (!this.f16821a) {
                if (BottomAppBar.this.f16803l0 != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                BottomAppBar bottomAppBar = BottomAppBar.this;
                bottomAppBar.D0(bottomAppBar.f16803l0);
                BottomAppBar.this.J0(this.f16822b, this.f16823c, this.f16824d, z10);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ActionMenuView f16826a;

        /* renamed from: b */
        final /* synthetic */ int f16827b;

        /* renamed from: c */
        final /* synthetic */ boolean f16828c;

        e(ActionMenuView actionMenuView, int i10, boolean z10) {
            BottomAppBar.this = r1;
            this.f16826a = actionMenuView;
            this.f16827b = i10;
            this.f16828c = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionMenuView actionMenuView = this.f16826a;
            actionMenuView.setTranslationX(BottomAppBar.this.w0(actionMenuView, this.f16827b, this.f16828c));
        }
    }

    /* loaded from: classes3.dex */
    public class f extends AnimatorListenerAdapter {
        f() {
            BottomAppBar.this = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.f16810s0.onAnimationStart(animator);
            FloatingActionButton u02 = BottomAppBar.this.u0();
            if (u02 != null) {
                u02.setTranslationX(BottomAppBar.this.getFabTranslationX());
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface g {
        void a(BottomAppBar bottomAppBar);

        void b(BottomAppBar bottomAppBar);
    }

    /* loaded from: classes3.dex */
    public static class h extends a1.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* renamed from: c */
        int f16831c;

        /* renamed from: d */
        boolean f16832d;

        /* loaded from: classes3.dex */
        class a implements Parcelable.ClassLoaderCreator<h> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public h createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public h[] newArray(int i10) {
                return new h[i10];
            }
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // a1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f16831c);
            parcel.writeInt(this.f16832d ? 1 : 0);
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f16831c = parcel.readInt();
            this.f16832d = parcel.readInt() != 0;
        }
    }

    private void A0(int i10, boolean z10) {
        if (!g1.T(this)) {
            this.f16804m0 = false;
            D0(this.f16803l0);
            return;
        }
        Animator animator = this.f16792a0;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!y0()) {
            i10 = 0;
            z10 = false;
        }
        r0(i10, z10, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.f16792a0 = animatorSet;
        animatorSet.addListener(new c());
        this.f16792a0.start();
    }

    private void B0(int i10) {
        if (this.f16793b0 != i10 && g1.T(this)) {
            Animator animator = this.W;
            if (animator != null) {
                animator.cancel();
            }
            ArrayList arrayList = new ArrayList();
            if (this.f16794c0 == 1) {
                q0(i10, arrayList);
            } else {
                p0(i10, arrayList);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(arrayList);
            animatorSet.setInterpolator(gb.a.g(getContext(), f16791v0, ta.a.f52951a));
            this.W = animatorSet;
            animatorSet.addListener(new a());
            this.W.start();
        }
    }

    private Drawable C0(Drawable drawable) {
        if (drawable != null && this.U != null) {
            Drawable r10 = androidx.core.graphics.drawable.a.r(drawable.mutate());
            androidx.core.graphics.drawable.a.n(r10, this.U.intValue());
            return r10;
        }
        return drawable;
    }

    private void E0() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null && this.f16792a0 == null) {
            actionMenuView.setAlpha(1.0f);
            if (!y0()) {
                I0(actionMenuView, 0, false);
            } else {
                I0(actionMenuView, this.f16793b0, this.f16805n0);
            }
        }
    }

    public void F0() {
        float f10;
        getTopEdgeTreatment().o(getFabTranslationX());
        kb.g gVar = this.V;
        if (this.f16805n0 && y0() && this.f16795d0 == 1) {
            f10 = 1.0f;
        } else {
            f10 = 0.0f;
        }
        gVar.c0(f10);
        View v02 = v0();
        if (v02 != null) {
            v02.setTranslationY(getFabTranslationY());
            v02.setTranslationX(getFabTranslationX());
        }
    }

    private void I0(ActionMenuView actionMenuView, int i10, boolean z10) {
        J0(actionMenuView, i10, z10, false);
    }

    public void J0(ActionMenuView actionMenuView, int i10, boolean z10, boolean z11) {
        e eVar = new e(actionMenuView, i10, z10);
        if (z11) {
            actionMenuView.post(eVar);
        } else {
            eVar.run();
        }
    }

    public static void K0(BottomAppBar bottomAppBar, View view) {
        CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
        fVar.f4385d = 17;
        int i10 = bottomAppBar.f16795d0;
        if (i10 == 1) {
            fVar.f4385d = 17 | 48;
        }
        if (i10 == 0) {
            fVar.f4385d |= 80;
        }
    }

    private ActionMenuView getActionMenuView() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    public int getBottomInset() {
        return this.f16807p0;
    }

    private int getFabAlignmentAnimationDuration() {
        return gb.a.f(getContext(), f16790u0, 300);
    }

    public float getFabTranslationX() {
        return x0(this.f16793b0);
    }

    private float getFabTranslationY() {
        int i10;
        if (this.f16795d0 == 1) {
            return -getTopEdgeTreatment().c();
        }
        View v02 = v0();
        if (v02 != null) {
            i10 = (-((getMeasuredHeight() + getBottomInset()) - v02.getMeasuredHeight())) / 2;
        } else {
            i10 = 0;
        }
        return i10;
    }

    public int getLeftInset() {
        return this.f16809r0;
    }

    public int getRightInset() {
        return this.f16808q0;
    }

    private com.google.android.material.bottomappbar.b getTopEdgeTreatment() {
        return (com.google.android.material.bottomappbar.b) this.V.E().p();
    }

    public void n0(FloatingActionButton floatingActionButton) {
        floatingActionButton.d(this.f16810s0);
        floatingActionButton.e(new f());
        floatingActionButton.f(null);
    }

    private void o0() {
        Animator animator = this.f16792a0;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.W;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    private void q0(int i10, List<Animator> list) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(u0(), "translationX", x0(i10));
        ofFloat.setDuration(getFabAlignmentAnimationDuration());
        list.add(ofFloat);
    }

    private void r0(int i10, boolean z10, List<Animator> list) {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null) {
            return;
        }
        float fabAlignmentAnimationDuration = getFabAlignmentAnimationDuration();
        Animator ofFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
        ofFloat.setDuration(0.8f * fabAlignmentAnimationDuration);
        if (Math.abs(actionMenuView.getTranslationX() - w0(actionMenuView, i10, z10)) > 1.0f) {
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
            ofFloat2.setDuration(fabAlignmentAnimationDuration * 0.2f);
            ofFloat2.addListener(new d(actionMenuView, i10, z10));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(ofFloat2, ofFloat);
            list.add(animatorSet);
        } else if (actionMenuView.getAlpha() < 1.0f) {
            list.add(ofFloat);
        }
    }

    public void s0() {
        ArrayList<g> arrayList;
        int i10 = this.f16801j0 - 1;
        this.f16801j0 = i10;
        if (i10 == 0 && (arrayList = this.f16802k0) != null) {
            Iterator<g> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().a(this);
            }
        }
    }

    public void t0() {
        ArrayList<g> arrayList;
        int i10 = this.f16801j0;
        this.f16801j0 = i10 + 1;
        if (i10 == 0 && (arrayList = this.f16802k0) != null) {
            Iterator<g> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                it2.next().b(this);
            }
        }
    }

    public FloatingActionButton u0() {
        View v02 = v0();
        if (v02 instanceof FloatingActionButton) {
            return (FloatingActionButton) v02;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View v0() {
        /*
            r4 = this;
            android.view.ViewParent r0 = r4.getParent()
            boolean r0 = r0 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            android.view.ViewParent r0 = r4.getParent()
            androidx.coordinatorlayout.widget.CoordinatorLayout r0 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r0
            java.util.List r0 = r0.s(r4)
            java.util.Iterator r0 = r0.iterator()
        L18:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L2d
            java.lang.Object r2 = r0.next()
            android.view.View r2 = (android.view.View) r2
            boolean r3 = r2 instanceof com.google.android.material.floatingactionbutton.FloatingActionButton
            if (r3 != 0) goto L2c
            boolean r3 = r2 instanceof com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton
            if (r3 == 0) goto L18
        L2c:
            return r2
        L2d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomappbar.BottomAppBar.v0():android.view.View");
    }

    public float x0(int i10) {
        int i11;
        int i12;
        boolean e10 = u.e(this);
        int i13 = 1;
        if (i10 == 1) {
            View v02 = v0();
            if (e10) {
                i11 = this.f16809r0;
            } else {
                i11 = this.f16808q0;
            }
            if (this.f16797f0 != -1 && v02 != null) {
                i12 = (v02.getMeasuredWidth() / 2) + this.f16797f0;
            } else {
                i12 = this.f16796e0;
            }
            int measuredWidth = (getMeasuredWidth() / 2) - (i11 + i12);
            if (e10) {
                i13 = -1;
            }
            return measuredWidth * i13;
        }
        return 0.0f;
    }

    private boolean y0() {
        FloatingActionButton u02 = u0();
        if (u02 != null && u02.o()) {
            return true;
        }
        return false;
    }

    public void D0(int i10) {
        if (i10 != 0) {
            this.f16803l0 = 0;
            getMenu().clear();
            x(i10);
        }
    }

    public void G0(int i10, int i11) {
        this.f16803l0 = i11;
        this.f16804m0 = true;
        A0(i10, this.f16805n0);
        B0(i10);
        this.f16793b0 = i10;
    }

    boolean H0(int i10) {
        float f10 = i10;
        if (f10 != getTopEdgeTreatment().h()) {
            getTopEdgeTreatment().m(f10);
            this.V.invalidateSelf();
            return true;
        }
        return false;
    }

    public ColorStateList getBackgroundTint() {
        return this.V.I();
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().c();
    }

    public int getFabAlignmentMode() {
        return this.f16793b0;
    }

    public int getFabAlignmentModeEndMargin() {
        return this.f16797f0;
    }

    public int getFabAnchorMode() {
        return this.f16795d0;
    }

    public int getFabAnimationMode() {
        return this.f16794c0;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().e();
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().g();
    }

    public boolean getHideOnScroll() {
        return this.f16800i0;
    }

    public int getMenuAlignmentMode() {
        return this.f16798g0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        kb.h.f(this, this.V);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            o0();
            F0();
            View v02 = v0();
            if (v02 != null && g1.T(v02)) {
                v02.post(new com.google.android.material.bottomappbar.a(v02));
            }
        }
        E0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.a());
        this.f16793b0 = hVar.f16831c;
        this.f16805n0 = hVar.f16832d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public Parcelable onSaveInstanceState() {
        h hVar = new h(super.onSaveInstanceState());
        hVar.f16831c = this.f16793b0;
        hVar.f16832d = this.f16805n0;
        return hVar;
    }

    protected void p0(int i10, List<Animator> list) {
        FloatingActionButton u02 = u0();
        if (u02 != null && !u02.n()) {
            t0();
            u02.l(new b(i10));
        }
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        androidx.core.graphics.drawable.a.o(this.V, colorStateList);
    }

    public void setCradleVerticalOffset(float f10) {
        if (f10 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().i(f10);
            this.V.invalidateSelf();
            F0();
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        this.V.a0(f10);
        getBehavior().e(this, this.V.D() - this.V.C());
    }

    public void setFabAlignmentMode(int i10) {
        G0(i10, 0);
    }

    public void setFabAlignmentModeEndMargin(int i10) {
        if (this.f16797f0 != i10) {
            this.f16797f0 = i10;
            F0();
        }
    }

    public void setFabAnchorMode(int i10) {
        this.f16795d0 = i10;
        F0();
        View v02 = v0();
        if (v02 != null) {
            K0(this, v02);
            v02.requestLayout();
            this.V.invalidateSelf();
        }
    }

    public void setFabAnimationMode(int i10) {
        this.f16794c0 = i10;
    }

    void setFabCornerSize(float f10) {
        if (f10 != getTopEdgeTreatment().d()) {
            getTopEdgeTreatment().j(f10);
            this.V.invalidateSelf();
        }
    }

    public void setFabCradleMargin(float f10) {
        if (f10 != getFabCradleMargin()) {
            getTopEdgeTreatment().k(f10);
            this.V.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f10) {
        if (f10 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().l(f10);
            this.V.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z10) {
        this.f16800i0 = z10;
    }

    public void setMenuAlignmentMode(int i10) {
        if (this.f16798g0 != i10) {
            this.f16798g0 = i10;
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                I0(actionMenuView, this.f16793b0, y0());
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        super.setNavigationIcon(C0(drawable));
    }

    public void setNavigationIconTint(int i10) {
        this.U = Integer.valueOf(i10);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    protected int w0(ActionMenuView actionMenuView, int i10, boolean z10) {
        int i11;
        int left;
        int i12;
        boolean z11;
        int i13 = 0;
        if (this.f16798g0 != 1 && (i10 != 1 || !z10)) {
            return 0;
        }
        boolean e10 = u.e(this);
        if (e10) {
            i11 = getMeasuredWidth();
        } else {
            i11 = 0;
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if ((childAt.getLayoutParams() instanceof Toolbar.g) && (((Toolbar.g) childAt.getLayoutParams()).f785a & 8388615) == 8388611) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                if (e10) {
                    i11 = Math.min(i11, childAt.getLeft());
                } else {
                    i11 = Math.max(i11, childAt.getRight());
                }
            }
        }
        if (e10) {
            left = actionMenuView.getRight();
        } else {
            left = actionMenuView.getLeft();
        }
        if (e10) {
            i12 = this.f16808q0;
        } else {
            i12 = -this.f16809r0;
        }
        if (getNavigationIcon() == null) {
            i13 = getResources().getDimensionPixelOffset(R$dimen.m3_bottomappbar_horizontal_padding);
            if (!e10) {
                i13 = -i13;
            }
        }
        return i11 - ((left + i12) + i13);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public Behavior getBehavior() {
        if (this.f16806o0 == null) {
            this.f16806o0 = new Behavior();
        }
        return this.f16806o0;
    }

    /* loaded from: classes3.dex */
    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* renamed from: m */
        private final Rect f16811m;

        /* renamed from: n */
        private WeakReference<BottomAppBar> f16812n;

        /* renamed from: o */
        private int f16813o;

        /* renamed from: p */
        private final View.OnLayoutChangeListener f16814p;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes3.dex */
        public class a implements View.OnLayoutChangeListener {
            a() {
                Behavior.this = r1;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                BottomAppBar bottomAppBar = (BottomAppBar) Behavior.this.f16812n.get();
                if (bottomAppBar != null && ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton))) {
                    int height = view.getHeight();
                    if (view instanceof FloatingActionButton) {
                        FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                        floatingActionButton.i(Behavior.this.f16811m);
                        int height2 = Behavior.this.f16811m.height();
                        bottomAppBar.H0(height2);
                        bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().r().a(new RectF(Behavior.this.f16811m)));
                        height = height2;
                    }
                    CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
                    if (Behavior.this.f16813o == 0) {
                        if (bottomAppBar.f16795d0 == 1) {
                            ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(R$dimen.mtrl_bottomappbar_fab_bottom_margin) - ((view.getMeasuredHeight() - height) / 2));
                        }
                        ((ViewGroup.MarginLayoutParams) fVar).leftMargin = bottomAppBar.getLeftInset();
                        ((ViewGroup.MarginLayoutParams) fVar).rightMargin = bottomAppBar.getRightInset();
                        if (u.e(view)) {
                            ((ViewGroup.MarginLayoutParams) fVar).leftMargin += bottomAppBar.f16796e0;
                        } else {
                            ((ViewGroup.MarginLayoutParams) fVar).rightMargin += bottomAppBar.f16796e0;
                        }
                    }
                    bottomAppBar.F0();
                    return;
                }
                view.removeOnLayoutChangeListener(this);
            }
        }

        public Behavior() {
            this.f16814p = new a();
            this.f16811m = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: n */
        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i10) {
            this.f16812n = new WeakReference<>(bottomAppBar);
            View v02 = bottomAppBar.v0();
            if (v02 != null && !g1.T(v02)) {
                BottomAppBar.K0(bottomAppBar, v02);
                this.f16813o = ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) v02.getLayoutParams())).bottomMargin;
                if (v02 instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) v02;
                    if (bottomAppBar.f16795d0 == 0 && bottomAppBar.f16799h0) {
                        g1.x0(floatingActionButton, 0.0f);
                        floatingActionButton.setCompatElevation(0.0f);
                    }
                    if (floatingActionButton.getShowMotionSpec() == null) {
                        floatingActionButton.setShowMotionSpecResource(R$animator.mtrl_fab_show_motion_spec);
                    }
                    if (floatingActionButton.getHideMotionSpec() == null) {
                        floatingActionButton.setHideMotionSpecResource(R$animator.mtrl_fab_hide_motion_spec);
                    }
                    bottomAppBar.n0(floatingActionButton);
                }
                v02.addOnLayoutChangeListener(this.f16814p);
                bottomAppBar.F0();
            }
            coordinatorLayout.I(bottomAppBar, i10);
            return super.onLayoutChild(coordinatorLayout, bottomAppBar, i10);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: o */
        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, View view, View view2, int i10, int i11) {
            if (bottomAppBar.getHideOnScroll() && super.onStartNestedScroll(coordinatorLayout, bottomAppBar, view, view2, i10, i11)) {
                return true;
            }
            return false;
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f16814p = new a();
            this.f16811m = new Rect();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }
}

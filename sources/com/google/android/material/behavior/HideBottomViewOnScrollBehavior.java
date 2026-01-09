package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.R$attr;
import java.util.Iterator;
import java.util.LinkedHashSet;
/* loaded from: classes3.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* renamed from: j  reason: collision with root package name */
    private static final int f16758j = R$attr.motionDurationLong2;

    /* renamed from: k  reason: collision with root package name */
    private static final int f16759k = R$attr.motionDurationMedium4;

    /* renamed from: l  reason: collision with root package name */
    private static final int f16760l = R$attr.motionEasingEmphasizedInterpolator;

    /* renamed from: a  reason: collision with root package name */
    private final LinkedHashSet<b> f16761a;

    /* renamed from: b  reason: collision with root package name */
    private int f16762b;

    /* renamed from: c  reason: collision with root package name */
    private int f16763c;

    /* renamed from: d  reason: collision with root package name */
    private TimeInterpolator f16764d;

    /* renamed from: e  reason: collision with root package name */
    private TimeInterpolator f16765e;

    /* renamed from: f  reason: collision with root package name */
    private int f16766f;

    /* renamed from: g  reason: collision with root package name */
    private int f16767g;

    /* renamed from: h  reason: collision with root package name */
    private int f16768h;

    /* renamed from: i  reason: collision with root package name */
    private ViewPropertyAnimator f16769i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f16769i = null;
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void a(View view, int i10);
    }

    public HideBottomViewOnScrollBehavior() {
        this.f16761a = new LinkedHashSet<>();
        this.f16766f = 0;
        this.f16767g = 2;
        this.f16768h = 0;
    }

    private void b(V v10, int i10, long j10, TimeInterpolator timeInterpolator) {
        this.f16769i = v10.animate().translationY(i10).setInterpolator(timeInterpolator).setDuration(j10).setListener(new a());
    }

    private void j(V v10, int i10) {
        this.f16767g = i10;
        Iterator<b> it2 = this.f16761a.iterator();
        while (it2.hasNext()) {
            it2.next().a(v10, this.f16767g);
        }
    }

    public boolean c() {
        if (this.f16767g == 1) {
            return true;
        }
        return false;
    }

    public boolean d() {
        if (this.f16767g == 2) {
            return true;
        }
        return false;
    }

    public void e(V v10, int i10) {
        this.f16768h = i10;
        if (this.f16767g == 1) {
            v10.setTranslationY(this.f16766f + i10);
        }
    }

    public void f(V v10) {
        g(v10, true);
    }

    public void g(V v10, boolean z10) {
        if (c()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f16769i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v10.clearAnimation();
        }
        j(v10, 1);
        int i10 = this.f16766f + this.f16768h;
        if (z10) {
            b(v10, i10, this.f16763c, this.f16765e);
        } else {
            v10.setTranslationY(i10);
        }
    }

    public void h(V v10) {
        i(v10, true);
    }

    public void i(V v10, boolean z10) {
        if (d()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.f16769i;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v10.clearAnimation();
        }
        j(v10, 2);
        if (z10) {
            b(v10, 0, this.f16762b, this.f16764d);
        } else {
            v10.setTranslationY(0);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v10, int i10) {
        this.f16766f = v10.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v10.getLayoutParams()).bottomMargin;
        this.f16762b = gb.a.f(v10.getContext(), f16758j, 225);
        this.f16763c = gb.a.f(v10.getContext(), f16759k, 175);
        Context context = v10.getContext();
        int i11 = f16760l;
        this.f16764d = gb.a.g(context, i11, ta.a.f52954d);
        this.f16765e = gb.a.g(v10.getContext(), i11, ta.a.f52953c);
        return super.onLayoutChild(coordinatorLayout, v10, i10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void onNestedScroll(CoordinatorLayout coordinatorLayout, V v10, View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (i11 > 0) {
            f(v10);
        } else if (i11 < 0) {
            h(v10);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v10, View view, View view2, int i10, int i11) {
        if (i10 == 2) {
            return true;
        }
        return false;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16761a = new LinkedHashSet<>();
        this.f16766f = 0;
        this.f16767g = 2;
        this.f16768h = 0;
    }
}

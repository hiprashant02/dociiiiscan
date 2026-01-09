package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.g1;
import java.util.List;
@Deprecated
/* loaded from: classes3.dex */
public abstract class ExpandableBehavior extends CoordinatorLayout.c<View> {

    /* renamed from: a  reason: collision with root package name */
    private int f18085a;

    /* loaded from: classes3.dex */
    class a implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f18086a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f18087b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ eb.a f18088c;

        a(View view, int i10, eb.a aVar) {
            this.f18086a = view;
            this.f18087b = i10;
            this.f18088c = aVar;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f18086a.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.f18085a == this.f18087b) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                eb.a aVar = this.f18088c;
                expandableBehavior.d((View) aVar, this.f18086a, aVar.isExpanded(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.f18085a = 0;
    }

    private boolean b(boolean z10) {
        if (z10) {
            int i10 = this.f18085a;
            if (i10 != 0 && i10 != 2) {
                return false;
            }
            return true;
        } else if (this.f18085a != 1) {
            return false;
        } else {
            return true;
        }
    }

    protected eb.a c(CoordinatorLayout coordinatorLayout, View view) {
        List<View> r10 = coordinatorLayout.r(view);
        int size = r10.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = r10.get(i10);
            if (layoutDependsOn(coordinatorLayout, view, view2)) {
                return (eb.a) view2;
            }
        }
        return null;
    }

    protected abstract boolean d(View view, View view2, boolean z10, boolean z11);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public abstract boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
        int i10;
        eb.a aVar = (eb.a) view2;
        if (b(aVar.isExpanded())) {
            if (aVar.isExpanded()) {
                i10 = 1;
            } else {
                i10 = 2;
            }
            this.f18085a = i10;
            return d((View) aVar, view, aVar.isExpanded(), true);
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i10) {
        eb.a c10;
        int i11;
        if (!g1.T(view) && (c10 = c(coordinatorLayout, view)) != null && b(c10.isExpanded())) {
            if (c10.isExpanded()) {
                i11 = 1;
            } else {
                i11 = 2;
            }
            this.f18085a = i11;
            view.getViewTreeObserver().addOnPreDrawListener(new a(view, i11, c10));
            return false;
        }
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18085a = 0;
    }
}

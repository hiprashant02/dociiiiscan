package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.g1;
import com.google.android.material.R$animator;
import com.google.android.material.transformation.FabTransformationBehavior;
import java.util.HashMap;
import java.util.Map;
import ta.h;
import ta.j;
@Deprecated
/* loaded from: classes3.dex */
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    /* renamed from: i  reason: collision with root package name */
    private Map<View, Integer> f18116i;

    public FabTransformationSheetBehavior() {
    }

    private void C(View view, boolean z10) {
        boolean z11;
        ViewParent parent = view.getParent();
        if (!(parent instanceof CoordinatorLayout)) {
            return;
        }
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
        int childCount = coordinatorLayout.getChildCount();
        if (z10) {
            this.f18116i = new HashMap(childCount);
        }
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = coordinatorLayout.getChildAt(i10);
            if ((childAt.getLayoutParams() instanceof CoordinatorLayout.f) && (((CoordinatorLayout.f) childAt.getLayoutParams()).f() instanceof FabTransformationScrimBehavior)) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (childAt != view && !z11) {
                if (!z10) {
                    Map<View, Integer> map = this.f18116i;
                    if (map != null && map.containsKey(childAt)) {
                        g1.A0(childAt, this.f18116i.get(childAt).intValue());
                    }
                } else {
                    this.f18116i.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    g1.A0(childAt, 4);
                }
            }
        }
        if (!z10) {
            this.f18116i = null;
        }
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    protected FabTransformationBehavior.e A(Context context, boolean z10) {
        int i10;
        if (z10) {
            i10 = R$animator.mtrl_fab_transformation_sheet_expand_spec;
        } else {
            i10 = R$animator.mtrl_fab_transformation_sheet_collapse_spec;
        }
        FabTransformationBehavior.e eVar = new FabTransformationBehavior.e();
        eVar.f18109a = h.c(context, i10);
        eVar.f18110b = new j(17, 0.0f, 0.0f);
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior, com.google.android.material.transformation.ExpandableBehavior
    public boolean d(View view, View view2, boolean z10, boolean z11) {
        C(view2, z10);
        return super.d(view, view2, z10, z11);
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}

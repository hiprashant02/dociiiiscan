package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
/* loaded from: classes4.dex */
public class J7 extends ViewGroup {
    public J7(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams p10) {
        kotlin.jvm.internal.r.g(p10, "p");
        return p10 instanceof I7;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams p10) {
        kotlin.jvm.internal.r.g(p10, "p");
        return new I7(p10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                kotlin.jvm.internal.r.e(layoutParams, "null cannot be cast to non-null type com.inmobi.ads.viewsv2.NativeContainerLayout.LayoutParams");
                I7 i72 = (I7) layoutParams;
                int i15 = i72.f21570a;
                childAt.layout(i15, i72.f21571b, childAt.getMeasuredWidth() + i15, childAt.getMeasuredHeight() + i72.f21571b);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        measureChildren(i10, i11);
        int childCount = getChildCount();
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                kotlin.jvm.internal.r.e(layoutParams, "null cannot be cast to non-null type com.inmobi.ads.viewsv2.NativeContainerLayout.LayoutParams");
                I7 i72 = (I7) layoutParams;
                int i15 = i72.f21570a;
                int i16 = i72.f21571b;
                i13 = Math.max(i13, childAt.getMeasuredWidth() + i15);
                i12 = Math.max(i12, childAt.getMeasuredHeight() + i16);
            }
        }
        setMeasuredDimension(View.resolveSize(Math.max(i13, getSuggestedMinimumWidth()), i10), View.resolveSize(Math.max(i12, getSuggestedMinimumHeight()), i11));
    }
}

package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.g;
import androidx.core.view.g1;
import com.google.android.material.R$dimen;
import com.google.android.material.navigation.c;
import java.util.ArrayList;
import java.util.List;
/* compiled from: BottomNavigationMenuView.java */
/* loaded from: classes3.dex */
public class b extends c {
    private final int F;
    private final int G;
    private final int H;
    private final int I;
    private boolean J;
    private final List<Integer> K;

    public b(Context context) {
        super(context);
        this.K = new ArrayList();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
        Resources resources = getResources();
        this.F = resources.getDimensionPixelSize(R$dimen.design_bottom_navigation_item_max_width);
        this.G = resources.getDimensionPixelSize(R$dimen.design_bottom_navigation_item_min_width);
        this.H = resources.getDimensionPixelSize(R$dimen.design_bottom_navigation_active_item_max_width);
        this.I = resources.getDimensionPixelSize(R$dimen.design_bottom_navigation_active_item_min_width);
    }

    @Override // com.google.android.material.navigation.c
    protected com.google.android.material.navigation.a g(Context context) {
        return new a(context);
    }

    public boolean n() {
        return this.J;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                if (g1.B(this) == 1) {
                    int i18 = i14 - i16;
                    childAt.layout(i18 - childAt.getMeasuredWidth(), 0, i18, i15);
                } else {
                    childAt.layout(i16, 0, childAt.getMeasuredWidth() + i16, i15);
                }
                i16 += childAt.getMeasuredWidth();
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        g menu = getMenu();
        int size = View.MeasureSpec.getSize(i10);
        int size2 = menu.G().size();
        int childCount = getChildCount();
        this.K.clear();
        int size3 = View.MeasureSpec.getSize(i11);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
        int i15 = 1;
        if (h(getLabelVisibilityMode(), size2) && n()) {
            View childAt = getChildAt(getSelectedItemPosition());
            int i16 = this.I;
            if (childAt.getVisibility() != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(this.H, Integer.MIN_VALUE), makeMeasureSpec);
                i16 = Math.max(i16, childAt.getMeasuredWidth());
            }
            if (childAt.getVisibility() != 8) {
                i13 = 1;
            } else {
                i13 = 0;
            }
            int i17 = size2 - i13;
            int min = Math.min(size - (this.G * i17), Math.min(i16, this.H));
            int i18 = size - min;
            if (i17 != 0) {
                i15 = i17;
            }
            int min2 = Math.min(i18 / i15, this.F);
            int i19 = i18 - (i17 * min2);
            for (int i20 = 0; i20 < childCount; i20++) {
                if (getChildAt(i20).getVisibility() != 8) {
                    if (i20 == getSelectedItemPosition()) {
                        i14 = min;
                    } else {
                        i14 = min2;
                    }
                    if (i19 > 0) {
                        i14++;
                        i19--;
                    }
                } else {
                    i14 = 0;
                }
                this.K.add(Integer.valueOf(i14));
            }
        } else {
            if (size2 != 0) {
                i15 = size2;
            }
            int min3 = Math.min(size / i15, this.H);
            int i21 = size - (size2 * min3);
            for (int i22 = 0; i22 < childCount; i22++) {
                if (getChildAt(i22).getVisibility() != 8) {
                    if (i21 > 0) {
                        i12 = min3 + 1;
                        i21--;
                    } else {
                        i12 = min3;
                    }
                } else {
                    i12 = 0;
                }
                this.K.add(Integer.valueOf(i12));
            }
        }
        int i23 = 0;
        for (int i24 = 0; i24 < childCount; i24++) {
            View childAt2 = getChildAt(i24);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(this.K.get(i24).intValue(), 1073741824), makeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                i23 += childAt2.getMeasuredWidth();
            }
        }
        setMeasuredDimension(i23, size3);
    }

    public void setItemHorizontalTranslationEnabled(boolean z10) {
        this.J = z10;
    }
}

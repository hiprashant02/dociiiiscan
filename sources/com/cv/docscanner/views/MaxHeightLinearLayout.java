package com.cv.docscanner.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ScrollView;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
/* loaded from: classes2.dex */
public class MaxHeightLinearLayout extends ScrollView {
    public MaxHeightLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec((int) com.google.android.material.internal.u.b(com.cv.lufick.common.helper.c.d(), SubsamplingScaleImageView.ORIENTATION_180), Integer.MIN_VALUE));
    }
}

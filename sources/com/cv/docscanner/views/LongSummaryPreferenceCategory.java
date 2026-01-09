package com.cv.docscanner.views;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.preference.PreferenceCategory;
/* loaded from: classes2.dex */
public class LongSummaryPreferenceCategory extends PreferenceCategory {
    public LongSummaryPreferenceCategory(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    @Override // androidx.preference.PreferenceCategory, androidx.preference.Preference
    public void S(androidx.preference.m mVar) {
        super.S(mVar);
        try {
            TextView textView = (TextView) mVar.c(16908304);
            if (textView != null) {
                textView.setSingleLine(false);
                textView.setMaxLines(10);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public LongSummaryPreferenceCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}

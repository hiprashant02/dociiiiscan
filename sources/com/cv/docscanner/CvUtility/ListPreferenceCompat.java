package com.cv.docscanner.CvUtility;

import android.content.Context;
import android.util.AttributeSet;
import androidx.preference.ListPreference;
/* loaded from: classes.dex */
public class ListPreferenceCompat extends ListPreference {
    public ListPreferenceCompat(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
    }

    @Override // androidx.preference.ListPreference
    public void Y0(String str) {
        super.Y0(str);
    }

    public ListPreferenceCompat(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public ListPreferenceCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ListPreferenceCompat(Context context) {
        super(context);
    }
}

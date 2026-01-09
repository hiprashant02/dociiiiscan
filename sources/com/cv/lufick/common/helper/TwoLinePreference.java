package com.cv.lufick.common.helper;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.preference.SwitchPreference;
/* loaded from: classes2.dex */
public class TwoLinePreference extends SwitchPreference {
    public TwoLinePreference(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    @Override // androidx.preference.SwitchPreference, androidx.preference.Preference
    public void S(androidx.preference.m mVar) {
        super.S(mVar);
        TextView textView = (TextView) mVar.c(16908310);
        if (textView != null) {
            textView.setSingleLine(false);
        }
    }

    public TwoLinePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public TwoLinePreference(Context context) {
        super(context);
    }
}

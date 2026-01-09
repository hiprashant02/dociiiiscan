package com.jaredrummler.android.colorpicker;

import android.content.Context;
import android.util.TypedValue;
/* compiled from: DrawingUtils.java */
/* loaded from: classes4.dex */
final class d {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(Context context, float f10) {
        float applyDimension = TypedValue.applyDimension(1, f10, context.getResources().getDisplayMetrics());
        int i10 = (int) (applyDimension + 0.5d);
        if (i10 == 0 && applyDimension > 0.0f) {
            return 1;
        }
        return i10;
    }
}

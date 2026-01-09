package com.bytedance.sdk.component.adexpress.LbE;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
/* loaded from: classes.dex */
public class zJ {
    public static Drawable Ry(Context context, com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU isu) {
        if (context == null || isu == null) {
            return null;
        }
        return Ry(context, (int) jC.Ry(context, isu.FtF()), isu.pjf(), isu.bi());
    }

    public static Drawable Ry(Context context, int i10, int i11, int i12) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        if (context != null) {
            gradientDrawable.setStroke(i10, i11);
        }
        gradientDrawable.setColor(i12);
        return gradientDrawable;
    }
}

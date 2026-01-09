package rh;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.widget.TextView;
/* compiled from: ColorHolder.java */
/* loaded from: classes2.dex */
public class a {
    public static void a(a aVar, TextView textView, ColorStateList colorStateList) {
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public static void b(a aVar, Context context, GradientDrawable gradientDrawable) {
        if (gradientDrawable != null) {
            gradientDrawable.setColor(0);
        }
    }

    public static int c(a aVar, Context context, int i10, int i11) {
        return sh.a.m(context, i10, i11);
    }
}

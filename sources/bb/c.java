package bb;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import com.google.android.material.R$dimen;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.s;
/* compiled from: MaterialDialogs.java */
/* loaded from: classes3.dex */
public class c {
    public static Rect a(Context context, int i10, int i11) {
        TypedArray i12 = s.i(context, null, R$styleable.MaterialAlertDialog, i10, i11, new int[0]);
        int dimensionPixelSize = i12.getDimensionPixelSize(R$styleable.MaterialAlertDialog_backgroundInsetStart, context.getResources().getDimensionPixelSize(R$dimen.mtrl_alert_dialog_background_inset_start));
        int dimensionPixelSize2 = i12.getDimensionPixelSize(R$styleable.MaterialAlertDialog_backgroundInsetTop, context.getResources().getDimensionPixelSize(R$dimen.mtrl_alert_dialog_background_inset_top));
        int dimensionPixelSize3 = i12.getDimensionPixelSize(R$styleable.MaterialAlertDialog_backgroundInsetEnd, context.getResources().getDimensionPixelSize(R$dimen.mtrl_alert_dialog_background_inset_end));
        int dimensionPixelSize4 = i12.getDimensionPixelSize(R$styleable.MaterialAlertDialog_backgroundInsetBottom, context.getResources().getDimensionPixelSize(R$dimen.mtrl_alert_dialog_background_inset_bottom));
        i12.recycle();
        if (context.getResources().getConfiguration().getLayoutDirection() == 1) {
            dimensionPixelSize3 = dimensionPixelSize;
            dimensionPixelSize = dimensionPixelSize3;
        }
        return new Rect(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4);
    }

    public static InsetDrawable b(Drawable drawable, Rect rect) {
        return new InsetDrawable(drawable, rect.left, rect.top, rect.right, rect.bottom);
    }
}

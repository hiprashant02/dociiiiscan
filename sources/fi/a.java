package fi;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import com.tapadoo.alerter.R$attr;
import ei.b;
import kotlin.jvm.internal.r;
/* compiled from: ExAlert.kt */
/* loaded from: classes3.dex */
public final class a {
    public static final int a(b getDimenPixelSize, int i10) {
        r.g(getDimenPixelSize, "$this$getDimenPixelSize");
        return getDimenPixelSize.getResources().getDimensionPixelSize(i10);
    }

    public static final Drawable b(Context getRippleDrawable) {
        r.g(getRippleDrawable, "$this$getRippleDrawable");
        TypedValue typedValue = new TypedValue();
        getRippleDrawable.getTheme().resolveAttribute(R$attr.selectableItemBackground, typedValue, true);
        return androidx.core.content.b.getDrawable(getRippleDrawable, typedValue.resourceId);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000b, code lost:
        r1 = r1.getDisplayCutout();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int c(ei.b r1) {
        /*
            java.lang.String r0 = "$this$notchHeight"
            kotlin.jvm.internal.r.g(r1, r0)
            android.view.WindowInsets r1 = r1.getRootWindowInsets()
            if (r1 == 0) goto L16
            android.view.DisplayCutout r1 = androidx.core.view.e4.a(r1)
            if (r1 == 0) goto L16
            int r1 = androidx.core.view.t.a(r1)
            goto L17
        L16:
            r1 = 0
        L17:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: fi.a.c(ei.b):int");
    }
}

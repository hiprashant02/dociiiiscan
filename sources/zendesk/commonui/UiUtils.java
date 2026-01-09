package zendesk.commonui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.b;
import androidx.core.graphics.drawable.a;
import com.zendesk.logger.Logger;
import java.util.Locale;
/* loaded from: classes5.dex */
public class UiUtils {

    /* loaded from: classes5.dex */
    public enum ScreenSize {
        UNKNOWN,
        UNDEFINED,
        X_LARGE,
        LARGE,
        NORMAL,
        SMALL
    }

    public static int a(int i10, Context context) {
        return b.getColor(context, i10);
    }

    public static void b(int i10, Drawable drawable, View view) {
        if (drawable == null) {
            Logger.e("UiUtils", "Drawable is null, cannot apply a tint", new Object[0]);
            return;
        }
        a.n(a.r(drawable).mutate(), i10);
        if (view != null) {
            view.invalidate();
        }
    }

    public static int c(int i10, Context context, int i11) {
        if (i10 != 0 && context != null && i11 != 0) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(i10, typedValue, true)) {
                Logger.e("UiUtils", String.format(Locale.US, "Resource %d not found. Resource is either missing or you are using a non-ui context.", Integer.valueOf(i10)), new Object[0]);
                return a(i11, context);
            }
            int i12 = typedValue.resourceId;
            if (i12 == 0) {
                return typedValue.data;
            }
            return a(i12, context);
        }
        Logger.b("UiUtils", "themeAttributeId, context, and fallbackColorId are required.", new Object[0]);
        return -16777216;
    }
}

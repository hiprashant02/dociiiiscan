package zendesk.support.guide;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.b;
import androidx.core.graphics.drawable.a;
import com.zendesk.logger.Logger;
import java.util.Locale;
/* loaded from: classes5.dex */
public class UiUtils {
    private static final String LOG_TAG = "UiUtils";

    /* loaded from: classes5.dex */
    public enum ScreenSize {
        UNKNOWN,
        UNDEFINED,
        X_LARGE,
        LARGE,
        NORMAL,
        SMALL
    }

    private UiUtils() {
    }

    public static CharSequence decodeHtmlEntities(String str) {
        return Html.fromHtml(str, 0);
    }

    public static int resolveColor(int i10, Context context) {
        return b.getColor(context, i10);
    }

    public static void setTint(int i10, Drawable drawable, View view) {
        if (drawable == null) {
            Logger.e(LOG_TAG, "Drawable is null, cannot apply a tint", new Object[0]);
            return;
        }
        a.n(a.r(drawable).mutate(), i10);
        if (view != null) {
            view.invalidate();
        }
    }

    public static void setVisibility(View view, int i10) {
        if (view == null) {
            Logger.k(LOG_TAG, "View is null and can't change visibility", new Object[0]);
        } else {
            view.setVisibility(i10);
        }
    }

    public static int themeAttributeToColor(int i10, Context context, int i11) {
        if (i10 != 0 && context != null && i11 != 0) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(i10, typedValue, true)) {
                Logger.e(LOG_TAG, String.format(Locale.US, "Resource %d not found. Resource is either missing or you are using a non-ui context.", Integer.valueOf(i10)), new Object[0]);
                return resolveColor(i11, context);
            }
            int i12 = typedValue.resourceId;
            if (i12 == 0) {
                return typedValue.data;
            }
            return resolveColor(i12, context);
        }
        Logger.b(LOG_TAG, "themeAttributeId, context, and fallbackColorId are required.", new Object[0]);
        return -16777216;
    }

    public int themeAttributeToPixels(int i10, Context context, int i11, float f10) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i10, typedValue, true)) {
            Logger.e(LOG_TAG, String.format(Locale.US, "Resource %d not found. Resource is either missing or you are using a non-ui context.", Integer.valueOf(i10)), new Object[0]);
            return Math.round(TypedValue.applyDimension(i11, f10, context.getResources().getDisplayMetrics()));
        }
        return Math.round(typedValue.getDimension(context.getResources().getDisplayMetrics()));
    }
}

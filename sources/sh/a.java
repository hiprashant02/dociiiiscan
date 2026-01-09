package sh;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.content.b;
import androidx.core.content.res.h;
import androidx.core.view.g1;
import com.mikepenz.materialize.R$attr;
import com.mikepenz.materialize.R$dimen;
/* compiled from: UIUtils.java */
/* loaded from: classes2.dex */
public class a {
    public static float a(float f10, Context context) {
        return f10 * (context.getResources().getDisplayMetrics().densityDpi / 160.0f);
    }

    public static int b(Context context) {
        int k10 = k(context, R$attr.actionBarSize);
        if (k10 == 0) {
            return context.getResources().getDimensionPixelSize(R$dimen.abc_action_bar_default_height_material);
        }
        return k10;
    }

    public static StateListDrawable c(Drawable drawable, Drawable drawable2) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842913}, drawable2);
        stateListDrawable.addState(new int[0], drawable);
        return stateListDrawable;
    }

    public static int d(Context context) {
        String str;
        Resources resources = context.getResources();
        if (context.getResources().getConfiguration().orientation == 1) {
            str = "navigation_bar_height";
        } else {
            str = "navigation_bar_height_landscape";
        }
        int identifier = resources.getIdentifier(str, "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static int e(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    public static int f(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public static Drawable g(Context context) {
        return b.getDrawable(context, h(context));
    }

    public static int h(Context context) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R$attr.selectableItemBackground, typedValue, true);
        return typedValue.resourceId;
    }

    public static int i(Context context) {
        return j(context, false);
    }

    public static int j(Context context, boolean z10) {
        int i10;
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            i10 = context.getResources().getDimensionPixelSize(identifier);
        } else {
            i10 = 0;
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.tool_bar_top_padding);
        if (dimensionPixelSize == 0 && !z10) {
            return 0;
        }
        if (i10 == 0) {
            return dimensionPixelSize;
        }
        return i10;
    }

    public static int k(Context context, int i10) {
        TypedArray typedArray = null;
        try {
            typedArray = context.getTheme().obtainStyledAttributes(new int[]{i10});
            int dimensionPixelSize = typedArray.getDimensionPixelSize(0, 0);
            typedArray.recycle();
            return dimensionPixelSize;
        } catch (Throwable th2) {
            if (typedArray != null) {
                typedArray.recycle();
            }
            throw th2;
        }
    }

    public static int l(Context context, int i10) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return typedValue.data;
        }
        return 0;
    }

    public static int m(Context context, int i10, int i11) {
        int l10 = l(context, i10);
        if (l10 == 0) {
            return h.d(context.getResources(), i11, context.getTheme());
        }
        return l10;
    }

    public static void n(View view, int i10) {
        g1.t0(view, b.getDrawable(view.getContext(), i10));
    }

    @Deprecated
    public static void o(View view, Drawable drawable) {
        g1.t0(view, drawable);
    }

    public static void p(Activity activity, int i10, boolean z10) {
        Window window = activity.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (z10) {
            attributes.flags = i10 | attributes.flags;
        } else {
            attributes.flags = (~i10) & attributes.flags;
        }
        window.setAttributes(attributes);
    }

    public static void q(Activity activity, boolean z10) {
        p(activity, 134217728, z10);
    }

    public static void r(Activity activity, boolean z10) {
        p(activity, 67108864, z10);
    }
}

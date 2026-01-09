package kj;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
/* compiled from: SimpleTooltipUtils.java */
/* loaded from: classes5.dex */
public final class d {
    public static RectF a(View view) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i10 = iArr[0];
        return new RectF(i10, iArr[1], i10 + view.getMeasuredWidth(), iArr[1] + view.getMeasuredHeight());
    }

    public static RectF b(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i10 = iArr[0];
        return new RectF(i10, iArr[1], i10 + view.getMeasuredWidth(), iArr[1] + view.getMeasuredHeight());
    }

    public static ViewGroup c(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getRootView();
        if (viewGroup.getChildCount() == 1 && (viewGroup.getChildAt(0) instanceof FrameLayout)) {
            return (ViewGroup) viewGroup.getChildAt(0);
        }
        return viewGroup;
    }

    public static int d(Context context, int i10) {
        return context.getColor(i10);
    }

    public static float e(float f10) {
        return f10 * Resources.getSystem().getDisplayMetrics().density;
    }

    public static void f(View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        view.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    public static void g(TextView textView, int i10) {
        textView.setTextAppearance(i10);
    }

    public static void h(View view, float f10) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams((int) f10, view.getHeight());
        } else {
            layoutParams.width = (int) f10;
        }
        view.setLayoutParams(layoutParams);
    }

    public static void i(View view, int i10) {
        view.setX(i10);
    }

    public static void j(View view, int i10) {
        view.setY(i10);
    }

    public static int k(int i10) {
        if (i10 == 17) {
            return 1;
        }
        if (i10 != 48) {
            if (i10 == 80) {
                return 1;
            }
            if (i10 != 8388611) {
                if (i10 == 8388613) {
                    return 0;
                }
                throw new IllegalArgumentException("Gravity must have be CENTER, START, END, TOP or BOTTOM.");
            }
            return 2;
        }
        return 3;
    }
}

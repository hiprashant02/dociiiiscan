package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.R$attr;
import com.google.android.material.R$layout;
import com.google.android.material.snackbar.BaseTransientBottomBar;
/* loaded from: classes3.dex */
public class Snackbar extends BaseTransientBottomBar<Snackbar> {
    private static final int[] I;
    private static final int[] J;
    private final AccessibilityManager G;
    private boolean H;

    /* loaded from: classes3.dex */
    public static final class SnackbarLayout extends BaseTransientBottomBar.s {
        public SnackbarLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.s, android.widget.FrameLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            int childCount = getChildCount();
            int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt.getLayoutParams().width == -1) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt.getMeasuredHeight(), 1073741824));
                }
            }
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.s, android.view.View
        public /* bridge */ /* synthetic */ void setBackground(Drawable drawable) {
            super.setBackground(drawable);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.s, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundDrawable(Drawable drawable) {
            super.setBackgroundDrawable(drawable);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.s, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundTintList(ColorStateList colorStateList) {
            super.setBackgroundTintList(colorStateList);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.s, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundTintMode(PorterDuff.Mode mode) {
            super.setBackgroundTintMode(mode);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.s, android.view.View
        public /* bridge */ /* synthetic */ void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.s, android.view.View
        public /* bridge */ /* synthetic */ void setOnClickListener(View.OnClickListener onClickListener) {
            super.setOnClickListener(onClickListener);
        }
    }

    static {
        int i10 = R$attr.snackbarButtonStyle;
        I = new int[]{i10};
        J = new int[]{i10, R$attr.snackbarTextViewStyle};
    }

    private Snackbar(Context context, ViewGroup viewGroup, View view, com.google.android.material.snackbar.a aVar) {
        super(context, viewGroup, view, aVar);
        this.G = (AccessibilityManager) viewGroup.getContext().getSystemService("accessibility");
    }

    private static ViewGroup h0(View view) {
        ViewGroup viewGroup = null;
        while (!(view instanceof CoordinatorLayout)) {
            if (view instanceof FrameLayout) {
                if (view.getId() == 16908290) {
                    return (ViewGroup) view;
                }
                viewGroup = (ViewGroup) view;
            }
            if (view != null) {
                ViewParent parent = view.getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                    continue;
                } else {
                    view = null;
                    continue;
                }
            }
            if (view == null) {
                return viewGroup;
            }
        }
        return (ViewGroup) view;
    }

    private Button i0() {
        return j0().getActionView();
    }

    private SnackbarContentLayout j0() {
        return (SnackbarContentLayout) this.f17691i.getChildAt(0);
    }

    private TextView k0() {
        return j0().getMessageView();
    }

    private static boolean l0(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(J);
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, -1);
        obtainStyledAttributes.recycle();
        if (resourceId == -1 || resourceId2 == -1) {
            return false;
        }
        return true;
    }

    public /* synthetic */ void m0(View.OnClickListener onClickListener, View view) {
        onClickListener.onClick(view);
        z(1);
    }

    public static Snackbar n0(View view, int i10, int i11) {
        return o0(view, view.getResources().getText(i10), i11);
    }

    public static Snackbar o0(View view, CharSequence charSequence, int i10) {
        return p0(null, view, charSequence, i10);
    }

    private static Snackbar p0(Context context, View view, CharSequence charSequence, int i10) {
        int i11;
        ViewGroup h02 = h0(view);
        if (h02 != null) {
            if (context == null) {
                context = h02.getContext();
            }
            LayoutInflater from = LayoutInflater.from(context);
            if (l0(context)) {
                i11 = R$layout.mtrl_layout_snackbar_include;
            } else {
                i11 = R$layout.design_layout_snackbar_include;
            }
            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) from.inflate(i11, h02, false);
            Snackbar snackbar = new Snackbar(context, h02, snackbarContentLayout, snackbarContentLayout);
            snackbar.t0(charSequence);
            snackbar.U(i10);
            return snackbar;
        }
        throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    public int D() {
        int i10;
        int recommendedTimeoutMillis;
        int D = super.D();
        if (D == -2) {
            return -2;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            if (this.H) {
                i10 = 4;
            } else {
                i10 = 0;
            }
            recommendedTimeoutMillis = this.G.getRecommendedTimeoutMillis(D, i10 | 1 | 2);
            return recommendedTimeoutMillis;
        } else if (this.H && this.G.isTouchExplorationEnabled()) {
            return -2;
        } else {
            return D;
        }
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    public boolean L() {
        return super.L();
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    public void Y() {
        super.Y();
    }

    public Snackbar q0(int i10, View.OnClickListener onClickListener) {
        return r0(C().getText(i10), onClickListener);
    }

    public Snackbar r0(CharSequence charSequence, View.OnClickListener onClickListener) {
        Button i02 = i0();
        if (!TextUtils.isEmpty(charSequence) && onClickListener != null) {
            this.H = true;
            i02.setVisibility(0);
            i02.setText(charSequence);
            i02.setOnClickListener(new c(this, onClickListener));
        } else {
            i02.setVisibility(8);
            i02.setOnClickListener(null);
            this.H = false;
        }
        return this;
    }

    public Snackbar s0(int i10) {
        return t0(C().getText(i10));
    }

    public Snackbar t0(CharSequence charSequence) {
        k0().setText(charSequence);
        return this;
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    public void y() {
        super.y();
    }

    /* loaded from: classes3.dex */
    public static class a extends BaseTransientBottomBar.q<Snackbar> {
        public void d(Snackbar snackbar) {
        }

        public void c(Snackbar snackbar, int i10) {
        }
    }
}

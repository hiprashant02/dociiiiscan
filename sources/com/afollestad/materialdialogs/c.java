package com.afollestad.materialdialogs;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.method.LinkMovementMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.internal.MDButton;
import com.afollestad.materialdialogs.internal.MDRootLayout;
import java.util.ArrayList;
import java.util.Arrays;
import me.zhanghai.android.materialprogressbar.HorizontalProgressDrawable;
import me.zhanghai.android.materialprogressbar.IndeterminateCircularProgressDrawable;
import me.zhanghai.android.materialprogressbar.IndeterminateHorizontalProgressDrawable;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DialogInit.java */
/* loaded from: classes.dex */
public class c {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(MaterialDialog.e eVar) {
        if (eVar.f8382s != null) {
            return R$layout.md_dialog_custom;
        }
        if (eVar.f8368l == null && eVar.V == null) {
            if (eVar.f8363i0 > -2) {
                return R$layout.md_dialog_progress;
            }
            if (eVar.f8359g0) {
                if (eVar.f8397z0) {
                    return R$layout.md_dialog_progress_indeterminate_horizontal;
                }
                return R$layout.md_dialog_progress_indeterminate;
            } else if (eVar.f8371m0 != null) {
                if (eVar.f8387u0 != null) {
                    return R$layout.md_dialog_input_check;
                }
                return R$layout.md_dialog_input;
            } else if (eVar.f8387u0 != null) {
                return R$layout.md_dialog_basic_check;
            } else {
                return R$layout.md_dialog_basic;
            }
        } else if (eVar.f8387u0 != null) {
            return R$layout.md_dialog_list_check;
        } else {
            return R$layout.md_dialog_list;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int c(MaterialDialog.e eVar) {
        boolean z10;
        Context context = eVar.f8346a;
        int i10 = R$attr.md_dark_theme;
        Theme theme = eVar.I;
        Theme theme2 = Theme.DARK;
        if (theme == theme2) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean k10 = r2.a.k(context, i10, z10);
        if (!k10) {
            theme2 = Theme.LIGHT;
        }
        eVar.I = theme2;
        if (k10) {
            return R$style.MD_Dark;
        }
        return R$style.MD_Light;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d(MaterialDialog materialDialog) {
        int i10;
        int i11;
        int i12;
        MaterialDialog.e eVar = materialDialog.f8320c;
        materialDialog.setCancelable(eVar.J);
        materialDialog.setCanceledOnTouchOutside(eVar.K);
        if (eVar.f8355e0 == 0) {
            eVar.f8355e0 = r2.a.m(eVar.f8346a, R$attr.md_background_color, r2.a.l(materialDialog.getContext(), R$attr.colorBackgroundFloating));
        }
        if (eVar.f8355e0 != 0) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(eVar.f8346a.getResources().getDimension(R$dimen.md_bg_corner_radius));
            gradientDrawable.setColor(eVar.f8355e0);
            materialDialog.getWindow().setBackgroundDrawable(gradientDrawable);
        }
        if (!eVar.D0) {
            eVar.f8388v = r2.a.i(eVar.f8346a, R$attr.md_positive_color, eVar.f8388v);
        }
        if (!eVar.E0) {
            eVar.f8392x = r2.a.i(eVar.f8346a, R$attr.md_neutral_color, eVar.f8392x);
        }
        if (!eVar.F0) {
            eVar.f8390w = r2.a.i(eVar.f8346a, R$attr.md_negative_color, eVar.f8390w);
        }
        if (!eVar.G0) {
            eVar.f8384t = r2.a.m(eVar.f8346a, R$attr.md_widget_color, eVar.f8384t);
        }
        if (!eVar.A0) {
            eVar.f8362i = r2.a.m(eVar.f8346a, R$attr.md_title_color, r2.a.l(materialDialog.getContext(), 16842806));
        }
        if (!eVar.B0) {
            eVar.f8364j = r2.a.m(eVar.f8346a, R$attr.md_content_color, r2.a.l(materialDialog.getContext(), 16842808));
        }
        if (!eVar.C0) {
            eVar.f8357f0 = r2.a.m(eVar.f8346a, R$attr.md_item_color, eVar.f8364j);
        }
        materialDialog.f8323f = (TextView) materialDialog.f8406a.findViewById(R$id.md_title);
        materialDialog.f8322e = (ImageView) materialDialog.f8406a.findViewById(R$id.md_icon);
        materialDialog.f8327j = materialDialog.f8406a.findViewById(R$id.md_titleFrame);
        materialDialog.f8324g = (TextView) materialDialog.f8406a.findViewById(R$id.md_content);
        materialDialog.f8326i = (RecyclerView) materialDialog.f8406a.findViewById(R$id.md_contentRecyclerView);
        materialDialog.f8333p = (CheckBox) materialDialog.f8406a.findViewById(R$id.md_promptCheckbox);
        materialDialog.f8334q = (MDButton) materialDialog.f8406a.findViewById(R$id.md_buttonDefaultPositive);
        materialDialog.f8335r = (MDButton) materialDialog.f8406a.findViewById(R$id.md_buttonDefaultNeutral);
        materialDialog.f8336s = (MDButton) materialDialog.f8406a.findViewById(R$id.md_buttonDefaultNegative);
        if (eVar.f8371m0 != null && eVar.f8370m == null) {
            eVar.f8370m = eVar.f8346a.getText(17039370);
        }
        MDButton mDButton = materialDialog.f8334q;
        if (eVar.f8370m != null) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        mDButton.setVisibility(i10);
        MDButton mDButton2 = materialDialog.f8335r;
        if (eVar.f8372n != null) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        mDButton2.setVisibility(i11);
        MDButton mDButton3 = materialDialog.f8336s;
        if (eVar.f8374o != null) {
            i12 = 0;
        } else {
            i12 = 8;
        }
        mDButton3.setVisibility(i12);
        materialDialog.f8334q.setFocusable(true);
        materialDialog.f8335r.setFocusable(true);
        materialDialog.f8336s.setFocusable(true);
        if (eVar.f8376p) {
            materialDialog.f8334q.requestFocus();
        }
        if (eVar.f8378q) {
            materialDialog.f8335r.requestFocus();
        }
        if (eVar.f8380r) {
            materialDialog.f8336s.requestFocus();
        }
        if (eVar.S != null) {
            materialDialog.f8322e.setVisibility(0);
            materialDialog.f8322e.setImageDrawable(eVar.S);
        } else {
            Drawable p10 = r2.a.p(eVar.f8346a, R$attr.md_icon);
            if (p10 != null) {
                materialDialog.f8322e.setVisibility(0);
                materialDialog.f8322e.setImageDrawable(p10);
            } else {
                materialDialog.f8322e.setVisibility(8);
            }
        }
        int i13 = eVar.U;
        if (i13 == -1) {
            i13 = r2.a.n(eVar.f8346a, R$attr.md_icon_max_size);
        }
        if (eVar.T || r2.a.j(eVar.f8346a, R$attr.md_icon_limit_icon_to_default_size)) {
            i13 = eVar.f8346a.getResources().getDimensionPixelSize(R$dimen.md_icon_max_size);
        }
        if (i13 > -1) {
            materialDialog.f8322e.setAdjustViewBounds(true);
            materialDialog.f8322e.setMaxHeight(i13);
            materialDialog.f8322e.setMaxWidth(i13);
            materialDialog.f8322e.requestLayout();
        }
        if (!eVar.H0) {
            eVar.f8353d0 = r2.a.m(eVar.f8346a, R$attr.md_divider_color, r2.a.l(materialDialog.getContext(), R$attr.md_divider));
        }
        materialDialog.f8406a.setDividerColor(eVar.f8353d0);
        TextView textView = materialDialog.f8323f;
        if (textView != null) {
            materialDialog.D(textView, eVar.R);
            materialDialog.f8323f.setTextColor(eVar.f8362i);
            materialDialog.f8323f.setGravity(eVar.f8350c.getGravityInt());
            materialDialog.f8323f.setTextAlignment(eVar.f8350c.getTextAlignment());
            CharSequence charSequence = eVar.f8348b;
            if (charSequence == null) {
                materialDialog.f8327j.setVisibility(8);
            } else {
                materialDialog.f8323f.setText(charSequence);
                materialDialog.f8327j.setVisibility(0);
            }
        }
        TextView textView2 = materialDialog.f8324g;
        if (textView2 != null) {
            textView2.setMovementMethod(new LinkMovementMethod());
            materialDialog.D(materialDialog.f8324g, eVar.Q);
            materialDialog.f8324g.setLineSpacing(0.0f, eVar.L);
            ColorStateList colorStateList = eVar.f8394y;
            if (colorStateList == null) {
                materialDialog.f8324g.setLinkTextColor(r2.a.l(materialDialog.getContext(), 16842806));
            } else {
                materialDialog.f8324g.setLinkTextColor(colorStateList);
            }
            materialDialog.f8324g.setTextColor(eVar.f8364j);
            materialDialog.f8324g.setGravity(eVar.f8352d.getGravityInt());
            materialDialog.f8324g.setTextAlignment(eVar.f8352d.getTextAlignment());
            CharSequence charSequence2 = eVar.f8366k;
            if (charSequence2 != null) {
                materialDialog.f8324g.setText(charSequence2);
                materialDialog.f8324g.setVisibility(0);
            } else {
                materialDialog.f8324g.setVisibility(8);
            }
        }
        CheckBox checkBox = materialDialog.f8333p;
        if (checkBox != null) {
            checkBox.setText(eVar.f8387u0);
            materialDialog.f8333p.setChecked(eVar.f8389v0);
            materialDialog.f8333p.setOnCheckedChangeListener(eVar.f8391w0);
            materialDialog.D(materialDialog.f8333p, eVar.Q);
            materialDialog.f8333p.setTextColor(eVar.f8364j);
            p2.b.c(materialDialog.f8333p, eVar.f8384t);
        }
        materialDialog.f8406a.setButtonGravity(eVar.f8358g);
        materialDialog.f8406a.setButtonStackedGravity(eVar.f8354e);
        materialDialog.f8406a.setStackingBehavior(eVar.f8349b0);
        boolean k10 = r2.a.k(eVar.f8346a, 16843660, true);
        if (k10) {
            k10 = r2.a.k(eVar.f8346a, R$attr.textAllCaps, true);
        }
        MDButton mDButton4 = materialDialog.f8334q;
        materialDialog.D(mDButton4, eVar.R);
        mDButton4.setAllCapsCompat(k10);
        mDButton4.setText(eVar.f8370m);
        mDButton4.setTextColor(eVar.f8388v);
        MDButton mDButton5 = materialDialog.f8334q;
        DialogAction dialogAction = DialogAction.POSITIVE;
        mDButton5.setStackedSelector(materialDialog.g(dialogAction, true));
        materialDialog.f8334q.setDefaultSelector(materialDialog.g(dialogAction, false));
        materialDialog.f8334q.setTag(dialogAction);
        materialDialog.f8334q.setOnClickListener(materialDialog);
        MDButton mDButton6 = materialDialog.f8336s;
        materialDialog.D(mDButton6, eVar.R);
        mDButton6.setAllCapsCompat(k10);
        mDButton6.setText(eVar.f8374o);
        mDButton6.setTextColor(eVar.f8390w);
        MDButton mDButton7 = materialDialog.f8336s;
        DialogAction dialogAction2 = DialogAction.NEGATIVE;
        mDButton7.setStackedSelector(materialDialog.g(dialogAction2, true));
        materialDialog.f8336s.setDefaultSelector(materialDialog.g(dialogAction2, false));
        materialDialog.f8336s.setTag(dialogAction2);
        materialDialog.f8336s.setOnClickListener(materialDialog);
        MDButton mDButton8 = materialDialog.f8335r;
        materialDialog.D(mDButton8, eVar.R);
        mDButton8.setAllCapsCompat(k10);
        mDButton8.setText(eVar.f8372n);
        mDButton8.setTextColor(eVar.f8392x);
        MDButton mDButton9 = materialDialog.f8335r;
        DialogAction dialogAction3 = DialogAction.NEUTRAL;
        mDButton9.setStackedSelector(materialDialog.g(dialogAction3, true));
        materialDialog.f8335r.setDefaultSelector(materialDialog.g(dialogAction3, false));
        materialDialog.f8335r.setTag(dialogAction3);
        materialDialog.f8335r.setOnClickListener(materialDialog);
        if (eVar.F != null) {
            materialDialog.f8338u = new ArrayList();
        }
        if (materialDialog.f8326i != null) {
            RecyclerView.Adapter<?> adapter = eVar.V;
            if (adapter == null) {
                if (eVar.E != null) {
                    materialDialog.f8337t = MaterialDialog.ListType.SINGLE;
                } else if (eVar.F != null) {
                    materialDialog.f8337t = MaterialDialog.ListType.MULTI;
                    if (eVar.N != null) {
                        materialDialog.f8338u = new ArrayList(Arrays.asList(eVar.N));
                        eVar.N = null;
                    }
                } else {
                    materialDialog.f8337t = MaterialDialog.ListType.REGULAR;
                }
                eVar.V = new a(materialDialog, MaterialDialog.ListType.getLayoutForType(materialDialog.f8337t));
            } else if (adapter instanceof p2.a) {
                ((p2.a) adapter).g(materialDialog);
            }
        }
        f(materialDialog);
        e(materialDialog);
        if (eVar.f8382s != null) {
            ((MDRootLayout) materialDialog.f8406a.findViewById(R$id.md_root)).t();
            FrameLayout frameLayout = (FrameLayout) materialDialog.f8406a.findViewById(R$id.md_customViewFrame);
            materialDialog.f8328k = frameLayout;
            View view = eVar.f8382s;
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            if (eVar.f8351c0) {
                Resources resources = materialDialog.getContext().getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.md_dialog_frame_margin);
                ScrollView scrollView = new ScrollView(materialDialog.getContext());
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R$dimen.md_content_padding_top);
                int dimensionPixelSize3 = resources.getDimensionPixelSize(R$dimen.md_content_padding_bottom);
                scrollView.setClipToPadding(false);
                if (view instanceof EditText) {
                    scrollView.setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize3);
                } else {
                    scrollView.setPadding(0, dimensionPixelSize2, 0, dimensionPixelSize3);
                    view.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
                }
                scrollView.addView(view, new FrameLayout.LayoutParams(-1, -2));
                view = scrollView;
            }
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -2));
        }
        DialogInterface.OnShowListener onShowListener = eVar.f8347a0;
        if (onShowListener != null) {
            materialDialog.setOnShowListener(onShowListener);
        }
        DialogInterface.OnCancelListener onCancelListener = eVar.Y;
        if (onCancelListener != null) {
            materialDialog.setOnCancelListener(onCancelListener);
        }
        DialogInterface.OnDismissListener onDismissListener = eVar.X;
        if (onDismissListener != null) {
            materialDialog.setOnDismissListener(onDismissListener);
        }
        DialogInterface.OnKeyListener onKeyListener = eVar.Z;
        if (onKeyListener != null) {
            materialDialog.setOnKeyListener(onKeyListener);
        }
        materialDialog.b();
        materialDialog.r();
        materialDialog.c(materialDialog.f8406a);
        materialDialog.d();
        Display defaultDisplay = materialDialog.getWindow().getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        int i14 = point.x;
        int i15 = point.y;
        int dimensionPixelSize4 = eVar.f8346a.getResources().getDimensionPixelSize(R$dimen.md_dialog_vertical_margin);
        int dimensionPixelSize5 = eVar.f8346a.getResources().getDimensionPixelSize(R$dimen.md_dialog_horizontal_margin);
        materialDialog.f8406a.setMaxHeight(i15 - (dimensionPixelSize4 * 2));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(materialDialog.getWindow().getAttributes());
        layoutParams.width = Math.min(eVar.f8346a.getResources().getDimensionPixelSize(R$dimen.md_dialog_max_width), i14 - (dimensionPixelSize5 * 2));
        materialDialog.getWindow().setAttributes(layoutParams);
    }

    private static void e(MaterialDialog materialDialog) {
        MaterialDialog.e eVar = materialDialog.f8320c;
        EditText editText = (EditText) materialDialog.f8406a.findViewById(16908297);
        materialDialog.f8325h = editText;
        if (editText == null) {
            return;
        }
        materialDialog.D(editText, eVar.Q);
        CharSequence charSequence = eVar.f8367k0;
        if (charSequence != null) {
            materialDialog.f8325h.setText(charSequence);
        }
        materialDialog.A();
        materialDialog.f8325h.setHint(eVar.f8369l0);
        materialDialog.f8325h.setSingleLine();
        materialDialog.f8325h.setTextColor(eVar.f8364j);
        materialDialog.f8325h.setHintTextColor(r2.a.a(eVar.f8364j, 0.3f));
        p2.b.e(materialDialog.f8325h, materialDialog.f8320c.f8384t);
        int i10 = eVar.f8375o0;
        if (i10 != -1) {
            materialDialog.f8325h.setInputType(i10);
            int i11 = eVar.f8375o0;
            if (i11 != 144 && (i11 & 128) == 128) {
                materialDialog.f8325h.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
        TextView textView = (TextView) materialDialog.f8406a.findViewById(R$id.md_minMax);
        materialDialog.f8332o = textView;
        if (eVar.f8379q0 <= 0 && eVar.f8381r0 <= -1) {
            textView.setVisibility(8);
            materialDialog.f8332o = null;
            return;
        }
        materialDialog.q(materialDialog.f8325h.getText().toString().length(), !eVar.f8373n0);
    }

    private static void f(MaterialDialog materialDialog) {
        boolean z10;
        MaterialDialog.e eVar = materialDialog.f8320c;
        if (eVar.f8359g0 || eVar.f8363i0 > -2) {
            ProgressBar progressBar = (ProgressBar) materialDialog.f8406a.findViewById(16908301);
            materialDialog.f8329l = progressBar;
            if (progressBar == null) {
                return;
            }
            if (eVar.f8359g0) {
                if (eVar.f8397z0) {
                    IndeterminateHorizontalProgressDrawable indeterminateHorizontalProgressDrawable = new IndeterminateHorizontalProgressDrawable(eVar.q());
                    indeterminateHorizontalProgressDrawable.setTint(eVar.f8384t);
                    materialDialog.f8329l.setProgressDrawable(indeterminateHorizontalProgressDrawable);
                    materialDialog.f8329l.setIndeterminateDrawable(indeterminateHorizontalProgressDrawable);
                } else {
                    IndeterminateCircularProgressDrawable indeterminateCircularProgressDrawable = new IndeterminateCircularProgressDrawable(eVar.q());
                    indeterminateCircularProgressDrawable.setTint(eVar.f8384t);
                    materialDialog.f8329l.setProgressDrawable(indeterminateCircularProgressDrawable);
                    materialDialog.f8329l.setIndeterminateDrawable(indeterminateCircularProgressDrawable);
                }
            } else {
                HorizontalProgressDrawable horizontalProgressDrawable = new HorizontalProgressDrawable(eVar.q());
                horizontalProgressDrawable.setTint(eVar.f8384t);
                materialDialog.f8329l.setProgressDrawable(horizontalProgressDrawable);
                materialDialog.f8329l.setIndeterminateDrawable(horizontalProgressDrawable);
            }
            boolean z11 = eVar.f8359g0;
            if (!z11 || eVar.f8397z0) {
                ProgressBar progressBar2 = materialDialog.f8329l;
                if (z11 && eVar.f8397z0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                progressBar2.setIndeterminate(z10);
                materialDialog.f8329l.setProgress(0);
                materialDialog.f8329l.setMax(eVar.f8365j0);
                TextView textView = (TextView) materialDialog.f8406a.findViewById(R$id.md_label);
                materialDialog.f8330m = textView;
                if (textView != null) {
                    textView.setTextColor(eVar.f8364j);
                    materialDialog.D(materialDialog.f8330m, eVar.R);
                    materialDialog.f8330m.setText(eVar.f8395y0.format(0L));
                }
                TextView textView2 = (TextView) materialDialog.f8406a.findViewById(R$id.md_minMax);
                materialDialog.f8331n = textView2;
                if (textView2 != null) {
                    textView2.setTextColor(eVar.f8364j);
                    materialDialog.D(materialDialog.f8331n, eVar.Q);
                    if (eVar.f8361h0) {
                        materialDialog.f8331n.setVisibility(0);
                        materialDialog.f8331n.setText(String.format(eVar.f8393x0, 0, Integer.valueOf(eVar.f8365j0)));
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) materialDialog.f8329l.getLayoutParams();
                        marginLayoutParams.leftMargin = 0;
                        marginLayoutParams.rightMargin = 0;
                    } else {
                        materialDialog.f8331n.setVisibility(8);
                    }
                } else {
                    eVar.f8361h0 = false;
                }
            }
        }
        ProgressBar progressBar3 = materialDialog.f8329l;
        if (progressBar3 != null) {
            a(progressBar3);
        }
    }

    private static void a(ProgressBar progressBar) {
    }
}

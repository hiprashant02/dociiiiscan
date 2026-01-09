package com.google.android.material.textfield;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.q0;
import androidx.core.view.g1;
import com.google.android.material.R$attr;
import com.google.android.material.R$color;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
/* loaded from: classes3.dex */
public class TextInputLayout extends LinearLayout {

    /* renamed from: y0 */
    private static final int f17846y0 = R$style.Widget_Design_TextInputLayout;

    /* renamed from: z0 */
    private static final int[][] f17847z0 = {new int[]{16842919}, new int[0]};
    private boolean A;
    private CharSequence B;
    private boolean C;
    private kb.g D;
    private kb.g E;
    private StateListDrawable F;
    private boolean G;
    private kb.g H;
    private kb.g I;
    private kb.k J;
    private boolean K;
    private final int L;
    private int M;
    private int N;
    private int O;
    private int P;
    private int Q;
    private int R;
    private int S;
    private final Rect T;
    private final Rect U;
    private final RectF V;
    private Typeface W;

    /* renamed from: a */
    private final FrameLayout f17848a;

    /* renamed from: a0 */
    private Drawable f17849a0;

    /* renamed from: b */
    private final a0 f17850b;

    /* renamed from: b0 */
    private int f17851b0;

    /* renamed from: c */
    private final s f17852c;

    /* renamed from: c0 */
    private final LinkedHashSet<g> f17853c0;

    /* renamed from: d */
    EditText f17854d;

    /* renamed from: d0 */
    private Drawable f17855d0;

    /* renamed from: e */
    private CharSequence f17856e;

    /* renamed from: e0 */
    private int f17857e0;

    /* renamed from: f */
    private int f17858f;

    /* renamed from: f0 */
    private Drawable f17859f0;

    /* renamed from: g */
    private int f17860g;

    /* renamed from: g0 */
    private ColorStateList f17861g0;

    /* renamed from: h */
    private int f17862h;

    /* renamed from: h0 */
    private ColorStateList f17863h0;

    /* renamed from: i */
    private int f17864i;

    /* renamed from: i0 */
    private int f17865i0;

    /* renamed from: j */
    private final v f17866j;

    /* renamed from: j0 */
    private int f17867j0;

    /* renamed from: k */
    boolean f17868k;

    /* renamed from: k0 */
    private int f17869k0;

    /* renamed from: l */
    private int f17870l;

    /* renamed from: l0 */
    private ColorStateList f17871l0;

    /* renamed from: m */
    private boolean f17872m;

    /* renamed from: m0 */
    private int f17873m0;

    /* renamed from: n */
    private f f17874n;

    /* renamed from: n0 */
    private int f17875n0;

    /* renamed from: o */
    private TextView f17876o;

    /* renamed from: o0 */
    private int f17877o0;

    /* renamed from: p */
    private int f17878p;

    /* renamed from: p0 */
    private int f17879p0;

    /* renamed from: q */
    private int f17880q;

    /* renamed from: q0 */
    private int f17881q0;

    /* renamed from: r */
    private CharSequence f17882r;

    /* renamed from: r0 */
    private boolean f17883r0;

    /* renamed from: s */
    private boolean f17884s;

    /* renamed from: s0 */
    final com.google.android.material.internal.b f17885s0;

    /* renamed from: t */
    private TextView f17886t;

    /* renamed from: t0 */
    private boolean f17887t0;

    /* renamed from: u */
    private ColorStateList f17888u;

    /* renamed from: u0 */
    private boolean f17889u0;

    /* renamed from: v */
    private int f17890v;

    /* renamed from: v0 */
    private ValueAnimator f17891v0;

    /* renamed from: w */
    private z1.d f17892w;

    /* renamed from: w0 */
    private boolean f17893w0;

    /* renamed from: x */
    private z1.d f17894x;

    /* renamed from: x0 */
    private boolean f17895x0;

    /* renamed from: y */
    private ColorStateList f17896y;

    /* renamed from: z */
    private ColorStateList f17897z;

    /* loaded from: classes3.dex */
    class b implements Runnable {
        b() {
            TextInputLayout.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f17852c.h();
        }
    }

    /* loaded from: classes3.dex */
    class c implements Runnable {
        c() {
            TextInputLayout.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f17854d.requestLayout();
        }
    }

    /* loaded from: classes3.dex */
    public class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
            TextInputLayout.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.f17885s0.c0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* loaded from: classes3.dex */
    public static class e extends androidx.core.view.a {

        /* renamed from: d */
        private final TextInputLayout f17902d;

        public e(TextInputLayout textInputLayout) {
            this.f17902d = textInputLayout;
        }

        @Override // androidx.core.view.a
        public void g(View view, androidx.core.view.accessibility.y yVar) {
            CharSequence charSequence;
            boolean z10;
            String str;
            super.g(view, yVar);
            EditText editText = this.f17902d.getEditText();
            if (editText != null) {
                charSequence = editText.getText();
            } else {
                charSequence = null;
            }
            CharSequence hint = this.f17902d.getHint();
            CharSequence error = this.f17902d.getError();
            CharSequence placeholderText = this.f17902d.getPlaceholderText();
            int counterMaxLength = this.f17902d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f17902d.getCounterOverflowDescription();
            boolean z11 = !TextUtils.isEmpty(charSequence);
            boolean z12 = !TextUtils.isEmpty(hint);
            boolean z13 = !this.f17902d.O();
            boolean z14 = !TextUtils.isEmpty(error);
            if (!z14 && TextUtils.isEmpty(counterOverflowDescription)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z12) {
                str = hint.toString();
            } else {
                str = "";
            }
            this.f17902d.f17850b.z(yVar);
            if (z11) {
                yVar.B0(charSequence);
            } else if (!TextUtils.isEmpty(str)) {
                yVar.B0(str);
                if (z13 && placeholderText != null) {
                    yVar.B0(str + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                yVar.B0(placeholderText);
            }
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    yVar.m0(str);
                } else {
                    if (z11) {
                        str = ((Object) charSequence) + ", " + str;
                    }
                    yVar.B0(str);
                }
                yVar.x0(!z11);
            }
            yVar.o0((charSequence == null || charSequence.length() != counterMaxLength) ? -1 : -1);
            if (z10) {
                if (!z14) {
                    error = counterOverflowDescription;
                }
                yVar.i0(error);
            }
            View t10 = this.f17902d.f17866j.t();
            if (t10 != null) {
                yVar.n0(t10);
            }
            this.f17902d.f17852c.m().o(view, yVar);
        }

        @Override // androidx.core.view.a
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            super.h(view, accessibilityEvent);
            this.f17902d.f17852c.m().p(view, accessibilityEvent);
        }
    }

    /* loaded from: classes3.dex */
    public interface f {
        int a(Editable editable);
    }

    /* loaded from: classes3.dex */
    public interface g {
        void a(TextInputLayout textInputLayout);
    }

    /* loaded from: classes3.dex */
    public interface h {
        void a(TextInputLayout textInputLayout, int i10);
    }

    /* loaded from: classes3.dex */
    public static class i extends a1.a {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* renamed from: c */
        CharSequence f17903c;

        /* renamed from: d */
        boolean f17904d;

        /* loaded from: classes3.dex */
        class a implements Parcelable.ClassLoaderCreator<i> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public i createFromParcel(Parcel parcel) {
                return new i(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public i createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new i(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public i[] newArray(int i10) {
                return new i[i10];
            }
        }

        i(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f17903c) + "}";
        }

        @Override // a1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            TextUtils.writeToParcel(this.f17903c, parcel, i10);
            parcel.writeInt(this.f17904d ? 1 : 0);
        }

        i(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f17903c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f17904d = parcel.readInt() == 1;
        }
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.textInputStyle);
    }

    private boolean A() {
        if (this.A && !TextUtils.isEmpty(this.B) && (this.D instanceof com.google.android.material.textfield.h)) {
            return true;
        }
        return false;
    }

    private void B() {
        Iterator<g> it2 = this.f17853c0.iterator();
        while (it2.hasNext()) {
            it2.next().a(this);
        }
    }

    private void C(Canvas canvas) {
        kb.g gVar;
        if (this.I != null && (gVar = this.H) != null) {
            gVar.draw(canvas);
            if (this.f17854d.isFocused()) {
                Rect bounds = this.I.getBounds();
                Rect bounds2 = this.H.getBounds();
                float x10 = this.f17885s0.x();
                int centerX = bounds2.centerX();
                bounds.left = ta.a.c(centerX, bounds2.left, x10);
                bounds.right = ta.a.c(centerX, bounds2.right, x10);
                this.I.draw(canvas);
            }
        }
    }

    private void D(Canvas canvas) {
        if (this.A) {
            this.f17885s0.l(canvas);
        }
    }

    private void E(boolean z10) {
        ValueAnimator valueAnimator = this.f17891v0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f17891v0.cancel();
        }
        if (z10 && this.f17889u0) {
            k(0.0f);
        } else {
            this.f17885s0.c0(0.0f);
        }
        if (A() && ((com.google.android.material.textfield.h) this.D).r0()) {
            x();
        }
        this.f17883r0 = true;
        K();
        this.f17850b.k(true);
        this.f17852c.G(true);
    }

    private kb.g F(boolean z10) {
        float f10;
        float dimensionPixelOffset;
        float dimensionPixelOffset2 = getResources().getDimensionPixelOffset(R$dimen.mtrl_shape_corner_size_small_component);
        if (z10) {
            f10 = dimensionPixelOffset2;
        } else {
            f10 = 0.0f;
        }
        EditText editText = this.f17854d;
        if (editText instanceof w) {
            dimensionPixelOffset = ((w) editText).getPopupElevation();
        } else {
            dimensionPixelOffset = getResources().getDimensionPixelOffset(R$dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        }
        int dimensionPixelOffset3 = getResources().getDimensionPixelOffset(R$dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        kb.k m10 = kb.k.a().A(f10).E(f10).s(dimensionPixelOffset2).w(dimensionPixelOffset2).m();
        kb.g m11 = kb.g.m(getContext(), dimensionPixelOffset);
        m11.setShapeAppearanceModel(m10);
        m11.d0(0, dimensionPixelOffset3, 0, dimensionPixelOffset3);
        return m11;
    }

    private static Drawable G(kb.g gVar, int i10, int i11, int[][] iArr) {
        return new RippleDrawable(new ColorStateList(iArr, new int[]{ab.a.i(i11, i10, 0.1f), i10}), gVar, gVar);
    }

    private int H(int i10, boolean z10) {
        int compoundPaddingLeft = i10 + this.f17854d.getCompoundPaddingLeft();
        if (getPrefixText() != null && !z10) {
            return (compoundPaddingLeft - getPrefixTextView().getMeasuredWidth()) + getPrefixTextView().getPaddingLeft();
        }
        return compoundPaddingLeft;
    }

    private int I(int i10, boolean z10) {
        int compoundPaddingRight = i10 - this.f17854d.getCompoundPaddingRight();
        if (getPrefixText() != null && z10) {
            return compoundPaddingRight + (getPrefixTextView().getMeasuredWidth() - getPrefixTextView().getPaddingRight());
        }
        return compoundPaddingRight;
    }

    private static Drawable J(Context context, kb.g gVar, int i10, int[][] iArr) {
        int c10 = ab.a.c(context, R$attr.colorSurface, "TextInputLayout");
        kb.g gVar2 = new kb.g(gVar.E());
        int i11 = ab.a.i(i10, c10, 0.1f);
        gVar2.b0(new ColorStateList(iArr, new int[]{i11, 0}));
        gVar2.setTint(c10);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{i11, c10});
        kb.g gVar3 = new kb.g(gVar.E());
        gVar3.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar2, gVar3), gVar});
    }

    private void K() {
        TextView textView = this.f17886t;
        if (textView != null && this.f17884s) {
            textView.setText((CharSequence) null);
            z1.o.a(this.f17848a, this.f17894x);
            this.f17886t.setVisibility(4);
        }
    }

    private boolean Q() {
        if (this.M == 1 && this.f17854d.getMinLines() <= 1) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ int R(Editable editable) {
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    private void S() {
        o();
        n0();
        w0();
        e0();
        j();
        if (this.M != 0) {
            p0();
        }
        Y();
    }

    private void T() {
        if (!A()) {
            return;
        }
        RectF rectF = this.V;
        this.f17885s0.o(rectF, this.f17854d.getWidth(), this.f17854d.getGravity());
        if (rectF.width() > 0.0f && rectF.height() > 0.0f) {
            n(rectF);
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.O);
            ((com.google.android.material.textfield.h) this.D).u0(rectF);
        }
    }

    private void U() {
        if (A() && !this.f17883r0) {
            x();
            T();
        }
    }

    private static void V(ViewGroup viewGroup, boolean z10) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            childAt.setEnabled(z10);
            if (childAt instanceof ViewGroup) {
                V((ViewGroup) childAt, z10);
            }
        }
    }

    private void X() {
        TextView textView = this.f17886t;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private void Y() {
        EditText editText = this.f17854d;
        if (!(editText instanceof AutoCompleteTextView)) {
            return;
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        if (autoCompleteTextView.getDropDownBackground() == null) {
            int i10 = this.M;
            if (i10 == 2) {
                autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
            } else if (i10 == 1) {
                autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
            }
        }
    }

    private boolean b0() {
        if ((this.f17852c.F() || ((this.f17852c.z() && L()) || this.f17852c.w() != null)) && this.f17852c.getMeasuredWidth() > 0) {
            return true;
        }
        return false;
    }

    private boolean c0() {
        if ((getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && this.f17850b.getMeasuredWidth() > 0) {
            return true;
        }
        return false;
    }

    private void d0() {
        if (this.f17886t != null && this.f17884s && !TextUtils.isEmpty(this.f17882r)) {
            this.f17886t.setText(this.f17882r);
            z1.o.a(this.f17848a, this.f17892w);
            this.f17886t.setVisibility(0);
            this.f17886t.bringToFront();
            announceForAccessibility(this.f17882r);
        }
    }

    private void e0() {
        if (this.M == 1) {
            if (hb.c.j(getContext())) {
                this.N = getResources().getDimensionPixelSize(R$dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (hb.c.i(getContext())) {
                this.N = getResources().getDimensionPixelSize(R$dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
    }

    private void f0(Rect rect) {
        kb.g gVar = this.H;
        if (gVar != null) {
            int i10 = rect.bottom;
            gVar.setBounds(rect.left, i10 - this.P, rect.right, i10);
        }
        kb.g gVar2 = this.I;
        if (gVar2 != null) {
            int i11 = rect.bottom;
            gVar2.setBounds(rect.left, i11 - this.Q, rect.right, i11);
        }
    }

    private void g0() {
        Editable text;
        if (this.f17876o != null) {
            EditText editText = this.f17854d;
            if (editText == null) {
                text = null;
            } else {
                text = editText.getText();
            }
            h0(text);
        }
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f17854d;
        if ((editText instanceof AutoCompleteTextView) && !r.a(editText)) {
            int d10 = ab.a.d(this.f17854d, R$attr.colorControlHighlight);
            int i10 = this.M;
            if (i10 == 2) {
                return J(getContext(), this.D, d10, f17847z0);
            }
            if (i10 == 1) {
                return G(this.D, this.S, d10, f17847z0);
            }
            return null;
        }
        return this.D;
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.F == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.F = stateListDrawable;
            stateListDrawable.addState(new int[]{16842922}, getOrCreateOutlinedDropDownMenuBackground());
            this.F.addState(new int[0], F(false));
        }
        return this.F;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.E == null) {
            this.E = F(true);
        }
        return this.E;
    }

    private void i() {
        TextView textView = this.f17886t;
        if (textView != null) {
            this.f17848a.addView(textView);
            this.f17886t.setVisibility(0);
        }
    }

    private static void i0(Context context, TextView textView, int i10, int i11, boolean z10) {
        int i12;
        if (z10) {
            i12 = R$string.character_counter_overflowed_content_description;
        } else {
            i12 = R$string.character_counter_content_description;
        }
        textView.setContentDescription(context.getString(i12, Integer.valueOf(i10), Integer.valueOf(i11)));
    }

    private void j() {
        if (this.f17854d != null && this.M == 1) {
            if (hb.c.j(getContext())) {
                EditText editText = this.f17854d;
                g1.E0(editText, g1.G(editText), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_2_0_padding_top), g1.F(this.f17854d), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (hb.c.i(getContext())) {
                EditText editText2 = this.f17854d;
                g1.E0(editText2, g1.G(editText2), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_1_3_padding_top), g1.F(this.f17854d), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
    }

    private void j0() {
        int i10;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f17876o;
        if (textView != null) {
            if (this.f17872m) {
                i10 = this.f17878p;
            } else {
                i10 = this.f17880q;
            }
            Z(textView, i10);
            if (!this.f17872m && (colorStateList2 = this.f17896y) != null) {
                this.f17876o.setTextColor(colorStateList2);
            }
            if (this.f17872m && (colorStateList = this.f17897z) != null) {
                this.f17876o.setTextColor(colorStateList);
            }
        }
    }

    private void k0(boolean z10) {
        Drawable textCursorDrawable;
        Drawable textCursorDrawable2;
        ColorStateList f10 = ab.a.f(getContext(), R$attr.colorControlActivated);
        EditText editText = this.f17854d;
        if (editText != null) {
            textCursorDrawable = editText.getTextCursorDrawable();
            if (textCursorDrawable != null && f10 != null) {
                textCursorDrawable2 = this.f17854d.getTextCursorDrawable();
                if (z10) {
                    ColorStateList colorStateList = this.f17871l0;
                    if (colorStateList == null) {
                        colorStateList = ColorStateList.valueOf(this.R);
                    }
                    f10 = colorStateList;
                }
                androidx.core.graphics.drawable.a.o(textCursorDrawable2, f10);
            }
        }
    }

    private void l() {
        kb.g gVar = this.D;
        if (gVar == null) {
            return;
        }
        kb.k E = gVar.E();
        kb.k kVar = this.J;
        if (E != kVar) {
            this.D.setShapeAppearanceModel(kVar);
        }
        if (v()) {
            this.D.h0(this.O, this.R);
        }
        int p10 = p();
        this.S = p10;
        this.D.b0(ColorStateList.valueOf(p10));
        m();
        n0();
    }

    private void m() {
        ColorStateList valueOf;
        if (this.H != null && this.I != null) {
            if (w()) {
                kb.g gVar = this.H;
                if (this.f17854d.isFocused()) {
                    valueOf = ColorStateList.valueOf(this.f17865i0);
                } else {
                    valueOf = ColorStateList.valueOf(this.R);
                }
                gVar.b0(valueOf);
                this.I.b0(ColorStateList.valueOf(this.R));
            }
            invalidate();
        }
    }

    private void n(RectF rectF) {
        float f10 = rectF.left;
        int i10 = this.L;
        rectF.left = f10 - i10;
        rectF.right += i10;
    }

    private void o() {
        int i10 = this.M;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    if (this.A && !(this.D instanceof com.google.android.material.textfield.h)) {
                        this.D = com.google.android.material.textfield.h.q0(this.J);
                    } else {
                        this.D = new kb.g(this.J);
                    }
                    this.H = null;
                    this.I = null;
                    return;
                }
                throw new IllegalArgumentException(this.M + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            this.D = new kb.g(this.J);
            this.H = new kb.g();
            this.I = new kb.g();
            return;
        }
        this.D = null;
        this.H = null;
        this.I = null;
    }

    private boolean o0() {
        int max;
        if (this.f17854d == null || this.f17854d.getMeasuredHeight() >= (max = Math.max(this.f17852c.getMeasuredHeight(), this.f17850b.getMeasuredHeight()))) {
            return false;
        }
        this.f17854d.setMinimumHeight(max);
        return true;
    }

    private int p() {
        int i10 = this.S;
        if (this.M == 1) {
            return ab.a.h(ab.a.e(this, R$attr.colorSurface, 0), this.S);
        }
        return i10;
    }

    private void p0() {
        if (this.M != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f17848a.getLayoutParams();
            int u10 = u();
            if (u10 != layoutParams.topMargin) {
                layoutParams.topMargin = u10;
                this.f17848a.requestLayout();
            }
        }
    }

    private Rect q(Rect rect) {
        if (this.f17854d != null) {
            Rect rect2 = this.U;
            boolean e10 = com.google.android.material.internal.u.e(this);
            rect2.bottom = rect.bottom;
            int i10 = this.M;
            if (i10 != 1) {
                if (i10 != 2) {
                    rect2.left = H(rect.left, e10);
                    rect2.top = getPaddingTop();
                    rect2.right = I(rect.right, e10);
                    return rect2;
                }
                rect2.left = rect.left + this.f17854d.getPaddingLeft();
                rect2.top = rect.top - u();
                rect2.right = rect.right - this.f17854d.getPaddingRight();
                return rect2;
            }
            rect2.left = H(rect.left, e10);
            rect2.top = rect.top + this.N;
            rect2.right = I(rect.right, e10);
            return rect2;
        }
        throw new IllegalStateException();
    }

    private int r(Rect rect, Rect rect2, float f10) {
        if (Q()) {
            return (int) (rect2.top + f10);
        }
        return rect.bottom - this.f17854d.getCompoundPaddingBottom();
    }

    private void r0(boolean z10, boolean z11) {
        boolean z12;
        boolean z13;
        ColorStateList colorStateList;
        TextView textView;
        int i10;
        boolean isEnabled = isEnabled();
        EditText editText = this.f17854d;
        if (editText != null && !TextUtils.isEmpty(editText.getText())) {
            z12 = true;
        } else {
            z12 = false;
        }
        EditText editText2 = this.f17854d;
        if (editText2 != null && editText2.hasFocus()) {
            z13 = true;
        } else {
            z13 = false;
        }
        ColorStateList colorStateList2 = this.f17861g0;
        if (colorStateList2 != null) {
            this.f17885s0.M(colorStateList2);
        }
        if (!isEnabled) {
            ColorStateList colorStateList3 = this.f17861g0;
            if (colorStateList3 != null) {
                i10 = colorStateList3.getColorForState(new int[]{-16842910}, this.f17881q0);
            } else {
                i10 = this.f17881q0;
            }
            this.f17885s0.M(ColorStateList.valueOf(i10));
        } else if (a0()) {
            this.f17885s0.M(this.f17866j.r());
        } else if (this.f17872m && (textView = this.f17876o) != null) {
            this.f17885s0.M(textView.getTextColors());
        } else if (z13 && (colorStateList = this.f17863h0) != null) {
            this.f17885s0.R(colorStateList);
        }
        if (!z12 && this.f17887t0 && (!isEnabled() || !z13)) {
            if (z11 || !this.f17883r0) {
                E(z10);
            }
        } else if (z11 || this.f17883r0) {
            y(z10);
        }
    }

    private int s(Rect rect, float f10) {
        if (Q()) {
            return (int) (rect.centerY() - (f10 / 2.0f));
        }
        return rect.top + this.f17854d.getCompoundPaddingTop();
    }

    private void s0() {
        EditText editText;
        if (this.f17886t != null && (editText = this.f17854d) != null) {
            this.f17886t.setGravity(editText.getGravity());
            this.f17886t.setPadding(this.f17854d.getCompoundPaddingLeft(), this.f17854d.getCompoundPaddingTop(), this.f17854d.getCompoundPaddingRight(), this.f17854d.getCompoundPaddingBottom());
        }
    }

    private void setEditText(EditText editText) {
        if (this.f17854d == null) {
            if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
                Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
            }
            this.f17854d = editText;
            int i10 = this.f17858f;
            if (i10 != -1) {
                setMinEms(i10);
            } else {
                setMinWidth(this.f17862h);
            }
            int i11 = this.f17860g;
            if (i11 != -1) {
                setMaxEms(i11);
            } else {
                setMaxWidth(this.f17864i);
            }
            this.G = false;
            S();
            setTextInputAccessibilityDelegate(new e(this));
            this.f17885s0.i0(this.f17854d.getTypeface());
            this.f17885s0.a0(this.f17854d.getTextSize());
            this.f17885s0.X(this.f17854d.getLetterSpacing());
            int gravity = this.f17854d.getGravity();
            this.f17885s0.S((gravity & (-113)) | 48);
            this.f17885s0.Z(gravity);
            this.f17854d.addTextChangedListener(new a());
            if (this.f17861g0 == null) {
                this.f17861g0 = this.f17854d.getHintTextColors();
            }
            if (this.A) {
                if (TextUtils.isEmpty(this.B)) {
                    CharSequence hint = this.f17854d.getHint();
                    this.f17856e = hint;
                    setHint(hint);
                    this.f17854d.setHint((CharSequence) null);
                }
                this.C = true;
            }
            if (this.f17876o != null) {
                h0(this.f17854d.getText());
            }
            m0();
            this.f17866j.f();
            this.f17850b.bringToFront();
            this.f17852c.bringToFront();
            B();
            this.f17852c.w0();
            if (!isEnabled()) {
                editText.setEnabled(false);
            }
            r0(false, true);
            return;
        }
        throw new IllegalArgumentException("We already have an EditText, can only have one");
    }

    private void setHintInternal(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.B)) {
            this.B = charSequence;
            this.f17885s0.g0(charSequence);
            if (!this.f17883r0) {
                T();
            }
        }
    }

    private void setPlaceholderTextEnabled(boolean z10) {
        if (this.f17884s == z10) {
            return;
        }
        if (z10) {
            i();
        } else {
            X();
            this.f17886t = null;
        }
        this.f17884s = z10;
    }

    private Rect t(Rect rect) {
        if (this.f17854d != null) {
            Rect rect2 = this.U;
            float w10 = this.f17885s0.w();
            rect2.left = rect.left + this.f17854d.getCompoundPaddingLeft();
            rect2.top = s(rect, w10);
            rect2.right = rect.right - this.f17854d.getCompoundPaddingRight();
            rect2.bottom = r(rect, rect2, w10);
            return rect2;
        }
        throw new IllegalStateException();
    }

    private void t0() {
        Editable text;
        EditText editText = this.f17854d;
        if (editText == null) {
            text = null;
        } else {
            text = editText.getText();
        }
        u0(text);
    }

    private int u() {
        float q10;
        if (!this.A) {
            return 0;
        }
        int i10 = this.M;
        if (i10 != 0) {
            if (i10 != 2) {
                return 0;
            }
            q10 = this.f17885s0.q() / 2.0f;
        } else {
            q10 = this.f17885s0.q();
        }
        return (int) q10;
    }

    public void u0(Editable editable) {
        if (this.f17874n.a(editable) == 0 && !this.f17883r0) {
            d0();
        } else {
            K();
        }
    }

    private boolean v() {
        if (this.M == 2 && w()) {
            return true;
        }
        return false;
    }

    private void v0(boolean z10, boolean z11) {
        int defaultColor = this.f17871l0.getDefaultColor();
        int colorForState = this.f17871l0.getColorForState(new int[]{16843623, 16842910}, defaultColor);
        int colorForState2 = this.f17871l0.getColorForState(new int[]{16843518, 16842910}, defaultColor);
        if (z10) {
            this.R = colorForState2;
        } else if (z11) {
            this.R = colorForState;
        } else {
            this.R = defaultColor;
        }
    }

    private boolean w() {
        if (this.O > -1 && this.R != 0) {
            return true;
        }
        return false;
    }

    private void x() {
        if (A()) {
            ((com.google.android.material.textfield.h) this.D).s0();
        }
    }

    private void y(boolean z10) {
        ValueAnimator valueAnimator = this.f17891v0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f17891v0.cancel();
        }
        if (z10 && this.f17889u0) {
            k(1.0f);
        } else {
            this.f17885s0.c0(1.0f);
        }
        this.f17883r0 = false;
        if (A()) {
            T();
        }
        t0();
        this.f17850b.k(false);
        this.f17852c.G(false);
    }

    private z1.d z() {
        z1.d dVar = new z1.d();
        dVar.Y(gb.a.f(getContext(), R$attr.motionDurationShort2, 87));
        dVar.a0(gb.a.g(getContext(), R$attr.motionEasingLinearInterpolator, ta.a.f52951a));
        return dVar;
    }

    public boolean L() {
        return this.f17852c.E();
    }

    public boolean M() {
        return this.f17866j.A();
    }

    public boolean N() {
        return this.f17866j.B();
    }

    final boolean O() {
        return this.f17883r0;
    }

    public boolean P() {
        return this.C;
    }

    public void W() {
        this.f17850b.l();
    }

    public void Z(TextView textView, int i10) {
        boolean z10 = true;
        try {
            androidx.core.widget.n.o(textView, i10);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                z10 = false;
            }
        } catch (Exception unused) {
        }
        if (z10) {
            androidx.core.widget.n.o(textView, R$style.TextAppearance_AppCompat_Caption);
            textView.setTextColor(androidx.core.content.b.getColor(getContext(), R$color.design_error));
        }
    }

    public boolean a0() {
        return this.f17866j.l();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof EditText) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
            layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
            this.f17848a.addView(view, layoutParams2);
            this.f17848a.setLayoutParams(layoutParams);
            p0();
            setEditText((EditText) view);
            return;
        }
        super.addView(view, i10, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i10) {
        EditText editText = this.f17854d;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i10);
            return;
        }
        if (this.f17856e == null) {
            viewStructure.setAutofillId(getAutofillId());
            onProvideAutofillStructure(viewStructure, i10);
            onProvideAutofillVirtualStructure(viewStructure, i10);
            viewStructure.setChildCount(this.f17848a.getChildCount());
            for (int i11 = 0; i11 < this.f17848a.getChildCount(); i11++) {
                View childAt = this.f17848a.getChildAt(i11);
                ViewStructure newChild = viewStructure.newChild(i11);
                childAt.dispatchProvideAutofillStructure(newChild, i10);
                if (childAt == this.f17854d) {
                    newChild.setHint(getHint());
                }
            }
            return;
        }
        boolean z10 = this.C;
        this.C = false;
        CharSequence hint = editText.getHint();
        this.f17854d.setHint(this.f17856e);
        try {
            super.dispatchProvideAutofillStructure(viewStructure, i10);
        } finally {
            this.f17854d.setHint(hint);
            this.C = z10;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        this.f17895x0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f17895x0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        D(canvas);
        C(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        boolean z10;
        if (this.f17893w0) {
            return;
        }
        boolean z11 = true;
        this.f17893w0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        com.google.android.material.internal.b bVar = this.f17885s0;
        if (bVar != null) {
            z10 = bVar.f0(drawableState) | false;
        } else {
            z10 = false;
        }
        if (this.f17854d != null) {
            if (!g1.T(this) || !isEnabled()) {
                z11 = false;
            }
            q0(z11);
        }
        m0();
        w0();
        if (z10) {
            invalidate();
        }
        this.f17893w0 = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f17854d;
        if (editText != null) {
            return editText.getBaseline() + getPaddingTop() + u();
        }
        return super.getBaseline();
    }

    kb.g getBoxBackground() {
        int i10 = this.M;
        if (i10 != 1 && i10 != 2) {
            throw new IllegalStateException();
        }
        return this.D;
    }

    public int getBoxBackgroundColor() {
        return this.S;
    }

    public int getBoxBackgroundMode() {
        return this.M;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.N;
    }

    public float getBoxCornerRadiusBottomEnd() {
        if (com.google.android.material.internal.u.e(this)) {
            return this.J.j().a(this.V);
        }
        return this.J.l().a(this.V);
    }

    public float getBoxCornerRadiusBottomStart() {
        if (com.google.android.material.internal.u.e(this)) {
            return this.J.l().a(this.V);
        }
        return this.J.j().a(this.V);
    }

    public float getBoxCornerRadiusTopEnd() {
        if (com.google.android.material.internal.u.e(this)) {
            return this.J.r().a(this.V);
        }
        return this.J.t().a(this.V);
    }

    public float getBoxCornerRadiusTopStart() {
        if (com.google.android.material.internal.u.e(this)) {
            return this.J.t().a(this.V);
        }
        return this.J.r().a(this.V);
    }

    public int getBoxStrokeColor() {
        return this.f17869k0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f17871l0;
    }

    public int getBoxStrokeWidth() {
        return this.P;
    }

    public int getBoxStrokeWidthFocused() {
        return this.Q;
    }

    public int getCounterMaxLength() {
        return this.f17870l;
    }

    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f17868k && this.f17872m && (textView = this.f17876o) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f17897z;
    }

    public ColorStateList getCounterTextColor() {
        return this.f17896y;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f17861g0;
    }

    public EditText getEditText() {
        return this.f17854d;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f17852c.l();
    }

    public Drawable getEndIconDrawable() {
        return this.f17852c.n();
    }

    public int getEndIconMinSize() {
        return this.f17852c.o();
    }

    public int getEndIconMode() {
        return this.f17852c.p();
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.f17852c.q();
    }

    public CheckableImageButton getEndIconView() {
        return this.f17852c.r();
    }

    public CharSequence getError() {
        if (this.f17866j.A()) {
            return this.f17866j.p();
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f17866j.n();
    }

    public CharSequence getErrorContentDescription() {
        return this.f17866j.o();
    }

    public int getErrorCurrentTextColors() {
        return this.f17866j.q();
    }

    public Drawable getErrorIconDrawable() {
        return this.f17852c.s();
    }

    public CharSequence getHelperText() {
        if (this.f17866j.B()) {
            return this.f17866j.s();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.f17866j.u();
    }

    public CharSequence getHint() {
        if (this.A) {
            return this.B;
        }
        return null;
    }

    final float getHintCollapsedTextHeight() {
        return this.f17885s0.q();
    }

    final int getHintCurrentCollapsedTextColor() {
        return this.f17885s0.t();
    }

    public ColorStateList getHintTextColor() {
        return this.f17863h0;
    }

    public f getLengthCounter() {
        return this.f17874n;
    }

    public int getMaxEms() {
        return this.f17860g;
    }

    public int getMaxWidth() {
        return this.f17864i;
    }

    public int getMinEms() {
        return this.f17858f;
    }

    public int getMinWidth() {
        return this.f17862h;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f17852c.u();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f17852c.v();
    }

    public CharSequence getPlaceholderText() {
        if (this.f17884s) {
            return this.f17882r;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f17890v;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f17888u;
    }

    public CharSequence getPrefixText() {
        return this.f17850b.a();
    }

    public ColorStateList getPrefixTextColor() {
        return this.f17850b.b();
    }

    public TextView getPrefixTextView() {
        return this.f17850b.c();
    }

    public kb.k getShapeAppearanceModel() {
        return this.J;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f17850b.d();
    }

    public Drawable getStartIconDrawable() {
        return this.f17850b.e();
    }

    public int getStartIconMinSize() {
        return this.f17850b.f();
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.f17850b.g();
    }

    public CharSequence getSuffixText() {
        return this.f17852c.w();
    }

    public ColorStateList getSuffixTextColor() {
        return this.f17852c.x();
    }

    public TextView getSuffixTextView() {
        return this.f17852c.y();
    }

    public Typeface getTypeface() {
        return this.W;
    }

    public void h(g gVar) {
        this.f17853c0.add(gVar);
        if (this.f17854d != null) {
            gVar.a(this);
        }
    }

    void h0(Editable editable) {
        boolean z10;
        int a10 = this.f17874n.a(editable);
        boolean z11 = this.f17872m;
        int i10 = this.f17870l;
        if (i10 == -1) {
            this.f17876o.setText(String.valueOf(a10));
            this.f17876o.setContentDescription(null);
            this.f17872m = false;
        } else {
            if (a10 > i10) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f17872m = z10;
            i0(getContext(), this.f17876o, a10, this.f17870l, this.f17872m);
            if (z11 != this.f17872m) {
                j0();
            }
            this.f17876o.setText(androidx.core.text.a.c().j(getContext().getString(R$string.character_counter_pattern, Integer.valueOf(a10), Integer.valueOf(this.f17870l))));
        }
        if (this.f17854d != null && z11 != this.f17872m) {
            q0(false);
            w0();
            m0();
        }
    }

    void k(float f10) {
        if (this.f17885s0.x() == f10) {
            return;
        }
        if (this.f17891v0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f17891v0 = valueAnimator;
            valueAnimator.setInterpolator(gb.a.g(getContext(), R$attr.motionEasingEmphasizedInterpolator, ta.a.f52952b));
            this.f17891v0.setDuration(gb.a.f(getContext(), R$attr.motionDurationMedium4, 167));
            this.f17891v0.addUpdateListener(new d());
        }
        this.f17891v0.setFloatValues(this.f17885s0.x(), f10);
        this.f17891v0.start();
    }

    public boolean l0() {
        boolean z10;
        if (this.f17854d == null) {
            return false;
        }
        boolean z11 = true;
        if (c0()) {
            int measuredWidth = this.f17850b.getMeasuredWidth() - this.f17854d.getPaddingLeft();
            if (this.f17849a0 == null || this.f17851b0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f17849a0 = colorDrawable;
                this.f17851b0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] a10 = androidx.core.widget.n.a(this.f17854d);
            Drawable drawable = a10[0];
            Drawable drawable2 = this.f17849a0;
            if (drawable != drawable2) {
                androidx.core.widget.n.j(this.f17854d, drawable2, a10[1], a10[2], a10[3]);
                z10 = true;
            }
            z10 = false;
        } else {
            if (this.f17849a0 != null) {
                Drawable[] a11 = androidx.core.widget.n.a(this.f17854d);
                androidx.core.widget.n.j(this.f17854d, null, a11[1], a11[2], a11[3]);
                this.f17849a0 = null;
                z10 = true;
            }
            z10 = false;
        }
        if (b0()) {
            int measuredWidth2 = this.f17852c.y().getMeasuredWidth() - this.f17854d.getPaddingRight();
            CheckableImageButton k10 = this.f17852c.k();
            if (k10 != null) {
                measuredWidth2 = measuredWidth2 + k10.getMeasuredWidth() + androidx.core.view.a0.b((ViewGroup.MarginLayoutParams) k10.getLayoutParams());
            }
            Drawable[] a12 = androidx.core.widget.n.a(this.f17854d);
            Drawable drawable3 = this.f17855d0;
            if (drawable3 != null && this.f17857e0 != measuredWidth2) {
                this.f17857e0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                androidx.core.widget.n.j(this.f17854d, a12[0], a12[1], this.f17855d0, a12[3]);
            } else {
                if (drawable3 == null) {
                    ColorDrawable colorDrawable2 = new ColorDrawable();
                    this.f17855d0 = colorDrawable2;
                    this.f17857e0 = measuredWidth2;
                    colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable4 = a12[2];
                Drawable drawable5 = this.f17855d0;
                if (drawable4 != drawable5) {
                    this.f17859f0 = drawable4;
                    androidx.core.widget.n.j(this.f17854d, a12[0], a12[1], drawable5, a12[3]);
                } else {
                    z11 = z10;
                }
            }
        } else if (this.f17855d0 != null) {
            Drawable[] a13 = androidx.core.widget.n.a(this.f17854d);
            if (a13[2] == this.f17855d0) {
                androidx.core.widget.n.j(this.f17854d, a13[0], a13[1], this.f17859f0, a13[3]);
            } else {
                z11 = z10;
            }
            this.f17855d0 = null;
        } else {
            return z10;
        }
        return z11;
    }

    public void m0() {
        Drawable background;
        TextView textView;
        EditText editText = this.f17854d;
        if (editText == null || this.M != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (q0.a(background)) {
            background = background.mutate();
        }
        if (a0()) {
            background.setColorFilter(androidx.appcompat.widget.j.e(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.f17872m && (textView = this.f17876o) != null) {
            background.setColorFilter(androidx.appcompat.widget.j.e(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            androidx.core.graphics.drawable.a.c(background);
            this.f17854d.refreshDrawableState();
        }
    }

    public void n0() {
        EditText editText = this.f17854d;
        if (editText != null && this.D != null) {
            if ((this.G || editText.getBackground() == null) && this.M != 0) {
                g1.t0(this.f17854d, getEditTextBoxBackground());
                this.G = true;
            }
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f17885s0.H(configuration);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        EditText editText = this.f17854d;
        if (editText != null) {
            Rect rect = this.T;
            com.google.android.material.internal.d.a(this, editText, rect);
            f0(rect);
            if (this.A) {
                this.f17885s0.a0(this.f17854d.getTextSize());
                int gravity = this.f17854d.getGravity();
                this.f17885s0.S((gravity & (-113)) | 48);
                this.f17885s0.Z(gravity);
                this.f17885s0.O(q(rect));
                this.f17885s0.W(t(rect));
                this.f17885s0.J();
                if (A() && !this.f17883r0) {
                    T();
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        boolean o02 = o0();
        boolean l02 = l0();
        if (o02 || l02) {
            this.f17854d.post(new c());
        }
        s0();
        this.f17852c.w0();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.a());
        setError(iVar.f17903c);
        if (iVar.f17904d) {
            post(new b());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        boolean z10 = true;
        if (i10 != 1) {
            z10 = false;
        }
        if (z10 != this.K) {
            float a10 = this.J.r().a(this.V);
            float a11 = this.J.t().a(this.V);
            float a12 = this.J.j().a(this.V);
            float a13 = this.J.l().a(this.V);
            kb.d q10 = this.J.q();
            kb.d s10 = this.J.s();
            kb.k m10 = kb.k.a().z(s10).D(q10).r(this.J.k()).v(this.J.i()).A(a11).E(a10).s(a13).w(a12).m();
            this.K = z10;
            setShapeAppearanceModel(m10);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        i iVar = new i(super.onSaveInstanceState());
        if (a0()) {
            iVar.f17903c = getError();
        }
        iVar.f17904d = this.f17852c.D();
        return iVar;
    }

    public void q0(boolean z10) {
        r0(z10, false);
    }

    public void setBoxBackgroundColor(int i10) {
        if (this.S != i10) {
            this.S = i10;
            this.f17873m0 = i10;
            this.f17877o0 = i10;
            this.f17879p0 = i10;
            l();
        }
    }

    public void setBoxBackgroundColorResource(int i10) {
        setBoxBackgroundColor(androidx.core.content.b.getColor(getContext(), i10));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f17873m0 = defaultColor;
        this.S = defaultColor;
        this.f17875n0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f17877o0 = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        this.f17879p0 = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
        l();
    }

    public void setBoxBackgroundMode(int i10) {
        if (i10 == this.M) {
            return;
        }
        this.M = i10;
        if (this.f17854d != null) {
            S();
        }
    }

    public void setBoxCollapsedPaddingTop(int i10) {
        this.N = i10;
    }

    public void setBoxCornerFamily(int i10) {
        this.J = this.J.v().y(i10, this.J.r()).C(i10, this.J.t()).q(i10, this.J.j()).u(i10, this.J.l()).m();
        l();
    }

    public void setBoxStrokeColor(int i10) {
        if (this.f17869k0 != i10) {
            this.f17869k0 = i10;
            w0();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f17865i0 = colorStateList.getDefaultColor();
            this.f17881q0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f17867j0 = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
            this.f17869k0 = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        } else if (this.f17869k0 != colorStateList.getDefaultColor()) {
            this.f17869k0 = colorStateList.getDefaultColor();
        }
        w0();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f17871l0 != colorStateList) {
            this.f17871l0 = colorStateList;
            w0();
        }
    }

    public void setBoxStrokeWidth(int i10) {
        this.P = i10;
        w0();
    }

    public void setBoxStrokeWidthFocused(int i10) {
        this.Q = i10;
        w0();
    }

    public void setBoxStrokeWidthFocusedResource(int i10) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i10));
    }

    public void setBoxStrokeWidthResource(int i10) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i10));
    }

    public void setCounterEnabled(boolean z10) {
        if (this.f17868k != z10) {
            if (z10) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.f17876o = appCompatTextView;
                appCompatTextView.setId(R$id.textinput_counter);
                Typeface typeface = this.W;
                if (typeface != null) {
                    this.f17876o.setTypeface(typeface);
                }
                this.f17876o.setMaxLines(1);
                this.f17866j.e(this.f17876o, 2);
                androidx.core.view.a0.d((ViewGroup.MarginLayoutParams) this.f17876o.getLayoutParams(), getResources().getDimensionPixelOffset(R$dimen.mtrl_textinput_counter_margin_start));
                j0();
                g0();
            } else {
                this.f17866j.C(this.f17876o, 2);
                this.f17876o = null;
            }
            this.f17868k = z10;
        }
    }

    public void setCounterMaxLength(int i10) {
        if (this.f17870l != i10) {
            if (i10 > 0) {
                this.f17870l = i10;
            } else {
                this.f17870l = -1;
            }
            if (this.f17868k) {
                g0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i10) {
        if (this.f17878p != i10) {
            this.f17878p = i10;
            j0();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f17897z != colorStateList) {
            this.f17897z = colorStateList;
            j0();
        }
    }

    public void setCounterTextAppearance(int i10) {
        if (this.f17880q != i10) {
            this.f17880q = i10;
            j0();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f17896y != colorStateList) {
            this.f17896y = colorStateList;
            j0();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f17861g0 = colorStateList;
        this.f17863h0 = colorStateList;
        if (this.f17854d != null) {
            q0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        V(this, z10);
        super.setEnabled(z10);
    }

    public void setEndIconActivated(boolean z10) {
        this.f17852c.M(z10);
    }

    public void setEndIconCheckable(boolean z10) {
        this.f17852c.N(z10);
    }

    public void setEndIconContentDescription(int i10) {
        this.f17852c.O(i10);
    }

    public void setEndIconDrawable(int i10) {
        this.f17852c.Q(i10);
    }

    public void setEndIconMinSize(int i10) {
        this.f17852c.S(i10);
    }

    public void setEndIconMode(int i10) {
        this.f17852c.T(i10);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        this.f17852c.U(onClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f17852c.V(onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        this.f17852c.W(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        this.f17852c.X(colorStateList);
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        this.f17852c.Y(mode);
    }

    public void setEndIconVisible(boolean z10) {
        this.f17852c.Z(z10);
    }

    public void setError(CharSequence charSequence) {
        if (!this.f17866j.A()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            setErrorEnabled(true);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            this.f17866j.Q(charSequence);
        } else {
            this.f17866j.w();
        }
    }

    public void setErrorAccessibilityLiveRegion(int i10) {
        this.f17866j.E(i10);
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.f17866j.F(charSequence);
    }

    public void setErrorEnabled(boolean z10) {
        this.f17866j.G(z10);
    }

    public void setErrorIconDrawable(int i10) {
        this.f17852c.a0(i10);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        this.f17852c.c0(onClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f17852c.d0(onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.f17852c.e0(colorStateList);
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        this.f17852c.f0(mode);
    }

    public void setErrorTextAppearance(int i10) {
        this.f17866j.H(i10);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.f17866j.I(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z10) {
        if (this.f17887t0 != z10) {
            this.f17887t0 = z10;
            q0(false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (N()) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!N()) {
            setHelperTextEnabled(true);
        }
        this.f17866j.R(charSequence);
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.f17866j.L(colorStateList);
    }

    public void setHelperTextEnabled(boolean z10) {
        this.f17866j.K(z10);
    }

    public void setHelperTextTextAppearance(int i10) {
        this.f17866j.J(i10);
    }

    public void setHint(CharSequence charSequence) {
        if (this.A) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z10) {
        this.f17889u0 = z10;
    }

    public void setHintEnabled(boolean z10) {
        if (z10 != this.A) {
            this.A = z10;
            if (!z10) {
                this.C = false;
                if (!TextUtils.isEmpty(this.B) && TextUtils.isEmpty(this.f17854d.getHint())) {
                    this.f17854d.setHint(this.B);
                }
                setHintInternal(null);
            } else {
                CharSequence hint = this.f17854d.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.B)) {
                        setHint(hint);
                    }
                    this.f17854d.setHint((CharSequence) null);
                }
                this.C = true;
            }
            if (this.f17854d != null) {
                p0();
            }
        }
    }

    public void setHintTextAppearance(int i10) {
        this.f17885s0.P(i10);
        this.f17863h0 = this.f17885s0.p();
        if (this.f17854d != null) {
            q0(false);
            p0();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f17863h0 != colorStateList) {
            if (this.f17861g0 == null) {
                this.f17885s0.R(colorStateList);
            }
            this.f17863h0 = colorStateList;
            if (this.f17854d != null) {
                q0(false);
            }
        }
    }

    public void setLengthCounter(f fVar) {
        this.f17874n = fVar;
    }

    public void setMaxEms(int i10) {
        this.f17860g = i10;
        EditText editText = this.f17854d;
        if (editText != null && i10 != -1) {
            editText.setMaxEms(i10);
        }
    }

    public void setMaxWidth(int i10) {
        this.f17864i = i10;
        EditText editText = this.f17854d;
        if (editText != null && i10 != -1) {
            editText.setMaxWidth(i10);
        }
    }

    public void setMaxWidthResource(int i10) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    public void setMinEms(int i10) {
        this.f17858f = i10;
        EditText editText = this.f17854d;
        if (editText != null && i10 != -1) {
            editText.setMinEms(i10);
        }
    }

    public void setMinWidth(int i10) {
        this.f17862h = i10;
        EditText editText = this.f17854d;
        if (editText != null && i10 != -1) {
            editText.setMinWidth(i10);
        }
    }

    public void setMinWidthResource(int i10) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i10) {
        this.f17852c.h0(i10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i10) {
        this.f17852c.j0(i10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z10) {
        this.f17852c.l0(z10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.f17852c.m0(colorStateList);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f17852c.n0(mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f17886t == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.f17886t = appCompatTextView;
            appCompatTextView.setId(R$id.textinput_placeholder);
            g1.A0(this.f17886t, 2);
            z1.d z10 = z();
            this.f17892w = z10;
            z10.d0(67L);
            this.f17894x = z();
            setPlaceholderTextAppearance(this.f17890v);
            setPlaceholderTextColor(this.f17888u);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f17884s) {
                setPlaceholderTextEnabled(true);
            }
            this.f17882r = charSequence;
        }
        t0();
    }

    public void setPlaceholderTextAppearance(int i10) {
        this.f17890v = i10;
        TextView textView = this.f17886t;
        if (textView != null) {
            androidx.core.widget.n.o(textView, i10);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f17888u != colorStateList) {
            this.f17888u = colorStateList;
            TextView textView = this.f17886t;
            if (textView != null && colorStateList != null) {
                textView.setTextColor(colorStateList);
            }
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f17850b.m(charSequence);
    }

    public void setPrefixTextAppearance(int i10) {
        this.f17850b.n(i10);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f17850b.o(colorStateList);
    }

    public void setShapeAppearanceModel(kb.k kVar) {
        kb.g gVar = this.D;
        if (gVar != null && gVar.E() != kVar) {
            this.J = kVar;
            l();
        }
    }

    public void setStartIconCheckable(boolean z10) {
        this.f17850b.p(z10);
    }

    public void setStartIconContentDescription(int i10) {
        setStartIconContentDescription(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setStartIconDrawable(int i10) {
        setStartIconDrawable(i10 != 0 ? g.a.b(getContext(), i10) : null);
    }

    public void setStartIconMinSize(int i10) {
        this.f17850b.s(i10);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        this.f17850b.t(onClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f17850b.u(onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        this.f17850b.v(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        this.f17850b.w(colorStateList);
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        this.f17850b.x(mode);
    }

    public void setStartIconVisible(boolean z10) {
        this.f17850b.y(z10);
    }

    public void setSuffixText(CharSequence charSequence) {
        this.f17852c.o0(charSequence);
    }

    public void setSuffixTextAppearance(int i10) {
        this.f17852c.p0(i10);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.f17852c.q0(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(e eVar) {
        EditText editText = this.f17854d;
        if (editText != null) {
            g1.p0(editText, eVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.W) {
            this.W = typeface;
            this.f17885s0.i0(typeface);
            this.f17866j.N(typeface);
            TextView textView = this.f17876o;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    public void w0() {
        boolean z10;
        boolean z11;
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.D != null && this.M != 0) {
            boolean z12 = false;
            if (!isFocused() && ((editText2 = this.f17854d) == null || !editText2.hasFocus())) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!isHovered() && ((editText = this.f17854d) == null || !editText.isHovered())) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (a0() || (this.f17876o != null && this.f17872m)) {
                z12 = true;
            }
            if (!isEnabled()) {
                this.R = this.f17881q0;
            } else if (a0()) {
                if (this.f17871l0 != null) {
                    v0(z10, z11);
                } else {
                    this.R = getErrorCurrentTextColors();
                }
            } else if (this.f17872m && (textView = this.f17876o) != null) {
                if (this.f17871l0 != null) {
                    v0(z10, z11);
                } else {
                    this.R = textView.getCurrentTextColor();
                }
            } else if (z10) {
                this.R = this.f17869k0;
            } else if (z11) {
                this.R = this.f17867j0;
            } else {
                this.R = this.f17865i0;
            }
            if (Build.VERSION.SDK_INT >= 29) {
                k0(z12);
            }
            this.f17852c.H();
            W();
            if (this.M == 2) {
                int i10 = this.O;
                if (z10 && isEnabled()) {
                    this.O = this.Q;
                } else {
                    this.O = this.P;
                }
                if (this.O != i10) {
                    U();
                }
            }
            if (this.M == 1) {
                if (!isEnabled()) {
                    this.S = this.f17875n0;
                } else if (z11 && !z10) {
                    this.S = this.f17879p0;
                } else if (z10) {
                    this.S = this.f17877o0;
                } else {
                    this.S = this.f17873m0;
                }
            }
            l();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v66 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TextInputLayout(android.content.Context r21, android.util.AttributeSet r22, int r23) {
        /*
            Method dump skipped, instructions count: 884
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        this.f17852c.P(charSequence);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f17852c.R(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f17852c.b0(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f17852c.i0(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f17852c.k0(drawable);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        this.f17850b.q(charSequence);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f17850b.r(drawable);
    }

    public void setHint(int i10) {
        setHint(i10 != 0 ? getResources().getText(i10) : null);
    }

    /* loaded from: classes3.dex */
    public class a implements TextWatcher {
        a() {
            TextInputLayout.this = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.q0(!textInputLayout.f17895x0);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.f17868k) {
                textInputLayout2.h0(editable);
            }
            if (TextInputLayout.this.f17884s) {
                TextInputLayout.this.u0(editable);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}

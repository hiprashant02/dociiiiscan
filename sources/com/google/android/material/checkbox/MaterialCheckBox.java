package com.google.android.material.checkbox;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.p1;
import com.google.android.material.R$attr;
import com.google.android.material.R$id;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.u;
import com.microsoft.identity.common.java.WarningType;
import java.util.Iterator;
import java.util.LinkedHashSet;
/* loaded from: classes3.dex */
public class MaterialCheckBox extends AppCompatCheckBox {
    private static final int[] A;
    private static final int[][] B;
    private static final int C;

    /* renamed from: y  reason: collision with root package name */
    private static final int f17053y = R$style.Widget_MaterialComponents_CompoundButton_CheckBox;

    /* renamed from: z  reason: collision with root package name */
    private static final int[] f17054z = {R$attr.state_indeterminate};

    /* renamed from: e  reason: collision with root package name */
    private final LinkedHashSet<c> f17055e;

    /* renamed from: f  reason: collision with root package name */
    private final LinkedHashSet<b> f17056f;

    /* renamed from: g  reason: collision with root package name */
    private ColorStateList f17057g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f17058h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f17059i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f17060j;

    /* renamed from: k  reason: collision with root package name */
    private CharSequence f17061k;

    /* renamed from: l  reason: collision with root package name */
    private Drawable f17062l;

    /* renamed from: m  reason: collision with root package name */
    private Drawable f17063m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f17064n;

    /* renamed from: o  reason: collision with root package name */
    ColorStateList f17065o;

    /* renamed from: p  reason: collision with root package name */
    ColorStateList f17066p;

    /* renamed from: q  reason: collision with root package name */
    private PorterDuff.Mode f17067q;

    /* renamed from: r  reason: collision with root package name */
    private int f17068r;

    /* renamed from: s  reason: collision with root package name */
    private int[] f17069s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f17070t;

    /* renamed from: u  reason: collision with root package name */
    private CharSequence f17071u;

    /* renamed from: v  reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f17072v;

    /* renamed from: w  reason: collision with root package name */
    private final androidx.vectordrawable.graphics.drawable.c f17073w;

    /* renamed from: x  reason: collision with root package name */
    private final androidx.vectordrawable.graphics.drawable.b f17074x;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class a extends androidx.vectordrawable.graphics.drawable.b {
        a() {
        }

        @Override // androidx.vectordrawable.graphics.drawable.b
        public void b(Drawable drawable) {
            super.b(drawable);
            ColorStateList colorStateList = MaterialCheckBox.this.f17065o;
            if (colorStateList != null) {
                androidx.core.graphics.drawable.a.o(drawable, colorStateList);
            }
        }

        @Override // androidx.vectordrawable.graphics.drawable.b
        public void c(Drawable drawable) {
            super.c(drawable);
            MaterialCheckBox materialCheckBox = MaterialCheckBox.this;
            ColorStateList colorStateList = materialCheckBox.f17065o;
            if (colorStateList != null) {
                androidx.core.graphics.drawable.a.n(drawable, colorStateList.getColorForState(materialCheckBox.f17069s, MaterialCheckBox.this.f17065o.getDefaultColor()));
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void a(MaterialCheckBox materialCheckBox, int i10);
    }

    /* loaded from: classes3.dex */
    public interface c {
        void a(MaterialCheckBox materialCheckBox, boolean z10);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public static class d extends View.BaseSavedState {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        int f17076a;

        /* loaded from: classes3.dex */
        class a implements Parcelable.Creator<d> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public d[] newArray(int i10) {
                return new d[i10];
            }
        }

        /* synthetic */ d(Parcel parcel, a aVar) {
            this(parcel);
        }

        private String a() {
            int i10 = this.f17076a;
            if (i10 != 1) {
                if (i10 != 2) {
                    return WarningType.unchecked_warning;
                }
                return "indeterminate";
            }
            return "checked";
        }

        public String toString() {
            return "MaterialCheckBox.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " CheckedState=" + a() + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Integer.valueOf(this.f17076a));
        }

        d(Parcelable parcelable) {
            super(parcelable);
        }

        private d(Parcel parcel) {
            super(parcel);
            this.f17076a = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
        }
    }

    static {
        int i10 = R$attr.state_error;
        A = new int[]{i10};
        B = new int[][]{new int[]{16842910, i10}, new int[]{16842910, 16842912}, new int[]{16842910, -16842912}, new int[]{-16842910, 16842912}, new int[]{-16842910, -16842912}};
        C = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    }

    public MaterialCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.checkboxStyle);
    }

    private boolean c(p1 p1Var) {
        int n10 = p1Var.n(R$styleable.MaterialCheckBox_android_button, 0);
        int n11 = p1Var.n(R$styleable.MaterialCheckBox_buttonCompat, 0);
        if (n10 != C || n11 != 0) {
            return false;
        }
        return true;
    }

    private void e() {
        this.f17062l = cb.b.b(this.f17062l, this.f17065o, androidx.core.widget.c.c(this));
        this.f17063m = cb.b.b(this.f17063m, this.f17066p, this.f17067q);
        g();
        h();
        super.setButtonDrawable(cb.b.a(this.f17062l, this.f17063m));
        refreshDrawableState();
    }

    private void f() {
        if (Build.VERSION.SDK_INT >= 30 && this.f17071u == null) {
            super.setStateDescription(getButtonStateDescription());
        }
    }

    private void g() {
        androidx.vectordrawable.graphics.drawable.c cVar;
        if (!this.f17064n) {
            return;
        }
        androidx.vectordrawable.graphics.drawable.c cVar2 = this.f17073w;
        if (cVar2 != null) {
            cVar2.g(this.f17074x);
            this.f17073w.c(this.f17074x);
        }
        Drawable drawable = this.f17062l;
        if ((drawable instanceof AnimatedStateListDrawable) && (cVar = this.f17073w) != null) {
            int i10 = R$id.checked;
            int i11 = R$id.unchecked;
            ((AnimatedStateListDrawable) drawable).addTransition(i10, i11, cVar, false);
            ((AnimatedStateListDrawable) this.f17062l).addTransition(R$id.indeterminate, i11, this.f17073w, false);
        }
    }

    private String getButtonStateDescription() {
        int i10 = this.f17068r;
        if (i10 == 1) {
            return getResources().getString(R$string.mtrl_checkbox_state_description_checked);
        }
        if (i10 == 0) {
            return getResources().getString(R$string.mtrl_checkbox_state_description_unchecked);
        }
        return getResources().getString(R$string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f17057g == null) {
            int[][] iArr = B;
            int[] iArr2 = new int[iArr.length];
            int d10 = ab.a.d(this, R$attr.colorControlActivated);
            int d11 = ab.a.d(this, R$attr.colorError);
            int d12 = ab.a.d(this, R$attr.colorSurface);
            int d13 = ab.a.d(this, R$attr.colorOnSurface);
            iArr2[0] = ab.a.i(d12, d11, 1.0f);
            iArr2[1] = ab.a.i(d12, d10, 1.0f);
            iArr2[2] = ab.a.i(d12, d13, 0.54f);
            iArr2[3] = ab.a.i(d12, d13, 0.38f);
            iArr2[4] = ab.a.i(d12, d13, 0.38f);
            this.f17057g = new ColorStateList(iArr, iArr2);
        }
        return this.f17057g;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f17065o;
        if (colorStateList != null) {
            return colorStateList;
        }
        if (super.getButtonTintList() != null) {
            return super.getButtonTintList();
        }
        return getSupportButtonTintList();
    }

    private void h() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable = this.f17062l;
        if (drawable != null && (colorStateList2 = this.f17065o) != null) {
            androidx.core.graphics.drawable.a.o(drawable, colorStateList2);
        }
        Drawable drawable2 = this.f17063m;
        if (drawable2 != null && (colorStateList = this.f17066p) != null) {
            androidx.core.graphics.drawable.a.o(drawable2, colorStateList);
        }
    }

    public boolean d() {
        return this.f17060j;
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.f17062l;
    }

    public Drawable getButtonIconDrawable() {
        return this.f17063m;
    }

    public ColorStateList getButtonIconTintList() {
        return this.f17066p;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f17067q;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.f17065o;
    }

    public int getCheckedState() {
        return this.f17068r;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.f17061k;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public boolean isChecked() {
        if (this.f17068r == 1) {
            return true;
        }
        return false;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f17058h && this.f17065o == null && this.f17066p == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(onCreateDrawableState, f17054z);
        }
        if (d()) {
            View.mergeDrawableStates(onCreateDrawableState, A);
        }
        this.f17069s = cb.b.d(onCreateDrawableState);
        i();
        return onCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        Drawable a10;
        int i10;
        if (this.f17059i && TextUtils.isEmpty(getText()) && (a10 = androidx.core.widget.c.a(this)) != null) {
            if (u.e(this)) {
                i10 = -1;
            } else {
                i10 = 1;
            }
            int width = ((getWidth() - a10.getIntrinsicWidth()) / 2) * i10;
            int save = canvas.save();
            canvas.translate(width, 0.0f);
            super.onDraw(canvas);
            canvas.restoreToCount(save);
            if (getBackground() != null) {
                Rect bounds = a10.getBounds();
                androidx.core.graphics.drawable.a.l(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
                return;
            }
            return;
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && d()) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.f17061k));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        d dVar = (d) parcelable;
        super.onRestoreInstanceState(dVar.getSuperState());
        setCheckedState(dVar.f17076a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        d dVar = new d(super.onSaveInstanceState());
        dVar.f17076a = getCheckedState();
        return dVar;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(int i10) {
        setButtonDrawable(g.a.b(getContext(), i10));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.f17063m = drawable;
        e();
    }

    public void setButtonIconDrawableResource(int i10) {
        setButtonIconDrawable(g.a.b(getContext(), i10));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.f17066p == colorStateList) {
            return;
        }
        this.f17066p = colorStateList;
        e();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.f17067q == mode) {
            return;
        }
        this.f17067q = mode;
        e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.f17065o == colorStateList) {
            return;
        }
        this.f17065o = colorStateList;
        e();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        e();
    }

    public void setCenterIfNoTextEnabled(boolean z10) {
        this.f17059i = z10;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        setCheckedState(z10 ? 1 : 0);
    }

    public void setCheckedState(int i10) {
        boolean z10;
        AutofillManager a10;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f17068r != i10) {
            this.f17068r = i10;
            if (i10 == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            super.setChecked(z10);
            refreshDrawableState();
            f();
            if (this.f17070t) {
                return;
            }
            this.f17070t = true;
            LinkedHashSet<b> linkedHashSet = this.f17056f;
            if (linkedHashSet != null) {
                Iterator<b> it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    it2.next().a(this, this.f17068r);
                }
            }
            if (this.f17068r != 2 && (onCheckedChangeListener = this.f17072v) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            if (Build.VERSION.SDK_INT >= 26 && (a10 = wa.a.a(getContext().getSystemService(AutofillManager.class))) != null) {
                a10.notifyValueChanged(this);
            }
            this.f17070t = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        i();
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.f17061k = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i10) {
        CharSequence charSequence;
        if (i10 != 0) {
            charSequence = getResources().getText(i10);
        } else {
            charSequence = null;
        }
        setErrorAccessibilityLabel(charSequence);
    }

    public void setErrorShown(boolean z10) {
        if (this.f17060j == z10) {
            return;
        }
        this.f17060j = z10;
        refreshDrawableState();
        Iterator<c> it2 = this.f17055e.iterator();
        while (it2.hasNext()) {
            it2.next().a(this, this.f17060j);
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f17072v = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.f17071u = charSequence;
        if (charSequence == null) {
            f();
        } else {
            super.setStateDescription(charSequence);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f17058h = z10;
        if (z10) {
            androidx.core.widget.c.d(this, getMaterialThemeColorsTintList());
        } else {
            androidx.core.widget.c.d(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MaterialCheckBox(android.content.Context r9, android.util.AttributeSet r10, int r11) {
        /*
            r8 = this;
            int r4 = com.google.android.material.checkbox.MaterialCheckBox.f17053y
            android.content.Context r9 = nb.a.c(r9, r10, r11, r4)
            r8.<init>(r9, r10, r11)
            java.util.LinkedHashSet r9 = new java.util.LinkedHashSet
            r9.<init>()
            r8.f17055e = r9
            java.util.LinkedHashSet r9 = new java.util.LinkedHashSet
            r9.<init>()
            r8.f17056f = r9
            android.content.Context r9 = r8.getContext()
            int r0 = com.google.android.material.R$drawable.mtrl_checkbox_button_checked_unchecked
            androidx.vectordrawable.graphics.drawable.c r9 = androidx.vectordrawable.graphics.drawable.c.a(r9, r0)
            r8.f17073w = r9
            com.google.android.material.checkbox.MaterialCheckBox$a r9 = new com.google.android.material.checkbox.MaterialCheckBox$a
            r9.<init>()
            r8.f17074x = r9
            android.content.Context r9 = r8.getContext()
            android.graphics.drawable.Drawable r0 = androidx.core.widget.c.a(r8)
            r8.f17062l = r0
            android.content.res.ColorStateList r0 = r8.getSuperButtonTintList()
            r8.f17065o = r0
            r6 = 0
            r8.setSupportButtonTintList(r6)
            int[] r2 = com.google.android.material.R$styleable.MaterialCheckBox
            r7 = 0
            int[] r5 = new int[r7]
            r0 = r9
            r1 = r10
            r3 = r11
            androidx.appcompat.widget.p1 r10 = com.google.android.material.internal.s.j(r0, r1, r2, r3, r4, r5)
            int r11 = com.google.android.material.R$styleable.MaterialCheckBox_buttonIcon
            android.graphics.drawable.Drawable r11 = r10.g(r11)
            r8.f17063m = r11
            android.graphics.drawable.Drawable r11 = r8.f17062l
            r0 = 1
            if (r11 == 0) goto L7c
            boolean r11 = com.google.android.material.internal.s.g(r9)
            if (r11 == 0) goto L7c
            boolean r11 = r8.c(r10)
            if (r11 == 0) goto L7c
            super.setButtonDrawable(r6)
            int r11 = com.google.android.material.R$drawable.mtrl_checkbox_button
            android.graphics.drawable.Drawable r11 = g.a.b(r9, r11)
            r8.f17062l = r11
            r8.f17064n = r0
            android.graphics.drawable.Drawable r11 = r8.f17063m
            if (r11 != 0) goto L7c
            int r11 = com.google.android.material.R$drawable.mtrl_checkbox_button_icon
            android.graphics.drawable.Drawable r11 = g.a.b(r9, r11)
            r8.f17063m = r11
        L7c:
            int r11 = com.google.android.material.R$styleable.MaterialCheckBox_buttonIconTint
            android.content.res.ColorStateList r9 = hb.c.b(r9, r10, r11)
            r8.f17066p = r9
            int r9 = com.google.android.material.R$styleable.MaterialCheckBox_buttonIconTintMode
            r11 = -1
            int r9 = r10.k(r9, r11)
            android.graphics.PorterDuff$Mode r11 = android.graphics.PorterDuff.Mode.SRC_IN
            android.graphics.PorterDuff$Mode r9 = com.google.android.material.internal.u.f(r9, r11)
            r8.f17067q = r9
            int r9 = com.google.android.material.R$styleable.MaterialCheckBox_useMaterialThemeColors
            boolean r9 = r10.a(r9, r7)
            r8.f17058h = r9
            int r9 = com.google.android.material.R$styleable.MaterialCheckBox_centerIfNoTextEnabled
            boolean r9 = r10.a(r9, r0)
            r8.f17059i = r9
            int r9 = com.google.android.material.R$styleable.MaterialCheckBox_errorShown
            boolean r9 = r10.a(r9, r7)
            r8.f17060j = r9
            int r9 = com.google.android.material.R$styleable.MaterialCheckBox_errorAccessibilityLabel
            java.lang.CharSequence r9 = r10.p(r9)
            r8.f17061k = r9
            int r9 = com.google.android.material.R$styleable.MaterialCheckBox_checkedState
            boolean r11 = r10.s(r9)
            if (r11 == 0) goto Lc2
            int r9 = r10.k(r9, r7)
            r8.setCheckedState(r9)
        Lc2:
            r10.w()
            r8.e()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.checkbox.MaterialCheckBox.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.f17062l = drawable;
        this.f17064n = false;
        e();
    }

    private void i() {
    }
}

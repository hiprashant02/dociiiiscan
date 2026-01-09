package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.R$attr;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.v1;
import androidx.core.view.g1;
import com.google.android.material.R$dimen;
import com.google.android.material.R$drawable;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
/* loaded from: classes3.dex */
public class NavigationMenuItemView extends i implements n.a {

    /* renamed from: q  reason: collision with root package name */
    private static final int[] f17416q = {16842912};

    /* renamed from: g  reason: collision with root package name */
    private int f17417g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f17418h;

    /* renamed from: i  reason: collision with root package name */
    boolean f17419i;

    /* renamed from: j  reason: collision with root package name */
    private final CheckedTextView f17420j;

    /* renamed from: k  reason: collision with root package name */
    private FrameLayout f17421k;

    /* renamed from: l  reason: collision with root package name */
    private androidx.appcompat.view.menu.i f17422l;

    /* renamed from: m  reason: collision with root package name */
    private ColorStateList f17423m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f17424n;

    /* renamed from: o  reason: collision with root package name */
    private Drawable f17425o;

    /* renamed from: p  reason: collision with root package name */
    private final androidx.core.view.a f17426p;

    /* loaded from: classes3.dex */
    class a extends androidx.core.view.a {
        a() {
        }

        @Override // androidx.core.view.a
        public void g(View view, androidx.core.view.accessibility.y yVar) {
            super.g(view, yVar);
            yVar.Z(NavigationMenuItemView.this.f17419i);
        }
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void e() {
        if (g()) {
            this.f17420j.setVisibility(8);
            FrameLayout frameLayout = this.f17421k;
            if (frameLayout != null) {
                LinearLayoutCompat.a aVar = (LinearLayoutCompat.a) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) aVar).width = -1;
                this.f17421k.setLayoutParams(aVar);
                return;
            }
            return;
        }
        this.f17420j.setVisibility(0);
        FrameLayout frameLayout2 = this.f17421k;
        if (frameLayout2 != null) {
            LinearLayoutCompat.a aVar2 = (LinearLayoutCompat.a) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) aVar2).width = -2;
            this.f17421k.setLayoutParams(aVar2);
        }
    }

    private StateListDrawable f() {
        TypedValue typedValue = new TypedValue();
        if (getContext().getTheme().resolveAttribute(R$attr.colorControlHighlight, typedValue, true)) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(f17416q, new ColorDrawable(typedValue.data));
            stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            return stateListDrawable;
        }
        return null;
    }

    private boolean g() {
        if (this.f17422l.getTitle() == null && this.f17422l.getIcon() == null && this.f17422l.getActionView() != null) {
            return true;
        }
        return false;
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f17421k == null) {
                this.f17421k = (FrameLayout) ((ViewStub) findViewById(R$id.design_menu_item_action_area_stub)).inflate();
            }
            this.f17421k.removeAllViews();
            this.f17421k.addView(view);
        }
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void c(androidx.appcompat.view.menu.i iVar, int i10) {
        int i11;
        this.f17422l = iVar;
        if (iVar.getItemId() > 0) {
            setId(iVar.getItemId());
        }
        if (iVar.isVisible()) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        setVisibility(i11);
        if (getBackground() == null) {
            g1.t0(this, f());
        }
        setCheckable(iVar.isCheckable());
        setChecked(iVar.isChecked());
        setEnabled(iVar.isEnabled());
        setTitle(iVar.getTitle());
        setIcon(iVar.getIcon());
        setActionView(iVar.getActionView());
        setContentDescription(iVar.getContentDescription());
        v1.a(this, iVar.getTooltipText());
        e();
    }

    @Override // androidx.appcompat.view.menu.n.a
    public boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public androidx.appcompat.view.menu.i getItemData() {
        return this.f17422l;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i10) {
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        androidx.appcompat.view.menu.i iVar = this.f17422l;
        if (iVar != null && iVar.isCheckable() && this.f17422l.isChecked()) {
            View.mergeDrawableStates(onCreateDrawableState, f17416q);
        }
        return onCreateDrawableState;
    }

    public void setCheckable(boolean z10) {
        refreshDrawableState();
        if (this.f17419i != z10) {
            this.f17419i = z10;
            this.f17426p.l(this.f17420j, 2048);
        }
    }

    public void setChecked(boolean z10) {
        refreshDrawableState();
        this.f17420j.setChecked(z10);
        CheckedTextView checkedTextView = this.f17420j;
        checkedTextView.setTypeface(checkedTextView.getTypeface(), z10 ? 1 : 0);
    }

    public void setHorizontalPadding(int i10) {
        setPadding(i10, getPaddingTop(), i10, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.f17424n) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = androidx.core.graphics.drawable.a.r(drawable).mutate();
                androidx.core.graphics.drawable.a.o(drawable, this.f17423m);
            }
            int i10 = this.f17417g;
            drawable.setBounds(0, 0, i10, i10);
        } else if (this.f17418h) {
            if (this.f17425o == null) {
                Drawable f10 = androidx.core.content.res.h.f(getResources(), R$drawable.navigation_empty_icon, getContext().getTheme());
                this.f17425o = f10;
                if (f10 != null) {
                    int i11 = this.f17417g;
                    f10.setBounds(0, 0, i11, i11);
                }
            }
            drawable = this.f17425o;
        }
        androidx.core.widget.n.j(this.f17420j, drawable, null, null, null);
    }

    public void setIconPadding(int i10) {
        this.f17420j.setCompoundDrawablePadding(i10);
    }

    public void setIconSize(int i10) {
        this.f17417g = i10;
    }

    void setIconTintList(ColorStateList colorStateList) {
        boolean z10;
        this.f17423m = colorStateList;
        if (colorStateList != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f17424n = z10;
        androidx.appcompat.view.menu.i iVar = this.f17422l;
        if (iVar != null) {
            setIcon(iVar.getIcon());
        }
    }

    public void setMaxLines(int i10) {
        this.f17420j.setMaxLines(i10);
    }

    public void setNeedsEmptyIcon(boolean z10) {
        this.f17418h = z10;
    }

    public void setTextAppearance(int i10) {
        androidx.core.widget.n.o(this.f17420j, i10);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f17420j.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f17420j.setText(charSequence);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        a aVar = new a();
        this.f17426p = aVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(R$layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(R$dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(R$id.design_menu_item_text);
        this.f17420j = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        g1.p0(checkedTextView, aVar);
    }
}

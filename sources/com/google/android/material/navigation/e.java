package com.google.android.material.navigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.p1;
import androidx.core.view.g1;
import com.google.android.material.R$dimen;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.s;
import kb.g;
import kb.h;
import kb.k;
/* compiled from: NavigationBarView.java */
/* loaded from: classes3.dex */
public abstract class e extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private final com.google.android.material.navigation.b f17604a;

    /* renamed from: b  reason: collision with root package name */
    private final com.google.android.material.navigation.c f17605b;

    /* renamed from: c  reason: collision with root package name */
    private final com.google.android.material.navigation.d f17606c;

    /* renamed from: d  reason: collision with root package name */
    private MenuInflater f17607d;

    /* compiled from: NavigationBarView.java */
    /* loaded from: classes3.dex */
    public interface b {
    }

    /* compiled from: NavigationBarView.java */
    /* loaded from: classes3.dex */
    public interface c {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: NavigationBarView.java */
    /* loaded from: classes3.dex */
    public static class d extends a1.a {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* renamed from: c  reason: collision with root package name */
        Bundle f17609c;

        /* compiled from: NavigationBarView.java */
        /* loaded from: classes3.dex */
        class a implements Parcelable.ClassLoaderCreator<d> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public d createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new d(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public d[] newArray(int i10) {
                return new d[i10];
            }
        }

        public d(Parcelable parcelable) {
            super(parcelable);
        }

        private void e(Parcel parcel, ClassLoader classLoader) {
            this.f17609c = parcel.readBundle(classLoader);
        }

        @Override // a1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeBundle(this.f17609c);
        }

        public d(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            e(parcel, classLoader == null ? getClass().getClassLoader() : classLoader);
        }
    }

    public e(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(nb.a.c(context, attributeSet, i10, i11), attributeSet, i10);
        com.google.android.material.navigation.d dVar = new com.google.android.material.navigation.d();
        this.f17606c = dVar;
        Context context2 = getContext();
        int[] iArr = R$styleable.NavigationBarView;
        int i12 = R$styleable.NavigationBarView_itemTextAppearanceInactive;
        int i13 = R$styleable.NavigationBarView_itemTextAppearanceActive;
        p1 j10 = s.j(context2, attributeSet, iArr, i10, i11, i12, i13);
        com.google.android.material.navigation.b bVar = new com.google.android.material.navigation.b(context2, getClass(), getMaxItemCount());
        this.f17604a = bVar;
        com.google.android.material.navigation.c d10 = d(context2);
        this.f17605b = d10;
        dVar.b(d10);
        dVar.a(1);
        d10.setPresenter(dVar);
        bVar.b(dVar);
        dVar.l(getContext(), bVar);
        int i14 = R$styleable.NavigationBarView_itemIconTint;
        if (j10.s(i14)) {
            d10.setIconTintList(j10.c(i14));
        } else {
            d10.setIconTintList(d10.e(16842808));
        }
        setItemIconSize(j10.f(R$styleable.NavigationBarView_itemIconSize, getResources().getDimensionPixelSize(R$dimen.mtrl_navigation_bar_item_default_icon_size)));
        if (j10.s(i12)) {
            setItemTextAppearanceInactive(j10.n(i12, 0));
        }
        if (j10.s(i13)) {
            setItemTextAppearanceActive(j10.n(i13, 0));
        }
        int i15 = R$styleable.NavigationBarView_itemTextColor;
        if (j10.s(i15)) {
            setItemTextColor(j10.c(i15));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            g1.t0(this, c(context2));
        }
        int i16 = R$styleable.NavigationBarView_itemPaddingTop;
        if (j10.s(i16)) {
            setItemPaddingTop(j10.f(i16, 0));
        }
        int i17 = R$styleable.NavigationBarView_itemPaddingBottom;
        if (j10.s(i17)) {
            setItemPaddingBottom(j10.f(i17, 0));
        }
        int i18 = R$styleable.NavigationBarView_elevation;
        if (j10.s(i18)) {
            setElevation(j10.f(i18, 0));
        }
        androidx.core.graphics.drawable.a.o(getBackground().mutate(), hb.c.b(context2, j10, R$styleable.NavigationBarView_backgroundTint));
        setLabelVisibilityMode(j10.l(R$styleable.NavigationBarView_labelVisibilityMode, -1));
        int n10 = j10.n(R$styleable.NavigationBarView_itemBackground, 0);
        if (n10 != 0) {
            d10.setItemBackgroundRes(n10);
        } else {
            setItemRippleColor(hb.c.b(context2, j10, R$styleable.NavigationBarView_itemRippleColor));
        }
        int n11 = j10.n(R$styleable.NavigationBarView_itemActiveIndicatorStyle, 0);
        if (n11 != 0) {
            setItemActiveIndicatorEnabled(true);
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(n11, R$styleable.NavigationBarActiveIndicator);
            setItemActiveIndicatorWidth(obtainStyledAttributes.getDimensionPixelSize(R$styleable.NavigationBarActiveIndicator_android_width, 0));
            setItemActiveIndicatorHeight(obtainStyledAttributes.getDimensionPixelSize(R$styleable.NavigationBarActiveIndicator_android_height, 0));
            setItemActiveIndicatorMarginHorizontal(obtainStyledAttributes.getDimensionPixelOffset(R$styleable.NavigationBarActiveIndicator_marginHorizontal, 0));
            setItemActiveIndicatorColor(hb.c.a(context2, obtainStyledAttributes, R$styleable.NavigationBarActiveIndicator_android_color));
            setItemActiveIndicatorShapeAppearance(k.b(context2, obtainStyledAttributes.getResourceId(R$styleable.NavigationBarActiveIndicator_shapeAppearance, 0), 0).m());
            obtainStyledAttributes.recycle();
        }
        int i19 = R$styleable.NavigationBarView_menu;
        if (j10.s(i19)) {
            e(j10.n(i19, 0));
        }
        j10.w();
        addView(d10);
        bVar.V(new a());
    }

    static /* synthetic */ b a(e eVar) {
        eVar.getClass();
        return null;
    }

    static /* synthetic */ c b(e eVar) {
        eVar.getClass();
        return null;
    }

    private g c(Context context) {
        g gVar = new g();
        Drawable background = getBackground();
        if (background instanceof ColorDrawable) {
            gVar.b0(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
        }
        gVar.Q(context);
        return gVar;
    }

    private MenuInflater getMenuInflater() {
        if (this.f17607d == null) {
            this.f17607d = new androidx.appcompat.view.g(getContext());
        }
        return this.f17607d;
    }

    protected abstract com.google.android.material.navigation.c d(Context context);

    public void e(int i10) {
        this.f17606c.m(true);
        getMenuInflater().inflate(i10, this.f17604a);
        this.f17606c.m(false);
        this.f17606c.i(true);
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.f17605b.getItemActiveIndicatorColor();
    }

    public int getItemActiveIndicatorHeight() {
        return this.f17605b.getItemActiveIndicatorHeight();
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f17605b.getItemActiveIndicatorMarginHorizontal();
    }

    public k getItemActiveIndicatorShapeAppearance() {
        return this.f17605b.getItemActiveIndicatorShapeAppearance();
    }

    public int getItemActiveIndicatorWidth() {
        return this.f17605b.getItemActiveIndicatorWidth();
    }

    public Drawable getItemBackground() {
        return this.f17605b.getItemBackground();
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.f17605b.getItemBackgroundRes();
    }

    public int getItemIconSize() {
        return this.f17605b.getItemIconSize();
    }

    public ColorStateList getItemIconTintList() {
        return this.f17605b.getIconTintList();
    }

    public int getItemPaddingBottom() {
        return this.f17605b.getItemPaddingBottom();
    }

    public int getItemPaddingTop() {
        return this.f17605b.getItemPaddingTop();
    }

    public ColorStateList getItemRippleColor() {
        return this.f17605b.getItemRippleColor();
    }

    public int getItemTextAppearanceActive() {
        return this.f17605b.getItemTextAppearanceActive();
    }

    public int getItemTextAppearanceInactive() {
        return this.f17605b.getItemTextAppearanceInactive();
    }

    public ColorStateList getItemTextColor() {
        return this.f17605b.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f17605b.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    public Menu getMenu() {
        return this.f17604a;
    }

    public n getMenuView() {
        return this.f17605b;
    }

    public com.google.android.material.navigation.d getPresenter() {
        return this.f17606c;
    }

    public int getSelectedItemId() {
        return this.f17605b.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        h.e(this);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        d dVar = (d) parcelable;
        super.onRestoreInstanceState(dVar.a());
        this.f17604a.S(dVar.f17609c);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        d dVar = new d(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        dVar.f17609c = bundle;
        this.f17604a.U(bundle);
        return dVar;
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        h.d(this, f10);
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.f17605b.setItemActiveIndicatorColor(colorStateList);
    }

    public void setItemActiveIndicatorEnabled(boolean z10) {
        this.f17605b.setItemActiveIndicatorEnabled(z10);
    }

    public void setItemActiveIndicatorHeight(int i10) {
        this.f17605b.setItemActiveIndicatorHeight(i10);
    }

    public void setItemActiveIndicatorMarginHorizontal(int i10) {
        this.f17605b.setItemActiveIndicatorMarginHorizontal(i10);
    }

    public void setItemActiveIndicatorShapeAppearance(k kVar) {
        this.f17605b.setItemActiveIndicatorShapeAppearance(kVar);
    }

    public void setItemActiveIndicatorWidth(int i10) {
        this.f17605b.setItemActiveIndicatorWidth(i10);
    }

    public void setItemBackground(Drawable drawable) {
        this.f17605b.setItemBackground(drawable);
    }

    public void setItemBackgroundResource(int i10) {
        this.f17605b.setItemBackgroundRes(i10);
    }

    public void setItemIconSize(int i10) {
        this.f17605b.setItemIconSize(i10);
    }

    public void setItemIconSizeRes(int i10) {
        setItemIconSize(getResources().getDimensionPixelSize(i10));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f17605b.setIconTintList(colorStateList);
    }

    public void setItemPaddingBottom(int i10) {
        this.f17605b.setItemPaddingBottom(i10);
    }

    public void setItemPaddingTop(int i10) {
        this.f17605b.setItemPaddingTop(i10);
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f17605b.setItemRippleColor(colorStateList);
    }

    public void setItemTextAppearanceActive(int i10) {
        this.f17605b.setItemTextAppearanceActive(i10);
    }

    public void setItemTextAppearanceInactive(int i10) {
        this.f17605b.setItemTextAppearanceInactive(i10);
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f17605b.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i10) {
        if (this.f17605b.getLabelVisibilityMode() != i10) {
            this.f17605b.setLabelVisibilityMode(i10);
            this.f17606c.i(false);
        }
    }

    public void setSelectedItemId(int i10) {
        MenuItem findItem = this.f17604a.findItem(i10);
        if (findItem != null && !this.f17604a.O(findItem, this.f17606c, 0)) {
            findItem.setChecked(true);
        }
    }

    /* compiled from: NavigationBarView.java */
    /* loaded from: classes3.dex */
    class a implements g.a {
        a() {
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            e.a(e.this);
            e.b(e.this);
            return false;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void b(androidx.appcompat.view.menu.g gVar) {
        }
    }

    public void setOnItemReselectedListener(b bVar) {
    }

    public void setOnItemSelectedListener(c cVar) {
    }
}

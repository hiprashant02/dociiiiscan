package com.google.android.material.navigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.n;
import androidx.core.util.f;
import androidx.core.util.h;
import androidx.core.view.accessibility.y;
import androidx.core.view.g1;
import com.google.android.material.R$attr;
import com.google.android.material.R$integer;
import java.util.HashSet;
import kb.k;
import z1.o;
import z1.q;
/* compiled from: NavigationBarMenuView.java */
/* loaded from: classes3.dex */
public abstract class c extends ViewGroup implements n {
    private static final int[] D = {16842912};
    private static final int[] E = {-16842910};
    private ColorStateList A;
    private d B;
    private g C;

    /* renamed from: a  reason: collision with root package name */
    private final q f17571a;

    /* renamed from: b  reason: collision with root package name */
    private final View.OnClickListener f17572b;

    /* renamed from: c  reason: collision with root package name */
    private final f<com.google.android.material.navigation.a> f17573c;

    /* renamed from: d  reason: collision with root package name */
    private final SparseArray<View.OnTouchListener> f17574d;

    /* renamed from: e  reason: collision with root package name */
    private int f17575e;

    /* renamed from: f  reason: collision with root package name */
    private com.google.android.material.navigation.a[] f17576f;

    /* renamed from: g  reason: collision with root package name */
    private int f17577g;

    /* renamed from: h  reason: collision with root package name */
    private int f17578h;

    /* renamed from: i  reason: collision with root package name */
    private ColorStateList f17579i;

    /* renamed from: j  reason: collision with root package name */
    private int f17580j;

    /* renamed from: k  reason: collision with root package name */
    private ColorStateList f17581k;

    /* renamed from: l  reason: collision with root package name */
    private final ColorStateList f17582l;

    /* renamed from: m  reason: collision with root package name */
    private int f17583m;

    /* renamed from: n  reason: collision with root package name */
    private int f17584n;

    /* renamed from: o  reason: collision with root package name */
    private Drawable f17585o;

    /* renamed from: p  reason: collision with root package name */
    private ColorStateList f17586p;

    /* renamed from: q  reason: collision with root package name */
    private int f17587q;

    /* renamed from: r  reason: collision with root package name */
    private final SparseArray<ua.a> f17588r;

    /* renamed from: s  reason: collision with root package name */
    private int f17589s;

    /* renamed from: t  reason: collision with root package name */
    private int f17590t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f17591u;

    /* renamed from: v  reason: collision with root package name */
    private int f17592v;

    /* renamed from: w  reason: collision with root package name */
    private int f17593w;

    /* renamed from: x  reason: collision with root package name */
    private int f17594x;

    /* renamed from: y  reason: collision with root package name */
    private k f17595y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f17596z;

    /* compiled from: NavigationBarMenuView.java */
    /* loaded from: classes3.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            i itemData = ((com.google.android.material.navigation.a) view).getItemData();
            if (!c.this.C.O(itemData, c.this.B, 0)) {
                itemData.setChecked(true);
            }
        }
    }

    public c(Context context) {
        super(context);
        this.f17573c = new h(5);
        this.f17574d = new SparseArray<>(5);
        this.f17577g = 0;
        this.f17578h = 0;
        this.f17588r = new SparseArray<>(5);
        this.f17589s = -1;
        this.f17590t = -1;
        this.f17596z = false;
        this.f17582l = e(16842808);
        if (isInEditMode()) {
            this.f17571a = null;
        } else {
            z1.b bVar = new z1.b();
            this.f17571a = bVar;
            bVar.q0(0);
            bVar.Y(gb.a.f(getContext(), R$attr.motionDurationMedium4, getResources().getInteger(R$integer.material_motion_duration_long_1)));
            bVar.a0(gb.a.g(getContext(), R$attr.motionEasingStandard, ta.a.f52952b));
            bVar.i0(new com.google.android.material.internal.q());
        }
        this.f17572b = new a();
        g1.A0(this, 1);
    }

    private Drawable f() {
        if (this.f17595y != null && this.A != null) {
            kb.g gVar = new kb.g(this.f17595y);
            gVar.b0(this.A);
            return gVar;
        }
        return null;
    }

    private com.google.android.material.navigation.a getNewItem() {
        com.google.android.material.navigation.a b10 = this.f17573c.b();
        if (b10 == null) {
            return g(getContext());
        }
        return b10;
    }

    private boolean i(int i10) {
        if (i10 != -1) {
            return true;
        }
        return false;
    }

    private void j() {
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < this.C.size(); i10++) {
            hashSet.add(Integer.valueOf(this.C.getItem(i10).getItemId()));
        }
        for (int i11 = 0; i11 < this.f17588r.size(); i11++) {
            int keyAt = this.f17588r.keyAt(i11);
            if (!hashSet.contains(Integer.valueOf(keyAt))) {
                this.f17588r.delete(keyAt);
            }
        }
    }

    private void setBadgeIfNeeded(com.google.android.material.navigation.a aVar) {
        ua.a aVar2;
        int id2 = aVar.getId();
        if (i(id2) && (aVar2 = this.f17588r.get(id2)) != null) {
            aVar.setBadge(aVar2);
        }
    }

    @Override // androidx.appcompat.view.menu.n
    public void a(g gVar) {
        this.C = gVar;
    }

    public void d() {
        removeAllViews();
        com.google.android.material.navigation.a[] aVarArr = this.f17576f;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                if (aVar != null) {
                    this.f17573c.a(aVar);
                    aVar.h();
                }
            }
        }
        if (this.C.size() == 0) {
            this.f17577g = 0;
            this.f17578h = 0;
            this.f17576f = null;
            return;
        }
        j();
        this.f17576f = new com.google.android.material.navigation.a[this.C.size()];
        boolean h10 = h(this.f17575e, this.C.G().size());
        for (int i10 = 0; i10 < this.C.size(); i10++) {
            this.B.m(true);
            this.C.getItem(i10).setCheckable(true);
            this.B.m(false);
            com.google.android.material.navigation.a newItem = getNewItem();
            this.f17576f[i10] = newItem;
            newItem.setIconTintList(this.f17579i);
            newItem.setIconSize(this.f17580j);
            newItem.setTextColor(this.f17582l);
            newItem.setTextAppearanceInactive(this.f17583m);
            newItem.setTextAppearanceActive(this.f17584n);
            newItem.setTextColor(this.f17581k);
            int i11 = this.f17589s;
            if (i11 != -1) {
                newItem.setItemPaddingTop(i11);
            }
            int i12 = this.f17590t;
            if (i12 != -1) {
                newItem.setItemPaddingBottom(i12);
            }
            newItem.setActiveIndicatorWidth(this.f17592v);
            newItem.setActiveIndicatorHeight(this.f17593w);
            newItem.setActiveIndicatorMarginHorizontal(this.f17594x);
            newItem.setActiveIndicatorDrawable(f());
            newItem.setActiveIndicatorResizeable(this.f17596z);
            newItem.setActiveIndicatorEnabled(this.f17591u);
            Drawable drawable = this.f17585o;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.f17587q);
            }
            newItem.setItemRippleColor(this.f17586p);
            newItem.setShifting(h10);
            newItem.setLabelVisibilityMode(this.f17575e);
            i iVar = (i) this.C.getItem(i10);
            newItem.c(iVar, 0);
            newItem.setItemPosition(i10);
            int itemId = iVar.getItemId();
            newItem.setOnTouchListener(this.f17574d.get(itemId));
            newItem.setOnClickListener(this.f17572b);
            int i13 = this.f17577g;
            if (i13 != 0 && itemId == i13) {
                this.f17578h = i10;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int min = Math.min(this.C.size() - 1, this.f17578h);
        this.f17578h = min;
        this.C.getItem(min).setChecked(true);
    }

    public ColorStateList e(int i10) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i10, typedValue, true)) {
            return null;
        }
        ColorStateList a10 = g.a.a(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(androidx.appcompat.R$attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i11 = typedValue.data;
        int defaultColor = a10.getDefaultColor();
        int[] iArr = E;
        return new ColorStateList(new int[][]{iArr, D, ViewGroup.EMPTY_STATE_SET}, new int[]{a10.getColorForState(iArr, defaultColor), i11, defaultColor});
    }

    protected abstract com.google.android.material.navigation.a g(Context context);

    /* JADX INFO: Access modifiers changed from: package-private */
    public SparseArray<ua.a> getBadgeDrawables() {
        return this.f17588r;
    }

    public ColorStateList getIconTintList() {
        return this.f17579i;
    }

    public ColorStateList getItemActiveIndicatorColor() {
        return this.A;
    }

    public boolean getItemActiveIndicatorEnabled() {
        return this.f17591u;
    }

    public int getItemActiveIndicatorHeight() {
        return this.f17593w;
    }

    public int getItemActiveIndicatorMarginHorizontal() {
        return this.f17594x;
    }

    public k getItemActiveIndicatorShapeAppearance() {
        return this.f17595y;
    }

    public int getItemActiveIndicatorWidth() {
        return this.f17592v;
    }

    public Drawable getItemBackground() {
        com.google.android.material.navigation.a[] aVarArr = this.f17576f;
        if (aVarArr != null && aVarArr.length > 0) {
            return aVarArr[0].getBackground();
        }
        return this.f17585o;
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f17587q;
    }

    public int getItemIconSize() {
        return this.f17580j;
    }

    public int getItemPaddingBottom() {
        return this.f17590t;
    }

    public int getItemPaddingTop() {
        return this.f17589s;
    }

    public ColorStateList getItemRippleColor() {
        return this.f17586p;
    }

    public int getItemTextAppearanceActive() {
        return this.f17584n;
    }

    public int getItemTextAppearanceInactive() {
        return this.f17583m;
    }

    public ColorStateList getItemTextColor() {
        return this.f17581k;
    }

    public int getLabelVisibilityMode() {
        return this.f17575e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public g getMenu() {
        return this.C;
    }

    public int getSelectedItemId() {
        return this.f17577g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getSelectedItemPosition() {
        return this.f17578h;
    }

    public int getWindowAnimations() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean h(int i10, int i11) {
        if (i10 == -1) {
            if (i11 > 3) {
                return true;
            }
        } else if (i10 == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(SparseArray<ua.a> sparseArray) {
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            int keyAt = sparseArray.keyAt(i10);
            if (this.f17588r.indexOfKey(keyAt) < 0) {
                this.f17588r.append(keyAt, sparseArray.get(keyAt));
            }
        }
        com.google.android.material.navigation.a[] aVarArr = this.f17576f;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setBadge(this.f17588r.get(aVar.getId()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(int i10) {
        int size = this.C.size();
        for (int i11 = 0; i11 < size; i11++) {
            MenuItem item = this.C.getItem(i11);
            if (i10 == item.getItemId()) {
                this.f17577g = i10;
                this.f17578h = i11;
                item.setChecked(true);
                return;
            }
        }
    }

    public void m() {
        q qVar;
        g gVar = this.C;
        if (gVar != null && this.f17576f != null) {
            int size = gVar.size();
            if (size != this.f17576f.length) {
                d();
                return;
            }
            int i10 = this.f17577g;
            for (int i11 = 0; i11 < size; i11++) {
                MenuItem item = this.C.getItem(i11);
                if (item.isChecked()) {
                    this.f17577g = item.getItemId();
                    this.f17578h = i11;
                }
            }
            if (i10 != this.f17577g && (qVar = this.f17571a) != null) {
                o.a(this, qVar);
            }
            boolean h10 = h(this.f17575e, this.C.G().size());
            for (int i12 = 0; i12 < size; i12++) {
                this.B.m(true);
                this.f17576f[i12].setLabelVisibilityMode(this.f17575e);
                this.f17576f[i12].setShifting(h10);
                this.f17576f[i12].c((i) this.C.getItem(i12), 0);
                this.B.m(false);
            }
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        y.F0(accessibilityNodeInfo).d0(y.b.a(1, this.C.G().size(), false, 1));
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f17579i = colorStateList;
        com.google.android.material.navigation.a[] aVarArr = this.f17576f;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemActiveIndicatorColor(ColorStateList colorStateList) {
        this.A = colorStateList;
        com.google.android.material.navigation.a[] aVarArr = this.f17576f;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setActiveIndicatorDrawable(f());
            }
        }
    }

    public void setItemActiveIndicatorEnabled(boolean z10) {
        this.f17591u = z10;
        com.google.android.material.navigation.a[] aVarArr = this.f17576f;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setActiveIndicatorEnabled(z10);
            }
        }
    }

    public void setItemActiveIndicatorHeight(int i10) {
        this.f17593w = i10;
        com.google.android.material.navigation.a[] aVarArr = this.f17576f;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setActiveIndicatorHeight(i10);
            }
        }
    }

    public void setItemActiveIndicatorMarginHorizontal(int i10) {
        this.f17594x = i10;
        com.google.android.material.navigation.a[] aVarArr = this.f17576f;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setActiveIndicatorMarginHorizontal(i10);
            }
        }
    }

    protected void setItemActiveIndicatorResizeable(boolean z10) {
        this.f17596z = z10;
        com.google.android.material.navigation.a[] aVarArr = this.f17576f;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setActiveIndicatorResizeable(z10);
            }
        }
    }

    public void setItemActiveIndicatorShapeAppearance(k kVar) {
        this.f17595y = kVar;
        com.google.android.material.navigation.a[] aVarArr = this.f17576f;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setActiveIndicatorDrawable(f());
            }
        }
    }

    public void setItemActiveIndicatorWidth(int i10) {
        this.f17592v = i10;
        com.google.android.material.navigation.a[] aVarArr = this.f17576f;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setActiveIndicatorWidth(i10);
            }
        }
    }

    public void setItemBackground(Drawable drawable) {
        this.f17585o = drawable;
        com.google.android.material.navigation.a[] aVarArr = this.f17576f;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i10) {
        this.f17587q = i10;
        com.google.android.material.navigation.a[] aVarArr = this.f17576f;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setItemBackground(i10);
            }
        }
    }

    public void setItemIconSize(int i10) {
        this.f17580j = i10;
        com.google.android.material.navigation.a[] aVarArr = this.f17576f;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setIconSize(i10);
            }
        }
    }

    public void setItemPaddingBottom(int i10) {
        this.f17590t = i10;
        com.google.android.material.navigation.a[] aVarArr = this.f17576f;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setItemPaddingBottom(i10);
            }
        }
    }

    public void setItemPaddingTop(int i10) {
        this.f17589s = i10;
        com.google.android.material.navigation.a[] aVarArr = this.f17576f;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setItemPaddingTop(i10);
            }
        }
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f17586p = colorStateList;
        com.google.android.material.navigation.a[] aVarArr = this.f17576f;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setItemRippleColor(colorStateList);
            }
        }
    }

    public void setItemTextAppearanceActive(int i10) {
        this.f17584n = i10;
        com.google.android.material.navigation.a[] aVarArr = this.f17576f;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setTextAppearanceActive(i10);
                ColorStateList colorStateList = this.f17581k;
                if (colorStateList != null) {
                    aVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(int i10) {
        this.f17583m = i10;
        com.google.android.material.navigation.a[] aVarArr = this.f17576f;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setTextAppearanceInactive(i10);
                ColorStateList colorStateList = this.f17581k;
                if (colorStateList != null) {
                    aVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f17581k = colorStateList;
        com.google.android.material.navigation.a[] aVarArr = this.f17576f;
        if (aVarArr != null) {
            for (com.google.android.material.navigation.a aVar : aVarArr) {
                aVar.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i10) {
        this.f17575e = i10;
    }

    public void setPresenter(d dVar) {
        this.B = dVar;
    }
}

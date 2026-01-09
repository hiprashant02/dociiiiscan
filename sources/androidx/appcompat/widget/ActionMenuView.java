package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.LinearLayoutCompat;
/* loaded from: classes.dex */
public class ActionMenuView extends LinearLayoutCompat implements g.b, androidx.appcompat.view.menu.n {

    /* renamed from: a  reason: collision with root package name */
    private androidx.appcompat.view.menu.g f1324a;

    /* renamed from: b  reason: collision with root package name */
    private Context f1325b;

    /* renamed from: c  reason: collision with root package name */
    private int f1326c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f1327d;

    /* renamed from: e  reason: collision with root package name */
    private androidx.appcompat.widget.c f1328e;

    /* renamed from: f  reason: collision with root package name */
    private m.a f1329f;

    /* renamed from: g  reason: collision with root package name */
    g.a f1330g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f1331h;

    /* renamed from: i  reason: collision with root package name */
    private int f1332i;

    /* renamed from: j  reason: collision with root package name */
    private int f1333j;

    /* renamed from: k  reason: collision with root package name */
    private int f1334k;

    /* renamed from: l  reason: collision with root package name */
    e f1335l;

    /* loaded from: classes.dex */
    public interface a {
        boolean a();

        boolean b();
    }

    /* loaded from: classes.dex */
    public static class c extends LinearLayoutCompat.a {
        @ViewDebug.ExportedProperty

        /* renamed from: a  reason: collision with root package name */
        public boolean f1336a;
        @ViewDebug.ExportedProperty

        /* renamed from: b  reason: collision with root package name */
        public int f1337b;
        @ViewDebug.ExportedProperty

        /* renamed from: c  reason: collision with root package name */
        public int f1338c;
        @ViewDebug.ExportedProperty

        /* renamed from: d  reason: collision with root package name */
        public boolean f1339d;
        @ViewDebug.ExportedProperty

        /* renamed from: e  reason: collision with root package name */
        public boolean f1340e;

        /* renamed from: f  reason: collision with root package name */
        boolean f1341f;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(c cVar) {
            super(cVar);
            this.f1336a = cVar.f1336a;
        }

        public c(int i10, int i11) {
            super(i10, i11);
            this.f1336a = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class d implements g.a {
        d() {
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            e eVar = ActionMenuView.this.f1335l;
            if (eVar != null && eVar.onMenuItemClick(menuItem)) {
                return true;
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void b(androidx.appcompat.view.menu.g gVar) {
            g.a aVar = ActionMenuView.this.f1330g;
            if (aVar != null) {
                aVar.b(gVar);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface e {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int o(View view, int i10, int i11, int i12, int i13) {
        ActionMenuItemView actionMenuItemView;
        boolean z10;
        int i14;
        c cVar = (c) view.getLayoutParams();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i12) - i13, View.MeasureSpec.getMode(i12));
        if (view instanceof ActionMenuItemView) {
            actionMenuItemView = (ActionMenuItemView) view;
        } else {
            actionMenuItemView = null;
        }
        boolean z11 = true;
        if (actionMenuItemView != null && actionMenuItemView.e()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (i11 > 0) {
            i14 = 2;
            if (!z10 || i11 >= 2) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i11 * i10, Integer.MIN_VALUE), makeMeasureSpec);
                int measuredWidth = view.getMeasuredWidth();
                int i15 = measuredWidth / i10;
                if (measuredWidth % i10 != 0) {
                    i15++;
                }
                if (!z10 || i15 >= 2) {
                    i14 = i15;
                }
                if (!cVar.f1336a || !z10) {
                    z11 = false;
                }
                cVar.f1339d = z11;
                cVar.f1337b = i14;
                view.measure(View.MeasureSpec.makeMeasureSpec(i10 * i14, 1073741824), makeMeasureSpec);
                return i14;
            }
        }
        i14 = 0;
        if (!cVar.f1336a) {
        }
        z11 = false;
        cVar.f1339d = z11;
        cVar.f1337b = i14;
        view.measure(View.MeasureSpec.makeMeasureSpec(i10 * i14, 1073741824), makeMeasureSpec);
        return i14;
    }

    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v14 */
    private void p(int i10, int i11) {
        boolean z10;
        int i12;
        int i13;
        boolean z11;
        int i14;
        boolean z12;
        int i15;
        boolean z13;
        int i16;
        int i17;
        boolean z14;
        int i18;
        ?? r14;
        boolean z15;
        int i19;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, paddingTop, -2);
        int i20 = size - paddingLeft;
        int i21 = this.f1333j;
        int i22 = i20 / i21;
        int i23 = i20 % i21;
        if (i22 == 0) {
            setMeasuredDimension(i20, 0);
            return;
        }
        int i24 = i21 + (i23 / i22);
        int childCount = getChildCount();
        int i25 = 0;
        int i26 = 0;
        boolean z16 = false;
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        long j10 = 0;
        while (i26 < childCount) {
            View childAt = getChildAt(i26);
            int i30 = size2;
            if (childAt.getVisibility() != 8) {
                boolean z17 = childAt instanceof ActionMenuItemView;
                int i31 = i27 + 1;
                if (z17) {
                    int i32 = this.f1334k;
                    i18 = i31;
                    r14 = 0;
                    childAt.setPadding(i32, 0, i32, 0);
                } else {
                    i18 = i31;
                    r14 = 0;
                }
                c cVar = (c) childAt.getLayoutParams();
                cVar.f1341f = r14;
                cVar.f1338c = r14;
                cVar.f1337b = r14;
                cVar.f1339d = r14;
                ((LinearLayout.LayoutParams) cVar).leftMargin = r14;
                ((LinearLayout.LayoutParams) cVar).rightMargin = r14;
                if (z17 && ((ActionMenuItemView) childAt).e()) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                cVar.f1340e = z15;
                if (cVar.f1336a) {
                    i19 = 1;
                } else {
                    i19 = i22;
                }
                int o10 = o(childAt, i24, i19, childMeasureSpec, paddingTop);
                i28 = Math.max(i28, o10);
                if (cVar.f1339d) {
                    i29++;
                }
                if (cVar.f1336a) {
                    z16 = true;
                }
                i22 -= o10;
                i25 = Math.max(i25, childAt.getMeasuredHeight());
                if (o10 == 1) {
                    j10 |= 1 << i26;
                    i25 = i25;
                }
                i27 = i18;
            }
            i26++;
            size2 = i30;
        }
        int i33 = size2;
        if (z16 && i27 == 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z18 = false;
        while (i29 > 0 && i22 > 0) {
            int i34 = Integer.MAX_VALUE;
            int i35 = 0;
            int i36 = 0;
            long j11 = 0;
            while (i36 < childCount) {
                boolean z19 = z18;
                c cVar2 = (c) getChildAt(i36).getLayoutParams();
                int i37 = i25;
                if (cVar2.f1339d) {
                    int i38 = cVar2.f1337b;
                    if (i38 < i34) {
                        j11 = 1 << i36;
                        i34 = i38;
                        i35 = 1;
                    } else if (i38 == i34) {
                        i35++;
                        j11 |= 1 << i36;
                    }
                }
                i36++;
                i25 = i37;
                z18 = z19;
            }
            z11 = z18;
            i14 = i25;
            j10 |= j11;
            if (i35 > i22) {
                i12 = mode;
                i13 = i20;
                break;
            }
            int i39 = i34 + 1;
            int i40 = 0;
            while (i40 < childCount) {
                View childAt2 = getChildAt(i40);
                c cVar3 = (c) childAt2.getLayoutParams();
                int i41 = i20;
                int i42 = mode;
                long j12 = 1 << i40;
                if ((j11 & j12) == 0) {
                    if (cVar3.f1337b == i39) {
                        j10 |= j12;
                    }
                    z14 = z10;
                } else {
                    if (z10 && cVar3.f1340e && i22 == 1) {
                        int i43 = this.f1334k;
                        z14 = z10;
                        childAt2.setPadding(i43 + i24, 0, i43, 0);
                    } else {
                        z14 = z10;
                    }
                    cVar3.f1337b++;
                    cVar3.f1341f = true;
                    i22--;
                }
                i40++;
                mode = i42;
                i20 = i41;
                z10 = z14;
            }
            i25 = i14;
            z18 = true;
        }
        i12 = mode;
        i13 = i20;
        z11 = z18;
        i14 = i25;
        if (!z16 && i27 == 1) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (i22 > 0 && j10 != 0 && (i22 < i27 - 1 || z12 || i28 > 1)) {
            float bitCount = Long.bitCount(j10);
            if (!z12) {
                i15 = 0;
                if ((j10 & 1) != 0 && !((c) getChildAt(0).getLayoutParams()).f1340e) {
                    bitCount -= 0.5f;
                }
                int i44 = childCount - 1;
                if ((j10 & (1 << i44)) != 0 && !((c) getChildAt(i44).getLayoutParams()).f1340e) {
                    bitCount -= 0.5f;
                }
            } else {
                i15 = 0;
            }
            if (bitCount > 0.0f) {
                i17 = (int) ((i22 * i24) / bitCount);
            } else {
                i17 = i15;
            }
            z13 = z11;
            for (int i45 = i15; i45 < childCount; i45++) {
                if ((j10 & (1 << i45)) != 0) {
                    View childAt3 = getChildAt(i45);
                    c cVar4 = (c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        cVar4.f1338c = i17;
                        cVar4.f1341f = true;
                        if (i45 == 0 && !cVar4.f1340e) {
                            ((LinearLayout.LayoutParams) cVar4).leftMargin = (-i17) / 2;
                        }
                        z13 = true;
                    } else if (cVar4.f1336a) {
                        cVar4.f1338c = i17;
                        cVar4.f1341f = true;
                        ((LinearLayout.LayoutParams) cVar4).rightMargin = (-i17) / 2;
                        z13 = true;
                    } else {
                        if (i45 != 0) {
                            ((LinearLayout.LayoutParams) cVar4).leftMargin = i17 / 2;
                        }
                        if (i45 != childCount - 1) {
                            ((LinearLayout.LayoutParams) cVar4).rightMargin = i17 / 2;
                        }
                    }
                }
            }
        } else {
            i15 = 0;
            z13 = z11;
        }
        if (z13) {
            for (int i46 = i15; i46 < childCount; i46++) {
                View childAt4 = getChildAt(i46);
                c cVar5 = (c) childAt4.getLayoutParams();
                if (cVar5.f1341f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((cVar5.f1337b * i24) + cVar5.f1338c, 1073741824), childMeasureSpec);
                }
            }
        }
        if (i12 != 1073741824) {
            i16 = i14;
        } else {
            i16 = i33;
        }
        setMeasuredDimension(i13, i16);
    }

    @Override // androidx.appcompat.view.menu.n
    public void a(androidx.appcompat.view.menu.g gVar) {
        this.f1324a = gVar;
    }

    @Override // androidx.appcompat.view.menu.g.b
    public boolean b(androidx.appcompat.view.menu.i iVar) {
        return this.f1324a.N(iVar, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof c;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public void e() {
        androidx.appcompat.widget.c cVar = this.f1328e;
        if (cVar != null) {
            cVar.A();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    /* renamed from: f */
    public c generateDefaultLayoutParams() {
        c cVar = new c(-2, -2);
        ((LinearLayout.LayoutParams) cVar).gravity = 16;
        return cVar;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    /* renamed from: g */
    public c generateLayoutParams(AttributeSet attributeSet) {
        return new c(getContext(), attributeSet);
    }

    public Menu getMenu() {
        if (this.f1324a == null) {
            Context context = getContext();
            androidx.appcompat.view.menu.g gVar = new androidx.appcompat.view.menu.g(context);
            this.f1324a = gVar;
            gVar.V(new d());
            androidx.appcompat.widget.c cVar = new androidx.appcompat.widget.c(context);
            this.f1328e = cVar;
            cVar.L(true);
            androidx.appcompat.widget.c cVar2 = this.f1328e;
            m.a aVar = this.f1329f;
            if (aVar == null) {
                aVar = new b();
            }
            cVar2.e(aVar);
            this.f1324a.c(this.f1328e, this.f1325b);
            this.f1328e.J(this);
        }
        return this.f1324a;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        return this.f1328e.C();
    }

    public int getPopupTheme() {
        return this.f1326c;
    }

    public int getWindowAnimations() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    /* renamed from: h */
    public c generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        c cVar;
        if (layoutParams != null) {
            if (layoutParams instanceof c) {
                cVar = new c((c) layoutParams);
            } else {
                cVar = new c(layoutParams);
            }
            if (((LinearLayout.LayoutParams) cVar).gravity <= 0) {
                ((LinearLayout.LayoutParams) cVar).gravity = 16;
            }
            return cVar;
        }
        return generateDefaultLayoutParams();
    }

    public c i() {
        c generateDefaultLayoutParams = generateDefaultLayoutParams();
        generateDefaultLayoutParams.f1336a = true;
        return generateDefaultLayoutParams;
    }

    protected boolean j(int i10) {
        boolean z10 = false;
        if (i10 == 0) {
            return false;
        }
        View childAt = getChildAt(i10 - 1);
        View childAt2 = getChildAt(i10);
        if (i10 < getChildCount() && (childAt instanceof a)) {
            z10 = false | ((a) childAt).a();
        }
        if (i10 > 0 && (childAt2 instanceof a)) {
            return z10 | ((a) childAt2).b();
        }
        return z10;
    }

    public boolean k() {
        androidx.appcompat.widget.c cVar = this.f1328e;
        if (cVar != null && cVar.D()) {
            return true;
        }
        return false;
    }

    public boolean l() {
        androidx.appcompat.widget.c cVar = this.f1328e;
        if (cVar != null && cVar.F()) {
            return true;
        }
        return false;
    }

    public boolean m() {
        androidx.appcompat.widget.c cVar = this.f1328e;
        if (cVar != null && cVar.G()) {
            return true;
        }
        return false;
    }

    public boolean n() {
        return this.f1327d;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        androidx.appcompat.widget.c cVar = this.f1328e;
        if (cVar != null) {
            cVar.i(false);
            if (this.f1328e.G()) {
                this.f1328e.D();
                this.f1328e.M();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int width;
        int i15;
        if (!this.f1331h) {
            super.onLayout(z10, i10, i11, i12, i13);
            return;
        }
        int childCount = getChildCount();
        int i16 = (i13 - i11) / 2;
        int dividerWidth = getDividerWidth();
        int i17 = i12 - i10;
        int paddingRight = (i17 - getPaddingRight()) - getPaddingLeft();
        boolean b10 = b2.b(this);
        int i18 = 0;
        int i19 = 0;
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt = getChildAt(i20);
            if (childAt.getVisibility() != 8) {
                c cVar = (c) childAt.getLayoutParams();
                if (cVar.f1336a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (j(i20)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (b10) {
                        i15 = getPaddingLeft() + ((LinearLayout.LayoutParams) cVar).leftMargin;
                        width = i15 + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) cVar).rightMargin;
                        i15 = width - measuredWidth;
                    }
                    int i21 = i16 - (measuredHeight / 2);
                    childAt.layout(i15, i21, width, measuredHeight + i21);
                    paddingRight -= measuredWidth;
                    i18 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) cVar).leftMargin) + ((LinearLayout.LayoutParams) cVar).rightMargin;
                    j(i20);
                    i19++;
                }
            }
        }
        if (childCount == 1 && i18 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i22 = (i17 / 2) - (measuredWidth2 / 2);
            int i23 = i16 - (measuredHeight2 / 2);
            childAt2.layout(i22, i23, measuredWidth2 + i22, measuredHeight2 + i23);
            return;
        }
        int i24 = i19 - (i18 ^ 1);
        if (i24 > 0) {
            i14 = paddingRight / i24;
        } else {
            i14 = 0;
        }
        int max = Math.max(0, i14);
        if (b10) {
            int width2 = getWidth() - getPaddingRight();
            for (int i25 = 0; i25 < childCount; i25++) {
                View childAt3 = getChildAt(i25);
                c cVar2 = (c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !cVar2.f1336a) {
                    int i26 = width2 - ((LinearLayout.LayoutParams) cVar2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i27 = i16 - (measuredHeight3 / 2);
                    childAt3.layout(i26 - measuredWidth3, i27, i26, measuredHeight3 + i27);
                    width2 = i26 - ((measuredWidth3 + ((LinearLayout.LayoutParams) cVar2).leftMargin) + max);
                }
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        for (int i28 = 0; i28 < childCount; i28++) {
            View childAt4 = getChildAt(i28);
            c cVar3 = (c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !cVar3.f1336a) {
                int i29 = paddingLeft + ((LinearLayout.LayoutParams) cVar3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i30 = i16 - (measuredHeight4 / 2);
                childAt4.layout(i29, i30, i29 + measuredWidth4, measuredHeight4 + i30);
                paddingLeft = i29 + measuredWidth4 + ((LinearLayout.LayoutParams) cVar3).rightMargin + max;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i10, int i11) {
        boolean z10;
        androidx.appcompat.view.menu.g gVar;
        boolean z11 = this.f1331h;
        if (View.MeasureSpec.getMode(i10) == 1073741824) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f1331h = z10;
        if (z11 != z10) {
            this.f1332i = 0;
        }
        int size = View.MeasureSpec.getSize(i10);
        if (this.f1331h && (gVar = this.f1324a) != null && size != this.f1332i) {
            this.f1332i = size;
            gVar.M(true);
        }
        int childCount = getChildCount();
        if (this.f1331h && childCount > 0) {
            p(i10, i11);
            return;
        }
        for (int i12 = 0; i12 < childCount; i12++) {
            c cVar = (c) getChildAt(i12).getLayoutParams();
            ((LinearLayout.LayoutParams) cVar).rightMargin = 0;
            ((LinearLayout.LayoutParams) cVar).leftMargin = 0;
        }
        super.onMeasure(i10, i11);
    }

    public androidx.appcompat.view.menu.g q() {
        return this.f1324a;
    }

    public void r(m.a aVar, g.a aVar2) {
        this.f1329f = aVar;
        this.f1330g = aVar2;
    }

    public boolean s() {
        androidx.appcompat.widget.c cVar = this.f1328e;
        if (cVar != null && cVar.M()) {
            return true;
        }
        return false;
    }

    public void setExpandedActionViewsExclusive(boolean z10) {
        this.f1328e.I(z10);
    }

    public void setOnMenuItemClickListener(e eVar) {
        this.f1335l = eVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        this.f1328e.K(drawable);
    }

    public void setOverflowReserved(boolean z10) {
        this.f1327d = z10;
    }

    public void setPopupTheme(int i10) {
        if (this.f1326c != i10) {
            this.f1326c = i10;
            if (i10 == 0) {
                this.f1325b = getContext();
            } else {
                this.f1325b = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setPresenter(androidx.appcompat.widget.c cVar) {
        this.f1328e = cVar;
        cVar.J(this);
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f1333j = (int) (56.0f * f10);
        this.f1334k = (int) (f10 * 4.0f);
        this.f1325b = context;
        this.f1326c = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b implements m.a {
        b() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean d(androidx.appcompat.view.menu.g gVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void c(androidx.appcompat.view.menu.g gVar, boolean z10) {
        }
    }
}

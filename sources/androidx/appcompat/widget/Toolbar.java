package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$styleable;
import androidx.appcompat.app.a;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.ActionMenuView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
/* loaded from: classes.dex */
public class Toolbar extends ViewGroup implements androidx.core.view.b0 {
    private ColorStateList A;
    private boolean B;
    private boolean C;
    private final ArrayList<View> D;
    private final ArrayList<View> E;
    private final int[] F;
    final androidx.core.view.e0 G;
    private ArrayList<MenuItem> H;
    h I;
    private final ActionMenuView.e J;
    private t1 K;
    private androidx.appcompat.widget.c L;
    private f M;
    private m.a N;
    g.a O;
    private boolean P;
    private OnBackInvokedCallback Q;
    private OnBackInvokedDispatcher R;
    private boolean S;
    private final Runnable T;

    /* renamed from: a  reason: collision with root package name */
    ActionMenuView f1444a;

    /* renamed from: b  reason: collision with root package name */
    private TextView f1445b;

    /* renamed from: c  reason: collision with root package name */
    private TextView f1446c;

    /* renamed from: d  reason: collision with root package name */
    private ImageButton f1447d;

    /* renamed from: e  reason: collision with root package name */
    private ImageView f1448e;

    /* renamed from: f  reason: collision with root package name */
    private Drawable f1449f;

    /* renamed from: g  reason: collision with root package name */
    private CharSequence f1450g;

    /* renamed from: h  reason: collision with root package name */
    ImageButton f1451h;

    /* renamed from: i  reason: collision with root package name */
    View f1452i;

    /* renamed from: j  reason: collision with root package name */
    private Context f1453j;

    /* renamed from: k  reason: collision with root package name */
    private int f1454k;

    /* renamed from: l  reason: collision with root package name */
    private int f1455l;

    /* renamed from: m  reason: collision with root package name */
    private int f1456m;

    /* renamed from: n  reason: collision with root package name */
    int f1457n;

    /* renamed from: o  reason: collision with root package name */
    private int f1458o;

    /* renamed from: p  reason: collision with root package name */
    private int f1459p;

    /* renamed from: q  reason: collision with root package name */
    private int f1460q;

    /* renamed from: r  reason: collision with root package name */
    private int f1461r;

    /* renamed from: s  reason: collision with root package name */
    private int f1462s;

    /* renamed from: t  reason: collision with root package name */
    private g1 f1463t;

    /* renamed from: u  reason: collision with root package name */
    private int f1464u;

    /* renamed from: v  reason: collision with root package name */
    private int f1465v;

    /* renamed from: w  reason: collision with root package name */
    private int f1466w;

    /* renamed from: x  reason: collision with root package name */
    private CharSequence f1467x;

    /* renamed from: y  reason: collision with root package name */
    private CharSequence f1468y;

    /* renamed from: z  reason: collision with root package name */
    private ColorStateList f1469z;

    /* loaded from: classes.dex */
    class a implements ActionMenuView.e {
        a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.e
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Toolbar.this.G.j(menuItem)) {
                return true;
            }
            h hVar = Toolbar.this.I;
            if (hVar != null) {
                return hVar.onMenuItemClick(menuItem);
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.Q();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements g.a {
        c() {
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            g.a aVar = Toolbar.this.O;
            if (aVar != null && aVar.a(gVar, menuItem)) {
                return true;
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void b(androidx.appcompat.view.menu.g gVar) {
            if (!Toolbar.this.f1444a.m()) {
                Toolbar.this.G.k(gVar);
            }
            g.a aVar = Toolbar.this.O;
            if (aVar != null) {
                aVar.b(gVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class e {
        static OnBackInvokedDispatcher a(View view) {
            OnBackInvokedDispatcher findOnBackInvokedDispatcher;
            findOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher();
            return findOnBackInvokedDispatcher;
        }

        static OnBackInvokedCallback b(Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new androidx.activity.o(runnable);
        }

        static void c(Object obj, Object obj2) {
            androidx.activity.k.a(obj).registerOnBackInvokedCallback(1000000, androidx.activity.l.a(obj2));
        }

        static void d(Object obj, Object obj2) {
            androidx.activity.k.a(obj).unregisterOnBackInvokedCallback(androidx.activity.l.a(obj2));
        }
    }

    /* loaded from: classes.dex */
    public interface h {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.toolbarStyle);
    }

    private int C(View view, int i10, int[] iArr, int i11) {
        g gVar = (g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - iArr[0];
        int max = i10 + Math.max(0, i12);
        iArr[0] = Math.max(0, -i12);
        int q10 = q(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, q10, max + measuredWidth, view.getMeasuredHeight() + q10);
        return max + measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).rightMargin;
    }

    private int D(View view, int i10, int[] iArr, int i11) {
        g gVar = (g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - iArr[1];
        int max = i10 - Math.max(0, i12);
        iArr[1] = Math.max(0, -i12);
        int q10 = q(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, q10, max, view.getMeasuredHeight() + q10);
        return max - (measuredWidth + ((ViewGroup.MarginLayoutParams) gVar).leftMargin);
    }

    private int E(View view, int i10, int i11, int i12, int i13, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i14 = marginLayoutParams.leftMargin - iArr[0];
        int i15 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i14) + Math.max(0, i15);
        iArr[0] = Math.max(0, -i14);
        iArr[1] = Math.max(0, -i15);
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + max + i11, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i12, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    private void F(View view, int i10, int i11, int i12, int i13, int i14) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i14 >= 0) {
            if (mode != 0) {
                i14 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i14);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i14, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void G() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.G.h(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.H = currentMenuItems2;
    }

    private void H() {
        removeCallbacks(this.T);
        post(this.T);
    }

    private boolean O() {
        if (!this.P) {
            return false;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (P(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean P(View view) {
        if (view != null && view.getParent() == this && view.getVisibility() != 8) {
            return true;
        }
        return false;
    }

    private void b(List<View> list, int i10) {
        boolean z10;
        if (androidx.core.view.g1.B(this) == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        int childCount = getChildCount();
        int b10 = androidx.core.view.x.b(i10, androidx.core.view.g1.B(this));
        list.clear();
        if (z10) {
            for (int i11 = childCount - 1; i11 >= 0; i11--) {
                View childAt = getChildAt(i11);
                g gVar = (g) childAt.getLayoutParams();
                if (gVar.f1477b == 0 && P(childAt) && p(gVar.f785a) == b10) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt2 = getChildAt(i12);
            g gVar2 = (g) childAt2.getLayoutParams();
            if (gVar2.f1477b == 0 && P(childAt2) && p(gVar2.f785a) == b10) {
                list.add(childAt2);
            }
        }
    }

    private void c(View view, boolean z10) {
        g gVar;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            gVar = generateDefaultLayoutParams();
        } else if (!checkLayoutParams(layoutParams)) {
            gVar = generateLayoutParams(layoutParams);
        } else {
            gVar = (g) layoutParams;
        }
        gVar.f1477b = 1;
        if (z10 && this.f1452i != null) {
            view.setLayoutParams(gVar);
            this.E.add(view);
            return;
        }
        addView(view, gVar);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i10 = 0; i10 < menu.size(); i10++) {
            arrayList.add(menu.getItem(i10));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new androidx.appcompat.view.g(getContext());
    }

    private void h() {
        if (this.f1463t == null) {
            this.f1463t = new g1();
        }
    }

    private void i() {
        if (this.f1448e == null) {
            this.f1448e = new AppCompatImageView(getContext());
        }
    }

    private void j() {
        k();
        if (this.f1444a.q() == null) {
            androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) this.f1444a.getMenu();
            if (this.M == null) {
                this.M = new f();
            }
            this.f1444a.setExpandedActionViewsExclusive(true);
            gVar.c(this.M, this.f1453j);
            R();
        }
    }

    private void k() {
        if (this.f1444a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f1444a = actionMenuView;
            actionMenuView.setPopupTheme(this.f1454k);
            this.f1444a.setOnMenuItemClickListener(this.J);
            this.f1444a.r(this.N, new c());
            g generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f785a = (this.f1457n & 112) | 8388613;
            this.f1444a.setLayoutParams(generateDefaultLayoutParams);
            c(this.f1444a, false);
        }
    }

    private void l() {
        if (this.f1447d == null) {
            this.f1447d = new o(getContext(), null, R$attr.toolbarNavigationButtonStyle);
            g generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f785a = (this.f1457n & 112) | 8388611;
            this.f1447d.setLayoutParams(generateDefaultLayoutParams);
        }
    }

    private int p(int i10) {
        int B = androidx.core.view.g1.B(this);
        int b10 = androidx.core.view.x.b(i10, B) & 7;
        if (b10 != 1 && b10 != 3 && b10 != 5) {
            if (B != 1) {
                return 3;
            }
            return 5;
        }
        return b10;
    }

    private int q(View view, int i10) {
        int i11;
        g gVar = (g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        if (i10 > 0) {
            i11 = (measuredHeight - i10) / 2;
        } else {
            i11 = 0;
        }
        int r10 = r(gVar.f785a);
        if (r10 != 48) {
            if (r10 != 80) {
                int paddingTop = getPaddingTop();
                int paddingBottom = getPaddingBottom();
                int height = getHeight();
                int i12 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
                int i13 = ((ViewGroup.MarginLayoutParams) gVar).topMargin;
                if (i12 < i13) {
                    i12 = i13;
                } else {
                    int i14 = (((height - paddingBottom) - measuredHeight) - i12) - paddingTop;
                    int i15 = ((ViewGroup.MarginLayoutParams) gVar).bottomMargin;
                    if (i14 < i15) {
                        i12 = Math.max(0, i12 - (i15 - i14));
                    }
                }
                return paddingTop + i12;
            }
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) gVar).bottomMargin) - i11;
        }
        return getPaddingTop() - i11;
    }

    private int r(int i10) {
        int i11 = i10 & 112;
        if (i11 != 16 && i11 != 48 && i11 != 80) {
            return this.f1466w & 112;
        }
        return i11;
    }

    private int s(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return androidx.core.view.a0.b(marginLayoutParams) + androidx.core.view.a0.a(marginLayoutParams);
    }

    private int t(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int u(List<View> list, int[] iArr) {
        int i10 = iArr[0];
        int i11 = iArr[1];
        int size = list.size();
        int i12 = 0;
        int i13 = 0;
        while (i12 < size) {
            View view = list.get(i12);
            g gVar = (g) view.getLayoutParams();
            int i14 = ((ViewGroup.MarginLayoutParams) gVar).leftMargin - i10;
            int i15 = ((ViewGroup.MarginLayoutParams) gVar).rightMargin - i11;
            int max = Math.max(0, i14);
            int max2 = Math.max(0, i15);
            int max3 = Math.max(0, -i14);
            int max4 = Math.max(0, -i15);
            i13 += max + view.getMeasuredWidth() + max2;
            i12++;
            i11 = max4;
            i10 = max3;
        }
        return i13;
    }

    private boolean z(View view) {
        if (view.getParent() != this && !this.E.contains(view)) {
            return false;
        }
        return true;
    }

    public boolean A() {
        ActionMenuView actionMenuView = this.f1444a;
        if (actionMenuView != null && actionMenuView.l()) {
            return true;
        }
        return false;
    }

    public boolean B() {
        ActionMenuView actionMenuView = this.f1444a;
        if (actionMenuView != null && actionMenuView.m()) {
            return true;
        }
        return false;
    }

    void I() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((g) childAt.getLayoutParams()).f1477b != 2 && childAt != this.f1444a) {
                removeViewAt(childCount);
                this.E.add(childAt);
            }
        }
    }

    public void J(int i10, int i11) {
        h();
        this.f1463t.g(i10, i11);
    }

    public void K(androidx.appcompat.view.menu.g gVar, androidx.appcompat.widget.c cVar) {
        if (gVar == null && this.f1444a == null) {
            return;
        }
        k();
        androidx.appcompat.view.menu.g q10 = this.f1444a.q();
        if (q10 == gVar) {
            return;
        }
        if (q10 != null) {
            q10.Q(this.L);
            q10.Q(this.M);
        }
        if (this.M == null) {
            this.M = new f();
        }
        cVar.I(true);
        if (gVar != null) {
            gVar.c(cVar, this.f1453j);
            gVar.c(this.M, this.f1453j);
        } else {
            cVar.l(this.f1453j, null);
            this.M.l(this.f1453j, null);
            cVar.i(true);
            this.M.i(true);
        }
        this.f1444a.setPopupTheme(this.f1454k);
        this.f1444a.setPresenter(cVar);
        this.L = cVar;
        R();
    }

    public void L(m.a aVar, g.a aVar2) {
        this.N = aVar;
        this.O = aVar2;
        ActionMenuView actionMenuView = this.f1444a;
        if (actionMenuView != null) {
            actionMenuView.r(aVar, aVar2);
        }
    }

    public void M(Context context, int i10) {
        this.f1456m = i10;
        TextView textView = this.f1446c;
        if (textView != null) {
            textView.setTextAppearance(context, i10);
        }
    }

    public void N(Context context, int i10) {
        this.f1455l = i10;
        TextView textView = this.f1445b;
        if (textView != null) {
            textView.setTextAppearance(context, i10);
        }
    }

    public boolean Q() {
        ActionMenuView actionMenuView = this.f1444a;
        if (actionMenuView != null && actionMenuView.s()) {
            return true;
        }
        return false;
    }

    void R() {
        boolean z10;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher a10 = e.a(this);
            if (v() && a10 != null && androidx.core.view.g1.S(this) && this.S) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 && this.R == null) {
                if (this.Q == null) {
                    this.Q = e.b(new Runnable() { // from class: androidx.appcompat.widget.r1
                        @Override // java.lang.Runnable
                        public final void run() {
                            Toolbar.this.e();
                        }
                    });
                }
                e.c(a10, this.Q);
                this.R = a10;
            } else if (!z10 && (onBackInvokedDispatcher = this.R) != null) {
                e.d(onBackInvokedDispatcher, this.Q);
                this.R = null;
            }
        }
    }

    void a() {
        for (int size = this.E.size() - 1; size >= 0; size--) {
            addView(this.E.get(size));
        }
        this.E.clear();
    }

    @Override // androidx.core.view.b0
    public void addMenuProvider(androidx.core.view.t0 t0Var) {
        this.G.c(t0Var);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (super.checkLayoutParams(layoutParams) && (layoutParams instanceof g)) {
            return true;
        }
        return false;
    }

    public boolean d() {
        ActionMenuView actionMenuView;
        if (getVisibility() == 0 && (actionMenuView = this.f1444a) != null && actionMenuView.n()) {
            return true;
        }
        return false;
    }

    public void e() {
        androidx.appcompat.view.menu.i iVar;
        f fVar = this.M;
        if (fVar == null) {
            iVar = null;
        } else {
            iVar = fVar.f1475b;
        }
        if (iVar != null) {
            iVar.collapseActionView();
        }
    }

    public void f() {
        ActionMenuView actionMenuView = this.f1444a;
        if (actionMenuView != null) {
            actionMenuView.e();
        }
    }

    void g() {
        if (this.f1451h == null) {
            o oVar = new o(getContext(), null, R$attr.toolbarNavigationButtonStyle);
            this.f1451h = oVar;
            oVar.setImageDrawable(this.f1449f);
            this.f1451h.setContentDescription(this.f1450g);
            g generateDefaultLayoutParams = generateDefaultLayoutParams();
            generateDefaultLayoutParams.f785a = (this.f1457n & 112) | 8388611;
            generateDefaultLayoutParams.f1477b = 2;
            this.f1451h.setLayoutParams(generateDefaultLayoutParams);
            this.f1451h.setOnClickListener(new d());
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f1451h;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f1451h;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        g1 g1Var = this.f1463t;
        if (g1Var != null) {
            return g1Var.a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i10 = this.f1465v;
        if (i10 == Integer.MIN_VALUE) {
            return getContentInsetEnd();
        }
        return i10;
    }

    public int getContentInsetLeft() {
        g1 g1Var = this.f1463t;
        if (g1Var != null) {
            return g1Var.b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        g1 g1Var = this.f1463t;
        if (g1Var != null) {
            return g1Var.c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        g1 g1Var = this.f1463t;
        if (g1Var != null) {
            return g1Var.d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i10 = this.f1464u;
        if (i10 == Integer.MIN_VALUE) {
            return getContentInsetStart();
        }
        return i10;
    }

    public int getCurrentContentInsetEnd() {
        boolean z10;
        androidx.appcompat.view.menu.g q10;
        ActionMenuView actionMenuView = this.f1444a;
        if (actionMenuView != null && (q10 = actionMenuView.q()) != null && q10.hasVisibleItems()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return Math.max(getContentInsetEnd(), Math.max(this.f1465v, 0));
        }
        return getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        if (androidx.core.view.g1.B(this) == 1) {
            return getCurrentContentInsetEnd();
        }
        return getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        if (androidx.core.view.g1.B(this) == 1) {
            return getCurrentContentInsetStart();
        }
        return getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        if (getNavigationIcon() != null) {
            return Math.max(getContentInsetStart(), Math.max(this.f1464u, 0));
        }
        return getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f1448e;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f1448e;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        j();
        return this.f1444a.getMenu();
    }

    View getNavButtonView() {
        return this.f1447d;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f1447d;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f1447d;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    androidx.appcompat.widget.c getOuterActionMenuPresenter() {
        return this.L;
    }

    public Drawable getOverflowIcon() {
        j();
        return this.f1444a.getOverflowIcon();
    }

    Context getPopupContext() {
        return this.f1453j;
    }

    public int getPopupTheme() {
        return this.f1454k;
    }

    public CharSequence getSubtitle() {
        return this.f1468y;
    }

    final TextView getSubtitleTextView() {
        return this.f1446c;
    }

    public CharSequence getTitle() {
        return this.f1467x;
    }

    public int getTitleMarginBottom() {
        return this.f1462s;
    }

    public int getTitleMarginEnd() {
        return this.f1460q;
    }

    public int getTitleMarginStart() {
        return this.f1459p;
    }

    public int getTitleMarginTop() {
        return this.f1461r;
    }

    final TextView getTitleTextView() {
        return this.f1445b;
    }

    public l0 getWrapper() {
        if (this.K == null) {
            this.K = new t1(this, true);
        }
        return this.K;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: m */
    public g generateDefaultLayoutParams() {
        return new g(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: n */
    public g generateLayoutParams(AttributeSet attributeSet) {
        return new g(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* renamed from: o */
    public g generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof g) {
            return new g((g) layoutParams);
        }
        if (layoutParams instanceof a.C0016a) {
            return new g((a.C0016a) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new g((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new g(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        R();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.T);
        R();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.C = false;
        }
        if (!this.C) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.C = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.C = false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:105:0x029f A[LOOP:0: B:104:0x029d->B:105:0x029f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02c1 A[LOOP:1: B:107:0x02bf->B:108:0x02c1, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02fa A[LOOP:2: B:116:0x02f8->B:117:0x02fa, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0227  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 783
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int[] iArr = this.F;
        boolean b10 = b2.b(this);
        int i19 = 0;
        int i20 = !b10 ? 1 : 0;
        if (P(this.f1447d)) {
            F(this.f1447d, i10, 0, i11, 0, this.f1458o);
            i12 = this.f1447d.getMeasuredWidth() + s(this.f1447d);
            i13 = Math.max(0, this.f1447d.getMeasuredHeight() + t(this.f1447d));
            i14 = View.combineMeasuredStates(0, this.f1447d.getMeasuredState());
        } else {
            i12 = 0;
            i13 = 0;
            i14 = 0;
        }
        if (P(this.f1451h)) {
            F(this.f1451h, i10, 0, i11, 0, this.f1458o);
            i12 = this.f1451h.getMeasuredWidth() + s(this.f1451h);
            i13 = Math.max(i13, this.f1451h.getMeasuredHeight() + t(this.f1451h));
            i14 = View.combineMeasuredStates(i14, this.f1451h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = 0 + Math.max(currentContentInsetStart, i12);
        iArr[b10 ? 1 : 0] = Math.max(0, currentContentInsetStart - i12);
        if (P(this.f1444a)) {
            F(this.f1444a, i10, max, i11, 0, this.f1458o);
            i15 = this.f1444a.getMeasuredWidth() + s(this.f1444a);
            i13 = Math.max(i13, this.f1444a.getMeasuredHeight() + t(this.f1444a));
            i14 = View.combineMeasuredStates(i14, this.f1444a.getMeasuredState());
        } else {
            i15 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max2 = max + Math.max(currentContentInsetEnd, i15);
        iArr[i20] = Math.max(0, currentContentInsetEnd - i15);
        if (P(this.f1452i)) {
            max2 += E(this.f1452i, i10, max2, i11, 0, iArr);
            i13 = Math.max(i13, this.f1452i.getMeasuredHeight() + t(this.f1452i));
            i14 = View.combineMeasuredStates(i14, this.f1452i.getMeasuredState());
        }
        if (P(this.f1448e)) {
            max2 += E(this.f1448e, i10, max2, i11, 0, iArr);
            i13 = Math.max(i13, this.f1448e.getMeasuredHeight() + t(this.f1448e));
            i14 = View.combineMeasuredStates(i14, this.f1448e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i21 = 0; i21 < childCount; i21++) {
            View childAt = getChildAt(i21);
            if (((g) childAt.getLayoutParams()).f1477b == 0 && P(childAt)) {
                max2 += E(childAt, i10, max2, i11, 0, iArr);
                i13 = Math.max(i13, childAt.getMeasuredHeight() + t(childAt));
                i14 = View.combineMeasuredStates(i14, childAt.getMeasuredState());
            }
        }
        int i22 = this.f1461r + this.f1462s;
        int i23 = this.f1459p + this.f1460q;
        if (P(this.f1445b)) {
            E(this.f1445b, i10, max2 + i23, i11, i22, iArr);
            int measuredWidth = this.f1445b.getMeasuredWidth() + s(this.f1445b);
            i16 = this.f1445b.getMeasuredHeight() + t(this.f1445b);
            i17 = View.combineMeasuredStates(i14, this.f1445b.getMeasuredState());
            i18 = measuredWidth;
        } else {
            i16 = 0;
            i17 = i14;
            i18 = 0;
        }
        if (P(this.f1446c)) {
            i18 = Math.max(i18, E(this.f1446c, i10, max2 + i23, i11, i16 + i22, iArr));
            i16 += this.f1446c.getMeasuredHeight() + t(this.f1446c);
            i17 = View.combineMeasuredStates(i17, this.f1446c.getMeasuredState());
        }
        int max3 = Math.max(i13, i16);
        int paddingLeft = max2 + i18 + getPaddingLeft() + getPaddingRight();
        int paddingTop = max3 + getPaddingTop() + getPaddingBottom();
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i10, (-16777216) & i17);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i11, i17 << 16);
        if (!O()) {
            i19 = resolveSizeAndState2;
        }
        setMeasuredDimension(resolveSizeAndState, i19);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        androidx.appcompat.view.menu.g gVar;
        MenuItem findItem;
        if (!(parcelable instanceof i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.a());
        ActionMenuView actionMenuView = this.f1444a;
        if (actionMenuView != null) {
            gVar = actionMenuView.q();
        } else {
            gVar = null;
        }
        int i10 = iVar.f1478c;
        if (i10 != 0 && this.M != null && gVar != null && (findItem = gVar.findItem(i10)) != null) {
            findItem.expandActionView();
        }
        if (iVar.f1479d) {
            H();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        h();
        g1 g1Var = this.f1463t;
        boolean z10 = true;
        if (i10 != 1) {
            z10 = false;
        }
        g1Var.f(z10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        androidx.appcompat.view.menu.i iVar;
        i iVar2 = new i(super.onSaveInstanceState());
        f fVar = this.M;
        if (fVar != null && (iVar = fVar.f1475b) != null) {
            iVar2.f1478c = iVar.getItemId();
        }
        iVar2.f1479d = B();
        return iVar2;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.B = false;
        }
        if (!this.B) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.B = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.B = false;
        }
        return true;
    }

    @Override // androidx.core.view.b0
    public void removeMenuProvider(androidx.core.view.t0 t0Var) {
        this.G.l(t0Var);
    }

    public void setBackInvokedCallbackEnabled(boolean z10) {
        if (this.S != z10) {
            this.S = z10;
            R();
        }
    }

    public void setCollapseContentDescription(int i10) {
        setCollapseContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setCollapseIcon(int i10) {
        setCollapseIcon(g.a.b(getContext(), i10));
    }

    public void setCollapsible(boolean z10) {
        this.P = z10;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f1465v) {
            this.f1465v = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f1464u) {
            this.f1464u = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i10) {
        setLogo(g.a.b(getContext(), i10));
    }

    public void setLogoDescription(int i10) {
        setLogoDescription(getContext().getText(i10));
    }

    public void setNavigationContentDescription(int i10) {
        setNavigationContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setNavigationIcon(int i10) {
        setNavigationIcon(g.a.b(getContext(), i10));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        l();
        this.f1447d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(h hVar) {
        this.I = hVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        j();
        this.f1444a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i10) {
        if (this.f1454k != i10) {
            this.f1454k = i10;
            if (i10 == 0) {
                this.f1453j = getContext();
            } else {
                this.f1453j = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setSubtitle(int i10) {
        setSubtitle(getContext().getText(i10));
    }

    public void setSubtitleTextColor(int i10) {
        setSubtitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setTitle(int i10) {
        setTitle(getContext().getText(i10));
    }

    public void setTitleMarginBottom(int i10) {
        this.f1462s = i10;
        requestLayout();
    }

    public void setTitleMarginEnd(int i10) {
        this.f1460q = i10;
        requestLayout();
    }

    public void setTitleMarginStart(int i10) {
        this.f1459p = i10;
        requestLayout();
    }

    public void setTitleMarginTop(int i10) {
        this.f1461r = i10;
        requestLayout();
    }

    public void setTitleTextColor(int i10) {
        setTitleTextColor(ColorStateList.valueOf(i10));
    }

    public boolean v() {
        f fVar = this.M;
        if (fVar != null && fVar.f1475b != null) {
            return true;
        }
        return false;
    }

    public boolean w() {
        ActionMenuView actionMenuView = this.f1444a;
        if (actionMenuView != null && actionMenuView.k()) {
            return true;
        }
        return false;
    }

    public void x(int i10) {
        getMenuInflater().inflate(i10, getMenu());
    }

    public void y() {
        Iterator<MenuItem> it2 = this.H.iterator();
        while (it2.hasNext()) {
            getMenu().removeItem(it2.next().getItemId());
        }
        G();
    }

    /* loaded from: classes.dex */
    public static class g extends a.C0016a {

        /* renamed from: b  reason: collision with root package name */
        int f1477b;

        public g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1477b = 0;
        }

        void a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public g(int i10, int i11) {
            super(i10, i11);
            this.f1477b = 0;
            this.f785a = 8388627;
        }

        public g(g gVar) {
            super((a.C0016a) gVar);
            this.f1477b = 0;
            this.f1477b = gVar.f1477b;
        }

        public g(a.C0016a c0016a) {
            super(c0016a);
            this.f1477b = 0;
        }

        public g(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1477b = 0;
            a(marginLayoutParams);
        }

        public g(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1477b = 0;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1466w = 8388627;
        this.D = new ArrayList<>();
        this.E = new ArrayList<>();
        this.F = new int[2];
        this.G = new androidx.core.view.e0(new Runnable() { // from class: androidx.appcompat.widget.q1
            @Override // java.lang.Runnable
            public final void run() {
                Toolbar.this.y();
            }
        });
        this.H = new ArrayList<>();
        this.J = new a();
        this.T = new b();
        Context context2 = getContext();
        int[] iArr = R$styleable.Toolbar;
        p1 v10 = p1.v(context2, attributeSet, iArr, i10, 0);
        androidx.core.view.g1.n0(this, context, iArr, attributeSet, v10.r(), i10, 0);
        this.f1455l = v10.n(R$styleable.Toolbar_titleTextAppearance, 0);
        this.f1456m = v10.n(R$styleable.Toolbar_subtitleTextAppearance, 0);
        this.f1466w = v10.l(R$styleable.Toolbar_android_gravity, this.f1466w);
        this.f1457n = v10.l(R$styleable.Toolbar_buttonGravity, 48);
        int e10 = v10.e(R$styleable.Toolbar_titleMargin, 0);
        int i11 = R$styleable.Toolbar_titleMargins;
        e10 = v10.s(i11) ? v10.e(i11, e10) : e10;
        this.f1462s = e10;
        this.f1461r = e10;
        this.f1460q = e10;
        this.f1459p = e10;
        int e11 = v10.e(R$styleable.Toolbar_titleMarginStart, -1);
        if (e11 >= 0) {
            this.f1459p = e11;
        }
        int e12 = v10.e(R$styleable.Toolbar_titleMarginEnd, -1);
        if (e12 >= 0) {
            this.f1460q = e12;
        }
        int e13 = v10.e(R$styleable.Toolbar_titleMarginTop, -1);
        if (e13 >= 0) {
            this.f1461r = e13;
        }
        int e14 = v10.e(R$styleable.Toolbar_titleMarginBottom, -1);
        if (e14 >= 0) {
            this.f1462s = e14;
        }
        this.f1458o = v10.f(R$styleable.Toolbar_maxButtonHeight, -1);
        int e15 = v10.e(R$styleable.Toolbar_contentInsetStart, Integer.MIN_VALUE);
        int e16 = v10.e(R$styleable.Toolbar_contentInsetEnd, Integer.MIN_VALUE);
        int f10 = v10.f(R$styleable.Toolbar_contentInsetLeft, 0);
        int f11 = v10.f(R$styleable.Toolbar_contentInsetRight, 0);
        h();
        this.f1463t.e(f10, f11);
        if (e15 != Integer.MIN_VALUE || e16 != Integer.MIN_VALUE) {
            this.f1463t.g(e15, e16);
        }
        this.f1464u = v10.e(R$styleable.Toolbar_contentInsetStartWithNavigation, Integer.MIN_VALUE);
        this.f1465v = v10.e(R$styleable.Toolbar_contentInsetEndWithActions, Integer.MIN_VALUE);
        this.f1449f = v10.g(R$styleable.Toolbar_collapseIcon);
        this.f1450g = v10.p(R$styleable.Toolbar_collapseContentDescription);
        CharSequence p10 = v10.p(R$styleable.Toolbar_title);
        if (!TextUtils.isEmpty(p10)) {
            setTitle(p10);
        }
        CharSequence p11 = v10.p(R$styleable.Toolbar_subtitle);
        if (!TextUtils.isEmpty(p11)) {
            setSubtitle(p11);
        }
        this.f1453j = getContext();
        setPopupTheme(v10.n(R$styleable.Toolbar_popupTheme, 0));
        Drawable g10 = v10.g(R$styleable.Toolbar_navigationIcon);
        if (g10 != null) {
            setNavigationIcon(g10);
        }
        CharSequence p12 = v10.p(R$styleable.Toolbar_navigationContentDescription);
        if (!TextUtils.isEmpty(p12)) {
            setNavigationContentDescription(p12);
        }
        Drawable g11 = v10.g(R$styleable.Toolbar_logo);
        if (g11 != null) {
            setLogo(g11);
        }
        CharSequence p13 = v10.p(R$styleable.Toolbar_logoDescription);
        if (!TextUtils.isEmpty(p13)) {
            setLogoDescription(p13);
        }
        int i12 = R$styleable.Toolbar_titleTextColor;
        if (v10.s(i12)) {
            setTitleTextColor(v10.c(i12));
        }
        int i13 = R$styleable.Toolbar_subtitleTextColor;
        if (v10.s(i13)) {
            setSubtitleTextColor(v10.c(i13));
        }
        int i14 = R$styleable.Toolbar_menu;
        if (v10.s(i14)) {
            x(v10.n(i14, 0));
        }
        v10.w();
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        ImageButton imageButton = this.f1451h;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            this.f1451h.setImageDrawable(drawable);
            return;
        }
        ImageButton imageButton = this.f1451h;
        if (imageButton != null) {
            imageButton.setImageDrawable(this.f1449f);
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            i();
            if (!z(this.f1448e)) {
                c(this.f1448e, true);
            }
        } else {
            ImageView imageView = this.f1448e;
            if (imageView != null && z(imageView)) {
                removeView(this.f1448e);
                this.E.remove(this.f1448e);
            }
        }
        ImageView imageView2 = this.f1448e;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            i();
        }
        ImageView imageView = this.f1448e;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            l();
        }
        ImageButton imageButton = this.f1447d;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            v1.a(this.f1447d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            l();
            if (!z(this.f1447d)) {
                c(this.f1447d, true);
            }
        } else {
            ImageButton imageButton = this.f1447d;
            if (imageButton != null && z(imageButton)) {
                removeView(this.f1447d);
                this.E.remove(this.f1447d);
            }
        }
        ImageButton imageButton2 = this.f1447d;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f1446c == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f1446c = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f1446c.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f1456m;
                if (i10 != 0) {
                    this.f1446c.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.A;
                if (colorStateList != null) {
                    this.f1446c.setTextColor(colorStateList);
                }
            }
            if (!z(this.f1446c)) {
                c(this.f1446c, true);
            }
        } else {
            TextView textView = this.f1446c;
            if (textView != null && z(textView)) {
                removeView(this.f1446c);
                this.E.remove(this.f1446c);
            }
        }
        TextView textView2 = this.f1446c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f1468y = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.A = colorStateList;
        TextView textView = this.f1446c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f1445b == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.f1445b = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f1445b.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f1455l;
                if (i10 != 0) {
                    this.f1445b.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.f1469z;
                if (colorStateList != null) {
                    this.f1445b.setTextColor(colorStateList);
                }
            }
            if (!z(this.f1445b)) {
                c(this.f1445b, true);
            }
        } else {
            TextView textView = this.f1445b;
            if (textView != null && z(textView)) {
                removeView(this.f1445b);
                this.E.remove(this.f1445b);
            }
        }
        TextView textView2 = this.f1445b;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f1467x = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f1469z = colorStateList;
        TextView textView = this.f1445b;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* loaded from: classes.dex */
    public static class i extends a1.a {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* renamed from: c  reason: collision with root package name */
        int f1478c;

        /* renamed from: d  reason: collision with root package name */
        boolean f1479d;

        /* loaded from: classes.dex */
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

        public i(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1478c = parcel.readInt();
            this.f1479d = parcel.readInt() != 0;
        }

        @Override // a1.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f1478c);
            parcel.writeInt(this.f1479d ? 1 : 0);
        }

        public i(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class f implements androidx.appcompat.view.menu.m {

        /* renamed from: a  reason: collision with root package name */
        androidx.appcompat.view.menu.g f1474a;

        /* renamed from: b  reason: collision with root package name */
        androidx.appcompat.view.menu.i f1475b;

        f() {
        }

        @Override // androidx.appcompat.view.menu.m
        public boolean d(androidx.appcompat.view.menu.g gVar, androidx.appcompat.view.menu.i iVar) {
            Toolbar.this.g();
            ViewParent parent = Toolbar.this.f1451h.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f1451h);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f1451h);
            }
            Toolbar.this.f1452i = iVar.getActionView();
            this.f1475b = iVar;
            ViewParent parent2 = Toolbar.this.f1452i.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f1452i);
                }
                g generateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                generateDefaultLayoutParams.f785a = (toolbar4.f1457n & 112) | 8388611;
                generateDefaultLayoutParams.f1477b = 2;
                toolbar4.f1452i.setLayoutParams(generateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f1452i);
            }
            Toolbar.this.I();
            Toolbar.this.requestLayout();
            iVar.r(true);
            View view = Toolbar.this.f1452i;
            if (view instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) view).onActionViewExpanded();
            }
            Toolbar.this.R();
            return true;
        }

        @Override // androidx.appcompat.view.menu.m
        public boolean g(androidx.appcompat.view.menu.r rVar) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.m
        public int getId() {
            return 0;
        }

        @Override // androidx.appcompat.view.menu.m
        public Parcelable h() {
            return null;
        }

        @Override // androidx.appcompat.view.menu.m
        public void i(boolean z10) {
            if (this.f1475b != null) {
                androidx.appcompat.view.menu.g gVar = this.f1474a;
                boolean z11 = false;
                if (gVar != null) {
                    int size = gVar.size();
                    int i10 = 0;
                    while (true) {
                        if (i10 >= size) {
                            break;
                        } else if (this.f1474a.getItem(i10) == this.f1475b) {
                            z11 = true;
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
                if (!z11) {
                    k(this.f1474a, this.f1475b);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.m
        public boolean j() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.m
        public boolean k(androidx.appcompat.view.menu.g gVar, androidx.appcompat.view.menu.i iVar) {
            View view = Toolbar.this.f1452i;
            if (view instanceof androidx.appcompat.view.c) {
                ((androidx.appcompat.view.c) view).onActionViewCollapsed();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f1452i);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f1451h);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f1452i = null;
            toolbar3.a();
            this.f1475b = null;
            Toolbar.this.requestLayout();
            iVar.r(false);
            Toolbar.this.R();
            return true;
        }

        @Override // androidx.appcompat.view.menu.m
        public void l(Context context, androidx.appcompat.view.menu.g gVar) {
            androidx.appcompat.view.menu.i iVar;
            androidx.appcompat.view.menu.g gVar2 = this.f1474a;
            if (gVar2 != null && (iVar = this.f1475b) != null) {
                gVar2.f(iVar);
            }
            this.f1474a = gVar;
        }

        @Override // androidx.appcompat.view.menu.m
        public void f(Parcelable parcelable) {
        }

        @Override // androidx.appcompat.view.menu.m
        public void c(androidx.appcompat.view.menu.g gVar, boolean z10) {
        }
    }
}

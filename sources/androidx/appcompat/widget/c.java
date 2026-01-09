package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$layout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.view.b;
import java.util.ArrayList;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ActionMenuPresenter.java */
/* loaded from: classes.dex */
public class c extends androidx.appcompat.view.menu.b implements b.a {
    RunnableC0021c A;
    private b B;
    final f C;
    int D;

    /* renamed from: k  reason: collision with root package name */
    d f1525k;

    /* renamed from: l  reason: collision with root package name */
    private Drawable f1526l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f1527m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f1528n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f1529o;

    /* renamed from: p  reason: collision with root package name */
    private int f1530p;

    /* renamed from: q  reason: collision with root package name */
    private int f1531q;

    /* renamed from: r  reason: collision with root package name */
    private int f1532r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f1533s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f1534t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f1535u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f1536v;

    /* renamed from: w  reason: collision with root package name */
    private int f1537w;

    /* renamed from: x  reason: collision with root package name */
    private final SparseBooleanArray f1538x;

    /* renamed from: y  reason: collision with root package name */
    e f1539y;

    /* renamed from: z  reason: collision with root package name */
    a f1540z;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ActionMenuPresenter.java */
    /* loaded from: classes.dex */
    public class a extends androidx.appcompat.view.menu.l {
        public a(Context context, androidx.appcompat.view.menu.r rVar, View view) {
            super(context, rVar, view, false, R$attr.actionOverflowMenuStyle);
            if (!((androidx.appcompat.view.menu.i) rVar.getItem()).l()) {
                View view2 = c.this.f1525k;
                f(view2 == null ? (View) ((androidx.appcompat.view.menu.b) c.this).f1106i : view2);
            }
            j(c.this.C);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.appcompat.view.menu.l
        public void e() {
            c cVar = c.this;
            cVar.f1540z = null;
            cVar.D = 0;
            super.e();
        }
    }

    /* compiled from: ActionMenuPresenter.java */
    /* loaded from: classes.dex */
    private class b extends ActionMenuItemView.b {
        b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.b
        public androidx.appcompat.view.menu.p a() {
            a aVar = c.this.f1540z;
            if (aVar != null) {
                return aVar.c();
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ActionMenuPresenter.java */
    /* renamed from: androidx.appcompat.widget.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0021c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private e f1543a;

        public RunnableC0021c(e eVar) {
            this.f1543a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((androidx.appcompat.view.menu.b) c.this).f1100c != null) {
                ((androidx.appcompat.view.menu.b) c.this).f1100c.d();
            }
            View view = (View) ((androidx.appcompat.view.menu.b) c.this).f1106i;
            if (view != null && view.getWindowToken() != null && this.f1543a.m()) {
                c.this.f1539y = this.f1543a;
            }
            c.this.A = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ActionMenuPresenter.java */
    /* loaded from: classes.dex */
    public class d extends AppCompatImageView implements ActionMenuView.a {

        /* compiled from: ActionMenuPresenter.java */
        /* loaded from: classes.dex */
        class a extends w0 {

            /* renamed from: j  reason: collision with root package name */
            final /* synthetic */ c f1546j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(View view, c cVar) {
                super(view);
                this.f1546j = cVar;
            }

            @Override // androidx.appcompat.widget.w0
            public androidx.appcompat.view.menu.p b() {
                e eVar = c.this.f1539y;
                if (eVar == null) {
                    return null;
                }
                return eVar.c();
            }

            @Override // androidx.appcompat.widget.w0
            public boolean c() {
                c.this.M();
                return true;
            }

            @Override // androidx.appcompat.widget.w0
            public boolean d() {
                c cVar = c.this;
                if (cVar.A != null) {
                    return false;
                }
                cVar.D();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, R$attr.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            v1.a(this, getContentDescription());
            setOnTouchListener(new a(this, c.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            c.this.M();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i10, int i11, int i12, int i13) {
            boolean frame = super.setFrame(i10, i11, i12, i13);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int max = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                androidx.core.graphics.drawable.a.l(background, paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
            }
            return frame;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ActionMenuPresenter.java */
    /* loaded from: classes.dex */
    public class e extends androidx.appcompat.view.menu.l {
        public e(Context context, androidx.appcompat.view.menu.g gVar, View view, boolean z10) {
            super(context, gVar, view, z10, R$attr.actionOverflowMenuStyle);
            h(8388613);
            j(c.this.C);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.appcompat.view.menu.l
        public void e() {
            if (((androidx.appcompat.view.menu.b) c.this).f1100c != null) {
                ((androidx.appcompat.view.menu.b) c.this).f1100c.close();
            }
            c.this.f1539y = null;
            super.e();
        }
    }

    /* compiled from: ActionMenuPresenter.java */
    /* loaded from: classes.dex */
    private class f implements m.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void c(androidx.appcompat.view.menu.g gVar, boolean z10) {
            if (gVar instanceof androidx.appcompat.view.menu.r) {
                gVar.F().e(false);
            }
            m.a o10 = c.this.o();
            if (o10 != null) {
                o10.c(gVar, z10);
            }
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean d(androidx.appcompat.view.menu.g gVar) {
            if (gVar == ((androidx.appcompat.view.menu.b) c.this).f1100c) {
                return false;
            }
            c.this.D = ((androidx.appcompat.view.menu.r) gVar).getItem().getItemId();
            m.a o10 = c.this.o();
            if (o10 == null) {
                return false;
            }
            return o10.d(gVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ActionMenuPresenter.java */
    /* loaded from: classes.dex */
    public static class g implements Parcelable {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        public int f1550a;

        /* compiled from: ActionMenuPresenter.java */
        /* loaded from: classes.dex */
        class a implements Parcelable.Creator<g> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public g[] newArray(int i10) {
                return new g[i10];
            }
        }

        g() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f1550a);
        }

        g(Parcel parcel) {
            this.f1550a = parcel.readInt();
        }
    }

    public c(Context context) {
        super(context, R$layout.abc_action_menu_layout, R$layout.abc_action_menu_item_layout);
        this.f1538x = new SparseBooleanArray();
        this.C = new f();
    }

    private View B(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f1106i;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if ((childAt instanceof n.a) && ((n.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public boolean A() {
        return D() | E();
    }

    public Drawable C() {
        d dVar = this.f1525k;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.f1527m) {
            return this.f1526l;
        }
        return null;
    }

    public boolean D() {
        androidx.appcompat.view.menu.n nVar;
        RunnableC0021c runnableC0021c = this.A;
        if (runnableC0021c != null && (nVar = this.f1106i) != null) {
            ((View) nVar).removeCallbacks(runnableC0021c);
            this.A = null;
            return true;
        }
        e eVar = this.f1539y;
        if (eVar != null) {
            eVar.b();
            return true;
        }
        return false;
    }

    public boolean E() {
        a aVar = this.f1540z;
        if (aVar != null) {
            aVar.b();
            return true;
        }
        return false;
    }

    public boolean F() {
        if (this.A == null && !G()) {
            return false;
        }
        return true;
    }

    public boolean G() {
        e eVar = this.f1539y;
        if (eVar != null && eVar.d()) {
            return true;
        }
        return false;
    }

    public void H(Configuration configuration) {
        if (!this.f1533s) {
            this.f1532r = androidx.appcompat.view.a.b(this.f1099b).d();
        }
        androidx.appcompat.view.menu.g gVar = this.f1100c;
        if (gVar != null) {
            gVar.M(true);
        }
    }

    public void I(boolean z10) {
        this.f1536v = z10;
    }

    public void J(ActionMenuView actionMenuView) {
        this.f1106i = actionMenuView;
        actionMenuView.a(this.f1100c);
    }

    public void K(Drawable drawable) {
        d dVar = this.f1525k;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
            return;
        }
        this.f1527m = true;
        this.f1526l = drawable;
    }

    public void L(boolean z10) {
        this.f1528n = z10;
        this.f1529o = true;
    }

    public boolean M() {
        androidx.appcompat.view.menu.g gVar;
        if (this.f1528n && !G() && (gVar = this.f1100c) != null && this.f1106i != null && this.A == null && !gVar.B().isEmpty()) {
            RunnableC0021c runnableC0021c = new RunnableC0021c(new e(this.f1099b, this.f1100c, this.f1525k, true));
            this.A = runnableC0021c;
            ((View) this.f1106i).post(runnableC0021c);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.b
    public void b(androidx.appcompat.view.menu.i iVar, n.a aVar) {
        aVar.c(iVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f1106i);
        if (this.B == null) {
            this.B = new b();
        }
        actionMenuItemView.setPopupCallback(this.B);
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public void c(androidx.appcompat.view.menu.g gVar, boolean z10) {
        A();
        super.c(gVar, z10);
    }

    @Override // androidx.appcompat.view.menu.m
    public void f(Parcelable parcelable) {
        int i10;
        MenuItem findItem;
        if ((parcelable instanceof g) && (i10 = ((g) parcelable).f1550a) > 0 && (findItem = this.f1100c.findItem(i10)) != null) {
            g((androidx.appcompat.view.menu.r) findItem.getSubMenu());
        }
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public boolean g(androidx.appcompat.view.menu.r rVar) {
        boolean z10 = false;
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        androidx.appcompat.view.menu.r rVar2 = rVar;
        while (rVar2.i0() != this.f1100c) {
            rVar2 = (androidx.appcompat.view.menu.r) rVar2.i0();
        }
        View B = B(rVar2.getItem());
        if (B == null) {
            return false;
        }
        this.D = rVar.getItem().getItemId();
        int size = rVar.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                break;
            }
            MenuItem item = rVar.getItem(i10);
            if (item.isVisible() && item.getIcon() != null) {
                z10 = true;
                break;
            }
            i10++;
        }
        a aVar = new a(this.f1099b, rVar, B);
        this.f1540z = aVar;
        aVar.g(z10);
        this.f1540z.k();
        super.g(rVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    public Parcelable h() {
        g gVar = new g();
        gVar.f1550a = this.D;
        return gVar;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public void i(boolean z10) {
        ArrayList<androidx.appcompat.view.menu.i> arrayList;
        super.i(z10);
        ((View) this.f1106i).requestLayout();
        androidx.appcompat.view.menu.g gVar = this.f1100c;
        boolean z11 = false;
        if (gVar != null) {
            ArrayList<androidx.appcompat.view.menu.i> u10 = gVar.u();
            int size = u10.size();
            for (int i10 = 0; i10 < size; i10++) {
                androidx.core.view.b a10 = u10.get(i10).a();
                if (a10 != null) {
                    a10.i(this);
                }
            }
        }
        androidx.appcompat.view.menu.g gVar2 = this.f1100c;
        if (gVar2 != null) {
            arrayList = gVar2.B();
        } else {
            arrayList = null;
        }
        if (this.f1528n && arrayList != null) {
            int size2 = arrayList.size();
            if (size2 == 1) {
                z11 = !arrayList.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z11 = true;
            }
        }
        if (z11) {
            if (this.f1525k == null) {
                this.f1525k = new d(this.f1098a);
            }
            ViewGroup viewGroup = (ViewGroup) this.f1525k.getParent();
            if (viewGroup != this.f1106i) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f1525k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f1106i;
                actionMenuView.addView(this.f1525k, actionMenuView.i());
            }
        } else {
            d dVar = this.f1525k;
            if (dVar != null) {
                ViewParent parent = dVar.getParent();
                androidx.appcompat.view.menu.n nVar = this.f1106i;
                if (parent == nVar) {
                    ((ViewGroup) nVar).removeView(this.f1525k);
                }
            }
        }
        ((ActionMenuView) this.f1106i).setOverflowReserved(this.f1528n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    @Override // androidx.appcompat.view.menu.m
    public boolean j() {
        ArrayList<androidx.appcompat.view.menu.i> arrayList;
        int i10;
        int i11;
        int i12;
        boolean z10;
        int i13;
        boolean z11;
        boolean z12;
        c cVar = this;
        androidx.appcompat.view.menu.g gVar = cVar.f1100c;
        View view = null;
        ?? r32 = 0;
        if (gVar != null) {
            arrayList = gVar.G();
            i10 = arrayList.size();
        } else {
            arrayList = null;
            i10 = 0;
        }
        int i14 = cVar.f1532r;
        int i15 = cVar.f1531q;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) cVar.f1106i;
        boolean z13 = false;
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < i10; i18++) {
            androidx.appcompat.view.menu.i iVar = arrayList.get(i18);
            if (iVar.o()) {
                i16++;
            } else if (iVar.n()) {
                i17++;
            } else {
                z13 = true;
            }
            if (cVar.f1536v && iVar.isActionViewExpanded()) {
                i14 = 0;
            }
        }
        if (cVar.f1528n && (z13 || i17 + i16 > i14)) {
            i14--;
        }
        int i19 = i14 - i16;
        SparseBooleanArray sparseBooleanArray = cVar.f1538x;
        sparseBooleanArray.clear();
        if (cVar.f1534t) {
            int i20 = cVar.f1537w;
            i12 = i15 / i20;
            i11 = i20 + ((i15 % i20) / i12);
        } else {
            i11 = 0;
            i12 = 0;
        }
        int i21 = 0;
        int i22 = 0;
        while (i21 < i10) {
            androidx.appcompat.view.menu.i iVar2 = arrayList.get(i21);
            if (iVar2.o()) {
                View p10 = cVar.p(iVar2, view, viewGroup);
                if (cVar.f1534t) {
                    i12 -= ActionMenuView.o(p10, i11, i12, makeMeasureSpec, r32);
                } else {
                    p10.measure(makeMeasureSpec, makeMeasureSpec);
                }
                int measuredWidth = p10.getMeasuredWidth();
                i15 -= measuredWidth;
                if (i22 == 0) {
                    i22 = measuredWidth;
                }
                int groupId = iVar2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                iVar2.u(true);
                z10 = r32;
                i13 = i10;
            } else if (iVar2.n()) {
                int groupId2 = iVar2.getGroupId();
                boolean z14 = sparseBooleanArray.get(groupId2);
                if ((i19 > 0 || z14) && i15 > 0 && (!cVar.f1534t || i12 > 0)) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z15 = z11;
                i13 = i10;
                if (z11) {
                    View p11 = cVar.p(iVar2, null, viewGroup);
                    if (cVar.f1534t) {
                        int o10 = ActionMenuView.o(p11, i11, i12, makeMeasureSpec, 0);
                        i12 -= o10;
                        if (o10 == 0) {
                            z15 = false;
                        }
                    } else {
                        p11.measure(makeMeasureSpec, makeMeasureSpec);
                    }
                    boolean z16 = z15;
                    int measuredWidth2 = p11.getMeasuredWidth();
                    i15 -= measuredWidth2;
                    if (i22 == 0) {
                        i22 = measuredWidth2;
                    }
                    if (!cVar.f1534t ? i15 + i22 > 0 : i15 >= 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z11 = z16 & z12;
                }
                if (z11 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z14) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i23 = 0; i23 < i21; i23++) {
                        androidx.appcompat.view.menu.i iVar3 = arrayList.get(i23);
                        if (iVar3.getGroupId() == groupId2) {
                            if (iVar3.l()) {
                                i19++;
                            }
                            iVar3.u(false);
                        }
                    }
                }
                if (z11) {
                    i19--;
                }
                iVar2.u(z11);
                z10 = false;
            } else {
                z10 = r32;
                i13 = i10;
                iVar2.u(z10);
            }
            i21++;
            r32 = z10;
            i10 = i13;
            view = null;
            cVar = this;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public void l(Context context, androidx.appcompat.view.menu.g gVar) {
        super.l(context, gVar);
        Resources resources = context.getResources();
        androidx.appcompat.view.a b10 = androidx.appcompat.view.a.b(context);
        if (!this.f1529o) {
            this.f1528n = b10.h();
        }
        if (!this.f1535u) {
            this.f1530p = b10.c();
        }
        if (!this.f1533s) {
            this.f1532r = b10.d();
        }
        int i10 = this.f1530p;
        if (this.f1528n) {
            if (this.f1525k == null) {
                d dVar = new d(this.f1098a);
                this.f1525k = dVar;
                if (this.f1527m) {
                    dVar.setImageDrawable(this.f1526l);
                    this.f1526l = null;
                    this.f1527m = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f1525k.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i10 -= this.f1525k.getMeasuredWidth();
        } else {
            this.f1525k = null;
        }
        this.f1531q = i10;
        this.f1537w = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.b
    public boolean n(ViewGroup viewGroup, int i10) {
        if (viewGroup.getChildAt(i10) == this.f1525k) {
            return false;
        }
        return super.n(viewGroup, i10);
    }

    @Override // androidx.appcompat.view.menu.b
    public View p(androidx.appcompat.view.menu.i iVar, View view, ViewGroup viewGroup) {
        int i10;
        View actionView = iVar.getActionView();
        if (actionView == null || iVar.j()) {
            actionView = super.p(iVar, view, viewGroup);
        }
        if (iVar.isActionViewExpanded()) {
            i10 = 8;
        } else {
            i10 = 0;
        }
        actionView.setVisibility(i10);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.b
    public androidx.appcompat.view.menu.n q(ViewGroup viewGroup) {
        androidx.appcompat.view.menu.n nVar = this.f1106i;
        androidx.appcompat.view.menu.n q10 = super.q(viewGroup);
        if (nVar != q10) {
            ((ActionMenuView) q10).setPresenter(this);
        }
        return q10;
    }

    @Override // androidx.appcompat.view.menu.b
    public boolean s(int i10, androidx.appcompat.view.menu.i iVar) {
        return iVar.l();
    }
}

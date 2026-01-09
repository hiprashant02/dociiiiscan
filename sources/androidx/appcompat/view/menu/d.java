package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R$dimen;
import androidx.appcompat.R$layout;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.a1;
import androidx.appcompat.widget.b1;
import androidx.core.view.g1;
import androidx.core.view.x;
import java.util.ArrayList;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CascadingMenuPopup.java */
/* loaded from: classes.dex */
public final class d extends k implements View.OnKeyListener, PopupWindow.OnDismissListener {
    private static final int B = R$layout.abc_cascading_menu_item_layout;
    boolean A;

    /* renamed from: b  reason: collision with root package name */
    private final Context f1111b;

    /* renamed from: c  reason: collision with root package name */
    private final int f1112c;

    /* renamed from: d  reason: collision with root package name */
    private final int f1113d;

    /* renamed from: e  reason: collision with root package name */
    private final int f1114e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f1115f;

    /* renamed from: g  reason: collision with root package name */
    final Handler f1116g;

    /* renamed from: o  reason: collision with root package name */
    private View f1124o;

    /* renamed from: p  reason: collision with root package name */
    View f1125p;

    /* renamed from: r  reason: collision with root package name */
    private boolean f1127r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f1128s;

    /* renamed from: t  reason: collision with root package name */
    private int f1129t;

    /* renamed from: u  reason: collision with root package name */
    private int f1130u;

    /* renamed from: w  reason: collision with root package name */
    private boolean f1132w;

    /* renamed from: x  reason: collision with root package name */
    private m.a f1133x;

    /* renamed from: y  reason: collision with root package name */
    ViewTreeObserver f1134y;

    /* renamed from: z  reason: collision with root package name */
    private PopupWindow.OnDismissListener f1135z;

    /* renamed from: h  reason: collision with root package name */
    private final List<g> f1117h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    final List<C0019d> f1118i = new ArrayList();

    /* renamed from: j  reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f1119j = new a();

    /* renamed from: k  reason: collision with root package name */
    private final View.OnAttachStateChangeListener f1120k = new b();

    /* renamed from: l  reason: collision with root package name */
    private final a1 f1121l = new c();

    /* renamed from: m  reason: collision with root package name */
    private int f1122m = 0;

    /* renamed from: n  reason: collision with root package name */
    private int f1123n = 0;

    /* renamed from: v  reason: collision with root package name */
    private boolean f1131v = false;

    /* renamed from: q  reason: collision with root package name */
    private int f1126q = F();

    /* compiled from: CascadingMenuPopup.java */
    /* loaded from: classes.dex */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (d.this.b() && d.this.f1118i.size() > 0 && !d.this.f1118i.get(0).f1143a.B()) {
                View view = d.this.f1125p;
                if (view != null && view.isShown()) {
                    for (C0019d c0019d : d.this.f1118i) {
                        c0019d.f1143a.a();
                    }
                    return;
                }
                d.this.dismiss();
            }
        }
    }

    /* compiled from: CascadingMenuPopup.java */
    /* loaded from: classes.dex */
    class c implements a1 {

        /* compiled from: CascadingMenuPopup.java */
        /* loaded from: classes.dex */
        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ C0019d f1139a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ MenuItem f1140b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ g f1141c;

            a(C0019d c0019d, MenuItem menuItem, g gVar) {
                this.f1139a = c0019d;
                this.f1140b = menuItem;
                this.f1141c = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0019d c0019d = this.f1139a;
                if (c0019d != null) {
                    d.this.A = true;
                    c0019d.f1144b.e(false);
                    d.this.A = false;
                }
                if (this.f1140b.isEnabled() && this.f1140b.hasSubMenu()) {
                    this.f1141c.N(this.f1140b, 4);
                }
            }
        }

        c() {
        }

        @Override // androidx.appcompat.widget.a1
        public void e(g gVar, MenuItem menuItem) {
            C0019d c0019d = null;
            d.this.f1116g.removeCallbacksAndMessages(null);
            int size = d.this.f1118i.size();
            int i10 = 0;
            while (true) {
                if (i10 < size) {
                    if (gVar == d.this.f1118i.get(i10).f1144b) {
                        break;
                    }
                    i10++;
                } else {
                    i10 = -1;
                    break;
                }
            }
            if (i10 == -1) {
                return;
            }
            int i11 = i10 + 1;
            if (i11 < d.this.f1118i.size()) {
                c0019d = d.this.f1118i.get(i11);
            }
            d.this.f1116g.postAtTime(new a(c0019d, menuItem, gVar), gVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.a1
        public void o(g gVar, MenuItem menuItem) {
            d.this.f1116g.removeCallbacksAndMessages(gVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CascadingMenuPopup.java */
    /* renamed from: androidx.appcompat.view.menu.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0019d {

        /* renamed from: a  reason: collision with root package name */
        public final b1 f1143a;

        /* renamed from: b  reason: collision with root package name */
        public final g f1144b;

        /* renamed from: c  reason: collision with root package name */
        public final int f1145c;

        public C0019d(b1 b1Var, g gVar, int i10) {
            this.f1143a = b1Var;
            this.f1144b = gVar;
            this.f1145c = i10;
        }

        public ListView a() {
            return this.f1143a.p();
        }
    }

    public d(Context context, View view, int i10, int i11, boolean z10) {
        this.f1111b = context;
        this.f1124o = view;
        this.f1113d = i10;
        this.f1114e = i11;
        this.f1115f = z10;
        Resources resources = context.getResources();
        this.f1112c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R$dimen.abc_config_prefDialogWidth));
        this.f1116g = new Handler();
    }

    private b1 B() {
        b1 b1Var = new b1(this.f1111b, null, this.f1113d, this.f1114e);
        b1Var.U(this.f1121l);
        b1Var.L(this);
        b1Var.K(this);
        b1Var.D(this.f1124o);
        b1Var.G(this.f1123n);
        b1Var.J(true);
        b1Var.I(2);
        return b1Var;
    }

    private int C(g gVar) {
        int size = this.f1118i.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (gVar == this.f1118i.get(i10).f1144b) {
                return i10;
            }
        }
        return -1;
    }

    private MenuItem D(g gVar, g gVar2) {
        int size = gVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = gVar.getItem(i10);
            if (item.hasSubMenu() && gVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    private View E(C0019d c0019d, g gVar) {
        f fVar;
        int i10;
        int firstVisiblePosition;
        MenuItem D = D(c0019d.f1144b, gVar);
        if (D == null) {
            return null;
        }
        ListView a10 = c0019d.a();
        ListAdapter adapter = a10.getAdapter();
        int i11 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            i10 = headerViewListAdapter.getHeadersCount();
            fVar = (f) headerViewListAdapter.getWrappedAdapter();
        } else {
            fVar = (f) adapter;
            i10 = 0;
        }
        int count = fVar.getCount();
        while (true) {
            if (i11 < count) {
                if (D == fVar.getItem(i11)) {
                    break;
                }
                i11++;
            } else {
                i11 = -1;
                break;
            }
        }
        if (i11 == -1 || (firstVisiblePosition = (i11 + i10) - a10.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= a10.getChildCount()) {
            return null;
        }
        return a10.getChildAt(firstVisiblePosition);
    }

    private int F() {
        if (g1.B(this.f1124o) != 1) {
            return 1;
        }
        return 0;
    }

    private int G(int i10) {
        List<C0019d> list = this.f1118i;
        ListView a10 = list.get(list.size() - 1).a();
        int[] iArr = new int[2];
        a10.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f1125p.getWindowVisibleDisplayFrame(rect);
        if (this.f1126q == 1) {
            if (iArr[0] + a10.getWidth() + i10 <= rect.right) {
                return 1;
            }
            return 0;
        } else if (iArr[0] - i10 < 0) {
            return 1;
        } else {
            return 0;
        }
    }

    private void H(g gVar) {
        C0019d c0019d;
        View view;
        boolean z10;
        int i10;
        int i11;
        int i12;
        LayoutInflater from = LayoutInflater.from(this.f1111b);
        f fVar = new f(gVar, from, this.f1115f, B);
        if (!b() && this.f1131v) {
            fVar.d(true);
        } else if (b()) {
            fVar.d(k.z(gVar));
        }
        int q10 = k.q(fVar, null, this.f1111b, this.f1112c);
        b1 B2 = B();
        B2.n(fVar);
        B2.F(q10);
        B2.G(this.f1123n);
        if (this.f1118i.size() > 0) {
            List<C0019d> list = this.f1118i;
            c0019d = list.get(list.size() - 1);
            view = E(c0019d, gVar);
        } else {
            c0019d = null;
            view = null;
        }
        if (view != null) {
            B2.V(false);
            B2.S(null);
            int G = G(q10);
            if (G == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f1126q = G;
            if (Build.VERSION.SDK_INT >= 26) {
                B2.D(view);
                i11 = 0;
                i10 = 0;
            } else {
                int[] iArr = new int[2];
                this.f1124o.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                if ((this.f1123n & 7) == 5) {
                    iArr[0] = iArr[0] + this.f1124o.getWidth();
                    iArr2[0] = iArr2[0] + view.getWidth();
                }
                i10 = iArr2[0] - iArr[0];
                i11 = iArr2[1] - iArr[1];
            }
            if ((this.f1123n & 5) == 5) {
                if (!z10) {
                    q10 = view.getWidth();
                    i12 = i10 - q10;
                }
                i12 = i10 + q10;
            } else {
                if (z10) {
                    q10 = view.getWidth();
                    i12 = i10 + q10;
                }
                i12 = i10 - q10;
            }
            B2.f(i12);
            B2.N(true);
            B2.j(i11);
        } else {
            if (this.f1127r) {
                B2.f(this.f1129t);
            }
            if (this.f1128s) {
                B2.j(this.f1130u);
            }
            B2.H(o());
        }
        this.f1118i.add(new C0019d(B2, gVar, this.f1126q));
        B2.a();
        ListView p10 = B2.p();
        p10.setOnKeyListener(this);
        if (c0019d == null && this.f1132w && gVar.z() != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R$layout.abc_popup_menu_header_item_layout, (ViewGroup) p10, false);
            frameLayout.setEnabled(false);
            ((TextView) frameLayout.findViewById(16908310)).setText(gVar.z());
            p10.addHeaderView(frameLayout, null, false);
            B2.a();
        }
    }

    @Override // androidx.appcompat.view.menu.p
    public void a() {
        boolean z10;
        if (b()) {
            return;
        }
        for (g gVar : this.f1117h) {
            H(gVar);
        }
        this.f1117h.clear();
        View view = this.f1124o;
        this.f1125p = view;
        if (view != null) {
            if (this.f1134y == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f1134y = viewTreeObserver;
            if (z10) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f1119j);
            }
            this.f1125p.addOnAttachStateChangeListener(this.f1120k);
        }
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean b() {
        if (this.f1118i.size() <= 0 || !this.f1118i.get(0).f1143a.b()) {
            return false;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    public void c(g gVar, boolean z10) {
        int C = C(gVar);
        if (C < 0) {
            return;
        }
        int i10 = C + 1;
        if (i10 < this.f1118i.size()) {
            this.f1118i.get(i10).f1144b.e(false);
        }
        C0019d remove = this.f1118i.remove(C);
        remove.f1144b.Q(this);
        if (this.A) {
            remove.f1143a.T(null);
            remove.f1143a.E(0);
        }
        remove.f1143a.dismiss();
        int size = this.f1118i.size();
        if (size > 0) {
            this.f1126q = this.f1118i.get(size - 1).f1145c;
        } else {
            this.f1126q = F();
        }
        if (size == 0) {
            dismiss();
            m.a aVar = this.f1133x;
            if (aVar != null) {
                aVar.c(gVar, true);
            }
            ViewTreeObserver viewTreeObserver = this.f1134y;
            if (viewTreeObserver != null) {
                if (viewTreeObserver.isAlive()) {
                    this.f1134y.removeGlobalOnLayoutListener(this.f1119j);
                }
                this.f1134y = null;
            }
            this.f1125p.removeOnAttachStateChangeListener(this.f1120k);
            this.f1135z.onDismiss();
        } else if (z10) {
            this.f1118i.get(0).f1144b.e(false);
        }
    }

    @Override // androidx.appcompat.view.menu.p
    public void dismiss() {
        int size = this.f1118i.size();
        if (size > 0) {
            C0019d[] c0019dArr = (C0019d[]) this.f1118i.toArray(new C0019d[size]);
            for (int i10 = size - 1; i10 >= 0; i10--) {
                C0019d c0019d = c0019dArr[i10];
                if (c0019d.f1143a.b()) {
                    c0019d.f1143a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void e(m.a aVar) {
        this.f1133x = aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean g(r rVar) {
        for (C0019d c0019d : this.f1118i) {
            if (rVar == c0019d.f1144b) {
                c0019d.a().requestFocus();
                return true;
            }
        }
        if (rVar.hasVisibleItems()) {
            m(rVar);
            m.a aVar = this.f1133x;
            if (aVar != null) {
                aVar.d(rVar);
            }
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public Parcelable h() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.m
    public void i(boolean z10) {
        for (C0019d c0019d : this.f1118i) {
            k.A(c0019d.a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean j() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k
    public void m(g gVar) {
        gVar.c(this, this.f1111b);
        if (b()) {
            H(gVar);
        } else {
            this.f1117h.add(gVar);
        }
    }

    @Override // androidx.appcompat.view.menu.k
    protected boolean n() {
        return false;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        C0019d c0019d;
        int size = this.f1118i.size();
        int i10 = 0;
        while (true) {
            if (i10 < size) {
                c0019d = this.f1118i.get(i10);
                if (!c0019d.f1143a.b()) {
                    break;
                }
                i10++;
            } else {
                c0019d = null;
                break;
            }
        }
        if (c0019d != null) {
            c0019d.f1144b.e(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1 && i10 == 82) {
            dismiss();
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.p
    public ListView p() {
        if (this.f1118i.isEmpty()) {
            return null;
        }
        List<C0019d> list = this.f1118i;
        return list.get(list.size() - 1).a();
    }

    @Override // androidx.appcompat.view.menu.k
    public void r(View view) {
        if (this.f1124o != view) {
            this.f1124o = view;
            this.f1123n = x.b(this.f1122m, g1.B(view));
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void t(boolean z10) {
        this.f1131v = z10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void u(int i10) {
        if (this.f1122m != i10) {
            this.f1122m = i10;
            this.f1123n = x.b(i10, g1.B(this.f1124o));
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void v(int i10) {
        this.f1127r = true;
        this.f1129t = i10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void w(PopupWindow.OnDismissListener onDismissListener) {
        this.f1135z = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.k
    public void x(boolean z10) {
        this.f1132w = z10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void y(int i10) {
        this.f1128s = true;
        this.f1130u = i10;
    }

    /* compiled from: CascadingMenuPopup.java */
    /* loaded from: classes.dex */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = d.this.f1134y;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    d.this.f1134y = view.getViewTreeObserver();
                }
                d dVar = d.this;
                dVar.f1134y.removeGlobalOnLayoutListener(dVar.f1119j);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void f(Parcelable parcelable) {
    }
}

package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$drawable;
import androidx.appcompat.R$id;
import androidx.appcompat.R$string;
import androidx.appcompat.R$styleable;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.b3;
import androidx.core.view.z2;
/* compiled from: ToolbarWidgetWrapper.java */
/* loaded from: classes.dex */
public class t1 implements l0 {

    /* renamed from: a  reason: collision with root package name */
    Toolbar f1753a;

    /* renamed from: b  reason: collision with root package name */
    private int f1754b;

    /* renamed from: c  reason: collision with root package name */
    private View f1755c;

    /* renamed from: d  reason: collision with root package name */
    private View f1756d;

    /* renamed from: e  reason: collision with root package name */
    private Drawable f1757e;

    /* renamed from: f  reason: collision with root package name */
    private Drawable f1758f;

    /* renamed from: g  reason: collision with root package name */
    private Drawable f1759g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f1760h;

    /* renamed from: i  reason: collision with root package name */
    CharSequence f1761i;

    /* renamed from: j  reason: collision with root package name */
    private CharSequence f1762j;

    /* renamed from: k  reason: collision with root package name */
    private CharSequence f1763k;

    /* renamed from: l  reason: collision with root package name */
    Window.Callback f1764l;

    /* renamed from: m  reason: collision with root package name */
    boolean f1765m;

    /* renamed from: n  reason: collision with root package name */
    private c f1766n;

    /* renamed from: o  reason: collision with root package name */
    private int f1767o;

    /* renamed from: p  reason: collision with root package name */
    private int f1768p;

    /* renamed from: q  reason: collision with root package name */
    private Drawable f1769q;

    /* compiled from: ToolbarWidgetWrapper.java */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final androidx.appcompat.view.menu.a f1770a;

        a() {
            this.f1770a = new androidx.appcompat.view.menu.a(t1.this.f1753a.getContext(), 0, 16908332, 0, 0, t1.this.f1761i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            t1 t1Var = t1.this;
            Window.Callback callback = t1Var.f1764l;
            if (callback != null && t1Var.f1765m) {
                callback.onMenuItemSelected(0, this.f1770a);
            }
        }
    }

    /* compiled from: ToolbarWidgetWrapper.java */
    /* loaded from: classes.dex */
    class b extends b3 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f1772a = false;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f1773b;

        b(int i10) {
            this.f1773b = i10;
        }

        @Override // androidx.core.view.b3, androidx.core.view.a3
        public void a(View view) {
            this.f1772a = true;
        }

        @Override // androidx.core.view.a3
        public void b(View view) {
            if (!this.f1772a) {
                t1.this.f1753a.setVisibility(this.f1773b);
            }
        }

        @Override // androidx.core.view.b3, androidx.core.view.a3
        public void c(View view) {
            t1.this.f1753a.setVisibility(0);
        }
    }

    public t1(Toolbar toolbar, boolean z10) {
        this(toolbar, z10, R$string.abc_action_bar_up_description, R$drawable.abc_ic_ab_back_material);
    }

    private void E(CharSequence charSequence) {
        this.f1761i = charSequence;
        if ((this.f1754b & 8) != 0) {
            this.f1753a.setTitle(charSequence);
            if (this.f1760h) {
                androidx.core.view.g1.s0(this.f1753a.getRootView(), charSequence);
            }
        }
    }

    private void F() {
        if ((this.f1754b & 4) != 0) {
            if (TextUtils.isEmpty(this.f1763k)) {
                this.f1753a.setNavigationContentDescription(this.f1768p);
            } else {
                this.f1753a.setNavigationContentDescription(this.f1763k);
            }
        }
    }

    private void G() {
        if ((this.f1754b & 4) != 0) {
            Toolbar toolbar = this.f1753a;
            Drawable drawable = this.f1759g;
            if (drawable == null) {
                drawable = this.f1769q;
            }
            toolbar.setNavigationIcon(drawable);
            return;
        }
        this.f1753a.setNavigationIcon((Drawable) null);
    }

    private void H() {
        Drawable drawable;
        int i10 = this.f1754b;
        if ((i10 & 2) != 0) {
            if ((i10 & 1) != 0) {
                drawable = this.f1758f;
                if (drawable == null) {
                    drawable = this.f1757e;
                }
            } else {
                drawable = this.f1757e;
            }
        } else {
            drawable = null;
        }
        this.f1753a.setLogo(drawable);
    }

    private int y() {
        if (this.f1753a.getNavigationIcon() != null) {
            this.f1769q = this.f1753a.getNavigationIcon();
            return 15;
        }
        return 11;
    }

    public void A(int i10) {
        if (i10 == this.f1768p) {
            return;
        }
        this.f1768p = i10;
        if (TextUtils.isEmpty(this.f1753a.getNavigationContentDescription())) {
            o(this.f1768p);
        }
    }

    public void B(Drawable drawable) {
        this.f1758f = drawable;
        H();
    }

    public void C(CharSequence charSequence) {
        this.f1763k = charSequence;
        F();
    }

    public void D(CharSequence charSequence) {
        this.f1762j = charSequence;
        if ((this.f1754b & 8) != 0) {
            this.f1753a.setSubtitle(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.l0
    public boolean a() {
        return this.f1753a.d();
    }

    @Override // androidx.appcompat.widget.l0
    public boolean b() {
        return this.f1753a.w();
    }

    @Override // androidx.appcompat.widget.l0
    public boolean c() {
        return this.f1753a.Q();
    }

    @Override // androidx.appcompat.widget.l0
    public void collapseActionView() {
        this.f1753a.e();
    }

    @Override // androidx.appcompat.widget.l0
    public void d(Menu menu, m.a aVar) {
        if (this.f1766n == null) {
            c cVar = new c(this.f1753a.getContext());
            this.f1766n = cVar;
            cVar.r(R$id.action_menu_presenter);
        }
        this.f1766n.e(aVar);
        this.f1753a.K((androidx.appcompat.view.menu.g) menu, this.f1766n);
    }

    @Override // androidx.appcompat.widget.l0
    public boolean e() {
        return this.f1753a.B();
    }

    @Override // androidx.appcompat.widget.l0
    public void f() {
        this.f1765m = true;
    }

    @Override // androidx.appcompat.widget.l0
    public boolean g() {
        return this.f1753a.A();
    }

    @Override // androidx.appcompat.widget.l0
    public Context getContext() {
        return this.f1753a.getContext();
    }

    @Override // androidx.appcompat.widget.l0
    public CharSequence getTitle() {
        return this.f1753a.getTitle();
    }

    @Override // androidx.appcompat.widget.l0
    public boolean h() {
        return this.f1753a.v();
    }

    @Override // androidx.appcompat.widget.l0
    public void i(int i10) {
        View view;
        int i11 = this.f1754b ^ i10;
        this.f1754b = i10;
        if (i11 != 0) {
            if ((i11 & 4) != 0) {
                if ((i10 & 4) != 0) {
                    F();
                }
                G();
            }
            if ((i11 & 3) != 0) {
                H();
            }
            if ((i11 & 8) != 0) {
                if ((i10 & 8) != 0) {
                    this.f1753a.setTitle(this.f1761i);
                    this.f1753a.setSubtitle(this.f1762j);
                } else {
                    this.f1753a.setTitle((CharSequence) null);
                    this.f1753a.setSubtitle((CharSequence) null);
                }
            }
            if ((i11 & 16) != 0 && (view = this.f1756d) != null) {
                if ((i10 & 16) != 0) {
                    this.f1753a.addView(view);
                } else {
                    this.f1753a.removeView(view);
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.l0
    public Menu j() {
        return this.f1753a.getMenu();
    }

    @Override // androidx.appcompat.widget.l0
    public int k() {
        return this.f1767o;
    }

    @Override // androidx.appcompat.widget.l0
    public z2 l(int i10, long j10) {
        float f10;
        z2 e10 = androidx.core.view.g1.e(this.f1753a);
        if (i10 == 0) {
            f10 = 1.0f;
        } else {
            f10 = 0.0f;
        }
        return e10.b(f10).g(j10).i(new b(i10));
    }

    @Override // androidx.appcompat.widget.l0
    public ViewGroup m() {
        return this.f1753a;
    }

    @Override // androidx.appcompat.widget.l0
    public void o(int i10) {
        String string;
        if (i10 == 0) {
            string = null;
        } else {
            string = getContext().getString(i10);
        }
        C(string);
    }

    @Override // androidx.appcompat.widget.l0
    public void p() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.l0
    public void q(boolean z10) {
        this.f1753a.setCollapsible(z10);
    }

    @Override // androidx.appcompat.widget.l0
    public void r() {
        this.f1753a.f();
    }

    @Override // androidx.appcompat.widget.l0
    public void s(h1 h1Var) {
        View view = this.f1755c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f1753a;
            if (parent == toolbar) {
                toolbar.removeView(this.f1755c);
            }
        }
        this.f1755c = h1Var;
        if (h1Var != null && this.f1767o == 2) {
            this.f1753a.addView(h1Var, 0);
            Toolbar.g gVar = (Toolbar.g) this.f1755c.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) gVar).width = -2;
            ((ViewGroup.MarginLayoutParams) gVar).height = -2;
            gVar.f785a = 8388691;
            h1Var.setAllowCollapse(true);
        }
    }

    @Override // androidx.appcompat.widget.l0
    public void setIcon(int i10) {
        setIcon(i10 != 0 ? g.a.b(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.l0
    public void setTitle(CharSequence charSequence) {
        this.f1760h = true;
        E(charSequence);
    }

    @Override // androidx.appcompat.widget.l0
    public void setVisibility(int i10) {
        this.f1753a.setVisibility(i10);
    }

    @Override // androidx.appcompat.widget.l0
    public void setWindowCallback(Window.Callback callback) {
        this.f1764l = callback;
    }

    @Override // androidx.appcompat.widget.l0
    public void setWindowTitle(CharSequence charSequence) {
        if (!this.f1760h) {
            E(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.l0
    public void t(int i10) {
        Drawable drawable;
        if (i10 != 0) {
            drawable = g.a.b(getContext(), i10);
        } else {
            drawable = null;
        }
        B(drawable);
    }

    @Override // androidx.appcompat.widget.l0
    public void u(m.a aVar, g.a aVar2) {
        this.f1753a.L(aVar, aVar2);
    }

    @Override // androidx.appcompat.widget.l0
    public int v() {
        return this.f1754b;
    }

    @Override // androidx.appcompat.widget.l0
    public void w() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.l0
    public void x(Drawable drawable) {
        this.f1759g = drawable;
        G();
    }

    public void z(View view) {
        View view2 = this.f1756d;
        if (view2 != null && (this.f1754b & 16) != 0) {
            this.f1753a.removeView(view2);
        }
        this.f1756d = view;
        if (view != null && (this.f1754b & 16) != 0) {
            this.f1753a.addView(view);
        }
    }

    public t1(Toolbar toolbar, boolean z10, int i10, int i11) {
        Drawable drawable;
        this.f1767o = 0;
        this.f1768p = 0;
        this.f1753a = toolbar;
        this.f1761i = toolbar.getTitle();
        this.f1762j = toolbar.getSubtitle();
        this.f1760h = this.f1761i != null;
        this.f1759g = toolbar.getNavigationIcon();
        p1 v10 = p1.v(toolbar.getContext(), null, R$styleable.ActionBar, R$attr.actionBarStyle, 0);
        this.f1769q = v10.g(R$styleable.ActionBar_homeAsUpIndicator);
        if (z10) {
            CharSequence p10 = v10.p(R$styleable.ActionBar_title);
            if (!TextUtils.isEmpty(p10)) {
                setTitle(p10);
            }
            CharSequence p11 = v10.p(R$styleable.ActionBar_subtitle);
            if (!TextUtils.isEmpty(p11)) {
                D(p11);
            }
            Drawable g10 = v10.g(R$styleable.ActionBar_logo);
            if (g10 != null) {
                B(g10);
            }
            Drawable g11 = v10.g(R$styleable.ActionBar_icon);
            if (g11 != null) {
                setIcon(g11);
            }
            if (this.f1759g == null && (drawable = this.f1769q) != null) {
                x(drawable);
            }
            i(v10.k(R$styleable.ActionBar_displayOptions, 0));
            int n10 = v10.n(R$styleable.ActionBar_customNavigationLayout, 0);
            if (n10 != 0) {
                z(LayoutInflater.from(this.f1753a.getContext()).inflate(n10, (ViewGroup) this.f1753a, false));
                i(this.f1754b | 16);
            }
            int m10 = v10.m(R$styleable.ActionBar_height, 0);
            if (m10 > 0) {
                ViewGroup.LayoutParams layoutParams = this.f1753a.getLayoutParams();
                layoutParams.height = m10;
                this.f1753a.setLayoutParams(layoutParams);
            }
            int e10 = v10.e(R$styleable.ActionBar_contentInsetStart, -1);
            int e11 = v10.e(R$styleable.ActionBar_contentInsetEnd, -1);
            if (e10 >= 0 || e11 >= 0) {
                this.f1753a.J(Math.max(e10, 0), Math.max(e11, 0));
            }
            int n11 = v10.n(R$styleable.ActionBar_titleTextStyle, 0);
            if (n11 != 0) {
                Toolbar toolbar2 = this.f1753a;
                toolbar2.N(toolbar2.getContext(), n11);
            }
            int n12 = v10.n(R$styleable.ActionBar_subtitleTextStyle, 0);
            if (n12 != 0) {
                Toolbar toolbar3 = this.f1753a;
                toolbar3.M(toolbar3.getContext(), n12);
            }
            int n13 = v10.n(R$styleable.ActionBar_popupTheme, 0);
            if (n13 != 0) {
                this.f1753a.setPopupTheme(n13);
            }
        } else {
            this.f1754b = y();
        }
        v10.w();
        A(i10);
        this.f1763k = this.f1753a.getNavigationContentDescription();
        this.f1753a.setNavigationOnClickListener(new a());
    }

    @Override // androidx.appcompat.widget.l0
    public void setIcon(Drawable drawable) {
        this.f1757e = drawable;
        H();
    }

    @Override // androidx.appcompat.widget.l0
    public void n(boolean z10) {
    }
}

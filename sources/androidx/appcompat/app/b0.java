package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$id;
import androidx.appcompat.R$styleable;
import androidx.appcompat.app.a;
import androidx.appcompat.view.b;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.h1;
import androidx.appcompat.widget.l0;
import androidx.core.view.a3;
import androidx.core.view.b3;
import androidx.core.view.c3;
import androidx.core.view.g1;
import androidx.core.view.z2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
/* compiled from: WindowDecorActionBar.java */
/* loaded from: classes.dex */
public class b0 extends androidx.appcompat.app.a implements ActionBarOverlayLayout.d {
    private static final Interpolator E = new AccelerateInterpolator();
    private static final Interpolator F = new DecelerateInterpolator();
    boolean A;

    /* renamed from: a  reason: collision with root package name */
    Context f807a;

    /* renamed from: b  reason: collision with root package name */
    private Context f808b;

    /* renamed from: c  reason: collision with root package name */
    private Activity f809c;

    /* renamed from: d  reason: collision with root package name */
    ActionBarOverlayLayout f810d;

    /* renamed from: e  reason: collision with root package name */
    ActionBarContainer f811e;

    /* renamed from: f  reason: collision with root package name */
    l0 f812f;

    /* renamed from: g  reason: collision with root package name */
    ActionBarContextView f813g;

    /* renamed from: h  reason: collision with root package name */
    View f814h;

    /* renamed from: i  reason: collision with root package name */
    h1 f815i;

    /* renamed from: l  reason: collision with root package name */
    private boolean f818l;

    /* renamed from: m  reason: collision with root package name */
    d f819m;

    /* renamed from: n  reason: collision with root package name */
    androidx.appcompat.view.b f820n;

    /* renamed from: o  reason: collision with root package name */
    b.a f821o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f822p;

    /* renamed from: r  reason: collision with root package name */
    private boolean f824r;

    /* renamed from: u  reason: collision with root package name */
    boolean f827u;

    /* renamed from: v  reason: collision with root package name */
    boolean f828v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f829w;

    /* renamed from: y  reason: collision with root package name */
    androidx.appcompat.view.h f831y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f832z;

    /* renamed from: j  reason: collision with root package name */
    private ArrayList<Object> f816j = new ArrayList<>();

    /* renamed from: k  reason: collision with root package name */
    private int f817k = -1;

    /* renamed from: q  reason: collision with root package name */
    private ArrayList<a.b> f823q = new ArrayList<>();

    /* renamed from: s  reason: collision with root package name */
    private int f825s = 0;

    /* renamed from: t  reason: collision with root package name */
    boolean f826t = true;

    /* renamed from: x  reason: collision with root package name */
    private boolean f830x = true;
    final a3 B = new a();
    final a3 C = new b();
    final c3 D = new c();

    /* compiled from: WindowDecorActionBar.java */
    /* loaded from: classes.dex */
    class a extends b3 {
        a() {
        }

        @Override // androidx.core.view.a3
        public void b(View view) {
            View view2;
            b0 b0Var = b0.this;
            if (b0Var.f826t && (view2 = b0Var.f814h) != null) {
                view2.setTranslationY(0.0f);
                b0.this.f811e.setTranslationY(0.0f);
            }
            b0.this.f811e.setVisibility(8);
            b0.this.f811e.setTransitioning(false);
            b0 b0Var2 = b0.this;
            b0Var2.f831y = null;
            b0Var2.F();
            ActionBarOverlayLayout actionBarOverlayLayout = b0.this.f810d;
            if (actionBarOverlayLayout != null) {
                g1.m0(actionBarOverlayLayout);
            }
        }
    }

    /* compiled from: WindowDecorActionBar.java */
    /* loaded from: classes.dex */
    class b extends b3 {
        b() {
        }

        @Override // androidx.core.view.a3
        public void b(View view) {
            b0 b0Var = b0.this;
            b0Var.f831y = null;
            b0Var.f811e.requestLayout();
        }
    }

    /* compiled from: WindowDecorActionBar.java */
    /* loaded from: classes.dex */
    class c implements c3 {
        c() {
        }

        @Override // androidx.core.view.c3
        public void a(View view) {
            ((View) b0.this.f811e.getParent()).invalidate();
        }
    }

    /* compiled from: WindowDecorActionBar.java */
    /* loaded from: classes.dex */
    public class d extends androidx.appcompat.view.b implements g.a {

        /* renamed from: c  reason: collision with root package name */
        private final Context f836c;

        /* renamed from: d  reason: collision with root package name */
        private final androidx.appcompat.view.menu.g f837d;

        /* renamed from: e  reason: collision with root package name */
        private b.a f838e;

        /* renamed from: f  reason: collision with root package name */
        private WeakReference<View> f839f;

        public d(Context context, b.a aVar) {
            this.f836c = context;
            this.f838e = aVar;
            androidx.appcompat.view.menu.g W = new androidx.appcompat.view.menu.g(context).W(1);
            this.f837d = W;
            W.V(this);
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            b.a aVar = this.f838e;
            if (aVar != null) {
                return aVar.onActionItemClicked(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void b(androidx.appcompat.view.menu.g gVar) {
            if (this.f838e == null) {
                return;
            }
            k();
            b0.this.f813g.l();
        }

        @Override // androidx.appcompat.view.b
        public void c() {
            b0 b0Var = b0.this;
            if (b0Var.f819m != this) {
                return;
            }
            if (!b0.E(b0Var.f827u, b0Var.f828v, false)) {
                b0 b0Var2 = b0.this;
                b0Var2.f820n = this;
                b0Var2.f821o = this.f838e;
            } else {
                this.f838e.onDestroyActionMode(this);
            }
            this.f838e = null;
            b0.this.D(false);
            b0.this.f813g.g();
            b0 b0Var3 = b0.this;
            b0Var3.f810d.setHideOnContentScrollEnabled(b0Var3.A);
            b0.this.f819m = null;
        }

        @Override // androidx.appcompat.view.b
        public View d() {
            WeakReference<View> weakReference = this.f839f;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.b
        public Menu e() {
            return this.f837d;
        }

        @Override // androidx.appcompat.view.b
        public MenuInflater f() {
            return new androidx.appcompat.view.g(this.f836c);
        }

        @Override // androidx.appcompat.view.b
        public CharSequence g() {
            return b0.this.f813g.getSubtitle();
        }

        @Override // androidx.appcompat.view.b
        public CharSequence i() {
            return b0.this.f813g.getTitle();
        }

        @Override // androidx.appcompat.view.b
        public void k() {
            if (b0.this.f819m != this) {
                return;
            }
            this.f837d.h0();
            try {
                this.f838e.onPrepareActionMode(this, this.f837d);
            } finally {
                this.f837d.g0();
            }
        }

        @Override // androidx.appcompat.view.b
        public boolean l() {
            return b0.this.f813g.j();
        }

        @Override // androidx.appcompat.view.b
        public void m(View view) {
            b0.this.f813g.setCustomView(view);
            this.f839f = new WeakReference<>(view);
        }

        @Override // androidx.appcompat.view.b
        public void n(int i10) {
            o(b0.this.f807a.getResources().getString(i10));
        }

        @Override // androidx.appcompat.view.b
        public void o(CharSequence charSequence) {
            b0.this.f813g.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void q(int i10) {
            r(b0.this.f807a.getResources().getString(i10));
        }

        @Override // androidx.appcompat.view.b
        public void r(CharSequence charSequence) {
            b0.this.f813g.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void s(boolean z10) {
            super.s(z10);
            b0.this.f813g.setTitleOptional(z10);
        }

        public boolean t() {
            this.f837d.h0();
            try {
                return this.f838e.onCreateActionMode(this, this.f837d);
            } finally {
                this.f837d.g0();
            }
        }
    }

    public b0(Activity activity, boolean z10) {
        this.f809c = activity;
        View decorView = activity.getWindow().getDecorView();
        L(decorView);
        if (z10) {
            return;
        }
        this.f814h = decorView.findViewById(16908290);
    }

    static boolean E(boolean z10, boolean z11, boolean z12) {
        if (z12) {
            return true;
        }
        if (!z10 && !z11) {
            return true;
        }
        return false;
    }

    private l0 I(View view) {
        String str;
        if (view instanceof l0) {
            return (l0) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Can't make a decor toolbar out of ");
        if (view != null) {
            str = view.getClass().getSimpleName();
        } else {
            str = "null";
        }
        sb2.append(str);
        throw new IllegalStateException(sb2.toString());
    }

    private void K() {
        if (this.f829w) {
            this.f829w = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f810d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            S(false);
        }
    }

    private void L(View view) {
        boolean z10;
        boolean z11;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(R$id.decor_content_parent);
        this.f810d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f812f = I(view.findViewById(R$id.action_bar));
        this.f813g = (ActionBarContextView) view.findViewById(R$id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(R$id.action_bar_container);
        this.f811e = actionBarContainer;
        l0 l0Var = this.f812f;
        if (l0Var != null && this.f813g != null && actionBarContainer != null) {
            this.f807a = l0Var.getContext();
            if ((this.f812f.v() & 4) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.f818l = true;
            }
            androidx.appcompat.view.a b10 = androidx.appcompat.view.a.b(this.f807a);
            if (!b10.a() && !z10) {
                z11 = false;
            } else {
                z11 = true;
            }
            w(z11);
            O(b10.g());
            TypedArray obtainStyledAttributes = this.f807a.obtainStyledAttributes(null, R$styleable.ActionBar, R$attr.actionBarStyle, 0);
            if (obtainStyledAttributes.getBoolean(R$styleable.ActionBar_hideOnContentScroll, false)) {
                P(true);
            }
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R$styleable.ActionBar_elevation, 0);
            if (dimensionPixelSize != 0) {
                N(dimensionPixelSize);
            }
            obtainStyledAttributes.recycle();
            return;
        }
        throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
    }

    private void O(boolean z10) {
        boolean z11;
        boolean z12;
        this.f824r = z10;
        if (!z10) {
            this.f812f.s(null);
            this.f811e.setTabContainer(this.f815i);
        } else {
            this.f811e.setTabContainer(null);
            this.f812f.s(this.f815i);
        }
        boolean z13 = true;
        if (J() == 2) {
            z11 = true;
        } else {
            z11 = false;
        }
        h1 h1Var = this.f815i;
        if (h1Var != null) {
            if (z11) {
                h1Var.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.f810d;
                if (actionBarOverlayLayout != null) {
                    g1.m0(actionBarOverlayLayout);
                }
            } else {
                h1Var.setVisibility(8);
            }
        }
        l0 l0Var = this.f812f;
        if (!this.f824r && z11) {
            z12 = true;
        } else {
            z12 = false;
        }
        l0Var.q(z12);
        ActionBarOverlayLayout actionBarOverlayLayout2 = this.f810d;
        if (this.f824r || !z11) {
            z13 = false;
        }
        actionBarOverlayLayout2.setHasNonEmbeddedTabs(z13);
    }

    private boolean Q() {
        return g1.T(this.f811e);
    }

    private void R() {
        if (!this.f829w) {
            this.f829w = true;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f810d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(true);
            }
            S(false);
        }
    }

    private void S(boolean z10) {
        if (E(this.f827u, this.f828v, this.f829w)) {
            if (!this.f830x) {
                this.f830x = true;
                H(z10);
            }
        } else if (this.f830x) {
            this.f830x = false;
            G(z10);
        }
    }

    @Override // androidx.appcompat.app.a
    public void A(CharSequence charSequence) {
        this.f812f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void B() {
        if (this.f827u) {
            this.f827u = false;
            S(false);
        }
    }

    @Override // androidx.appcompat.app.a
    public androidx.appcompat.view.b C(b.a aVar) {
        d dVar = this.f819m;
        if (dVar != null) {
            dVar.c();
        }
        this.f810d.setHideOnContentScrollEnabled(false);
        this.f813g.k();
        d dVar2 = new d(this.f813g.getContext(), aVar);
        if (dVar2.t()) {
            this.f819m = dVar2;
            dVar2.k();
            this.f813g.h(dVar2);
            D(true);
            return dVar2;
        }
        return null;
    }

    public void D(boolean z10) {
        z2 l10;
        z2 f10;
        if (z10) {
            R();
        } else {
            K();
        }
        if (Q()) {
            if (z10) {
                f10 = this.f812f.l(4, 100L);
                l10 = this.f813g.f(0, 200L);
            } else {
                l10 = this.f812f.l(0, 200L);
                f10 = this.f813g.f(8, 100L);
            }
            androidx.appcompat.view.h hVar = new androidx.appcompat.view.h();
            hVar.d(f10, l10);
            hVar.h();
        } else if (z10) {
            this.f812f.setVisibility(4);
            this.f813g.setVisibility(0);
        } else {
            this.f812f.setVisibility(0);
            this.f813g.setVisibility(8);
        }
    }

    void F() {
        b.a aVar = this.f821o;
        if (aVar != null) {
            aVar.onDestroyActionMode(this.f820n);
            this.f820n = null;
            this.f821o = null;
        }
    }

    public void G(boolean z10) {
        View view;
        int[] iArr;
        androidx.appcompat.view.h hVar = this.f831y;
        if (hVar != null) {
            hVar.a();
        }
        if (this.f825s == 0 && (this.f832z || z10)) {
            this.f811e.setAlpha(1.0f);
            this.f811e.setTransitioning(true);
            androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
            float f10 = -this.f811e.getHeight();
            if (z10) {
                this.f811e.getLocationInWindow(new int[]{0, 0});
                f10 -= iArr[1];
            }
            z2 n10 = g1.e(this.f811e).n(f10);
            n10.l(this.D);
            hVar2.c(n10);
            if (this.f826t && (view = this.f814h) != null) {
                hVar2.c(g1.e(view).n(f10));
            }
            hVar2.f(E);
            hVar2.e(250L);
            hVar2.g(this.B);
            this.f831y = hVar2;
            hVar2.h();
            return;
        }
        this.B.b(null);
    }

    public void H(boolean z10) {
        View view;
        View view2;
        int[] iArr;
        androidx.appcompat.view.h hVar = this.f831y;
        if (hVar != null) {
            hVar.a();
        }
        this.f811e.setVisibility(0);
        if (this.f825s == 0 && (this.f832z || z10)) {
            this.f811e.setTranslationY(0.0f);
            float f10 = -this.f811e.getHeight();
            if (z10) {
                this.f811e.getLocationInWindow(new int[]{0, 0});
                f10 -= iArr[1];
            }
            this.f811e.setTranslationY(f10);
            androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
            z2 n10 = g1.e(this.f811e).n(0.0f);
            n10.l(this.D);
            hVar2.c(n10);
            if (this.f826t && (view2 = this.f814h) != null) {
                view2.setTranslationY(f10);
                hVar2.c(g1.e(this.f814h).n(0.0f));
            }
            hVar2.f(F);
            hVar2.e(250L);
            hVar2.g(this.C);
            this.f831y = hVar2;
            hVar2.h();
        } else {
            this.f811e.setAlpha(1.0f);
            this.f811e.setTranslationY(0.0f);
            if (this.f826t && (view = this.f814h) != null) {
                view.setTranslationY(0.0f);
            }
            this.C.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f810d;
        if (actionBarOverlayLayout != null) {
            g1.m0(actionBarOverlayLayout);
        }
    }

    public int J() {
        return this.f812f.k();
    }

    public void M(int i10, int i11) {
        int v10 = this.f812f.v();
        if ((i11 & 4) != 0) {
            this.f818l = true;
        }
        this.f812f.i((i10 & i11) | ((~i11) & v10));
    }

    public void N(float f10) {
        g1.x0(this.f811e, f10);
    }

    public void P(boolean z10) {
        if (z10 && !this.f810d.w()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.A = z10;
        this.f810d.setHideOnContentScrollEnabled(z10);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a() {
        if (this.f828v) {
            this.f828v = false;
            S(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c(boolean z10) {
        this.f826t = z10;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d() {
        if (!this.f828v) {
            this.f828v = true;
            S(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e() {
        androidx.appcompat.view.h hVar = this.f831y;
        if (hVar != null) {
            hVar.a();
            this.f831y = null;
        }
    }

    @Override // androidx.appcompat.app.a
    public boolean g() {
        l0 l0Var = this.f812f;
        if (l0Var != null && l0Var.h()) {
            this.f812f.collapseActionView();
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.a
    public void h(boolean z10) {
        if (z10 == this.f822p) {
            return;
        }
        this.f822p = z10;
        int size = this.f823q.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f823q.get(i10).a(z10);
        }
    }

    @Override // androidx.appcompat.app.a
    public int i() {
        return this.f812f.v();
    }

    @Override // androidx.appcompat.app.a
    public Context j() {
        if (this.f808b == null) {
            TypedValue typedValue = new TypedValue();
            this.f807a.getTheme().resolveAttribute(R$attr.actionBarWidgetTheme, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                this.f808b = new ContextThemeWrapper(this.f807a, i10);
            } else {
                this.f808b = this.f807a;
            }
        }
        return this.f808b;
    }

    @Override // androidx.appcompat.app.a
    public void k() {
        if (!this.f827u) {
            this.f827u = true;
            S(false);
        }
    }

    @Override // androidx.appcompat.app.a
    public void m(Configuration configuration) {
        O(androidx.appcompat.view.a.b(this.f807a).g());
    }

    @Override // androidx.appcompat.app.a
    public boolean o(int i10, KeyEvent keyEvent) {
        Menu e10;
        int i11;
        d dVar = this.f819m;
        if (dVar == null || (e10 = dVar.e()) == null) {
            return false;
        }
        if (keyEvent != null) {
            i11 = keyEvent.getDeviceId();
        } else {
            i11 = -1;
        }
        boolean z10 = true;
        if (KeyCharacterMap.load(i11).getKeyboardType() == 1) {
            z10 = false;
        }
        e10.setQwertyMode(z10);
        return e10.performShortcut(i10, keyEvent, 0);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void onWindowVisibilityChanged(int i10) {
        this.f825s = i10;
    }

    @Override // androidx.appcompat.app.a
    public void r(boolean z10) {
        if (!this.f818l) {
            s(z10);
        }
    }

    @Override // androidx.appcompat.app.a
    public void s(boolean z10) {
        int i10;
        if (z10) {
            i10 = 4;
        } else {
            i10 = 0;
        }
        M(i10, 4);
    }

    @Override // androidx.appcompat.app.a
    public void t(boolean z10) {
        int i10;
        if (z10) {
            i10 = 8;
        } else {
            i10 = 0;
        }
        M(i10, 8);
    }

    @Override // androidx.appcompat.app.a
    public void u(int i10) {
        this.f812f.o(i10);
    }

    @Override // androidx.appcompat.app.a
    public void v(Drawable drawable) {
        this.f812f.x(drawable);
    }

    @Override // androidx.appcompat.app.a
    public void w(boolean z10) {
        this.f812f.n(z10);
    }

    @Override // androidx.appcompat.app.a
    public void x(boolean z10) {
        androidx.appcompat.view.h hVar;
        this.f832z = z10;
        if (!z10 && (hVar = this.f831y) != null) {
            hVar.a();
        }
    }

    @Override // androidx.appcompat.app.a
    public void y(int i10) {
        z(this.f807a.getString(i10));
    }

    @Override // androidx.appcompat.app.a
    public void z(CharSequence charSequence) {
        this.f812f.setTitle(charSequence);
    }

    public b0(Dialog dialog) {
        L(dialog.getWindow().getDecorView());
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b() {
    }
}

package jh;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mikepenz.materialdrawer.R$attr;
import com.mikepenz.materialdrawer.R$color;
import com.mikepenz.materialdrawer.R$drawable;
import com.mikepenz.materialdrawer.R$id;
import com.mikepenz.materialdrawer.R$layout;
import com.mikepenz.materialdrawer.R$string;
import com.mikepenz.materialize.view.ScrimInsetsRelativeLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import jh.b;
import sg.m;
import xg.k;
/* compiled from: DrawerBuilder.java */
/* loaded from: classes2.dex */
public class c {
    protected boolean A;
    protected boolean B;
    protected androidx.appcompat.app.b C;
    protected boolean D;
    protected View E;
    protected boolean F;
    protected boolean G;
    protected kh.c H;
    protected View I;
    protected boolean J;
    protected View K;
    protected boolean L;
    protected boolean M;
    protected ViewGroup N;
    protected boolean O;
    protected View P;
    protected boolean Q;
    protected boolean R;
    protected boolean S;
    protected int T;
    protected long U;
    protected RecyclerView V;
    protected boolean W;
    protected sg.b<mh.a> X;
    protected tg.c<mh.a, mh.a> Y;
    protected tg.c<mh.a, mh.a> Z;

    /* renamed from: a0  reason: collision with root package name */
    protected tg.c<mh.a, mh.a> f47170a0;

    /* renamed from: b0  reason: collision with root package name */
    protected vg.a<mh.a> f47172b0;

    /* renamed from: c0  reason: collision with root package name */
    protected RecyclerView.Adapter f47174c0;

    /* renamed from: d  reason: collision with root package name */
    protected Activity f47175d;

    /* renamed from: d0  reason: collision with root package name */
    protected RecyclerView.l f47176d0;

    /* renamed from: e  reason: collision with root package name */
    protected RecyclerView.o f47177e;

    /* renamed from: e0  reason: collision with root package name */
    protected boolean f47178e0;

    /* renamed from: f  reason: collision with root package name */
    protected ViewGroup f47179f;

    /* renamed from: f0  reason: collision with root package name */
    protected List<mh.a> f47180f0;

    /* renamed from: g  reason: collision with root package name */
    protected ph.a f47181g;

    /* renamed from: g0  reason: collision with root package name */
    protected boolean f47182g0;

    /* renamed from: h  reason: collision with root package name */
    public final zg.b f47183h;

    /* renamed from: h0  reason: collision with root package name */
    protected int f47184h0;

    /* renamed from: i  reason: collision with root package name */
    protected boolean f47185i;

    /* renamed from: i0  reason: collision with root package name */
    protected int f47186i0;

    /* renamed from: j  reason: collision with root package name */
    protected Boolean f47187j;

    /* renamed from: j0  reason: collision with root package name */
    protected b.InterfaceC0599b f47188j0;

    /* renamed from: k  reason: collision with root package name */
    private boolean f47189k;

    /* renamed from: k0  reason: collision with root package name */
    protected b.a f47190k0;

    /* renamed from: l  reason: collision with root package name */
    protected Toolbar f47191l;

    /* renamed from: l0  reason: collision with root package name */
    protected b.c f47192l0;

    /* renamed from: m  reason: collision with root package name */
    protected boolean f47193m;

    /* renamed from: m0  reason: collision with root package name */
    protected boolean f47194m0;

    /* renamed from: n  reason: collision with root package name */
    protected boolean f47195n;

    /* renamed from: n0  reason: collision with root package name */
    protected boolean f47196n0;

    /* renamed from: o  reason: collision with root package name */
    protected boolean f47197o;

    /* renamed from: o0  reason: collision with root package name */
    protected boolean f47198o0;

    /* renamed from: p  reason: collision with root package name */
    protected boolean f47199p;

    /* renamed from: p0  reason: collision with root package name */
    protected jh.e f47200p0;

    /* renamed from: q  reason: collision with root package name */
    protected View f47201q;

    /* renamed from: q0  reason: collision with root package name */
    protected Bundle f47202q0;

    /* renamed from: r  reason: collision with root package name */
    protected DrawerLayout f47203r;

    /* renamed from: r0  reason: collision with root package name */
    protected SharedPreferences f47204r0;

    /* renamed from: s  reason: collision with root package name */
    protected ScrimInsetsRelativeLayout f47205s;

    /* renamed from: t  reason: collision with root package name */
    protected int f47206t;

    /* renamed from: u  reason: collision with root package name */
    protected int f47207u;

    /* renamed from: v  reason: collision with root package name */
    protected Drawable f47208v;

    /* renamed from: w  reason: collision with root package name */
    protected int f47209w;

    /* renamed from: x  reason: collision with root package name */
    protected int f47210x;

    /* renamed from: y  reason: collision with root package name */
    protected Integer f47211y;

    /* renamed from: z  reason: collision with root package name */
    protected boolean f47212z;

    /* renamed from: a  reason: collision with root package name */
    protected boolean f47169a = false;

    /* renamed from: b  reason: collision with root package name */
    protected int f47171b = -1;

    /* renamed from: c  reason: collision with root package name */
    protected boolean f47173c = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DrawerBuilder.java */
    /* loaded from: classes2.dex */
    public class a extends DrawerLayout.h {

        /* renamed from: a  reason: collision with root package name */
        boolean f47213a = false;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SharedPreferences f47214b;

        a(SharedPreferences sharedPreferences) {
            this.f47214b = sharedPreferences;
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void d(int i10) {
            if (i10 == 1) {
                this.f47213a = true;
            } else if (i10 == 0) {
                if (this.f47213a) {
                    c cVar = c.this;
                    if (cVar.f47203r.C(cVar.f47211y.intValue())) {
                        SharedPreferences.Editor edit = this.f47214b.edit();
                        edit.putBoolean("navigation_drawer_dragged_open", true);
                        edit.apply();
                        return;
                    }
                }
                this.f47213a = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DrawerBuilder.java */
    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z10;
            androidx.appcompat.app.b bVar;
            c cVar = c.this;
            if (cVar.f47192l0 != null && (bVar = cVar.C) != null && !bVar.f()) {
                z10 = c.this.f47192l0.a(view);
            } else {
                z10 = false;
            }
            if (!z10) {
                c cVar2 = c.this;
                if (cVar2.f47203r.C(cVar2.f47211y.intValue())) {
                    c cVar3 = c.this;
                    cVar3.f47203r.d(cVar3.f47211y.intValue());
                    return;
                }
                c cVar4 = c.this;
                cVar4.f47203r.K(cVar4.f47211y.intValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DrawerBuilder.java */
    /* renamed from: jh.c$c  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0600c extends androidx.appcompat.app.b {
        C0600c(Activity activity, DrawerLayout drawerLayout, Toolbar toolbar, int i10, int i11) {
            super(activity, drawerLayout, toolbar, i10, i11);
        }

        @Override // androidx.appcompat.app.b, androidx.drawerlayout.widget.DrawerLayout.e
        public void a(View view) {
            b.InterfaceC0599b interfaceC0599b = c.this.f47188j0;
            if (interfaceC0599b != null) {
                interfaceC0599b.a(view);
            }
            super.a(view);
        }

        @Override // androidx.appcompat.app.b, androidx.drawerlayout.widget.DrawerLayout.e
        public void b(View view) {
            b.InterfaceC0599b interfaceC0599b = c.this.f47188j0;
            if (interfaceC0599b != null) {
                interfaceC0599b.b(view);
            }
            super.b(view);
        }

        @Override // androidx.appcompat.app.b, androidx.drawerlayout.widget.DrawerLayout.e
        public void c(View view, float f10) {
            b.InterfaceC0599b interfaceC0599b = c.this.f47188j0;
            if (interfaceC0599b != null) {
                interfaceC0599b.c(view, f10);
            }
            if (!c.this.A) {
                super.c(view, 0.0f);
            } else {
                super.c(view, f10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DrawerBuilder.java */
    /* loaded from: classes2.dex */
    public class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            jh.d.g(c.this, (mh.a) view.getTag(R$id.material_drawer_item), view, Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DrawerBuilder.java */
    /* loaded from: classes2.dex */
    public class f implements xg.h<mh.a> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DrawerBuilder.java */
        /* loaded from: classes2.dex */
        public class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ View f47221a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ int f47222b;

            /* renamed from: c  reason: collision with root package name */
            final /* synthetic */ mh.a f47223c;

            a(View view, int i10, mh.a aVar) {
                this.f47221a = view;
                this.f47222b = i10;
                this.f47223c = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.f47190k0.a(this.f47221a, this.f47222b, this.f47223c);
            }
        }

        f() {
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
        @Override // xg.h
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean k(android.view.View r5, sg.c<mh.a> r6, mh.a r7, int r8) {
            /*
                r4 = this;
                if (r7 == 0) goto Lc
                boolean r6 = r7 instanceof mh.b
                if (r6 == 0) goto Lc
                boolean r6 = r7.isSelectable()
                if (r6 == 0) goto L16
            Lc:
                jh.c r6 = jh.c.this
                r6.l()
                jh.c r6 = jh.c.this
                r0 = -1
                r6.f47171b = r0
            L16:
                boolean r6 = r7 instanceof lh.b
                if (r6 == 0) goto L2c
                r6 = r7
                lh.b r6 = (lh.b) r6
                jh.b$a r0 = r6.a()
                if (r0 == 0) goto L2c
                jh.b$a r6 = r6.a()
                boolean r6 = r6.a(r5, r8, r7)
                goto L2d
            L2c:
                r6 = 0
            L2d:
                jh.c r0 = jh.c.this
                jh.b$a r1 = r0.f47190k0
                if (r1 == 0) goto L4e
                int r0 = r0.f47186i0
                if (r0 <= 0) goto L4a
                android.os.Handler r0 = new android.os.Handler
                r0.<init>()
                jh.c$f$a r1 = new jh.c$f$a
                r1.<init>(r5, r8, r7)
                jh.c r5 = jh.c.this
                int r5 = r5.f47186i0
                long r2 = (long) r5
                r0.postDelayed(r1, r2)
                goto L4e
            L4a:
                boolean r6 = r1.a(r5, r8, r7)
            L4e:
                if (r6 != 0) goto L5a
                jh.c r5 = jh.c.this
                jh.e r5 = r5.f47200p0
                if (r5 == 0) goto L5a
                boolean r6 = r5.a(r7)
            L5a:
                boolean r5 = r7 instanceof sg.g
                if (r5 == 0) goto L66
                java.util.List r5 = r7.getSubItems()
                if (r5 == 0) goto L66
                r5 = 1
                return r5
            L66:
                if (r6 != 0) goto L6d
                jh.c r5 = jh.c.this
                r5.c()
            L6d:
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: jh.c.f.k(android.view.View, sg.c, mh.a, int):boolean");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DrawerBuilder.java */
    /* loaded from: classes2.dex */
    public class g implements k<mh.a> {
        g() {
        }

        @Override // xg.k
        /* renamed from: a */
        public boolean f(View view, sg.c<mh.a> cVar, mh.a aVar, int i10) {
            c.this.getClass();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DrawerBuilder.java */
    /* loaded from: classes2.dex */
    public class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f47203r.h();
            c cVar = c.this;
            if (cVar.D) {
                cVar.V.C1(0);
            }
        }
    }

    public c() {
        zg.c cVar = new zg.c();
        this.f47183h = cVar;
        this.f47185i = true;
        this.f47189k = false;
        this.f47193m = false;
        this.f47195n = false;
        this.f47197o = false;
        this.f47199p = false;
        this.f47206t = 0;
        this.f47207u = -1;
        this.f47208v = null;
        this.f47209w = -1;
        this.f47210x = -1;
        this.f47211y = 8388611;
        this.f47212z = false;
        this.A = false;
        this.B = true;
        this.D = false;
        this.F = true;
        this.G = true;
        this.H = null;
        this.J = true;
        this.L = true;
        this.M = false;
        this.O = false;
        this.Q = true;
        this.R = false;
        this.S = false;
        this.T = 0;
        this.U = 0L;
        this.W = false;
        this.Y = new tg.a().M(cVar);
        this.Z = new tg.a().M(cVar);
        this.f47170a0 = new tg.a().M(cVar);
        this.f47172b0 = new vg.a<>();
        this.f47176d0 = new androidx.recyclerview.widget.g();
        this.f47178e0 = false;
        this.f47180f0 = new ArrayList();
        this.f47182g0 = true;
        this.f47184h0 = 50;
        this.f47186i0 = 0;
        this.f47194m0 = false;
        this.f47196n0 = false;
        this.f47198o0 = false;
        this.f47200p0 = null;
        e();
    }

    private void d() {
        int i10;
        int d10;
        int i11 = -1;
        if (this.f47201q != null) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
            layoutParams.weight = 1.0f;
            this.f47205s.addView(this.f47201q, layoutParams);
            return;
        }
        View view = this.V;
        if (view == null) {
            view = LayoutInflater.from(this.f47175d).inflate(R$layout.material_drawer_recycler_view, (ViewGroup) this.f47205s, false);
            RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.material_drawer_recycler_view);
            this.V = recyclerView;
            recyclerView.setItemAnimator(this.f47176d0);
            this.V.setFadingEdgeLength(0);
            this.V.setClipToPadding(false);
            this.V.setLayoutManager(this.f47177e);
            Boolean bool = this.f47187j;
            if ((bool == null || bool.booleanValue()) && !this.f47199p) {
                i10 = sh.a.i(this.f47175d);
            } else {
                i10 = 0;
            }
            int i12 = this.f47175d.getResources().getConfiguration().orientation;
            if ((this.f47193m || this.f47197o) && !this.f47199p && (i12 == 1 || (i12 == 2 && oh.a.e(this.f47175d)))) {
                d10 = sh.a.d(this.f47175d);
            } else {
                d10 = 0;
            }
            this.V.setPadding(0, i10, 0, d10);
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams2.weight = 1.0f;
        this.f47205s.addView(view, layoutParams2);
        if (this.f47189k) {
            View findViewById = this.f47205s.findViewById(R$id.material_drawer_inner_shadow);
            findViewById.setVisibility(0);
            findViewById.bringToFront();
            if (this.f47211y.intValue() == 8388611) {
                findViewById.setBackgroundResource(R$drawable.material_drawer_shadow_left);
            } else {
                findViewById.setBackgroundResource(R$drawable.material_drawer_shadow_right);
            }
        }
        int i13 = this.f47206t;
        if (i13 != 0) {
            this.f47205s.setBackgroundColor(i13);
        } else {
            int i14 = this.f47207u;
            if (i14 != -1) {
                this.f47205s.setBackgroundColor(androidx.core.content.b.getColor(this.f47175d, i14));
            } else {
                Drawable drawable = this.f47208v;
                if (drawable != null) {
                    sh.a.o(this.f47205s, drawable);
                } else {
                    int i15 = this.f47209w;
                    if (i15 != -1) {
                        sh.a.n(this.f47205s, i15);
                    }
                }
            }
        }
        jh.d.f(this);
        jh.d.e(this, new e());
        this.X.p0(this.S);
        if (this.S) {
            this.X.x0(false);
            this.X.m0(true);
        }
        RecyclerView.Adapter adapter = this.f47174c0;
        if (adapter == null) {
            this.V.setAdapter(this.X);
        } else {
            this.V.setAdapter(adapter);
        }
        if (this.T == 0) {
            long j10 = this.U;
            if (j10 != 0) {
                this.T = jh.d.d(this, j10);
            }
        }
        if (this.E != null && this.T == 0) {
            this.T = 1;
        }
        this.X.v();
        this.X.i0(this.T);
        this.X.q0(new f());
        this.X.r0(new g());
        RecyclerView recyclerView2 = this.V;
        if (recyclerView2 != null) {
            recyclerView2.t1(0);
        }
        if (this.f47202q0 != null) {
            if (!this.f47173c) {
                this.X.v();
                this.X.w0(this.f47202q0, "_selection");
                jh.d.i(this, this.f47202q0.getInt("bundle_sticky_footer_selection", -1), null);
            } else {
                this.X.v();
                this.X.w0(this.f47202q0, "_selection_appended");
                jh.d.i(this, this.f47202q0.getInt("bundle_sticky_footer_selection_appended", -1), null);
            }
        }
        if (this.R && this.f47190k0 != null) {
            if (this.X.Q().size() != 0) {
                i11 = this.X.Q().iterator().next().intValue();
            }
            this.f47190k0.a(null, i11, f(i11));
        }
    }

    private void k() {
        Activity activity = this.f47175d;
        if (activity != null && this.f47203r != null) {
            if (this.f47194m0 || this.f47196n0) {
                SharedPreferences sharedPreferences = this.f47204r0;
                if (sharedPreferences == null) {
                    sharedPreferences = PreferenceManager.getDefaultSharedPreferences(activity);
                }
                if (this.f47194m0 && !sharedPreferences.getBoolean("navigation_drawer_learned", false)) {
                    this.f47203r.M(this.f47205s);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.putBoolean("navigation_drawer_learned", true);
                    edit.apply();
                } else if (this.f47196n0 && !sharedPreferences.getBoolean("navigation_drawer_dragged_open", false)) {
                    this.f47203r.M(this.f47205s);
                    this.f47203r.a(new a(sharedPreferences));
                }
            }
        }
    }

    public jh.b a() {
        if (!this.f47169a) {
            if (this.f47175d != null) {
                this.f47169a = true;
                if (this.f47203r == null) {
                    o(-1);
                }
                this.f47181g = new ph.b().b(this.f47175d).e(this.f47179f).d(this.f47197o).f(this.f47199p).k(false).j(this.f47185i).i(this.f47195n).c(this.f47203r).a();
                j(this.f47175d, false);
                jh.b b10 = b();
                this.f47205s.setId(R$id.material_drawer_slider_layout);
                this.f47203r.addView(this.f47205s, 1);
                return b10;
            }
            throw new RuntimeException("please pass an activity");
        }
        throw new RuntimeException("you must not reuse a DrawerBuilder builder");
    }

    public jh.b b() {
        ScrimInsetsRelativeLayout scrimInsetsRelativeLayout = (ScrimInsetsRelativeLayout) this.f47175d.getLayoutInflater().inflate(R$layout.material_drawer_slider, (ViewGroup) this.f47203r, false);
        this.f47205s = scrimInsetsRelativeLayout;
        scrimInsetsRelativeLayout.setBackgroundColor(sh.a.m(this.f47175d, R$attr.material_drawer_background, R$color.material_drawer_background));
        DrawerLayout.f fVar = (DrawerLayout.f) this.f47205s.getLayoutParams();
        if (fVar != null) {
            fVar.f5133a = this.f47211y.intValue();
            this.f47205s.setLayoutParams(jh.d.h(this, fVar));
        }
        d();
        jh.b bVar = new jh.b(this);
        Bundle bundle = this.f47202q0;
        if (bundle != null && bundle.getBoolean("bundle_drawer_content_switched", false)) {
            throw null;
        }
        k();
        if (!this.f47173c && this.f47198o0) {
            this.f47200p0 = new jh.e().d(bVar).c(null);
        }
        this.f47175d = null;
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c() {
        DrawerLayout drawerLayout;
        if (this.f47182g0 && (drawerLayout = this.f47203r) != null) {
            if (this.f47184h0 > -1) {
                new Handler().postDelayed(new h(), this.f47184h0);
            } else {
                drawerLayout.h();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public sg.b<mh.a> e() {
        if (this.X == null) {
            sg.b<mh.a> k02 = sg.b.k0(Arrays.asList(this.Y, this.Z, this.f47170a0), Arrays.asList(this.f47172b0));
            this.X = k02;
            k02.z0(true);
            this.X.p0(false);
            this.X.m0(false);
            this.X.setHasStableIds(this.W);
        }
        return this.X;
    }

    protected mh.a f(int i10) {
        return e().G(i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public m<mh.a, mh.a> g() {
        return this.f47170a0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public m<mh.a, mh.a> h() {
        return this.Y;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public m<mh.a, mh.a> i() {
        return this.Z;
    }

    protected void j(Activity activity, boolean z10) {
        Toolbar toolbar;
        b bVar = new b();
        if (z10) {
            this.C = null;
        }
        if (this.B && this.C == null && (toolbar = this.f47191l) != null) {
            C0600c c0600c = new C0600c(activity, this.f47203r, toolbar, R$string.material_drawer_open, R$string.material_drawer_close);
            this.C = c0600c;
            c0600c.k();
        }
        Toolbar toolbar2 = this.f47191l;
        if (toolbar2 != null) {
            toolbar2.setNavigationOnClickListener(bVar);
        }
        androidx.appcompat.app.b bVar2 = this.C;
        if (bVar2 != null) {
            bVar2.j(bVar);
            this.f47203r.a(this.C);
            return;
        }
        this.f47203r.a(new d());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void l() {
        if (this.N instanceof LinearLayout) {
            for (int i10 = 0; i10 < this.N.getChildCount(); i10++) {
                this.N.getChildAt(i10).setActivated(false);
                this.N.getChildAt(i10).setSelected(false);
            }
        }
    }

    public c m(Activity activity) {
        this.f47179f = (ViewGroup) activity.findViewById(16908290);
        this.f47175d = activity;
        this.f47177e = new LinearLayoutManager(activity);
        return this;
    }

    public c n(List<mh.a> list) {
        i().b(list);
        return this;
    }

    public c o(int i10) {
        Activity activity = this.f47175d;
        if (activity != null) {
            if (i10 != -1) {
                this.f47203r = (DrawerLayout) activity.getLayoutInflater().inflate(i10, this.f47179f, false);
            } else {
                this.f47203r = (DrawerLayout) activity.getLayoutInflater().inflate(R$layout.material_drawer, this.f47179f, false);
            }
            return this;
        }
        throw new RuntimeException("please pass an activity first to use this call");
    }

    public c p(View view) {
        this.K = view;
        return this;
    }

    public c q(b.a aVar) {
        this.f47190k0 = aVar;
        return this;
    }

    public c r(b.InterfaceC0599b interfaceC0599b) {
        this.f47188j0 = interfaceC0599b;
        return this;
    }

    public c s(b.c cVar) {
        this.f47192l0 = cVar;
        return this;
    }

    public c t(Bundle bundle) {
        this.f47202q0 = bundle;
        return this;
    }

    public c u(boolean z10) {
        this.f47185i = z10;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DrawerBuilder.java */
    /* loaded from: classes2.dex */
    public class d implements DrawerLayout.e {
        d() {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void a(View view) {
            b.InterfaceC0599b interfaceC0599b = c.this.f47188j0;
            if (interfaceC0599b != null) {
                interfaceC0599b.a(view);
            }
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void b(View view) {
            b.InterfaceC0599b interfaceC0599b = c.this.f47188j0;
            if (interfaceC0599b != null) {
                interfaceC0599b.b(view);
            }
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void c(View view, float f10) {
            b.InterfaceC0599b interfaceC0599b = c.this.f47188j0;
            if (interfaceC0599b != null) {
                interfaceC0599b.c(view, f10);
            }
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.e
        public void d(int i10) {
        }
    }
}

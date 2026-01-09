package androidx.appcompat.app;

import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
/* compiled from: ActionBarDrawerToggle.java */
/* loaded from: classes.dex */
public class b implements DrawerLayout.e {

    /* renamed from: a  reason: collision with root package name */
    private final InterfaceC0017b f792a;

    /* renamed from: b  reason: collision with root package name */
    private final DrawerLayout f793b;

    /* renamed from: c  reason: collision with root package name */
    private h.b f794c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f795d;

    /* renamed from: e  reason: collision with root package name */
    private Drawable f796e;

    /* renamed from: f  reason: collision with root package name */
    boolean f797f;

    /* renamed from: g  reason: collision with root package name */
    private final int f798g;

    /* renamed from: h  reason: collision with root package name */
    private final int f799h;

    /* renamed from: i  reason: collision with root package name */
    View.OnClickListener f800i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f801j;

    /* compiled from: ActionBarDrawerToggle.java */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b bVar = b.this;
            if (bVar.f797f) {
                bVar.l();
                return;
            }
            View.OnClickListener onClickListener = bVar.f800i;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* compiled from: ActionBarDrawerToggle.java */
    /* renamed from: androidx.appcompat.app.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0017b {
        Context a();

        boolean b();

        void c(Drawable drawable, int i10);

        Drawable d();

        void e(int i10);
    }

    /* compiled from: ActionBarDrawerToggle.java */
    /* loaded from: classes.dex */
    public interface c {
        InterfaceC0017b getDrawerToggleDelegate();
    }

    /* compiled from: ActionBarDrawerToggle.java */
    /* loaded from: classes.dex */
    private static class d implements InterfaceC0017b {

        /* renamed from: a  reason: collision with root package name */
        private final Activity f803a;

        /* compiled from: ActionBarDrawerToggle.java */
        /* loaded from: classes.dex */
        static class a {
            static void a(ActionBar actionBar, int i10) {
                actionBar.setHomeActionContentDescription(i10);
            }

            static void b(ActionBar actionBar, Drawable drawable) {
                actionBar.setHomeAsUpIndicator(drawable);
            }
        }

        d(Activity activity) {
            this.f803a = activity;
        }

        @Override // androidx.appcompat.app.b.InterfaceC0017b
        public Context a() {
            ActionBar actionBar = this.f803a.getActionBar();
            if (actionBar != null) {
                return actionBar.getThemedContext();
            }
            return this.f803a;
        }

        @Override // androidx.appcompat.app.b.InterfaceC0017b
        public boolean b() {
            ActionBar actionBar = this.f803a.getActionBar();
            if (actionBar != null && (actionBar.getDisplayOptions() & 4) != 0) {
                return true;
            }
            return false;
        }

        @Override // androidx.appcompat.app.b.InterfaceC0017b
        public void c(Drawable drawable, int i10) {
            ActionBar actionBar = this.f803a.getActionBar();
            if (actionBar != null) {
                a.b(actionBar, drawable);
                a.a(actionBar, i10);
            }
        }

        @Override // androidx.appcompat.app.b.InterfaceC0017b
        public Drawable d() {
            TypedArray obtainStyledAttributes = a().obtainStyledAttributes(null, new int[]{16843531}, 16843470, 0);
            Drawable drawable = obtainStyledAttributes.getDrawable(0);
            obtainStyledAttributes.recycle();
            return drawable;
        }

        @Override // androidx.appcompat.app.b.InterfaceC0017b
        public void e(int i10) {
            ActionBar actionBar = this.f803a.getActionBar();
            if (actionBar != null) {
                a.a(actionBar, i10);
            }
        }
    }

    /* compiled from: ActionBarDrawerToggle.java */
    /* loaded from: classes.dex */
    static class e implements InterfaceC0017b {

        /* renamed from: a  reason: collision with root package name */
        final Toolbar f804a;

        /* renamed from: b  reason: collision with root package name */
        final Drawable f805b;

        /* renamed from: c  reason: collision with root package name */
        final CharSequence f806c;

        e(Toolbar toolbar) {
            this.f804a = toolbar;
            this.f805b = toolbar.getNavigationIcon();
            this.f806c = toolbar.getNavigationContentDescription();
        }

        @Override // androidx.appcompat.app.b.InterfaceC0017b
        public Context a() {
            return this.f804a.getContext();
        }

        @Override // androidx.appcompat.app.b.InterfaceC0017b
        public boolean b() {
            return true;
        }

        @Override // androidx.appcompat.app.b.InterfaceC0017b
        public void c(Drawable drawable, int i10) {
            this.f804a.setNavigationIcon(drawable);
            e(i10);
        }

        @Override // androidx.appcompat.app.b.InterfaceC0017b
        public Drawable d() {
            return this.f805b;
        }

        @Override // androidx.appcompat.app.b.InterfaceC0017b
        public void e(int i10) {
            if (i10 == 0) {
                this.f804a.setNavigationContentDescription(this.f806c);
            } else {
                this.f804a.setNavigationContentDescription(i10);
            }
        }
    }

    public b(Activity activity, DrawerLayout drawerLayout, Toolbar toolbar, int i10, int i11) {
        this(activity, toolbar, drawerLayout, null, i10, i11);
    }

    private void i(float f10) {
        if (f10 == 1.0f) {
            this.f794c.g(true);
        } else if (f10 == 0.0f) {
            this.f794c.g(false);
        }
        this.f794c.e(f10);
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.e
    public void a(View view) {
        i(1.0f);
        if (this.f797f) {
            g(this.f799h);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.e
    public void b(View view) {
        i(0.0f);
        if (this.f797f) {
            g(this.f798g);
        }
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.e
    public void c(View view, float f10) {
        if (this.f795d) {
            i(Math.min(1.0f, Math.max(0.0f, f10)));
        } else {
            i(0.0f);
        }
    }

    Drawable e() {
        return this.f792a.d();
    }

    public boolean f() {
        return this.f797f;
    }

    void g(int i10) {
        this.f792a.e(i10);
    }

    void h(Drawable drawable, int i10) {
        if (!this.f801j && !this.f792a.b()) {
            Log.w("ActionBarDrawerToggle", "DrawerToggle may not show up because NavigationIcon is not visible. You may need to call actionbar.setDisplayHomeAsUpEnabled(true);");
            this.f801j = true;
        }
        this.f792a.c(drawable, i10);
    }

    public void j(View.OnClickListener onClickListener) {
        this.f800i = onClickListener;
    }

    public void k() {
        int i10;
        if (this.f793b.C(8388611)) {
            i(1.0f);
        } else {
            i(0.0f);
        }
        if (this.f797f) {
            h.b bVar = this.f794c;
            if (this.f793b.C(8388611)) {
                i10 = this.f799h;
            } else {
                i10 = this.f798g;
            }
            h(bVar, i10);
        }
    }

    void l() {
        int q10 = this.f793b.q(8388611);
        if (this.f793b.F(8388611) && q10 != 2) {
            this.f793b.d(8388611);
        } else if (q10 != 1) {
            this.f793b.K(8388611);
        }
    }

    b(Activity activity, Toolbar toolbar, DrawerLayout drawerLayout, h.b bVar, int i10, int i11) {
        this.f795d = true;
        this.f797f = true;
        this.f801j = false;
        if (toolbar != null) {
            this.f792a = new e(toolbar);
            toolbar.setNavigationOnClickListener(new a());
        } else if (activity instanceof c) {
            this.f792a = ((c) activity).getDrawerToggleDelegate();
        } else {
            this.f792a = new d(activity);
        }
        this.f793b = drawerLayout;
        this.f798g = i10;
        this.f799h = i11;
        if (bVar == null) {
            this.f794c = new h.b(this.f792a.a());
        } else {
            this.f794c = bVar;
        }
        this.f796e = e();
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.e
    public void d(int i10) {
    }
}

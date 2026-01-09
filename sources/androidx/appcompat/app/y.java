package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.a;
import androidx.appcompat.app.k;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.l0;
import androidx.appcompat.widget.t1;
import androidx.core.view.g1;
import java.util.ArrayList;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ToolbarActionBar.java */
/* loaded from: classes.dex */
public class y extends androidx.appcompat.app.a {

    /* renamed from: a  reason: collision with root package name */
    final l0 f960a;

    /* renamed from: b  reason: collision with root package name */
    final Window.Callback f961b;

    /* renamed from: c  reason: collision with root package name */
    final k.g f962c;

    /* renamed from: d  reason: collision with root package name */
    boolean f963d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f964e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f965f;

    /* renamed from: g  reason: collision with root package name */
    private ArrayList<a.b> f966g = new ArrayList<>();

    /* renamed from: h  reason: collision with root package name */
    private final Runnable f967h = new a();

    /* renamed from: i  reason: collision with root package name */
    private final Toolbar.h f968i;

    /* compiled from: ToolbarActionBar.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            y.this.E();
        }
    }

    /* compiled from: ToolbarActionBar.java */
    /* loaded from: classes.dex */
    class b implements Toolbar.h {
        b() {
        }

        @Override // androidx.appcompat.widget.Toolbar.h
        public boolean onMenuItemClick(MenuItem menuItem) {
            return y.this.f961b.onMenuItemSelected(0, menuItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ToolbarActionBar.java */
    /* loaded from: classes.dex */
    public final class c implements m.a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f971a;

        c() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void c(androidx.appcompat.view.menu.g gVar, boolean z10) {
            if (this.f971a) {
                return;
            }
            this.f971a = true;
            y.this.f960a.r();
            y.this.f961b.onPanelClosed(108, gVar);
            this.f971a = false;
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean d(androidx.appcompat.view.menu.g gVar) {
            y.this.f961b.onMenuOpened(108, gVar);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ToolbarActionBar.java */
    /* loaded from: classes.dex */
    public final class d implements g.a {
        d() {
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void b(androidx.appcompat.view.menu.g gVar) {
            if (y.this.f960a.e()) {
                y.this.f961b.onPanelClosed(108, gVar);
            } else if (y.this.f961b.onPreparePanel(0, null, gVar)) {
                y.this.f961b.onMenuOpened(108, gVar);
            }
        }
    }

    /* compiled from: ToolbarActionBar.java */
    /* loaded from: classes.dex */
    private class e implements k.g {
        e() {
        }

        @Override // androidx.appcompat.app.k.g
        public boolean a(int i10) {
            if (i10 == 0) {
                y yVar = y.this;
                if (!yVar.f963d) {
                    yVar.f960a.f();
                    y.this.f963d = true;
                    return false;
                }
                return false;
            }
            return false;
        }

        @Override // androidx.appcompat.app.k.g
        public View onCreatePanelView(int i10) {
            if (i10 == 0) {
                return new View(y.this.f960a.getContext());
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public y(Toolbar toolbar, CharSequence charSequence, Window.Callback callback) {
        b bVar = new b();
        this.f968i = bVar;
        androidx.core.util.i.g(toolbar);
        t1 t1Var = new t1(toolbar, false);
        this.f960a = t1Var;
        this.f961b = (Window.Callback) androidx.core.util.i.g(callback);
        t1Var.setWindowCallback(callback);
        toolbar.setOnMenuItemClickListener(bVar);
        t1Var.setWindowTitle(charSequence);
        this.f962c = new e();
    }

    private Menu D() {
        if (!this.f964e) {
            this.f960a.u(new c(), new d());
            this.f964e = true;
        }
        return this.f960a.j();
    }

    @Override // androidx.appcompat.app.a
    public void A(CharSequence charSequence) {
        this.f960a.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void B() {
        this.f960a.setVisibility(0);
    }

    void E() {
        androidx.appcompat.view.menu.g gVar;
        Menu D = D();
        if (D instanceof androidx.appcompat.view.menu.g) {
            gVar = (androidx.appcompat.view.menu.g) D;
        } else {
            gVar = null;
        }
        if (gVar != null) {
            gVar.h0();
        }
        try {
            D.clear();
            if (!this.f961b.onCreatePanelMenu(0, D) || !this.f961b.onPreparePanel(0, null, D)) {
                D.clear();
            }
        } finally {
            if (gVar != null) {
                gVar.g0();
            }
        }
    }

    public void F(int i10, int i11) {
        this.f960a.i((i10 & i11) | ((~i11) & this.f960a.v()));
    }

    @Override // androidx.appcompat.app.a
    public boolean f() {
        return this.f960a.b();
    }

    @Override // androidx.appcompat.app.a
    public boolean g() {
        if (this.f960a.h()) {
            this.f960a.collapseActionView();
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.a
    public void h(boolean z10) {
        if (z10 == this.f965f) {
            return;
        }
        this.f965f = z10;
        int size = this.f966g.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f966g.get(i10).a(z10);
        }
    }

    @Override // androidx.appcompat.app.a
    public int i() {
        return this.f960a.v();
    }

    @Override // androidx.appcompat.app.a
    public Context j() {
        return this.f960a.getContext();
    }

    @Override // androidx.appcompat.app.a
    public void k() {
        this.f960a.setVisibility(8);
    }

    @Override // androidx.appcompat.app.a
    public boolean l() {
        this.f960a.m().removeCallbacks(this.f967h);
        g1.h0(this.f960a.m(), this.f967h);
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void m(Configuration configuration) {
        super.m(configuration);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.appcompat.app.a
    public void n() {
        this.f960a.m().removeCallbacks(this.f967h);
    }

    @Override // androidx.appcompat.app.a
    public boolean o(int i10, KeyEvent keyEvent) {
        int i11;
        Menu D = D();
        if (D == null) {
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
        D.setQwertyMode(z10);
        return D.performShortcut(i10, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.a
    public boolean p(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            q();
        }
        return true;
    }

    @Override // androidx.appcompat.app.a
    public boolean q() {
        return this.f960a.c();
    }

    @Override // androidx.appcompat.app.a
    public void s(boolean z10) {
        int i10;
        if (z10) {
            i10 = 4;
        } else {
            i10 = 0;
        }
        F(i10, 4);
    }

    @Override // androidx.appcompat.app.a
    public void t(boolean z10) {
        int i10;
        if (z10) {
            i10 = 8;
        } else {
            i10 = 0;
        }
        F(i10, 8);
    }

    @Override // androidx.appcompat.app.a
    public void u(int i10) {
        this.f960a.o(i10);
    }

    @Override // androidx.appcompat.app.a
    public void v(Drawable drawable) {
        this.f960a.x(drawable);
    }

    @Override // androidx.appcompat.app.a
    public void y(int i10) {
        CharSequence charSequence;
        l0 l0Var = this.f960a;
        if (i10 != 0) {
            charSequence = l0Var.getContext().getText(i10);
        } else {
            charSequence = null;
        }
        l0Var.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void z(CharSequence charSequence) {
        this.f960a.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public void r(boolean z10) {
    }

    @Override // androidx.appcompat.app.a
    public void w(boolean z10) {
    }

    @Override // androidx.appcompat.app.a
    public void x(boolean z10) {
    }
}

package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.b;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;
/* compiled from: StandaloneActionMode.java */
/* loaded from: classes.dex */
public class e extends b implements g.a {

    /* renamed from: c  reason: collision with root package name */
    private Context f988c;

    /* renamed from: d  reason: collision with root package name */
    private ActionBarContextView f989d;

    /* renamed from: e  reason: collision with root package name */
    private b.a f990e;

    /* renamed from: f  reason: collision with root package name */
    private WeakReference<View> f991f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f992g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f993h;

    /* renamed from: i  reason: collision with root package name */
    private androidx.appcompat.view.menu.g f994i;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z10) {
        this.f988c = context;
        this.f989d = actionBarContextView;
        this.f990e = aVar;
        androidx.appcompat.view.menu.g W = new androidx.appcompat.view.menu.g(actionBarContextView.getContext()).W(1);
        this.f994i = W;
        W.V(this);
        this.f993h = z10;
    }

    @Override // androidx.appcompat.view.menu.g.a
    public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
        return this.f990e.onActionItemClicked(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.g.a
    public void b(androidx.appcompat.view.menu.g gVar) {
        k();
        this.f989d.l();
    }

    @Override // androidx.appcompat.view.b
    public void c() {
        if (this.f992g) {
            return;
        }
        this.f992g = true;
        this.f990e.onDestroyActionMode(this);
    }

    @Override // androidx.appcompat.view.b
    public View d() {
        WeakReference<View> weakReference = this.f991f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.b
    public Menu e() {
        return this.f994i;
    }

    @Override // androidx.appcompat.view.b
    public MenuInflater f() {
        return new g(this.f989d.getContext());
    }

    @Override // androidx.appcompat.view.b
    public CharSequence g() {
        return this.f989d.getSubtitle();
    }

    @Override // androidx.appcompat.view.b
    public CharSequence i() {
        return this.f989d.getTitle();
    }

    @Override // androidx.appcompat.view.b
    public void k() {
        this.f990e.onPrepareActionMode(this, this.f994i);
    }

    @Override // androidx.appcompat.view.b
    public boolean l() {
        return this.f989d.j();
    }

    @Override // androidx.appcompat.view.b
    public void m(View view) {
        WeakReference<View> weakReference;
        this.f989d.setCustomView(view);
        if (view != null) {
            weakReference = new WeakReference<>(view);
        } else {
            weakReference = null;
        }
        this.f991f = weakReference;
    }

    @Override // androidx.appcompat.view.b
    public void n(int i10) {
        o(this.f988c.getString(i10));
    }

    @Override // androidx.appcompat.view.b
    public void o(CharSequence charSequence) {
        this.f989d.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void q(int i10) {
        r(this.f988c.getString(i10));
    }

    @Override // androidx.appcompat.view.b
    public void r(CharSequence charSequence) {
        this.f989d.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.b
    public void s(boolean z10) {
        super.s(z10);
        this.f989d.setTitleOptional(z10);
    }
}

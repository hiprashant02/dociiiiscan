package androidx.appcompat.view;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.b;
import androidx.appcompat.view.menu.o;
import java.util.ArrayList;
/* compiled from: SupportActionModeWrapper.java */
/* loaded from: classes.dex */
public class f extends ActionMode {

    /* renamed from: a  reason: collision with root package name */
    final Context f995a;

    /* renamed from: b  reason: collision with root package name */
    final b f996b;

    /* compiled from: SupportActionModeWrapper.java */
    /* loaded from: classes.dex */
    public static class a implements b.a {

        /* renamed from: a  reason: collision with root package name */
        final ActionMode.Callback f997a;

        /* renamed from: b  reason: collision with root package name */
        final Context f998b;

        /* renamed from: c  reason: collision with root package name */
        final ArrayList<f> f999c = new ArrayList<>();

        /* renamed from: d  reason: collision with root package name */
        final androidx.collection.h<Menu, Menu> f1000d = new androidx.collection.h<>();

        public a(Context context, ActionMode.Callback callback) {
            this.f998b = context;
            this.f997a = callback;
        }

        private Menu b(Menu menu) {
            Menu menu2 = this.f1000d.get(menu);
            if (menu2 == null) {
                o oVar = new o(this.f998b, (v0.a) menu);
                this.f1000d.put(menu, oVar);
                return oVar;
            }
            return menu2;
        }

        public ActionMode a(b bVar) {
            int size = this.f999c.size();
            for (int i10 = 0; i10 < size; i10++) {
                f fVar = this.f999c.get(i10);
                if (fVar != null && fVar.f996b == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.f998b, bVar);
            this.f999c.add(fVar2);
            return fVar2;
        }

        @Override // androidx.appcompat.view.b.a
        public boolean onActionItemClicked(b bVar, MenuItem menuItem) {
            return this.f997a.onActionItemClicked(a(bVar), new androidx.appcompat.view.menu.j(this.f998b, (v0.b) menuItem));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean onCreateActionMode(b bVar, Menu menu) {
            return this.f997a.onCreateActionMode(a(bVar), b(menu));
        }

        @Override // androidx.appcompat.view.b.a
        public void onDestroyActionMode(b bVar) {
            this.f997a.onDestroyActionMode(a(bVar));
        }

        @Override // androidx.appcompat.view.b.a
        public boolean onPrepareActionMode(b bVar, Menu menu) {
            return this.f997a.onPrepareActionMode(a(bVar), b(menu));
        }
    }

    public f(Context context, b bVar) {
        this.f995a = context;
        this.f996b = bVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f996b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f996b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new o(this.f995a, (v0.a) this.f996b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f996b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f996b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f996b.h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f996b.i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f996b.j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f996b.k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f996b.l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f996b.m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f996b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f996b.p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f996b.r(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z10) {
        this.f996b.s(z10);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i10) {
        this.f996b.n(i10);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i10) {
        this.f996b.q(i10);
    }
}

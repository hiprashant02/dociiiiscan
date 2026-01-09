package androidx.appcompat.widget;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupWindow;
import androidx.appcompat.R$attr;
import androidx.appcompat.view.menu.g;
/* compiled from: PopupMenu.java */
/* loaded from: classes.dex */
public class d1 {

    /* renamed from: a  reason: collision with root package name */
    private final Context f1555a;

    /* renamed from: b  reason: collision with root package name */
    private final androidx.appcompat.view.menu.g f1556b;

    /* renamed from: c  reason: collision with root package name */
    private final View f1557c;

    /* renamed from: d  reason: collision with root package name */
    final androidx.appcompat.view.menu.l f1558d;

    /* renamed from: e  reason: collision with root package name */
    c f1559e;

    /* compiled from: PopupMenu.java */
    /* loaded from: classes.dex */
    class b implements PopupWindow.OnDismissListener {
        b() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            d1.this.getClass();
        }
    }

    /* compiled from: PopupMenu.java */
    /* loaded from: classes.dex */
    public interface c {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public d1(Context context, View view) {
        this(context, view, 0);
    }

    public Menu a() {
        return this.f1556b;
    }

    public MenuInflater b() {
        return new androidx.appcompat.view.g(this.f1555a);
    }

    public void c(int i10) {
        b().inflate(i10, this.f1556b);
    }

    public void d(int i10) {
        this.f1558d.h(i10);
    }

    public void e(c cVar) {
        this.f1559e = cVar;
    }

    public void f() {
        this.f1558d.k();
    }

    public d1(Context context, View view, int i10) {
        this(context, view, i10, R$attr.popupMenuStyle, 0);
    }

    public d1(Context context, View view, int i10, int i11, int i12) {
        this.f1555a = context;
        this.f1557c = view;
        androidx.appcompat.view.menu.g gVar = new androidx.appcompat.view.menu.g(context);
        this.f1556b = gVar;
        gVar.V(new a());
        androidx.appcompat.view.menu.l lVar = new androidx.appcompat.view.menu.l(context, gVar, view, false, i11, i12);
        this.f1558d = lVar;
        lVar.h(i10);
        lVar.i(new b());
    }

    /* compiled from: PopupMenu.java */
    /* loaded from: classes.dex */
    class a implements g.a {
        a() {
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            c cVar = d1.this.f1559e;
            if (cVar != null) {
                return cVar.onMenuItemClick(menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void b(androidx.appcompat.view.menu.g gVar) {
        }
    }
}

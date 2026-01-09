package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BaseMenuWrapper.java */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    final Context f1108a;

    /* renamed from: b  reason: collision with root package name */
    private androidx.collection.h<v0.b, MenuItem> f1109b;

    /* renamed from: c  reason: collision with root package name */
    private androidx.collection.h<v0.c, SubMenu> f1110c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Context context) {
        this.f1108a = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final MenuItem c(MenuItem menuItem) {
        if (menuItem instanceof v0.b) {
            v0.b bVar = (v0.b) menuItem;
            if (this.f1109b == null) {
                this.f1109b = new androidx.collection.h<>();
            }
            MenuItem menuItem2 = this.f1109b.get(bVar);
            if (menuItem2 == null) {
                j jVar = new j(this.f1108a, bVar);
                this.f1109b.put(bVar, jVar);
                return jVar;
            }
            return menuItem2;
        }
        return menuItem;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final SubMenu d(SubMenu subMenu) {
        if (subMenu instanceof v0.c) {
            v0.c cVar = (v0.c) subMenu;
            if (this.f1110c == null) {
                this.f1110c = new androidx.collection.h<>();
            }
            SubMenu subMenu2 = this.f1110c.get(cVar);
            if (subMenu2 == null) {
                s sVar = new s(this.f1108a, cVar);
                this.f1110c.put(cVar, sVar);
                return sVar;
            }
            return subMenu2;
        }
        return subMenu;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void e() {
        androidx.collection.h<v0.b, MenuItem> hVar = this.f1109b;
        if (hVar != null) {
            hVar.clear();
        }
        androidx.collection.h<v0.c, SubMenu> hVar2 = this.f1110c;
        if (hVar2 != null) {
            hVar2.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void f(int i10) {
        if (this.f1109b == null) {
            return;
        }
        int i11 = 0;
        while (i11 < this.f1109b.size()) {
            if (this.f1109b.j(i11).getGroupId() == i10) {
                this.f1109b.l(i11);
                i11--;
            }
            i11++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void g(int i10) {
        if (this.f1109b == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f1109b.size(); i11++) {
            if (this.f1109b.j(i11).getItemId() == i10) {
                this.f1109b.l(i11);
                return;
            }
        }
    }
}

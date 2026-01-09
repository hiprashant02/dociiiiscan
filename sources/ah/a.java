package ah;

import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.app.d;
import androidx.appcompat.view.b;
import java.util.Set;
import sg.l;
/* compiled from: ActionModeHelper.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private sg.b f494a;

    /* renamed from: b  reason: collision with root package name */
    private int f495b;

    /* renamed from: d  reason: collision with root package name */
    private b.a f497d;

    /* renamed from: e  reason: collision with root package name */
    private androidx.appcompat.view.b f498e;

    /* renamed from: f  reason: collision with root package name */
    private vg.a f499f = null;

    /* renamed from: g  reason: collision with root package name */
    private boolean f500g = true;

    /* renamed from: c  reason: collision with root package name */
    private b.a f496c = new b();

    /* compiled from: ActionModeHelper.java */
    /* loaded from: classes2.dex */
    private class b implements b.a {
        private b() {
        }

        @Override // androidx.appcompat.view.b.a
        public boolean onActionItemClicked(androidx.appcompat.view.b bVar, MenuItem menuItem) {
            boolean z10;
            if (a.this.f497d != null) {
                z10 = a.this.f497d.onActionItemClicked(bVar, menuItem);
            } else {
                z10 = false;
            }
            if (!z10) {
                if (a.this.f499f != null) {
                    ch.b.a(a.this.f494a, a.this.f499f, true, false);
                } else {
                    a.this.f494a.u();
                }
                bVar.c();
            }
            return z10;
        }

        @Override // androidx.appcompat.view.b.a
        public boolean onCreateActionMode(androidx.appcompat.view.b bVar, Menu menu) {
            bVar.f().inflate(a.this.f495b, menu);
            a.this.f494a.x0(false);
            if (a.this.f497d != null && !a.this.f497d.onCreateActionMode(bVar, menu)) {
                return false;
            }
            return true;
        }

        @Override // androidx.appcompat.view.b.a
        public void onDestroyActionMode(androidx.appcompat.view.b bVar) {
            a.this.f498e = null;
            a.this.f494a.x0(true);
            if (a.this.f500g) {
                a.this.f494a.v();
            }
            if (a.this.f497d != null) {
                a.this.f497d.onDestroyActionMode(bVar);
            }
        }

        @Override // androidx.appcompat.view.b.a
        public boolean onPrepareActionMode(androidx.appcompat.view.b bVar, Menu menu) {
            if (a.this.f497d != null && a.this.f497d.onPrepareActionMode(bVar, menu)) {
                return true;
            }
            return false;
        }
    }

    public a(sg.b bVar, int i10, b.a aVar) {
        this.f494a = bVar;
        this.f495b = i10;
        this.f497d = aVar;
    }

    private androidx.appcompat.view.b h(d dVar, int i10) {
        if (i10 == 0) {
            androidx.appcompat.view.b bVar = this.f498e;
            if (bVar != null) {
                bVar.c();
                this.f498e = null;
            }
        } else if (this.f498e == null && dVar != null) {
            this.f498e = dVar.startSupportActionMode(this.f496c);
        }
        m(i10);
        return this.f498e;
    }

    private void m(int i10) {
        androidx.appcompat.view.b bVar = this.f498e;
        if (bVar != null) {
            bVar.r(String.valueOf(i10));
        }
    }

    public androidx.appcompat.view.b g(d dVar) {
        Set Q;
        if (this.f499f != null) {
            Q = ch.b.c(this.f494a);
        } else {
            Q = this.f494a.Q();
        }
        return h(dVar, Q.size());
    }

    public androidx.appcompat.view.b i() {
        return this.f498e;
    }

    public Boolean j(d dVar, l lVar) {
        Set Q;
        if (this.f498e != null && (this.f499f == null ? this.f494a.Q().size() == 1 : ch.b.c(this.f494a).size() == 1) && lVar.isSelected()) {
            this.f498e.c();
            this.f494a.v();
            return Boolean.TRUE;
        } else if (this.f498e != null) {
            if (this.f499f != null) {
                Q = ch.b.c(this.f494a);
            } else {
                Q = this.f494a.Q();
            }
            int size = Q.size();
            if (lVar.isSelected()) {
                size--;
            } else if (lVar.isSelectable()) {
                size++;
            }
            h(dVar, size);
            return null;
        } else {
            return null;
        }
    }

    public Boolean k(l lVar) {
        return j(null, lVar);
    }

    public androidx.appcompat.view.b l(d dVar, int i10) {
        if (this.f498e == null && this.f494a.G(i10).isSelectable()) {
            this.f498e = dVar.startSupportActionMode(this.f496c);
            this.f494a.i0(i10);
            h(dVar, 1);
            return this.f498e;
        }
        return this.f498e;
    }
}

package jh;

import android.os.Bundle;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.mikepenz.materialdrawer.model.ContainerDrawerItem;
import java.util.List;
/* compiled from: Drawer.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    protected final jh.c f47165a;

    /* renamed from: b  reason: collision with root package name */
    private a f47166b;

    /* renamed from: c  reason: collision with root package name */
    private List<mh.a> f47167c;

    /* renamed from: d  reason: collision with root package name */
    private Bundle f47168d;

    /* compiled from: Drawer.java */
    /* loaded from: classes2.dex */
    public interface a {
        boolean a(View view, int i10, mh.a aVar);
    }

    /* compiled from: Drawer.java */
    /* renamed from: jh.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0599b {
        void a(View view);

        void b(View view);

        void c(View view, float f10);
    }

    /* compiled from: Drawer.java */
    /* loaded from: classes2.dex */
    public interface c {
        boolean a(View view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public b(jh.c cVar) {
        this.f47165a = cVar;
    }

    private void g(int i10, boolean z10) {
        if (z10 && i10 >= 0) {
            mh.a G = this.f47165a.X.G(i10);
            if (G instanceof lh.b) {
                lh.b bVar = (lh.b) G;
                if (bVar.a() != null) {
                    bVar.a().a(null, i10, G);
                }
            }
            a aVar = this.f47165a.f47190k0;
            if (aVar != null) {
                aVar.a(null, i10, G);
            }
        }
        this.f47165a.l();
    }

    private void l(List<mh.a> list, boolean z10) {
        if (this.f47167c != null && !z10) {
            this.f47167c = list;
        }
        this.f47165a.i().c(list);
    }

    public void a() {
        jh.c cVar = this.f47165a;
        DrawerLayout drawerLayout = cVar.f47203r;
        if (drawerLayout != null) {
            drawerLayout.d(cVar.f47211y.intValue());
        }
    }

    public sg.b<mh.a> b() {
        return this.f47165a.X;
    }

    public List<mh.a> c() {
        return this.f47165a.i().l();
    }

    public vg.a<mh.a> d() {
        return this.f47165a.f47172b0;
    }

    public RecyclerView e() {
        return this.f47165a.V;
    }

    public boolean f() {
        jh.c cVar = this.f47165a;
        DrawerLayout drawerLayout = cVar.f47203r;
        if (drawerLayout != null && cVar.f47205s != null) {
            return drawerLayout.C(cVar.f47211y.intValue());
        }
        return false;
    }

    public void h() {
        jh.c cVar = this.f47165a;
        DrawerLayout drawerLayout = cVar.f47203r;
        if (drawerLayout != null && cVar.f47205s != null) {
            drawerLayout.K(cVar.f47211y.intValue());
        }
    }

    public Bundle i(Bundle bundle) {
        if (bundle != null) {
            jh.c cVar = this.f47165a;
            if (!cVar.f47173c) {
                Bundle h02 = cVar.X.h0(bundle, "_selection");
                h02.putInt("bundle_sticky_footer_selection", this.f47165a.f47171b);
                h02.putBoolean("bundle_drawer_content_switched", n());
                return h02;
            }
            Bundle h03 = cVar.X.h0(bundle, "_selection_appended");
            h03.putInt("bundle_sticky_footer_selection_appended", this.f47165a.f47171b);
            h03.putBoolean("bundle_drawer_content_switched_appended", n());
            return h03;
        }
        return bundle;
    }

    public void j(View view, boolean z10, boolean z11, kh.c cVar) {
        this.f47165a.h().clear();
        if (z10) {
            this.f47165a.h().d(new ContainerDrawerItem().n(view).l(z11).m(cVar).o(ContainerDrawerItem.Position.TOP));
        } else {
            this.f47165a.h().d(new ContainerDrawerItem().n(view).l(z11).m(cVar).o(ContainerDrawerItem.Position.NONE));
        }
        RecyclerView recyclerView = this.f47165a.V;
        recyclerView.setPadding(recyclerView.getPaddingLeft(), 0, this.f47165a.V.getPaddingRight(), this.f47165a.V.getPaddingBottom());
    }

    public void k(List<mh.a> list) {
        l(list, false);
    }

    public void m(long j10, boolean z10) {
        int i10;
        yg.a aVar = (yg.a) b().A(yg.a.class);
        if (aVar != null) {
            aVar.o();
            aVar.D(j10, false, true);
            androidx.core.util.d<mh.a, Integer> H = b().H(j10);
            if (H != null) {
                Integer num = H.f4786b;
                if (num != null) {
                    i10 = num.intValue();
                } else {
                    i10 = -1;
                }
                g(i10, z10);
            }
        }
    }

    public boolean n() {
        if (this.f47166b == null && this.f47167c == null && this.f47168d == null) {
            return false;
        }
        return true;
    }
}

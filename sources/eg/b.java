package eg;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lufick.globalappsmodule.R$id;
import com.lufick.globalappsmodule.R$layout;
import dg.f;
import java.util.ArrayList;
import sg.l;
/* compiled from: FreeTemplate.java */
/* loaded from: classes4.dex */
public class b extends Fragment {

    /* renamed from: d */
    private static Parcelable f42021d;

    /* renamed from: a */
    private RecyclerView f42022a;

    /* renamed from: b */
    private tg.a f42023b;

    /* renamed from: c */
    private sg.b f42024c;

    /* compiled from: FreeTemplate.java */
    /* loaded from: classes4.dex */
    public class a extends GridLayoutManager.c {

        /* renamed from: e */
        final /* synthetic */ GridLayoutManager f42025e;

        a(GridLayoutManager gridLayoutManager) {
            b.this = r1;
            this.f42025e = gridLayoutManager;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int f(int i10) {
            try {
                if (!(b.this.f42023b.m(i10) instanceof fg.a)) {
                    return 1;
                }
                return this.f42025e.g3();
            } catch (Exception e10) {
                vf.b.a(e10);
                return 1;
            }
        }
    }

    private ArrayList<com.mikepenz.fastadapter.items.a> s() {
        return new ArrayList<>(com.lufick.globalappsmodule.theme.b.b(com.lufick.globalappsmodule.theme.b.h()));
    }

    public /* synthetic */ boolean t(View view, sg.c cVar, l lVar, int i10) {
        boolean z10;
        if (lVar instanceof fg.b) {
            fg.b bVar = (fg.b) lVar;
            if (f.V(bVar.f42605c) == f.V(com.lufick.globalappsmodule.theme.a.getCurrentThemeColorScheme().f42605c)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (f.W() && !z10 && (getActivity() instanceof f)) {
                ((f) getActivity()).f41455f.setChecked(false);
            }
            vf.a.c().h(com.lufick.globalappsmodule.theme.a.LAST_SELECTED_THEME_TEMPLATE, bVar.f42603a);
            u(getActivity());
        }
        return false;
    }

    private void u(Activity activity) {
        f42021d = vf.c.i(this.f42022a);
        com.lufick.globalappsmodule.theme.c.b(activity);
    }

    private void v() {
        this.f42024c = sg.b.l0(this.f42023b);
        this.f42023b.r(s());
        this.f42024c.x0(false);
        this.f42024c.z0(true);
        this.f42024c.p0(false);
        this.f42024c.m0(false);
        this.f42024c.y0(true);
        this.f42022a.setAdapter(this.f42024c);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), 4);
        gridLayoutManager.o3(new a(gridLayoutManager));
        this.f42022a.setLayoutManager(gridLayoutManager);
        this.f42024c.q0(new eg.a(this));
        vf.c.l(this.f42022a, f42021d);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R$layout.free_template_layout, viewGroup, false);
        this.f42022a = (RecyclerView) inflate.findViewById(R$id.theme_recyclerView);
        this.f42023b = new tg.a();
        v();
        return inflate;
    }
}

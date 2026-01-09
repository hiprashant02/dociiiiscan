package eg;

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
/* compiled from: PaidTemplate.java */
/* loaded from: classes4.dex */
public class d extends Fragment {

    /* renamed from: d */
    private static Parcelable f42028d;

    /* renamed from: a */
    private RecyclerView f42029a;

    /* renamed from: b */
    private tg.a f42030b;

    /* renamed from: c */
    private sg.b f42031c;

    /* compiled from: PaidTemplate.java */
    /* loaded from: classes4.dex */
    public class a extends GridLayoutManager.c {

        /* renamed from: e */
        final /* synthetic */ GridLayoutManager f42032e;

        a(GridLayoutManager gridLayoutManager) {
            d.this = r1;
            this.f42032e = gridLayoutManager;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int f(int i10) {
            try {
                if (!(d.this.f42030b.m(i10) instanceof fg.a)) {
                    return 1;
                }
                return this.f42032e.g3();
            } catch (Exception e10) {
                vf.b.a(e10);
                return 1;
            }
        }
    }

    private ArrayList<com.mikepenz.fastadapter.items.a> s() {
        return new ArrayList<>(com.lufick.globalappsmodule.theme.b.c());
    }

    public /* synthetic */ boolean t(View view, sg.c cVar, l lVar, int i10) {
        if ((lVar instanceof fg.b) && (getActivity() instanceof f)) {
            f42028d = vf.c.i(this.f42029a);
            ((f) getActivity()).e0((fg.b) lVar);
            return false;
        }
        return false;
    }

    private void v() {
        this.f42031c = sg.b.l0(this.f42030b);
        this.f42030b.r(s());
        this.f42031c.x0(false);
        this.f42031c.z0(true);
        this.f42031c.p0(false);
        this.f42031c.m0(false);
        this.f42031c.y0(true);
        this.f42029a.setAdapter(this.f42031c);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), 4);
        gridLayoutManager.o3(new a(gridLayoutManager));
        this.f42029a.setLayoutManager(gridLayoutManager);
        this.f42031c.q0(new c(this));
        vf.c.l(this.f42029a, f42028d);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R$layout.paid_template_layout, viewGroup, false);
        this.f42029a = (RecyclerView) inflate.findViewById(R$id.paid_theme_recyclerView);
        this.f42030b = new tg.a();
        v();
        return inflate;
    }

    public void u() {
        try {
            this.f42031c.T();
        } catch (Exception e10) {
            vf.b.a(e10);
        }
    }
}

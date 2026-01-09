package j6;

import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.SuccessActivity;
import com.cv.lufick.common.app_enums.BSMenu;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.google.android.material.card.MaterialCardView;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import sg.l;
import z1.o;
/* compiled from: DSBottomSheet.java */
/* loaded from: classes2.dex */
public class j {

    /* renamed from: a */
    public boolean f47003a;

    /* renamed from: c */
    Context f47005c;

    /* renamed from: d */
    String f47006d;

    /* renamed from: e */
    d f47007e;

    /* renamed from: f */
    e f47008f;

    /* renamed from: g */
    f f47009g;

    /* renamed from: h */
    String f47010h;

    /* renamed from: i */
    dh.c f47011i;

    /* renamed from: j */
    String f47012j;

    /* renamed from: k */
    public j6.a f47013k;

    /* renamed from: m */
    GridLayoutManager f47015m;

    /* renamed from: p */
    private RecyclerView f47018p;

    /* renamed from: q */
    public TextView f47019q;

    /* renamed from: r */
    int f47020r;

    /* renamed from: s */
    boolean f47021s;

    /* renamed from: t */
    sg.b<l6.a> f47022t;

    /* renamed from: b */
    ArrayList<l6.a> f47004b = new ArrayList<>();

    /* renamed from: l */
    public boolean f47014l = false;

    /* renamed from: n */
    public int f47016n = 3;

    /* renamed from: o */
    int f47017o = 0;

    /* compiled from: DSBottomSheet.java */
    /* loaded from: classes2.dex */
    public class a extends RecyclerView.i {

        /* renamed from: a */
        final /* synthetic */ j6.a f47023a;

        a(j6.a aVar) {
            j.this = r1;
            this.f47023a = aVar;
        }

        public /* synthetic */ void i(int i10, int i11) {
            j.this.M(i10 + i11);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void d(int i10, int i11) {
            try {
                if (this.f47023a.f46976l != null) {
                    z1.b bVar = new z1.b();
                    FrameLayout frameLayout = this.f47023a.f46977m;
                    if (frameLayout != null) {
                        bVar.b(frameLayout);
                    }
                    bVar.a0(new g1.b());
                    bVar.Y(300L);
                    o.a(this.f47023a.f46976l, bVar);
                    if (i10 + i11 > j.this.f47015m.l2()) {
                        j.this.f47018p.postDelayed(new i(this, i10, i11), 100L);
                    }
                }
                super.d(i10, i11);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void f(int i10, int i11) {
            try {
                if (this.f47023a.f46976l != null) {
                    z1.b bVar = new z1.b();
                    bVar.a0(new g1.b());
                    bVar.Y(300L);
                    o.a(this.f47023a.f46976l, bVar);
                }
                super.f(i10, i11);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    /* compiled from: DSBottomSheet.java */
    /* loaded from: classes2.dex */
    public class b extends GridLayoutManager.c {
        b() {
            j.this = r1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public int f(int i10) {
            try {
                if (j.this.f47022t.G(i10) instanceof l6.e) {
                    return 1;
                }
                return j.this.f47015m.g3();
            } catch (Exception e10) {
                o6.a.h(e10);
                return 1;
            }
        }
    }

    /* compiled from: DSBottomSheet.java */
    /* loaded from: classes2.dex */
    public class c extends p {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context) {
            super(context);
            j.this = r1;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.recyclerview.widget.p
        public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return super.calculateSpeedPerPixel(displayMetrics) * 6.0f;
        }

        @Override // androidx.recyclerview.widget.p
        protected int getVerticalSnapPreference() {
            return -1;
        }
    }

    /* compiled from: DSBottomSheet.java */
    /* loaded from: classes2.dex */
    public interface d {
        void a(l6.c cVar);
    }

    /* compiled from: DSBottomSheet.java */
    /* loaded from: classes2.dex */
    public interface e {
        void a();
    }

    /* compiled from: DSBottomSheet.java */
    /* loaded from: classes2.dex */
    public interface f {
        void a();
    }

    public j(Context context, String str) {
        this.f47005c = context;
        this.f47006d = str;
    }

    public /* synthetic */ void A() {
        this.f47009g.a();
    }

    public /* synthetic */ void B(j6.a aVar, View view, View view2) {
        if (this.f47009g != null) {
            aVar.a(null);
            view.postDelayed(new j6.f(this), 300L);
        }
    }

    public /* synthetic */ void C(l6.c cVar) {
        boolean z10;
        boolean z11 = true;
        if (cVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        d dVar = this.f47007e;
        if (dVar == null) {
            z11 = false;
        }
        if (z11 & z10) {
            dVar.a(cVar);
        }
    }

    public /* synthetic */ boolean D(j6.a aVar, View view, View view2, sg.c cVar, l6.a aVar2, int i10) {
        l6.c bSDataModel = aVar2.getBSDataModel();
        if (bSDataModel == null) {
            return false;
        }
        aVar.a(null);
        view.postDelayed(new g(this, bSDataModel), 300L);
        return false;
    }

    public void M(int i10) {
        try {
            c cVar = new c(this.f47005c);
            cVar.setTargetPosition(i10);
            this.f47015m.S1(cVar);
        } catch (Exception e10) {
            vf.b.a(e10);
        }
    }

    public /* synthetic */ void y() {
        this.f47008f.a();
    }

    public /* synthetic */ void z(j6.a aVar, View view, View view2) {
        if (this.f47008f != null) {
            aVar.a(null);
            view.postDelayed(new h(this), 300L);
        }
    }

    public j E(d dVar) {
        this.f47007e = dVar;
        return this;
    }

    public void F(e eVar) {
        this.f47008f = eVar;
    }

    public void G(String str, int i10) {
        this.f47010h = str;
        this.f47020r = i10;
    }

    public void H(String str, dh.c cVar) {
        this.f47010h = str;
        this.f47011i = cVar;
    }

    public void I(boolean z10) {
        this.f47021s = z10;
    }

    public void J(int i10) {
        this.f47017o = i10;
    }

    public void K(String str) {
        this.f47012j = str;
    }

    public void L(View view) {
        ImageView imageView = (ImageView) view.findViewById(R.id.header_icon_view);
        MaterialCardView materialCardView = (MaterialCardView) view.findViewById(R.id.header_thumbnail_view);
        if (imageView != null && materialCardView != null) {
            if (!TextUtils.isEmpty(this.f47010h) && new File(this.f47010h).exists()) {
                com.bumptech.glide.b.u(com.cv.lufick.common.helper.c.d()).u(this.f47010h).g(com.bumptech.glide.load.engine.i.f9683d).e0(SuccessActivity.U(this.f47010h)).m0(w4.C0(this.f47010h)).I0(imageView);
                materialCardView.setStrokeWidth(q3.c(1));
                materialCardView.setRadius(q3.c(44) / 2);
                return;
            }
            dh.c cVar = this.f47011i;
            if (cVar == null && this.f47020r == 0) {
                materialCardView.setVisibility(8);
                return;
            }
            if (cVar != null) {
                imageView.setImageDrawable(cVar);
            } else {
                imageView.setImageResource(this.f47020r);
                int c10 = q3.c(6);
                imageView.setPadding((int) (c10 * 1.5d), c10, c10, c10);
            }
            materialCardView.setStrokeWidth(0);
            materialCardView.setCardElevation(0.0f);
        }
    }

    public j j(BSMenu bSMenu, dh.c cVar, boolean z10) {
        return l(bSMenu, bSMenu.title(), cVar, z10);
    }

    public j k(BSMenu bSMenu, dh.c cVar, boolean z10, boolean z11) {
        l6.c cVar2 = new l6.c(bSMenu, bSMenu.title(), cVar);
        if (z10) {
            this.f47004b.add(new l6.g(cVar2));
        } else {
            cVar2.f48281g = z11;
            this.f47004b.add(new l6.e(cVar2));
        }
        return this;
    }

    public j l(BSMenu bSMenu, String str, dh.c cVar, boolean z10) {
        l6.c cVar2 = new l6.c(bSMenu, str, cVar);
        if (z10) {
            this.f47004b.add(new l6.g(cVar2));
        } else {
            this.f47004b.add(new l6.e(cVar2));
        }
        return this;
    }

    public j m(BSMenu bSMenu, String str, dh.c cVar, boolean z10, boolean z11) {
        l6.c cVar2 = new l6.c(bSMenu, str, cVar);
        if (z10) {
            this.f47004b.add(new l6.g(cVar2, z11));
        } else {
            this.f47004b.add(new l6.e(cVar2, z11));
        }
        return this;
    }

    public j n(l6.a aVar) {
        this.f47004b.add(aVar);
        return this;
    }

    public j o(l6.c cVar, boolean z10) {
        if (z10) {
            this.f47004b.add(new l6.g(cVar));
        } else {
            this.f47004b.add(new l6.e(cVar));
        }
        return this;
    }

    public l6.b p(BSMenu bSMenu, String str, int i10) {
        l6.b bVar = new l6.b(new l6.c(bSMenu, str, i10));
        this.f47004b.add(bVar);
        return bVar;
    }

    public j q(l6.c cVar, List<l> list) {
        if (cVar != null && list.size() > 0) {
            l6.g gVar = new l6.g(cVar);
            gVar.withSubItems((List) list);
            this.f47004b.add(gVar);
        }
        return this;
    }

    public void r() {
        try {
            j6.a aVar = this.f47013k;
            if (aVar != null) {
                aVar.dismiss();
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public j6.a s() {
        j6.a aVar = new j6.a(this.f47005c, R.style.AppTheme_BottomSheetDialogTransparentNew);
        this.f47013k = aVar;
        aVar.f46965a = this.f47003a;
        View t10 = t(aVar);
        t10.findViewById(R.id.fake_shadow).setVisibility(8);
        if (this.f47005c.getResources().getBoolean(R.bool.tablet_landscape)) {
            this.f47013k.setContentView(t10, new FrameLayout.LayoutParams(this.f47005c.getResources().getDimensionPixelSize(R.dimen.bottomsheet_width), -2));
        } else {
            this.f47013k.setContentView(t10);
        }
        return this.f47013k;
    }

    public View t(j6.a aVar) {
        View inflate = LayoutInflater.from(this.f47005c).inflate(R.layout.bottomsheetbuilder_sheet_list_custom, (ViewGroup) null);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.recyclerView);
        this.f47018p = recyclerView;
        try {
            if (this.f47017o == 0) {
                recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            } else {
                recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-1, this.f47017o));
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        View findViewById = inflate.findViewById(R.id.header_layout);
        View findViewById2 = inflate.findViewById(R.id.bs_subtitle_container);
        if (!TextUtils.isEmpty(this.f47006d)) {
            int i10 = 0;
            findViewById.setVisibility(0);
            TextView textView = (TextView) inflate.findViewById(R.id.textView);
            this.f47019q = (TextView) inflate.findViewById(R.id.bs_subtitle_1);
            TextView textView2 = (TextView) inflate.findViewById(R.id.bs_subtitle_2);
            View findViewById3 = inflate.findViewById(R.id.bottom_sheet_header_container);
            IconicsImageView iconicsImageView = (IconicsImageView) inflate.findViewById(R.id.bs_header_edit_symbol);
            IconicsImageView iconicsImageView2 = (IconicsImageView) inflate.findViewById(R.id.bs_header_next_icon);
            LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.close_btn);
            IconicsImageView iconicsImageView3 = (IconicsImageView) inflate.findViewById(R.id.cancel_button);
            iconicsImageView3.setIcon(new dh.c(com.cv.lufick.common.helper.c.d()).v(CommunityMaterial.Icon.cmd_chevron_down).k(com.lufick.globalappsmodule.theme.b.f30222f).D(5).L(28));
            if (!this.f47021s) {
                i10 = 8;
            }
            linearLayout.setVisibility(i10);
            iconicsImageView3.setOnClickListener(new j6.b(aVar));
            textView.setText(this.f47006d);
            if (this.f47008f != null) {
                findViewById3.setOnClickListener(new j6.c(this, aVar, findViewById));
            } else {
                iconicsImageView.setVisibility(8);
            }
            if (this.f47009g != null) {
                findViewById3.setOnClickListener(new j6.d(this, aVar, findViewById));
            } else {
                iconicsImageView2.setVisibility(8);
            }
            if (this.f47014l) {
                iconicsImageView.setIcon(new dh.c(com.cv.lufick.common.helper.c.d()).v(CommunityMaterial.Icon3.cmd_playlist_edit).k(com.lufick.globalappsmodule.theme.b.f30219c).D(3).L(28));
            }
            if (!TextUtils.isEmpty(this.f47012j)) {
                this.f47019q.setText(this.f47012j);
                textView2.setText("");
            } else {
                findViewById2.setVisibility(8);
            }
        } else {
            findViewById.setVisibility(8);
        }
        L(inflate);
        tg.a aVar2 = new tg.a();
        this.f47022t = sg.b.l0(aVar2);
        this.f47022t.r(new vg.a());
        this.f47022t.q0(new j6.e(this, aVar, findViewById));
        aVar2.r(this.f47004b);
        this.f47022t.registerAdapterDataObserver(new a(aVar));
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.f47005c, this.f47016n);
        this.f47015m = gridLayoutManager;
        gridLayoutManager.o3(new b());
        this.f47018p.setLayoutManager(this.f47015m);
        this.f47018p.setAdapter(this.f47022t);
        return inflate;
    }

    public sg.b<l6.a> u() {
        return this.f47022t;
    }

    public RecyclerView v() {
        return this.f47018p;
    }

    public ArrayList<l6.a> w() {
        return this.f47004b;
    }
}

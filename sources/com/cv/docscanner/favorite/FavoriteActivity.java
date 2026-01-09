package com.cv.docscanner.favorite;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.view.b;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.docscanner.activity.ImageActivity;
import com.cv.docscanner.favorite.FavoriteActivity;
import com.cv.lufick.common.ViewTypeModels.ViewLayout;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.PDFOperation;
import com.cv.lufick.common.helper.c3;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.m3;
import com.cv.lufick.common.helper.n3;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.y0;
import com.cv.lufick.common.misc.l0;
import com.cv.lufick.common.model.ViewSourceMode;
import com.cv.lufick.common.model.p;
import com.cv.lufick.common.model.q;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import g5.p6;
import g5.r0;
import h6.b;
import h6.d;
import h6.f;
import h6.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import sg.l;
import xg.h;
import xg.k;
/* loaded from: classes2.dex */
public class FavoriteActivity extends com.cv.lufick.common.activity.b implements h, k, bh.b {

    /* renamed from: a  reason: collision with root package name */
    Toolbar f12088a;

    /* renamed from: b  reason: collision with root package name */
    RecyclerView f12089b;

    /* renamed from: c  reason: collision with root package name */
    public ug.a f12090c;

    /* renamed from: d  reason: collision with root package name */
    q f12091d;

    /* renamed from: e  reason: collision with root package name */
    Context f12092e;

    /* renamed from: f  reason: collision with root package name */
    private ah.a f12093f;

    /* renamed from: g  reason: collision with root package name */
    public androidx.appcompat.view.b f12094g;

    /* renamed from: h  reason: collision with root package name */
    yg.a f12095h;

    /* renamed from: i  reason: collision with root package name */
    n3 f12096i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f12097j = true;

    /* renamed from: k  reason: collision with root package name */
    h6.a f12098k;

    /* renamed from: l  reason: collision with root package name */
    r0 f12099l;

    /* renamed from: m  reason: collision with root package name */
    View f12100m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a extends xg.a<com.mikepenz.fastadapter.items.a> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(com.mikepenz.fastadapter.items.a aVar, int i10, boolean z10) {
            if (z10) {
                FavoriteActivity.this.m0();
                to.c.d().p(new com.cv.lufick.common.misc.r0());
            }
            if (aVar instanceof p) {
                p pVar = (p) aVar;
                FavoriteActivity.this.f12099l.K1(CVDatabaseHandler.c2().S1(pVar.z()), pVar, i10);
            } else if (aVar instanceof q) {
                FavoriteActivity.this.f12099l.I1((q) aVar, i10);
            }
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof f.b) {
                return ((f.b) e0Var).f44237e;
            }
            if (e0Var instanceof h.b) {
                return ((h.b) e0Var).f44254e;
            }
            if (e0Var instanceof b.C0563b) {
                return ((b.C0563b) e0Var).f44197e;
            }
            if (e0Var instanceof d.b) {
                return ((d.b) e0Var).f44219f;
            }
            return null;
        }

        @Override // xg.a
        /* renamed from: f */
        public void c(View view, final int i10, sg.b<com.mikepenz.fastadapter.items.a> bVar, final com.mikepenz.fastadapter.items.a aVar) {
            FavoriteActivity favoriteActivity = FavoriteActivity.this;
            if (favoriteActivity.f12097j) {
                favoriteActivity.i0(aVar, new e() { // from class: com.cv.docscanner.favorite.d
                    @Override // com.cv.docscanner.favorite.e
                    public final void a(boolean z10) {
                        FavoriteActivity.a.this.e(aVar, i10, z10);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FavoriteActivity.this.finish();
        }
    }

    /* loaded from: classes2.dex */
    public class c implements b.a {
        public c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, MenuItem menuItem, boolean z10) {
            m3.n(arrayList);
            if (z10) {
                FavoriteActivity.this.m0();
                to.c.d().p(new com.cv.lufick.common.misc.r0());
            }
            e(arrayList2, arrayList3, menuItem);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, MenuItem menuItem, boolean z10) {
            m3.n(arrayList);
            if (z10) {
                FavoriteActivity.this.m0();
                to.c.d().p(new com.cv.lufick.common.misc.r0());
            }
            e(arrayList2, arrayList3, menuItem);
        }

        private void e(ArrayList<p> arrayList, ArrayList<q> arrayList2, MenuItem menuItem) {
            FavoriteActivity favoriteActivity = FavoriteActivity.this;
            switch (menuItem.getItemId()) {
                case R.id.delete /* 2131362494 */:
                    FavoriteActivity.this.r0(arrayList, arrayList2);
                    androidx.appcompat.view.b bVar = FavoriteActivity.this.f12094g;
                    if (bVar != null) {
                        bVar.c();
                        return;
                    }
                    return;
                case R.id.pdf_jpeg /* 2131363621 */:
                case R.id.pdf_jpeg_overflow /* 2131363623 */:
                    com.cv.lufick.pdfpreviewcompress.helper.b.c(favoriteActivity, arrayList2, arrayList, null);
                    androidx.appcompat.view.b bVar2 = FavoriteActivity.this.f12094g;
                    if (bVar2 != null) {
                        bVar2.c();
                        return;
                    }
                    return;
                case R.id.select_all /* 2131364083 */:
                    FavoriteActivity.this.o0();
                    return;
                case R.id.share /* 2131364116 */:
                    com.cv.lufick.pdfpreviewcompress.helper.b.c(favoriteActivity, arrayList2, arrayList, PDFOperation.SHARE);
                    androidx.appcompat.view.b bVar3 = FavoriteActivity.this.f12094g;
                    if (bVar3 != null) {
                        bVar3.c();
                        return;
                    }
                    return;
                default:
                    return;
            }
        }

        @Override // androidx.appcompat.view.b.a
        public boolean onActionItemClicked(androidx.appcompat.view.b bVar, final MenuItem menuItem) {
            if (FavoriteActivity.this.f12095h.v().size() <= 0) {
                Toast.makeText(FavoriteActivity.this.f12092e, q3.e(R.string.no_selection_found), 0).show();
                return false;
            }
            FavoriteActivity favoriteActivity = FavoriteActivity.this;
            final ArrayList arrayList = new ArrayList();
            final ArrayList<q> arrayList2 = new ArrayList<>();
            final ArrayList<p> arrayList3 = new ArrayList<>();
            FavoriteActivity favoriteActivity2 = FavoriteActivity.this;
            Iterator it2 = favoriteActivity2.f12096i.b(com.mikepenz.fastadapter.items.a.class, favoriteActivity2.f12090c).iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (next instanceof q) {
                    q qVar = (q) next;
                    arrayList2.add(qVar);
                    arrayList.add(qVar);
                } else if (next instanceof p) {
                    p pVar = (p) next;
                    arrayList3.add(pVar);
                    q p10 = q.p(null, pVar.z());
                    if (p10 != null) {
                        arrayList.add(p10);
                    }
                }
            }
            if (arrayList2.size() == 0 && arrayList3.size() == 0) {
                Toast.makeText(favoriteActivity, q3.e(R.string.no_items_selected), 0).show();
                return false;
            } else if (arrayList.size() > 0 && m3.j(arrayList)) {
                if (m3.k(arrayList)) {
                    n5.p.E(favoriteActivity, null, new c3() { // from class: b5.g
                        @Override // com.cv.lufick.common.helper.c3
                        public final void a(boolean z10) {
                            FavoriteActivity.c.this.c(arrayList, arrayList3, arrayList2, menuItem, z10);
                        }
                    });
                    return true;
                }
                e(arrayList3, arrayList2, menuItem);
                return true;
            } else {
                com.cv.lufick.common.model.e l10 = m3.l(favoriteActivity, arrayList);
                if (l10 != null) {
                    n5.p.E(favoriteActivity, l10, new c3() { // from class: b5.h
                        @Override // com.cv.lufick.common.helper.c3
                        public final void a(boolean z10) {
                            FavoriteActivity.c.this.d(arrayList, arrayList3, arrayList2, menuItem, z10);
                        }
                    });
                    return true;
                }
                e(arrayList3, arrayList2, menuItem);
                return true;
            }
        }

        @Override // androidx.appcompat.view.b.a
        public boolean onCreateActionMode(androidx.appcompat.view.b bVar, Menu menu) {
            menu.clear();
            ih.b.a(FavoriteActivity.this.getMenuInflater(), FavoriteActivity.this, R.menu.fav_multi_select_menu, menu);
            return true;
        }

        @Override // androidx.appcompat.view.b.a
        public void onDestroyActionMode(androidx.appcompat.view.b bVar) {
            FavoriteActivity favoriteActivity = FavoriteActivity.this;
            favoriteActivity.f12097j = true;
            favoriteActivity.f12095h.o();
            FavoriteActivity.this.f12094g = null;
            bVar.c();
        }

        @Override // androidx.appcompat.view.b.a
        public boolean onPrepareActionMode(androidx.appcompat.view.b bVar, Menu menu) {
            return false;
        }
    }

    public static q X(Context context, l lVar) {
        if (lVar instanceof p) {
            return q.p(context, ((p) lVar).z());
        }
        if (lVar instanceof q) {
            return (q) lVar;
        }
        return null;
    }

    private static boolean Y(ArrayList<p> arrayList, ArrayList<q> arrayList2) {
        boolean z10 = false;
        try {
            Iterator<p> it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (it2.next().X()) {
                    z10 = true;
                    break;
                }
            }
            if (!z10) {
                Iterator<q> it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    q next = it3.next();
                    if (y0.f(next)) {
                        if (next.J()) {
                            return true;
                        }
                    } else if (h6.k.f(new com.cv.lufick.common.db.a(next.A(), Boolean.FALSE)).f44233e >= 1) {
                        return true;
                    }
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z(l lVar, int i10, boolean z10) {
        if (z10) {
            m0();
            to.c.d().p(new com.cv.lufick.common.misc.r0());
        }
        l0(lVar, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a0(e eVar, boolean z10) {
        if (eVar != null) {
            eVar.a(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b0(e eVar, boolean z10) {
        if (eVar != null) {
            eVar.a(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d0(CheckBox checkBox, ArrayList arrayList, ArrayList arrayList2, MaterialDialog materialDialog, DialogAction dialogAction) {
        w4.G0().k(AppMainActivity.N, checkBox.isChecked());
        materialDialog.dismiss();
        if (w4.G0().c(AppMainActivity.N)) {
            this.f12099l.l1(arrayList, arrayList2);
        } else {
            this.f12099l.u1(arrayList, arrayList2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e0(Switch r02, RadioButton radioButton, MaterialDialog materialDialog, DialogAction dialogAction) {
        w4.v(q3.e(R.string.click_list_view));
        if (r02.isChecked()) {
            if (radioButton.isChecked()) {
                e0.b(ViewLayout.LIST_VIEW_COMPACT, "HOME_ACTIVITY_VIEW_LAYOUT_KEY_V2");
            } else {
                e0.b(ViewLayout.GRID_VIEW_COMPAT, "HOME_ACTIVITY_VIEW_LAYOUT_KEY_V2");
            }
        } else if (radioButton.isChecked()) {
            e0.b(ViewLayout.LIST_VIEW, "HOME_ACTIVITY_VIEW_LAYOUT_KEY_V2");
        } else {
            e0.b(ViewLayout.GRID_VIEW, "HOME_ACTIVITY_VIEW_LAYOUT_KEY_V2");
        }
        materialDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g0(RadioButton radioButton, RadioButton radioButton2, View view) {
        radioButton.setChecked(true);
        radioButton2.setChecked(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h0(RadioButton radioButton, RadioButton radioButton2, View view) {
        radioButton.setChecked(false);
        radioButton2.setChecked(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(l lVar, final e eVar) {
        try {
            q X = X(this.f12092e, lVar);
            if (m3.i(X)) {
                n5.p.E(this, X, new c3() { // from class: com.cv.docscanner.favorite.b
                    @Override // com.cv.lufick.common.helper.c3
                    public final void a(boolean z10) {
                        FavoriteActivity.a0(e.this, z10);
                    }
                });
            } else {
                com.cv.lufick.common.model.e b10 = m3.b(r0.j0(X));
                if (b10 != null) {
                    n5.p.E(this, b10, new c3() { // from class: com.cv.docscanner.favorite.c
                        @Override // com.cv.lufick.common.helper.c3
                        public final void a(boolean z10) {
                            FavoriteActivity.b0(e.this, z10);
                        }
                    });
                } else if (eVar != null) {
                    eVar.a(false);
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void j0(p pVar, int i10) {
        q p10 = q.p(this, pVar.z());
        if (p10 != null) {
            com.cv.lufick.common.model.c cVar = new com.cv.lufick.common.model.c();
            cVar.i(p10);
            cVar.j(pVar);
            cVar.f13797i = i10;
            cVar.f13799k = "c";
            cVar.f13800l = 1;
            p6.a(this, cVar);
        }
    }

    private void k0(q qVar) {
        Intent intent = new Intent(this, ImageActivity.class);
        intent.putExtra("folderDataModalKey", qVar);
        startActivity(intent);
    }

    private void l0(l lVar, int i10) {
        if (lVar instanceof q) {
            k0((q) lVar);
        } else if (lVar instanceof p) {
            j0((p) lVar, i10);
        }
    }

    private void n0() {
        this.f12092e = this;
        this.f12088a = (Toolbar) findViewById(R.id.image_toolbar);
        p0("");
        setSupportActionBar(this.f12088a);
        getSupportActionBar().s(true);
        p0(q3.e(R.string.favourite));
        this.f12088a.setNavigationOnClickListener(new b());
        this.f12089b = (RecyclerView) findViewById(R.id.recycler_image_view);
        this.f12090c = new ug.a();
        this.f12091d = new q();
        this.f12099l = new r0(this);
        this.f12093f = new ah.a(this.f12090c, R.menu.image_select_menu, new c());
        this.f12100m = findViewById(R.id.empty_view);
    }

    private void q0() {
        this.f12090c.y0(true);
        this.f12089b.setAdapter(this.f12090c);
        this.f12090c.q0(this);
        this.f12090c.r0(this);
        this.f12090c.z0(true);
        this.f12090c.p0(true);
        this.f12090c.x0(true);
        this.f12095h = (yg.a) this.f12090c.A(yg.a.class);
        n3 n3Var = new n3();
        this.f12096i = n3Var;
        this.f12095h.J(n3Var);
        h6.a aVar = new h6.a(this.f12090c, this.f12089b, this, "HOME_ACTIVITY_VIEW_LAYOUT_KEY_V2");
        this.f12098k = aVar;
        aVar.b();
        m0();
    }

    public List<com.mikepenz.fastadapter.items.a> W() {
        ArrayList<com.mikepenz.fastadapter.items.a> arrayList = new ArrayList();
        n6.c cVar = new n6.c(-1L, 0);
        cVar.f49109d = 1;
        arrayList.addAll(CVDatabaseHandler.c2().t1(cVar));
        com.cv.lufick.common.db.a aVar = new com.cv.lufick.common.db.a(-1L, Boolean.FALSE);
        aVar.f13252d = 1;
        aVar.f13253e = "HOME_ACTIVITY_VIEW_LAYOUT_KEY_V2";
        arrayList.addAll(CVDatabaseHandler.c2().u1(aVar));
        for (com.mikepenz.fastadapter.items.a aVar2 : arrayList) {
            if (aVar2 instanceof q) {
                ((q) aVar2).f13972y = ViewSourceMode.FAV;
            }
            if (aVar2 instanceof p) {
                ((p) aVar2).f13931i = ViewSourceMode.FAV;
            }
        }
        return arrayList;
    }

    @Override // xg.k
    public boolean f(View view, sg.c cVar, l lVar, int i10) {
        t0(i10);
        if (this.f12094g != null) {
            return true;
        }
        return false;
    }

    @Override // xg.h
    public boolean k(View view, sg.c cVar, final l lVar, final int i10) {
        androidx.appcompat.view.b bVar;
        if (this.f12093f.i() != null) {
            this.f12093f.i().r(getString(R.string.selected_count) + TokenAuthenticationScheme.SCHEME_DELIMITER + this.f12090c.P().size());
            if (this.f12095h.v().size() == 0 && (bVar = this.f12094g) != null) {
                bVar.c();
                this.f12097j = true;
                this.f12095h.o();
                this.f12094g = null;
                return false;
            }
            return false;
        }
        i0(lVar, new e() { // from class: com.cv.docscanner.favorite.a
            @Override // com.cv.docscanner.favorite.e
            public final void a(boolean z10) {
                FavoriteActivity.this.Z(lVar, i10, z10);
            }
        });
        return false;
    }

    @Override // bh.b
    public boolean l(int i10, int i11) {
        return false;
    }

    public void m0() {
        Parcelable m02 = r0.m0(this.f12089b);
        this.f12090c.E0();
        this.f12090c.t();
        this.f12090c.C0(W());
        r0.y1(this.f12089b, m02);
        u0();
    }

    public void o0() {
        if (this.f12094g != null && this.f12095h.v().size() != 0) {
            this.f12095h.C(true);
            this.f12093f.i().r(getString(R.string.selected_count) + TokenAuthenticationScheme.SCHEME_DELIMITER + this.f12095h.v().size());
        }
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.appcompat.app.d, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        h6.a aVar = this.f12098k;
        if (aVar != null) {
            aVar.b();
        }
        androidx.appcompat.view.b bVar = this.f12094g;
        if (bVar != null) {
            bVar.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_favorite);
        e0.U(l0.class);
        n0();
        q0();
        this.f12090c.n0(new a());
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        ih.b.a(getMenuInflater(), this, R.menu.fav_screen_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(l0 l0Var) {
        to.c.d().u(l0Var);
        h6.a aVar = this.f12098k;
        if (aVar != null) {
            aVar.b();
        }
        m0();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.view_mode_new) {
            return super.onOptionsItemSelected(menuItem);
        }
        s0();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStart() {
        super.onStart();
        to.c.d().r(this);
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStop() {
        super.onStop();
        to.c.d().w(this);
    }

    public void p0(String str) {
        Toolbar toolbar = this.f12088a;
        if (toolbar == null) {
            return;
        }
        toolbar.setTitle(str);
    }

    public void r0(final ArrayList<p> arrayList, final ArrayList<q> arrayList2) {
        String e10;
        try {
            int size = arrayList.size() + arrayList2.size();
            View inflate = LayoutInflater.from(this.f12092e).inflate(R.layout.dialog_delete_folder_custom, (ViewGroup) null);
            TextView textView = (TextView) inflate.findViewById(R.id.content_msg);
            TextView textView2 = (TextView) inflate.findViewById(R.id.note_tag);
            final CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.checkbox_prompt);
            if (size > 1) {
                e10 = q3.e(R.string.multiple_doc_will_be_removed_all_server);
            } else {
                e10 = q3.e(R.string.single_doc_will_be_removed_all_server);
            }
            textView.setText(q3.e(R.string.delete_confirm) + " \n" + size + " File");
            if (Y(arrayList, arrayList2)) {
                textView2.setVisibility(0);
                textView2.setText(e10);
            } else {
                textView2.setVisibility(8);
            }
            checkBox.setText(q3.e(R.string.move_to_trash));
            checkBox.setChecked(w4.G0().d(AppMainActivity.N, true));
            new MaterialDialog.e(this.f12092e).T(q3.e(R.string.confirmation)).o(inflate, true).f(false).M(q3.e(R.string.delete)).K(new MaterialDialog.k() { // from class: b5.e
                @Override // com.afollestad.materialdialogs.MaterialDialog.k
                public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                    FavoriteActivity.this.d0(checkBox, arrayList, arrayList2, materialDialog, dialogAction);
                }
            }).F(q3.e(R.string.cancel)).I(new MaterialDialog.k() { // from class: b5.f
                @Override // com.afollestad.materialdialogs.MaterialDialog.k
                public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                    materialDialog.dismiss();
                }
            }).P();
        } catch (Exception unused) {
            Toast.makeText(this.f12092e, q3.e(R.string.unable_to_process_request), 0).show();
        }
    }

    public void s0() {
        View inflate = LayoutInflater.from(this.f12092e).inflate(R.layout.view_mode_new_layout, (ViewGroup) null);
        ViewLayout i10 = h6.a.i(com.cv.lufick.common.helper.c.d(), "HOME_ACTIVITY_VIEW_LAYOUT_KEY_V2");
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.list_item);
        LinearLayout linearLayout2 = (LinearLayout) inflate.findViewById(R.id.grid_item);
        final RadioButton radioButton = (RadioButton) inflate.findViewById(R.id.list_btn);
        final RadioButton radioButton2 = (RadioButton) inflate.findViewById(R.id.grid_btn);
        final Switch r62 = (Switch) inflate.findViewById(R.id.compact_item);
        ((IconicsImageView) inflate.findViewById(R.id.list_image)).setIcon(k2.p(CommunityMaterial.Icon3.cmd_view_list));
        ((IconicsImageView) inflate.findViewById(R.id.grid_image)).setIcon(k2.p(CommunityMaterial.Icon3.cmd_view_grid));
        ((IconicsImageView) inflate.findViewById(R.id.compact_grid_image)).setIcon(k2.p(CommunityMaterial.Icon3.cmd_view_grid_outline));
        boolean z10 = true;
        if (i10 != ViewLayout.LIST_VIEW && i10 != ViewLayout.LIST_VIEW_COMPACT) {
            if (i10 == ViewLayout.GRID_VIEW || i10 == ViewLayout.GRID_VIEW_COMPAT) {
                radioButton2.setChecked(true);
                radioButton.setChecked(false);
            }
        } else {
            radioButton.setChecked(true);
            radioButton2.setChecked(false);
        }
        if (i10 != ViewLayout.GRID_VIEW_COMPAT && i10 != ViewLayout.LIST_VIEW_COMPACT) {
            z10 = false;
        }
        r62.setChecked(z10);
        new MaterialDialog.e(this.f12092e).o(inflate, false).t(k2.p(CommunityMaterial.Icon.cmd_eye)).S(R.string.view_mode).f(false).L(R.string.apply).E(R.string.cancel).K(new MaterialDialog.k() { // from class: b5.a
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                FavoriteActivity.e0(r62, radioButton, materialDialog, dialogAction);
            }
        }).I(new MaterialDialog.k() { // from class: b5.b
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                materialDialog.dismiss();
            }
        }).P();
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: b5.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FavoriteActivity.g0(radioButton, radioButton2, view);
            }
        });
        linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: b5.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FavoriteActivity.h0(radioButton, radioButton2, view);
            }
        });
    }

    public void t0(int i10) {
        try {
            androidx.appcompat.view.b l10 = this.f12093f.l(this, i10);
            this.f12094g = l10;
            this.f12097j = false;
            if (l10 != null) {
                this.f12094g.r(getString(R.string.selected_count) + TokenAuthenticationScheme.SCHEME_DELIMITER + this.f12090c.P().size());
            }
        } catch (Exception e10) {
            o6.a.h(e10);
            Toast.makeText(this.f12092e, q3.e(R.string.unable_to_process_request), 0).show();
        }
    }

    public void u0() {
        ug.a aVar = this.f12090c;
        if (aVar != null && aVar.H0() > 0) {
            this.f12100m.setVisibility(8);
        } else {
            this.f12100m.setVisibility(0);
        }
    }

    @Override // bh.b
    public void j(int i10, int i11) {
    }
}

package com.cv.docscanner.activity;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.common.SearchManager;
import com.cv.lufick.cloudsystem.sync.r0;
import com.cv.lufick.common.ViewTypeModels.ViewLayout;
import com.cv.lufick.common.app_enums.TRANSFER_TYPE;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.DocumentCategoryEnum;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.l1;
import com.cv.lufick.common.helper.m3;
import com.cv.lufick.common.helper.p3;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.common.helper.y0;
import com.cv.lufick.common.helper.z;
import com.cv.lufick.common.misc.n0;
import com.cv.lufick.common.model.e;
import com.cv.lufick.common.model.q;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import g5.e7;
import g5.ia;
import h6.f;
import h6.h;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import n5.p;
import r4.a2;
import r4.b2;
import r4.c2;
import r4.d2;
import r4.e2;
import r4.r1;
import r4.s1;
import r4.t1;
import r4.u1;
import r4.v1;
import r4.w1;
import r4.x1;
import r4.y1;
import r4.z1;
import sg.l;
/* loaded from: classes.dex */
public class MoveDocumentsActivity extends com.cv.lufick.common.activity.b {

    /* renamed from: a */
    public ug.a f11229a;

    /* renamed from: b */
    View f11230b;

    /* renamed from: c */
    View f11231c;

    /* renamed from: d */
    TextView f11232d;

    /* renamed from: e */
    RecyclerView f11233e;

    /* renamed from: f */
    h6.a f11234f;

    /* renamed from: g */
    HashMap<Long, Parcelable> f11235g = new HashMap<>();

    /* renamed from: h */
    public long f11236h = 0;

    /* renamed from: i */
    Activity f11237i;

    /* renamed from: j */
    public View f11238j;

    /* renamed from: k */
    public ia f11239k;

    /* renamed from: l */
    Toolbar f11240l;

    /* renamed from: m */
    SearchManager f11241m;

    /* renamed from: n */
    TextView f11242n;

    /* loaded from: classes.dex */
    class a extends xg.a {
        a() {
            MoveDocumentsActivity.this = r1;
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof f.b) {
                return ((f.b) e0Var).f44247o;
            }
            if (e0Var instanceof h.b) {
                return ((h.b) e0Var).f44263n;
            }
            return null;
        }

        @Override // xg.a
        public void c(View view, int i10, sg.b bVar, l lVar) {
            boolean z10;
            if (lVar instanceof q) {
                q qVar = (q) lVar;
                if (MoveDocumentsActivity.this.f11239k.f43163g == TRANSFER_TYPE.MOVE) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (qVar.f13963p) {
                    DocumentCategoryEnum m10 = qVar.m();
                    DocumentCategoryEnum documentCategoryEnum = DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY;
                    int i11 = R.string.can_not_move_here;
                    if (m10 == documentCategoryEnum) {
                        if (!z10) {
                            i11 = R.string.can_not_copy_here;
                        }
                    } else if (!z10) {
                        i11 = R.string.same_file_copy_message;
                    }
                    Toast.makeText(MoveDocumentsActivity.this.f11237i, i11, 0).show();
                }
            }
        }
    }

    private void A0(long j10) {
        String e10;
        ia iaVar = this.f11239k;
        if (iaVar.f43157a != null) {
            if (iaVar.f43163g == TRANSFER_TYPE.MOVE) {
                CVDatabaseHandler.c2().v2(j10, this.f11239k.f43157a.i());
                B0();
                y0();
            }
        } else if (!iaVar.f().isEmpty()) {
            c0(j10);
        } else if (!this.f11239k.e().isEmpty()) {
            q S1 = CVDatabaseHandler.c2().S1(this.f11239k.e().get(0).z());
            if (this.f11239k.e().size() == 1) {
                if (this.f11239k.e().get(0).U() != null && !w4.L(this.f11239k.e().get(0).U(), "")) {
                    e10 = this.f11239k.e().get(0).U();
                } else {
                    e10 = p3.e();
                }
            } else {
                e10 = p3.e();
            }
            new z(this.f11237i, this.f11236h, new a2(this, S1)).E(e10).F(q3.e(R.string.name)).t(true).H();
        }
    }

    private void C0() {
        if (this.f11236h == 0) {
            this.f11240l.setSubtitle(R.string.select_a_target_Folder);
            k2.v(this.f11240l, CommunityMaterial.Icon.cmd_close);
            return;
        }
        e F1 = CVDatabaseHandler.c2().F1(this.f11236h);
        if (F1 != null) {
            this.f11240l.setSubtitle(F1.n());
        }
        k2.v(this.f11240l, CommunityMaterial.Icon.cmd_arrow_left);
    }

    public void b0(String str, String str2) {
        e eVar = new e();
        eVar.B(w4.L0());
        eVar.H(this.f11236h);
        eVar.G(str.substring(0, 1).toUpperCase() + str.substring(1));
        eVar.A(str2);
        eVar.C(w4.T());
        eVar.E(0);
        CVDatabaseHandler.c2().b(eVar);
        r0(this.f11236h, false);
    }

    private void c0(long j10) {
        m2.e.d(new d2(this, j10)).g(new e2(this, w4.B1(this.f11237i)), m2.e.f48664k);
    }

    private void d0() {
        if (this.f11229a.getItemCount() > 0) {
            this.f11238j.setVisibility(8);
        } else {
            this.f11238j.setVisibility(0);
        }
    }

    public /* synthetic */ Object e0(long j10) {
        try {
            Iterator<q> it2 = this.f11239k.f().iterator();
            while (it2.hasNext()) {
                q next = it2.next();
                TRANSFER_TYPE transfer_type = this.f11239k.f43163g;
                if (transfer_type == TRANSFER_TYPE.MOVE) {
                    CVDatabaseHandler.c2().w2(next.A(), j10);
                } else if (transfer_type == TRANSFER_TYPE.COPY) {
                    q b10 = e7.b(next, l1.m(next.D(), j10), this.f11236h, next.j());
                    if (y0.f(next)) {
                        w4.u(next.h(this), new File(x3.o(this.f11237i), b10.A() + "." + b10.n().getExtension()));
                    } else if (y0.h(next)) {
                        e7.j(b10, CVDatabaseHandler.c2().u1(new com.cv.lufick.common.db.a(next.A(), com.cv.lufick.common.db.a.f13248h)), this.f11239k.f43163g);
                    }
                }
            }
            return null;
        } catch (Exception e10) {
            throw e10;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    public /* synthetic */ Object f0(MaterialDialog materialDialog, m2.e eVar) {
        w4.k(materialDialog);
        if (!eVar.m()) {
            B0();
            y0();
            return null;
        }
        Toast.makeText(this, o6.a.h(eVar.i()), 1).show();
        return null;
    }

    public /* synthetic */ void g0(l lVar, boolean z10) {
        this.f11241m.f();
        r0(((e) lVar).i(), true);
    }

    public /* synthetic */ void h0(q qVar, boolean z10) {
        x0(qVar);
    }

    public /* synthetic */ boolean i0(View view, sg.c cVar, l lVar, int i10) {
        boolean z10 = true;
        if (lVar instanceof e) {
            e eVar = (e) lVar;
            if (m3.i(eVar)) {
                p.E(this.f11237i, eVar, new y1(this, lVar));
            } else {
                this.f11241m.f();
                r0(eVar.i(), true);
            }
        } else if ((lVar instanceof q) && this.f11239k.e() != null && !this.f11239k.e().isEmpty()) {
            q qVar = (q) lVar;
            if (this.f11239k.f43163g != TRANSFER_TYPE.MOVE) {
                z10 = false;
            }
            if (qVar.f13963p) {
                DocumentCategoryEnum m10 = qVar.m();
                DocumentCategoryEnum documentCategoryEnum = DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY;
                int i11 = R.string.can_not_move_here;
                if (m10 == documentCategoryEnum) {
                    if (!z10) {
                        i11 = R.string.can_not_copy_here;
                    }
                } else if (!z10) {
                    i11 = R.string.same_file_copy_message;
                }
                Toast.makeText(this.f11237i, i11, 0).show();
                return false;
            } else if (m3.i(qVar)) {
                p.E(this.f11237i, qVar, new z1(this, qVar));
            } else {
                x0(qVar);
            }
        }
        return false;
    }

    public /* synthetic */ void j0(View view) {
        new z(this.f11237i, this.f11236h, new b2(this)).F(q3.e(R.string.name)).H();
    }

    public /* synthetic */ void k0(View view) {
        A0(this.f11236h);
    }

    public /* synthetic */ void l0(View view) {
        if (a0()) {
            e F1 = CVDatabaseHandler.c2().F1(this.f11236h);
            if (F1 != null) {
                r0(F1.o(), false);
                return;
            }
            return;
        }
        finish();
    }

    public /* synthetic */ void m0(q qVar, MaterialDialog materialDialog, DialogAction dialogAction) {
        z0(qVar);
    }

    public /* synthetic */ Object o0(MaterialDialog materialDialog, m2.e eVar) {
        w4.k(materialDialog);
        if (!eVar.m()) {
            B0();
            finish();
            Toast.makeText(this.f11237i, this.f11239k.f43163g.getSuccessMSG(), 0).show();
            return null;
        }
        Toast.makeText(this.f11237i, o6.a.h(eVar.i()), 0).show();
        return null;
    }

    public /* synthetic */ Object p0(q qVar) {
        try {
            Thread.sleep(1000L);
            e7.j(qVar, this.f11239k.e(), this.f11239k.f43163g);
            return null;
        } catch (Exception e10) {
            throw e10;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    public /* synthetic */ void q0(q qVar, String str, String str2) {
        if (!this.f11239k.e().isEmpty()) {
            z0(e7.b(qVar, l1.m(str, this.f11236h), this.f11236h, w4.T()));
        }
    }

    private ArrayList<e> t0(ArrayList<e> arrayList) {
        if (this.f11239k.f43157a == null) {
            e7.d(arrayList);
            return arrayList;
        }
        ArrayList<e> arrayList2 = new ArrayList<>();
        Iterator<e> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            e next = it2.next();
            if (next.i() != this.f11239k.f43157a.i()) {
                next.f13834l = true;
                next.f13836n = true;
                arrayList2.add(next);
            }
        }
        return arrayList2;
    }

    private void w0() {
        String str;
        ia iaVar = this.f11239k;
        if (iaVar != null) {
            str = iaVar.f43163g.getDisableName();
        } else {
            str = "";
        }
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.f11240l = toolbar;
        toolbar.setTitle(str);
        this.f11240l.setSubtitle(R.string.select_a_target_Folder);
        this.f11240l.setNavigationIcon(k2.j(CommunityMaterial.Icon.cmd_close));
        setSupportActionBar(this.f11240l);
        this.f11240l.setNavigationOnClickListener(new c2(this));
    }

    private void x0(q qVar) {
        String e10 = q3.e(R.string.are_you_sure_want_to_move_into);
        if (this.f11239k.f43163g == TRANSFER_TYPE.COPY) {
            e10 = q3.e(R.string.are_you_sure_want_to_copy_into);
        }
        MaterialDialog.e eVar = new MaterialDialog.e(this.f11237i);
        eVar.m(e10 + "\n" + qVar.D()).f(false).M(q3.e(R.string.yes)).K(new s1(this, qVar)).F(q3.e(R.string.f11023no)).I(new t1()).P();
    }

    private void y0() {
        Toast.makeText(this, this.f11239k.f43163g.getSuccessMSG(), 0).show();
        to.c.d().p(new n0());
        finish();
    }

    private void z0(q qVar) {
        m2.e.d(new u1(this, qVar)).g(new v1(this, w4.B1(this)), m2.e.f48664k);
    }

    public void B0() {
        if (r0.E() && r0.A()) {
            r2.j("Call for auto add sync started.", 3);
            com.cv.lufick.cloudsystem.sync.a.d(this.f11237i, false);
            return;
        }
        r2.j("Call for auto add sync, but disabled", 3);
    }

    public boolean a0() {
        if (this.f11236h == 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (a0()) {
            e F1 = CVDatabaseHandler.c2().F1(this.f11236h);
            if (F1 != null) {
                r0(F1.o(), false);
                return;
            }
            return;
        }
        finish();
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.appcompat.app.d, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        h6.a aVar = this.f11234f;
        if (aVar != null) {
            aVar.l();
        }
        r0(this.f11236h, false);
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_move_documents);
        this.f11237i = this;
        Parcelable parcelableExtra = getIntent().getParcelableExtra("TRANSFER_MODEL_KEY");
        if (parcelableExtra instanceof ia) {
            ia iaVar = (ia) parcelableExtra;
            this.f11239k = iaVar;
            iaVar.a();
        }
        ia iaVar2 = this.f11239k;
        if (iaVar2 != null && iaVar2.f43163g != null) {
            if (iaVar2.f() == null && this.f11239k.f().isEmpty() && this.f11239k.e().isEmpty()) {
                Toast.makeText(this, q3.e(R.string.no_files_to_move), 0).show();
                finish();
                return;
            }
            w0();
            this.f11230b = findViewById(R.id.create_folder);
            this.f11231c = findViewById(R.id.move_here);
            this.f11238j = findViewById(R.id.empty_view);
            this.f11232d = (TextView) findViewById(R.id.move_here_text_view);
            this.f11233e = (RecyclerView) findViewById(R.id.folder_recycler_view);
            this.f11242n = (TextView) findViewById(R.id.search_not_found_txt);
            this.f11233e.setLayoutManager(new LinearLayoutManager(this));
            this.f11233e.setItemAnimator(new g());
            ug.a aVar = new ug.a();
            this.f11229a = aVar;
            aVar.y0(true);
            this.f11233e.setAdapter(this.f11229a);
            this.f11229a.z0(false);
            this.f11229a.q0(new r1(this));
            this.f11229a.n0(new a());
            this.f11230b.setOnClickListener(new w1(this));
            this.f11231c.setOnClickListener(new x1(this));
            h6.a aVar2 = new h6.a(this.f11229a, this.f11233e, this, null);
            this.f11234f = aVar2;
            aVar2.l();
            r0(this.f11236h, false);
            e7.f(this.f11239k, this.f11232d);
            return;
        }
        Toast.makeText(this, q3.e(R.string.no_files_to_move), 0).show();
        finish();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        ih.b.a(getMenuInflater(), this, R.menu.move_menu, menu);
        this.f11241m = new SearchManager(this, this.f11242n, menu, this.f11229a, new b(), false);
        return super.onCreateOptionsMenu(menu);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        to.c.d().p(new com.cv.lufick.common.misc.r0());
        to.c.d().p(new n0());
        to.c.d().p(new com.cv.lufick.common.misc.y0());
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return super.onOptionsItemSelected(menuItem);
    }

    public void r0(long j10, boolean z10) {
        v0(this.f11236h);
        this.f11229a.E0();
        this.f11229a.t();
        n6.a aVar = new n6.a(j10, 0);
        ViewLayout viewLayout = ViewLayout.LIST_VIEW;
        aVar.f49104c = viewLayout;
        ArrayList<e> t02 = t0(CVDatabaseHandler.c2().T0(aVar));
        if (t02.size() > 0) {
            this.f11229a.D0(new com.cv.docscanner.common.h(null, "Folders", t02.size(), true).withSelectable(false).withEnabled(false));
        }
        this.f11229a.C0(t02);
        n6.c a10 = new n6.c(j10, 0).a(true);
        a10.f49111f = viewLayout;
        a10.f49108c = false;
        ArrayList<q> t12 = CVDatabaseHandler.c2().t1(a10);
        e7.e(t12, this.f11239k);
        if (t12.size() > 0) {
            this.f11229a.D0(new com.cv.docscanner.common.h(null, "Documents", t12.size(), false).withSelectable(false).withEnabled(false));
        }
        this.f11229a.C0(t12);
        this.f11236h = j10;
        u0(j10, z10);
        d0();
        C0();
    }

    public void s0() {
        if (this.f11233e == null) {
            return;
        }
        SearchManager searchManager = this.f11241m;
        if (searchManager != null && searchManager.i()) {
            this.f11241m.n();
            SearchManager searchManager2 = this.f11241m;
            searchManager2.r(searchManager2.g().trim(), false);
            return;
        }
        r0(this.f11236h, false);
    }

    public void u0(long j10, boolean z10) {
        try {
            if (this.f11235g.get(Long.valueOf(j10)) != null && !z10) {
                g5.r0.y1(this.f11233e, this.f11235g.get(Long.valueOf(j10)));
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void v0(long j10) {
        try {
            this.f11235g.put(Long.valueOf(j10), g5.r0.m0(this.f11233e));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    /* loaded from: classes.dex */
    class b implements SearchManager.c {
        b() {
            MoveDocumentsActivity.this = r1;
        }

        @Override // com.cv.docscanner.common.SearchManager.c
        public long a() {
            return MoveDocumentsActivity.this.f11236h;
        }

        @Override // com.cv.docscanner.common.SearchManager.c
        public void c() {
            MoveDocumentsActivity.this.s0();
        }

        @Override // com.cv.docscanner.common.SearchManager.c
        public void d(int i10) {
            View view = MoveDocumentsActivity.this.f11238j;
            if (view != null) {
                view.setVisibility(i10);
            }
        }

        @Override // com.cv.docscanner.common.SearchManager.c
        public void b() {
        }
    }
}

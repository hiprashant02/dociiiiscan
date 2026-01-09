package com.cv.docscanner.trash;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.trash.TrashActivity;
import com.cv.lufick.cloudsystem.sync.LocalBackupDBSync;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.m0;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.r0;
import com.cv.lufick.common.misc.u;
import com.cv.lufick.common.misc.v0;
import com.cv.lufick.common.model.e;
import com.cv.lufick.common.model.p;
import com.cv.lufick.common.model.q;
import com.cv.lufick.common.model.s;
import com.cv.lufick.qrgenratorpro.my_qr_db.MyQRData;
import com.cv.lufick.qrgenratorpro.my_qr_db.MyQRDbHandler;
import g5.g8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
import s5.f;
import s5.g;
import s5.h;
import sg.l;
import t5.a;
import xg.d;
/* loaded from: classes2.dex */
public class TrashActivity extends com.cv.lufick.common.activity.b implements d<t5.a> {

    /* renamed from: a */
    RecyclerView f12296a;

    /* renamed from: b */
    RelativeLayout f12297b;

    /* renamed from: c */
    Activity f12298c;

    /* renamed from: d */
    SearchView f12299d;

    /* renamed from: e */
    ug.a f12300e;

    /* renamed from: f */
    Toolbar f12301f;

    /* renamed from: g */
    TextView f12302g;

    /* renamed from: h */
    public int f12303h = 0;

    /* renamed from: i */
    SearchView.m f12304i;

    /* loaded from: classes2.dex */
    public class a implements SearchView.m {
        a() {
            TrashActivity.this = r1;
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean onQueryTextChange(String str) {
            if (!TextUtils.isEmpty(str)) {
                TrashActivity.this.f12300e.F0(str);
                return false;
            }
            TrashActivity.this.g0();
            return false;
        }

        @Override // androidx.appcompat.widget.SearchView.m
        public boolean onQueryTextSubmit(String str) {
            if (!TextUtils.isEmpty(str)) {
                TrashActivity.this.f12300e.F0(str);
                return false;
            }
            TrashActivity.this.g0();
            return false;
        }
    }

    /* loaded from: classes2.dex */
    public class b extends xg.a<t5.a> {
        b() {
            TrashActivity.this = r1;
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof a.C0708a) {
                return ((a.C0708a) e0Var).f52839i;
            }
            return null;
        }

        @Override // xg.a
        /* renamed from: d */
        public void c(View view, int i10, sg.b<t5.a> bVar, t5.a aVar) {
            String str;
            if (aVar.f() instanceof e) {
                CVDatabaseHandler.c2().G2(((e) aVar.f()).i());
                str = ((e) aVar.f()).n();
            } else if (aVar.f() instanceof q) {
                q qVar = (q) aVar.f();
                CVDatabaseHandler.c2().I2(qVar.A());
                str = qVar.D();
            } else if (aVar.f() instanceof p) {
                p pVar = (p) aVar.f();
                CVDatabaseHandler.c2().K2(pVar.B());
                str = pVar.K();
            } else {
                if (aVar.f() instanceof MyQRData) {
                    MyQRDbHandler.getInstance().unTrashQR(((MyQRData) aVar.f()).getQrNo());
                }
                str = "";
            }
            to.c.d().p(new r0());
            TrashActivity.this.i0();
            TrashActivity trashActivity = TrashActivity.this;
            Toast.makeText(trashActivity, str + " Restored Successfully", 0).show();
        }
    }

    /* loaded from: classes2.dex */
    public class c extends xg.a<t5.a> {
        c() {
            TrashActivity.this = r1;
        }

        public /* synthetic */ void f(t5.a aVar, DialogInterface dialogInterface, int i10) {
            TrashActivity.this.W(aVar);
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof a.C0708a) {
                return ((a.C0708a) e0Var).f52838h;
            }
            return null;
        }

        @Override // xg.a
        /* renamed from: h */
        public void c(View view, int i10, sg.b<t5.a> bVar, final t5.a aVar) {
            bb.b bVar2 = new bb.b(TrashActivity.this);
            bVar2.t(R.string.confirmation);
            bVar2.h(R.string.delete_confirm);
            bVar2.q(q3.e(R.string.delete), new DialogInterface.OnClickListener() { // from class: com.cv.docscanner.trash.a
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    TrashActivity.c.this.f(aVar, dialogInterface, i11);
                }
            });
            bVar2.l(q3.e(R.string.f11023no), new DialogInterface.OnClickListener() { // from class: com.cv.docscanner.trash.b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    dialogInterface.cancel();
                }
            });
            bVar2.w();
        }
    }

    private void U(ArrayList<? extends com.cv.lufick.common.misc.a> arrayList, String str) {
        ArrayList arrayList2 = new ArrayList();
        Iterator<? extends com.cv.lufick.common.misc.a> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new t5.a(it2.next(), this));
        }
        s sVar = new s();
        sVar.f13978a = str;
        sVar.f13979b = "";
        this.f12300e.D0(sVar);
        this.f12300e.C0(arrayList2);
    }

    private void Y() {
        this.f12304i = new a();
    }

    public /* synthetic */ Object Z() {
        for (Object obj : this.f12300e.I0()) {
            if (obj instanceof t5.a) {
                h0((t5.a) obj);
            }
        }
        return null;
    }

    public /* synthetic */ Object a0(MaterialDialog materialDialog, m2.e eVar) {
        w4.k(materialDialog);
        if (!eVar.m()) {
            i0();
            Toast.makeText(this, q3.e(R.string.deleted_successfully), 0).show();
            to.c.d().p(new u());
            return null;
        }
        i0();
        Toast.makeText(com.cv.lufick.common.helper.c.d(), o6.a.h(eVar.i()), 0).show();
        return null;
    }

    public /* synthetic */ Object b0(t5.a aVar) {
        h0(aVar);
        return null;
    }

    public /* synthetic */ Object c0(MaterialDialog materialDialog, m2.e eVar) {
        w4.k(materialDialog);
        i0();
        if (!eVar.m()) {
            to.c.d().p(new u());
            return null;
        }
        Toast.makeText(this, o6.a.h(eVar.i()), 1).show();
        return null;
    }

    public static /* synthetic */ boolean d0(l lVar, CharSequence charSequence) {
        try {
            if (!(lVar instanceof t5.a)) {
                return false;
            }
            return ((t5.a) lVar).g().toLowerCase().contains(charSequence.toString().toLowerCase());
        } catch (Exception e10) {
            o6.a.h(e10);
            return false;
        }
    }

    public /* synthetic */ void e0(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        V();
    }

    private void h0(t5.a aVar) {
        if (aVar.f() instanceof e) {
            m0.b((e) aVar.f());
        } else if (aVar.f() instanceof q) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((q) aVar.f());
            m0.c(this.f12298c, arrayList);
        } else if (aVar.f() instanceof p) {
            m0.e((p) aVar.f());
        } else if (aVar.f() instanceof MyQRData) {
            m0.g((MyQRData) aVar.f());
        }
    }

    public /* synthetic */ void lambda$onCreate$0(View view) {
        finish();
    }

    void V() {
        m2.e.d(new s5.d(this)).g(new s5.e(this, w4.B1(this)), m2.e.f48664k);
    }

    void W(t5.a aVar) {
        m2.e.d(new g(this, aVar)).g(new h(this, w4.B1(this)), m2.e.f48664k);
    }

    public void X() {
        this.f12300e.n0(new b());
        this.f12300e.n0(new c());
        this.f12300e.L0().b(new f());
        this.f12300e.L0().c(this);
    }

    @Override // xg.d
    public void g(CharSequence charSequence, List<t5.a> list) {
        if (list != null && list.size() > 0) {
            this.f12297b.setVisibility(8);
            return;
        }
        this.f12297b.setVisibility(0);
        this.f12302g.setText(R.string.search_not_found);
    }

    void g0() {
        this.f12300e.E0();
        this.f12300e.F0("");
        this.f12303h = 0;
        ArrayList<e> T0 = CVDatabaseHandler.c2().T0(new n6.a(-1L, 1));
        if (T0.size() > 0) {
            U(T0, q3.e(R.string.folders));
            this.f12303h++;
        }
        n6.c cVar = new n6.c(-1L, 1);
        cVar.f49108c = true;
        cVar.f49110e = n6.c.f49105g;
        ArrayList<q> t12 = CVDatabaseHandler.c2().t1(cVar);
        if (t12.size() > 0) {
            U(t12, q3.e(R.string.documents_multiple));
            this.f12303h++;
        }
        ArrayList<p> u12 = CVDatabaseHandler.c2().u1(new com.cv.lufick.common.db.a(-1L, Boolean.TRUE));
        if (u12.size() > 0) {
            U(u12, q3.e(R.string.pages));
            this.f12303h++;
        }
        ArrayList<MyQRData> allMyQR = MyQRDbHandler.getInstance().getAllMyQR(1);
        if (allMyQR.size() > 0) {
            U(allMyQR, q3.e(R.string.qr_codes));
        }
        if (this.f12300e.H0() > 0) {
            this.f12297b.setVisibility(8);
            return;
        }
        this.f12297b.setVisibility(0);
        this.f12302g.setText(R.string.no_documents_in_trash);
    }

    public void i0() {
        if (this.f12296a == null) {
            return;
        }
        SearchView searchView = this.f12299d;
        if (searchView != null && !searchView.isIconified()) {
            g0();
            this.f12304i.onQueryTextSubmit(String.valueOf(this.f12299d.getQuery()));
            return;
        }
        g0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_trash);
        this.f12298c = this;
        this.f12302g = (TextView) findViewById(R.id.empty_list_text);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, 1, false);
        Toolbar toolbar = (Toolbar) findViewById(R.id.trash_toolbar);
        this.f12301f = toolbar;
        toolbar.setTitle(q3.e(R.string.trash));
        setSupportActionBar(this.f12301f);
        getSupportActionBar().s(true);
        this.f12301f.setNavigationOnClickListener(new s5.a(this));
        this.f12296a = (RecyclerView) findViewById(R.id.trash_list_view);
        this.f12297b = (RelativeLayout) findViewById(R.id.trash_noItem);
        ug.a aVar = new ug.a();
        this.f12300e = aVar;
        this.f12296a.setAdapter(aVar);
        this.f12296a.setLayoutManager(linearLayoutManager);
        i0();
        X();
        Y();
        LocalBackupDBSync.c0(true);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.clear();
        ih.b.b(this.f12298c.getMenuInflater(), this.f12298c, R.menu.trash_folder_menu, menu, true);
        SearchView searchView = (SearchView) menu.findItem(R.id.search_section).getActionView();
        this.f12299d = searchView;
        SearchView.m mVar = this.f12304i;
        if (mVar != null) {
            searchView.setOnQueryTextListener(mVar);
        }
        return true;
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(v0 v0Var) {
        to.c.d().u(v0Var);
        i0();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        switch (menuItem.getItemId()) {
            case R.id.menu_trash_delete /* 2131363341 */:
                if (this.f12300e.H0() > 0) {
                    bb.b bVar = new bb.b(this);
                    bVar.t(R.string.confirmation);
                    bVar.h(R.string.delete_confirm);
                    bVar.q(q3.e(R.string.delete), new s5.b(this));
                    bVar.l(q3.e(R.string.f11023no), new s5.c());
                    bVar.w();
                } else {
                    Toast.makeText(this, q3.e(R.string.not_found), 0).show();
                }
                return true;
            case R.id.menu_trash_trash /* 2131363342 */:
                if (this.f12300e.H0() > 0) {
                    CVDatabaseHandler.c2().H2();
                    CVDatabaseHandler.c2().J2();
                    CVDatabaseHandler.c2().L2();
                    MyQRDbHandler.getInstance().unTrashAllQR();
                    to.c.d().p(new r0());
                    g8.f(this.f12300e.I0());
                    i0();
                    Toast.makeText(this, "Restored Successfully", 0).show();
                } else {
                    Toast.makeText(this, q3.e(R.string.not_found), 0).show();
                }
                return true;
            default:
                return super.onOptionsItemSelected(menuItem);
        }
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

    @Override // xg.d
    public void A() {
    }
}

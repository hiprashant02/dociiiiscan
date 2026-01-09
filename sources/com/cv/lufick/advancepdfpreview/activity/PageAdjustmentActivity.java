package com.cv.lufick.advancepdfpreview.activity;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.view.b;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.ImageActivity;
import com.cv.docscanner.cameraX.CaptureTypeMenuEnum;
import com.cv.docscanner.cameraX.NewCameraXActivity;
import com.cv.docscanner.cameraX.k0;
import com.cv.lufick.advancepdfpreview.helper.PageAdjustmentEnum;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.PDFOperation;
import com.cv.lufick.common.helper.PageImportEnum;
import com.cv.lufick.common.helper.j;
import com.cv.lufick.common.helper.k3;
import com.cv.lufick.common.helper.m0;
import com.cv.lufick.common.helper.n3;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.y0;
import com.cv.lufick.common.model.p;
import com.cv.lufick.common.model.q;
import com.cv.lufick.common.model.y;
import com.cv.lufick.imagepicker.NewGalleryActivity;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import g5.ha;
import g5.r0;
import h6.k;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m2.e;
import org.greenrobot.eventbus.ThreadMode;
import w5.m;
import w5.o;
import y5.n;
import y5.r;
/* loaded from: classes2.dex */
public class PageAdjustmentActivity extends com.cv.lufick.common.activity.b implements bh.b {

    /* renamed from: a */
    q f12640a;

    /* renamed from: b */
    Toolbar f12641b;

    /* renamed from: c */
    RecyclerView f12642c;

    /* renamed from: d */
    RecyclerView f12643d;

    /* renamed from: e */
    Activity f12644e;

    /* renamed from: f */
    public ug.a<com.mikepenz.fastadapter.items.a> f12645f;

    /* renamed from: g */
    bh.c f12646g;

    /* renamed from: h */
    l f12647h;

    /* renamed from: i */
    ah.a f12648i;

    /* renamed from: j */
    n3 f12649j;

    /* renamed from: k */
    yg.a f12650k;

    /* renamed from: l */
    public androidx.appcompat.view.b f12651l;

    /* renamed from: m */
    private Uri f12652m;

    /* renamed from: n */
    List<p> f12653n = new ArrayList();

    /* renamed from: o */
    long f12654o = 0;

    /* loaded from: classes2.dex */
    public class a extends xg.a<com.mikepenz.fastadapter.items.a> {
        a() {
            PageAdjustmentActivity.this = r1;
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof r.a) {
                return ((r.a) e0Var).f55152h;
            }
            return null;
        }

        @Override // xg.a
        /* renamed from: d */
        public void c(View view, int i10, sg.b<com.mikepenz.fastadapter.items.a> bVar, com.mikepenz.fastadapter.items.a aVar) {
            PageAdjustmentActivity.this.u0(aVar, i10);
        }
    }

    /* loaded from: classes2.dex */
    public class b extends xg.a<com.mikepenz.fastadapter.items.a> {
        b() {
            PageAdjustmentActivity.this = r1;
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof r.a) {
                return ((r.a) e0Var).f55148d;
            }
            return null;
        }

        @Override // xg.a
        /* renamed from: d */
        public void c(View view, int i10, sg.b<com.mikepenz.fastadapter.items.a> bVar, com.mikepenz.fastadapter.items.a aVar) {
            PageAdjustmentActivity.this.u0(aVar, i10);
        }
    }

    /* loaded from: classes2.dex */
    public static /* synthetic */ class c {

        /* renamed from: a */
        static final /* synthetic */ int[] f12657a;

        static {
            int[] iArr = new int[PageAdjustmentEnum.values().length];
            f12657a = iArr;
            try {
                iArr[PageAdjustmentEnum.SHARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f12657a[PageAdjustmentEnum.ADD_PAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f12657a[PageAdjustmentEnum.DELETE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f12657a[PageAdjustmentEnum.SAVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes2.dex */
    public class d implements b.a {
        d() {
            PageAdjustmentActivity.this = r1;
        }

        @Override // androidx.appcompat.view.b.a
        public boolean onActionItemClicked(androidx.appcompat.view.b bVar, MenuItem menuItem) {
            PageAdjustmentActivity pageAdjustmentActivity = PageAdjustmentActivity.this;
            ArrayList b10 = pageAdjustmentActivity.f12649j.b(r.class, pageAdjustmentActivity.f12645f);
            if (b10.size() == 0) {
                Toast.makeText(PageAdjustmentActivity.this.f12644e, q3.e(R.string.please_select_any_image), 0).show();
                return false;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it2 = b10.iterator();
            while (it2.hasNext()) {
                arrayList.add(((r) it2.next()).f55145a);
            }
            if (menuItem.getItemId() == R.id.select_all) {
                PageAdjustmentActivity.this.t0();
                return true;
            }
            return true;
        }

        @Override // androidx.appcompat.view.b.a
        public boolean onCreateActionMode(androidx.appcompat.view.b bVar, Menu menu) {
            menu.clear();
            ih.b.a(PageAdjustmentActivity.this.getMenuInflater(), PageAdjustmentActivity.this, R.menu.page_adjustment_menu, menu);
            return true;
        }

        @Override // androidx.appcompat.view.b.a
        public void onDestroyActionMode(androidx.appcompat.view.b bVar) {
            PageAdjustmentActivity.this.Y();
        }

        @Override // androidx.appcompat.view.b.a
        public boolean onPrepareActionMode(androidx.appcompat.view.b bVar, Menu menu) {
            return false;
        }
    }

    private void W() {
        if (k0.m()) {
            r0();
            return;
        }
        Intent intent = new Intent(this.f12644e, NewCameraXActivity.class);
        intent.putExtra("folderDataModalKey", this.f12640a);
        startActivity(intent);
    }

    private void X(ArrayList<p> arrayList) {
        e.d(new w5.q(arrayList)).g(new w5.r(this, new k3(this.f12644e).j()), e.f48664k);
    }

    private List<com.mikepenz.fastadapter.items.a> Z() {
        ArrayList arrayList = new ArrayList();
        this.f12653n = CVDatabaseHandler.c2().u1(new com.cv.lufick.common.db.a(this.f12640a.A(), Boolean.FALSE));
        ArrayList arrayList2 = new ArrayList();
        for (p pVar : this.f12653n) {
            arrayList2.add(new r(pVar));
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public static ArrayList<p> a0(List<com.mikepenz.fastadapter.items.a> list) {
        ArrayList<p> arrayList = new ArrayList<>();
        for (com.mikepenz.fastadapter.items.a aVar : list) {
            if (aVar instanceof r) {
                arrayList.add(((r) aVar).f55145a);
            }
        }
        return arrayList;
    }

    private ArrayList<n> b0() {
        ArrayList<n> arrayList = new ArrayList<>();
        arrayList.add(new n(PageAdjustmentEnum.SHARE, com.lufick.globalappsmodule.theme.b.f30222f));
        arrayList.add(new n(PageAdjustmentEnum.ADD_PAGE, com.lufick.globalappsmodule.theme.b.f30222f));
        arrayList.add(new n(PageAdjustmentEnum.DELETE, com.lufick.globalappsmodule.theme.b.f30222f));
        arrayList.add(new n(PageAdjustmentEnum.SAVE, com.lufick.globalappsmodule.theme.b.f30219c));
        return arrayList;
    }

    private void c0(n nVar) {
        ArrayList b10 = this.f12649j.b(r.class, this.f12645f);
        ArrayList<p> arrayList = new ArrayList<>();
        Iterator it2 = b10.iterator();
        while (it2.hasNext()) {
            arrayList.add(((r) it2.next()).f55145a);
        }
        int i10 = c.f12657a[((PageAdjustmentEnum) nVar.f55136a).ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        Intent intent = new Intent(this.f12644e, ImageActivity.class);
                        intent.putExtra("folderDataModalKey", this.f12640a);
                        startActivity(intent);
                        finish();
                        return;
                    }
                    return;
                } else if (b10.size() == 0) {
                    Toast.makeText(this.f12644e, q3.e(R.string.please_select_any_image), 0).show();
                    return;
                } else {
                    y0(arrayList);
                    return;
                }
            }
            z0();
        } else if (arrayList.size() > 0) {
            com.cv.lufick.pdfpreviewcompress.helper.b.a(new y(this.f12644e).i(arrayList).l(PDFOperation.SHARE));
        } else {
            com.cv.lufick.pdfpreviewcompress.helper.b.a(new y(this.f12644e).i(q.f(this.f12644e, this.f12640a)).l(PDFOperation.SHARE));
        }
    }

    private void e0() {
        this.f12644e = this;
        this.f12641b = (Toolbar) findViewById(R.id.toolbar);
        this.f12642c = (RecyclerView) findViewById(R.id.recycler_view);
        this.f12643d = (RecyclerView) findViewById(R.id.option_list);
    }

    private void f0(ArrayList<Uri> arrayList) {
        Iterator<Uri> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            long L0 = w4.L0();
            j.b(it2.next(), this.f12640a.A(), L0);
            j.i(CaptureTypeMenuEnum.ID.name(), this.f12640a.A(), L0, 1);
        }
        s0();
    }

    private void g0() {
        this.f12645f.n0(new b());
    }

    private void h0() {
        this.f12645f.n0(new a());
    }

    public static /* synthetic */ Object i0(ArrayList arrayList) {
        m0.d(arrayList);
        return null;
    }

    public /* synthetic */ Object j0(k3 k3Var, e eVar) {
        if (k3Var != null) {
            k3Var.e();
        }
        if (!eVar.m()) {
            this.f12650k.n();
        } else {
            s0();
            Toast.makeText(this.f12644e, o6.a.h(eVar.i()), 0).show();
        }
        Y();
        return null;
    }

    public /* synthetic */ boolean k0(View view, sg.c cVar, com.mikepenz.fastadapter.items.a aVar, int i10) {
        Y();
        k.n(this.f12642c, this.f12647h, i10);
        return false;
    }

    public /* synthetic */ boolean l0(View view, sg.c cVar, com.mikepenz.fastadapter.items.a aVar, int i10) {
        if (aVar instanceof n) {
            c0((n) aVar);
            return true;
        }
        return true;
    }

    public /* synthetic */ void lambda$setToolbar$0(View view) {
        finish();
    }

    public /* synthetic */ void m0(ArrayList arrayList, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        X(arrayList);
    }

    public /* synthetic */ boolean o0(MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
        if (i10 == 0) {
            W();
        } else if (i10 == 1) {
            i5.c.a(this.f12644e);
        }
        return true;
    }

    private void q0() {
        this.f12645f.r0(new w5.k(this));
    }

    private void setToolbar() {
        this.f12641b.setTitle("");
        setSupportActionBar(this.f12641b);
        getSupportActionBar().s(true);
        x0();
        this.f12641b.setNavigationOnClickListener(new w5.l(this));
    }

    public void u0(com.mikepenz.fastadapter.items.a aVar, int i10) {
        try {
            if (aVar instanceof r) {
                if (aVar.isSelected()) {
                    this.f12645f.w(i10);
                } else {
                    this.f12645f.i0(i10);
                }
                A0();
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void v0() {
        tg.a aVar = new tg.a();
        sg.b l02 = sg.b.l0(aVar);
        aVar.r(b0());
        this.f12643d.setAdapter(l02);
        this.f12643d.setLayoutManager(new LinearLayoutManager(com.cv.lufick.common.helper.c.d(), 0, false));
        l02.p0(false);
        l02.z0(false);
        l02.m0(false);
        l02.q0(new w5.j(this));
    }

    private void w0() {
        ug.a<com.mikepenz.fastadapter.items.a> aVar = new ug.a<>();
        this.f12645f = aVar;
        aVar.y0(true);
        this.f12645f.C0(Z());
        this.f12642c.setAdapter(this.f12645f);
        this.f12645f.z0(true);
        this.f12645f.p0(true);
        this.f12648i = new ah.a(this.f12645f, R.menu.page_adjustment_menu, new d());
        Activity activity = this.f12644e;
        this.f12642c.setLayoutManager(new GridLayoutManager(activity, h6.a.c(activity)));
        d0();
        this.f12649j = new n3();
        yg.a aVar2 = (yg.a) this.f12645f.A(yg.a.class);
        this.f12650k = aVar2;
        aVar2.J(this.f12649j);
        g0();
        h0();
        q0();
    }

    private void x0() {
        String D;
        Toolbar toolbar;
        try {
            q qVar = this.f12640a;
            if (qVar != null && (D = qVar.D()) != null && (toolbar = this.f12641b) != null) {
                toolbar.setTitle(D + "");
                this.f12641b.setSubtitle(q3.e(R.string.pdf_page_adjustment));
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void y0(ArrayList<p> arrayList) {
        new bb.b(this.f12644e).i(q3.e(R.string.delete_confirm)).p(R.string.yes, new m(this, arrayList)).k(R.string.f11023no, new w5.n()).d(false).w();
    }

    private void z0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(PageImportEnum.CAMERA.getTitle());
        arrayList.add(PageImportEnum.GALLERY.getTitle());
        new MaterialDialog.e(this.f12644e).f(false).y(arrayList).C(0, new o(this)).L(R.string.select).E(R.string.close).I(new w5.p()).P();
    }

    public void A0() {
        this.f12650k.I(true);
        androidx.appcompat.view.b g10 = this.f12648i.g(this);
        this.f12651l = g10;
        if (g10 != null) {
            this.f12651l.r(getString(R.string.selected_count) + TokenAuthenticationScheme.SCHEME_DELIMITER + this.f12650k.v().size());
            this.f12651l.o("");
        }
    }

    public void Y() {
        this.f12650k.o();
        androidx.appcompat.view.b bVar = this.f12651l;
        if (bVar != null) {
            bVar.c();
            this.f12651l = null;
        }
    }

    public void d0() {
        bh.c cVar = new bh.c(15, this);
        this.f12646g = cVar;
        l lVar = new l(cVar);
        this.f12647h = lVar;
        lVar.g(this.f12642c);
        this.f12646g.E(false);
    }

    @Override // bh.b
    public void j(int i10, int i11) {
        ArrayList<p> a02 = a0(this.f12645f.I0());
        CVDatabaseHandler.c2().j3(a02);
        CVDatabaseHandler.c2().R0(a02.get(0).z(), "manual_sorting");
        this.f12645f.T();
    }

    @Override // bh.b
    public boolean l(int i10, int i11) {
        if (w4.h1(this.f12645f.getItemCount(), i10) || w4.h1(this.f12645f.getItemCount(), i11) || !(this.f12645f.G0(i10) instanceof r) || !(this.f12645f.G0(i11) instanceof r)) {
            return false;
        }
        ch.a.a(this.f12645f.K0(), i10, i11);
        if (this.f12648i.i() != null) {
            this.f12648i.i().c();
            return true;
        }
        return true;
    }

    @Override // androidx.fragment.app.j, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i11 == -1) {
            try {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 == 3) {
                            f0(intent.getExtras().getParcelableArrayList("obj"));
                        }
                    } else if (this.f12652m != null) {
                        long L0 = w4.L0();
                        j.b(this.f12652m, this.f12640a.A(), L0);
                        j.i(CaptureTypeMenuEnum.DOCUMENT.name(), this.f12640a.A(), L0, 1);
                        s0();
                    }
                } else if (w4.d1()) {
                    f0(ha.e(intent));
                } else {
                    f0(NewGalleryActivity.f14978y.a(intent));
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_page_adjust_ment);
        if (bundle != null) {
            this.f12654o = bundle.getLong("PDF_PAGE_ADJUSTMENT_FOLDER_ID");
        } else {
            this.f12654o = getIntent().getLongExtra("PDF_FOLDER_ID", 0L);
        }
        q S1 = CVDatabaseHandler.c2().S1(this.f12654o);
        this.f12640a = S1;
        if (S1 == null) {
            finish();
        }
        e0();
        setToolbar();
        w0();
        v0();
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(y0 y0Var) {
        to.c.d().u(y0Var);
        s0();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putLong("PDF_PAGE_ADJUSTMENT_FOLDER_ID", this.f12640a.A());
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

    public void r0() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        File A = w4.A(this.f12644e);
        Activity activity = this.f12644e;
        Uri f10 = FileProvider.f(activity, this.f12644e.getPackageName() + ".provider", A);
        this.f12652m = f10;
        w4.M(this.f12644e, intent, f10);
        intent.putExtra("output", this.f12652m);
        startActivityForResult(intent, 2);
    }

    public void s0() {
        Parcelable m02 = r0.m0(this.f12642c);
        this.f12645f.E0();
        this.f12645f.C0(Z());
        r0.y1(this.f12642c, m02);
        x0();
    }

    public void t0() {
        if (this.f12651l != null && this.f12650k.v().size() != 0) {
            this.f12650k.C(true);
            this.f12648i.i().r(getString(R.string.selected_count) + TokenAuthenticationScheme.SCHEME_DELIMITER + this.f12650k.v().size());
        }
    }
}

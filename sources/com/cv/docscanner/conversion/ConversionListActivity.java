package com.cv.docscanner.conversion;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.conversion.a;
import com.cv.docscanner.model.SuccessInfoModel;
import com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity;
import com.cv.lufick.common.app_enums.BSMenu;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.i4;
import com.cv.lufick.common.helper.o4;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.common.misc.r0;
import com.cv.lufick.common.model.b0;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import g5.j8;
import j6.j;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import y4.d;
import y4.e;
import y4.f;
import y4.g;
/* loaded from: classes2.dex */
public class ConversionListActivity extends com.cv.lufick.common.activity.b {

    /* renamed from: a */
    RecyclerView f12026a;

    /* renamed from: b */
    Activity f12027b;

    /* renamed from: c */
    LinearLayout f12028c;

    /* renamed from: d */
    ug.a<com.cv.docscanner.conversion.a> f12029d;

    /* renamed from: e */
    Toolbar f12030e;

    /* renamed from: f */
    public j8 f12031f;

    /* loaded from: classes2.dex */
    public class a extends xg.a<com.cv.docscanner.conversion.a> {
        a() {
            ConversionListActivity.this = r1;
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof a.C0272a) {
                return ((a.C0272a) e0Var).f12067c;
            }
            return null;
        }

        @Override // xg.a
        /* renamed from: d */
        public void c(View view, int i10, sg.b<com.cv.docscanner.conversion.a> bVar, com.cv.docscanner.conversion.a aVar) {
            if (aVar != null) {
                ConversionListActivity.this.i0(aVar, i10);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements MaterialDialog.k {
        b() {
            ConversionListActivity.this = r1;
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            materialDialog.dismiss();
        }
    }

    /* loaded from: classes2.dex */
    public class c implements MaterialDialog.k {

        /* renamed from: a */
        final /* synthetic */ com.cv.docscanner.conversion.a f12034a;

        /* renamed from: b */
        final /* synthetic */ int f12035b;

        c(com.cv.docscanner.conversion.a aVar, int i10) {
            ConversionListActivity.this = r1;
            this.f12034a = aVar;
            this.f12035b = i10;
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            materialDialog.dismiss();
            try {
                File file = new File(this.f12034a.f12064a);
                if (file.exists()) {
                    file.delete();
                }
                ConversionListActivity.this.f12029d.M0(this.f12035b);
                ConversionListActivity.this.f12029d.T();
                ConversionListActivity.this.g0();
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    private void U(BSMenu bSMenu, int i10, com.cv.docscanner.conversion.a aVar) {
        File file = new File(aVar.f12064a);
        SuccessInfoModel successInfoModel = new SuccessInfoModel(q3.e(R.string.shared_successfully));
        successInfoModel.setFileName(file.getName());
        successInfoModel.setThumbFile(file.getAbsolutePath());
        if (bSMenu == BSMenu.DELETE) {
            j0(aVar, i10);
        } else if (bSMenu == BSMenu.SHARE) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(file);
            o4.n(arrayList, this.f12027b, successInfoModel);
        } else if (bSMenu == BSMenu.SAVE) {
            ArrayList<File> arrayList2 = new ArrayList<>();
            arrayList2.add(file);
            e0(arrayList2);
        } else if (bSMenu == BSMenu.EMAIL) {
            i4 i4Var = new i4();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(file);
            i4Var.j(this.f12027b, new f(this, arrayList3, successInfoModel));
        }
    }

    public static ArrayList<File> V(Activity activity) {
        ArrayList<File> arrayList = new ArrayList<>();
        try {
            File[] listFiles = x3.n(activity).listFiles();
            if (listFiles != null) {
                Arrays.sort(listFiles, new e());
            }
            if (listFiles != null && listFiles.length > 0) {
                arrayList.addAll(Arrays.asList(listFiles));
            }
        } catch (Exception e10) {
            o6.a.h(e10);
            Toast.makeText(activity, e10.getMessage(), 0).show();
        }
        return arrayList;
    }

    private void X() {
        this.f12027b = this;
        this.f12030e = (Toolbar) findViewById(R.id.toolbar);
        this.f12028c = (LinearLayout) findViewById(R.id.not_found_layout);
        this.f12026a = (RecyclerView) findViewById(R.id.recycler_view);
        this.f12029d = new ug.a<>();
        this.f12031f = new j8(this);
    }

    public /* synthetic */ void Y(ArrayList arrayList, SuccessInfoModel successInfoModel, String[] strArr) {
        o4.h(this.f12027b, arrayList, strArr, successInfoModel);
    }

    public static /* synthetic */ int Z(File file, File file2) {
        return Long.compare(file2.lastModified(), file.lastModified());
    }

    public /* synthetic */ void a0(ArrayList arrayList, b0 b0Var) {
        try {
            c1.a f10 = c1.a.f(this.f12027b, b0Var.f13790a);
            if (f10.c()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    j8.c((File) it2.next(), f10, this.f12027b, false);
                }
                if (f10.c()) {
                    Toast.makeText(this.f12027b, (int) R.string.saved_successfully, 0).show();
                    return;
                }
                return;
            }
            throw DSException.f(b0Var.f13790a.toString(), false);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public /* synthetic */ boolean b0(View view, sg.c cVar, com.cv.docscanner.conversion.a aVar, int i10) {
        if (aVar != null) {
            File file = new File(aVar.f12064a);
            if (w4.s(file.getName(), ".pdf")) {
                ArrayList<File> arrayList = new ArrayList<>();
                arrayList.add(file);
                com.cv.lufick.common.model.a aVar2 = new com.cv.lufick.common.model.a();
                aVar2.f(arrayList);
                Intent intent = new Intent(this.f12027b, AdvancePDFActivity.class);
                intent.putExtra("PDF_TOOL_LIST_DATA", aVar2);
                startActivity(intent);
                return false;
            }
            o4.j(file.getAbsolutePath(), this.f12027b);
            return false;
        }
        return false;
    }

    public /* synthetic */ void c0(View view) {
        finish();
    }

    public /* synthetic */ void d0(int i10, com.cv.docscanner.conversion.a aVar, l6.c cVar) {
        U(cVar.f48275a, i10, aVar);
    }

    private void f0() {
        g0();
        this.f12026a.setAdapter(this.f12029d);
        this.f12026a.setLayoutManager(new LinearLayoutManager(this.f12027b));
        this.f12029d.C0(W());
        this.f12029d.y0(true);
        this.f12029d.z0(true);
        this.f12029d.q0(new y4.b(this));
        this.f12029d.n0(new a());
    }

    public void g0() {
        if (V(this.f12027b).size() == 0) {
            this.f12026a.setVisibility(8);
            this.f12028c.setVisibility(0);
        } else {
            this.f12028c.setVisibility(8);
            this.f12026a.setVisibility(0);
        }
        to.c.d().p(new r0());
    }

    private void h0() {
        try {
            this.f12030e.setTitle(q3.e(R.string.conversion_list));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void i0(com.cv.docscanner.conversion.a aVar, int i10) {
        j jVar = new j(this.f12027b, aVar.f12065b);
        jVar.f47003a = true;
        jVar.H(null, a.C0272a.d(aVar.f12065b));
        jVar.j(BSMenu.DELETE, m6.e.l(CommunityMaterial.Icon.cmd_delete).k(q3.b(R.color.red_900)), true);
        jVar.j(BSMenu.SHARE, m6.e.l(CommunityMaterial.Icon3.cmd_share_variant).k(q3.b(R.color.blue_900)), true);
        jVar.j(BSMenu.SAVE, m6.e.l(CommunityMaterial.Icon.cmd_content_save).k(q3.b(R.color.teal_500)), true);
        jVar.j(BSMenu.EMAIL, m6.e.l(CommunityMaterial.Icon.cmd_email).k(q3.b(R.color.yellow_900)), true);
        jVar.E(new d(this, i10, aVar));
        jVar.s().show();
    }

    private void j0(com.cv.docscanner.conversion.a aVar, int i10) {
        new MaterialDialog.e(this.f12027b).S(R.string.delete).k(R.string.delete_confirm).f(false).c(false).M(q3.e(R.string.f11025ok)).K(new c(aVar, i10)).F(q3.e(R.string.close)).I(new b()).P();
    }

    private void setToolbar() {
        this.f12030e.setTitle("");
        setSupportActionBar(this.f12030e);
        if (getSupportActionBar() != null) {
            getSupportActionBar().s(true);
            h0();
            this.f12030e.setNavigationOnClickListener(new y4.c(this));
        }
    }

    public ArrayList<com.cv.docscanner.conversion.a> W() {
        ArrayList<com.cv.docscanner.conversion.a> arrayList = new ArrayList<>();
        try {
            Iterator<File> it2 = V(this.f12027b).iterator();
            while (it2.hasNext()) {
                File next = it2.next();
                arrayList.add(new com.cv.docscanner.conversion.a(next.getPath(), next.getName()));
            }
        } catch (Exception e10) {
            o6.a.h(e10);
            Toast.makeText(this.f12027b, e10.getMessage(), 0).show();
        }
        return arrayList;
    }

    public void e0(ArrayList<File> arrayList) {
        this.f12031f.q(new g(this, arrayList));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.j, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (this.f12031f.k(i10)) {
            this.f12031f.j(i10, intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_conversion_list);
        X();
        setToolbar();
        f0();
    }
}

package com.cv.docscanner.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.DocumentSubTypeEnum;
import com.cv.docscanner.R;
import com.cv.docscanner.model.SaveToCloudModal;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.DocumentCategoryEnum;
import com.cv.lufick.common.enums.UploadFormatEnum;
import com.cv.lufick.common.helper.d0;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.k3;
import com.cv.lufick.common.helper.t2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x0;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.common.misc.SType;
import com.cv.lufick.common.misc.a0;
import com.cv.lufick.common.model.i;
import com.cv.lufick.common.model.q;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import m2.e;
import org.greenrobot.eventbus.ThreadMode;
import r4.g1;
import r4.h1;
import r4.i1;
import r4.j1;
import to.l;
/* loaded from: classes.dex */
public class ManualSaveToCloudActivity extends com.cv.lufick.common.activity.b {

    /* renamed from: a */
    Toolbar f11210a;

    /* renamed from: b */
    RecyclerView f11211b;

    /* renamed from: c */
    IconicsImageView f11212c;

    /* renamed from: d */
    ArrayList<q> f11213d;

    /* renamed from: e */
    ArrayList<File> f11214e;

    /* renamed from: f */
    Activity f11215f;

    /* renamed from: g */
    sg.b f11216g;

    /* renamed from: h */
    tg.a f11217h;

    /* loaded from: classes.dex */
    public class a extends xg.a<com.mikepenz.fastadapter.items.a> {
        a() {
            ManualSaveToCloudActivity.this = r1;
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof SaveToCloudModal.ViewHolder) {
                return ((SaveToCloudModal.ViewHolder) e0Var).uploadBtn;
            }
            return null;
        }

        @Override // xg.a
        /* renamed from: d */
        public void c(View view, int i10, sg.b<com.mikepenz.fastadapter.items.a> bVar, com.mikepenz.fastadapter.items.a aVar) {
            if (!w4.V0()) {
                x0.o(ManualSaveToCloudActivity.this, null);
                return;
            }
            i iVar = ((SaveToCloudModal) aVar).cloudStorage;
            ManualSaveToCloudActivity manualSaveToCloudActivity = ManualSaveToCloudActivity.this;
            if (manualSaveToCloudActivity.f11213d != null) {
                manualSaveToCloudActivity.d0(iVar.e());
            } else {
                manualSaveToCloudActivity.e0(iVar.e());
            }
        }
    }

    private ArrayList<SaveToCloudModal> T() {
        ArrayList<SaveToCloudModal> arrayList = new ArrayList<>();
        for (i iVar : CVDatabaseHandler.c2().a1()) {
            if (iVar.j() == SType.GOOGLE_DRIVE) {
                arrayList.add(new SaveToCloudModal(this, iVar, iVar.j(), R.drawable.drive));
            } else if (iVar.j() == SType.DROP_BOX) {
                arrayList.add(new SaveToCloudModal(this, iVar, iVar.j(), R.drawable.dropbox));
            } else if (iVar.j() == SType.ONE_DRIVE) {
                arrayList.add(new SaveToCloudModal(this, iVar, iVar.j(), R.drawable.ic_onedrive_circle));
            } else if (iVar.j() == SType.BOX_DRIVE) {
                arrayList.add(new SaveToCloudModal(this, iVar, iVar.j(), R.drawable.ic_box_circle));
            }
        }
        SType sType = SType.GOOGLE_DRIVE;
        if (!S(arrayList, sType)) {
            arrayList.add(new SaveToCloudModal(this, null, sType, R.drawable.drive));
        }
        SType sType2 = SType.DROP_BOX;
        if (!S(arrayList, sType2)) {
            arrayList.add(new SaveToCloudModal(this, null, sType2, R.drawable.dropbox));
        }
        SType sType3 = SType.ONE_DRIVE;
        if (!S(arrayList, sType3)) {
            arrayList.add(new SaveToCloudModal(this, null, sType3, R.drawable.ic_onedrive_circle));
        }
        SType sType4 = SType.BOX_DRIVE;
        if (!S(arrayList, sType4)) {
            arrayList.add(new SaveToCloudModal(this, null, sType4, R.drawable.ic_box_circle));
        }
        return arrayList;
    }

    public /* synthetic */ void U(View view) {
        finish();
    }

    public /* synthetic */ void V(String str, UploadFormatEnum uploadFormatEnum) {
        Iterator<q> it2 = this.f11213d.iterator();
        while (it2.hasNext()) {
            t2.e(str, null, it2.next().A(), uploadFormatEnum);
        }
        b0();
    }

    public /* synthetic */ Object W(String str) {
        Iterator<File> it2 = this.f11214e.iterator();
        while (it2.hasNext()) {
            File next = it2.next();
            if (next.exists()) {
                File file = new File(x3.t(), String.valueOf(w4.L0()));
                if (!file.exists()) {
                    file.mkdir();
                }
                File file2 = new File(file, next.getName());
                w4.u(next, file2);
                t2.e(str, file2.getPath(), 0L, UploadFormatEnum.FILE);
            }
        }
        return null;
    }

    public /* synthetic */ Object X(k3 k3Var, e eVar) {
        if (k3Var != null) {
            k3Var.e();
        }
        b0();
        if (eVar.i() != null) {
            Toast.makeText(this.f11215f, o6.a.h(eVar.i()), 0).show();
            return null;
        }
        return null;
    }

    private void Y() {
        Toolbar toolbar;
        try {
            ArrayList<q> arrayList = this.f11213d;
            if (arrayList != null && arrayList.size() == 1) {
                String D = this.f11213d.get(0).D();
                if (D != null && (toolbar = this.f11210a) != null) {
                    toolbar.setTitle(D + "");
                }
            } else {
                this.f11210a.setTitle(R.string.cloud_upload);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void Z() {
        this.f11212c.setIcon(k2.q(CommunityMaterial.Icon.cmd_cloud_upload).k(com.lufick.globalappsmodule.theme.b.f30219c).L(50));
    }

    private void a0() {
        this.f11217h.r(T());
        this.f11211b.setAdapter(this.f11216g);
        this.f11211b.setLayoutManager(new LinearLayoutManager(com.cv.lufick.common.helper.c.d(), 1, false));
        this.f11216g.n0(new a());
    }

    private void b0() {
        d0.e();
        Intent intent = new Intent(this.f11215f, ManualUploadHistoryActivity.class);
        intent.putExtra("SHOW_INFO_DIALOG", true);
        startActivity(intent);
        finish();
    }

    private void c0() {
        this.f11210a.setTitle("");
        setSupportActionBar(this.f11210a);
        getSupportActionBar().s(true);
        Y();
        this.f11210a.setNavigationOnClickListener(new j1(this));
    }

    public void d0(String str) {
        boolean z10;
        DocumentSubTypeEnum n10;
        String name;
        Iterator<q> it2 = this.f11213d.iterator();
        while (true) {
            if (it2.hasNext()) {
                if (it2.next().m() == DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY) {
                    z10 = false;
                    break;
                }
            } else {
                z10 = true;
                break;
            }
        }
        if (z10) {
            t2.f(this.f11215f, 0, new i1(this, str));
            return;
        }
        Iterator<q> it3 = this.f11213d.iterator();
        while (it3.hasNext()) {
            q next = it3.next();
            if (next.m() == DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY) {
                File h10 = next.h(this);
                if (h10 != null) {
                    try {
                        if (h10.exists()) {
                            if (next.n() != null) {
                                name = next.D() + "." + n10.extension;
                            } else {
                                name = h10.getName();
                            }
                            File file = new File(x3.t(), String.valueOf(w4.L0()));
                            if (!file.exists()) {
                                file.mkdir();
                            }
                            File file2 = new File(file, name);
                            w4.u(h10, file2);
                            if (file2.exists()) {
                                t2.e(str, file2.getPath(), next.A(), UploadFormatEnum.FILE);
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            } else {
                t2.e(str, null, next.A(), UploadFormatEnum.JPG);
            }
        }
        b0();
    }

    public void e0(String str) {
        e.d(new g1(this, str)).g(new h1(this, new k3(this.f11215f).j()), e.f48664k);
    }

    private void init() {
        this.f11215f = this;
        this.f11210a = (Toolbar) findViewById(R.id.toolbar);
        this.f11211b = (RecyclerView) findViewById(R.id.recycler_view);
        this.f11212c = (IconicsImageView) findViewById(R.id.upload_icon);
        tg.a aVar = new tg.a();
        this.f11217h = aVar;
        this.f11216g = sg.b.l0(aVar);
    }

    public boolean S(ArrayList<SaveToCloudModal> arrayList, SType sType) {
        Iterator<SaveToCloudModal> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (it2.next().cloudName == sType) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        ArrayList<File> arrayList;
        super.onCreate(bundle);
        setContentView(R.layout.activity_save_to_cloud);
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("CLOUD_UPLOAD_FILE_PATH_LIST");
        long[] longArrayExtra = getIntent().getLongArrayExtra("CLOUD_UPLOAD_FOLDER_DATA_MODAL_Ids");
        if (longArrayExtra != null && longArrayExtra.length > 0) {
            this.f11213d = new ArrayList<>();
            for (long j10 : longArrayExtra) {
                this.f11213d.add(CVDatabaseHandler.c2().S1(j10));
            }
        }
        if (stringArrayListExtra != null) {
            this.f11214e = new ArrayList<>();
            Iterator<String> it2 = stringArrayListExtra.iterator();
            while (it2.hasNext()) {
                File file = new File(it2.next());
                if (file.exists()) {
                    this.f11214e.add(file);
                }
            }
        }
        ArrayList<q> arrayList2 = this.f11213d;
        if ((arrayList2 == null || arrayList2.size() == 0) && ((arrayList = this.f11214e) == null || arrayList.size() == 0)) {
            finish();
        }
        init();
        c0();
        a0();
        Z();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        ih.b.a(getMenuInflater(), this, R.menu.cloud_history_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(a0 a0Var) {
        to.c.d().u(a0Var);
        if (this.f11217h.l().size() > 0) {
            this.f11217h.clear();
            this.f11217h.r(T());
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.view_history_menu) {
            Intent intent = new Intent(this.f11215f, ManualUploadHistoryActivity.class);
            intent.putExtra("SHOW_INFO_DIALOG", true);
            startActivity(intent);
            finish();
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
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
}

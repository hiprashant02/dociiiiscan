package com.cv.docscanner.activity;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.d;
import androidx.appcompat.widget.Toolbar;
import androidx.preference.Preference;
import androidx.preference.h;
import com.cv.docscanner.R;
import com.cv.docscanner.model.SAFImportModel;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.model.b0;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import d6.v;
import g5.h3;
import g5.j8;
import r4.l0;
import r4.m0;
import r4.n0;
import r4.o0;
import r4.p0;
import r4.q0;
import r4.r0;
import r4.s0;
import r4.t0;
/* loaded from: classes.dex */
public class ImportExportSettings extends com.cv.lufick.common.activity.b {

    /* renamed from: c */
    public static j8 f11204c;

    /* renamed from: a */
    Context f11205a;

    /* renamed from: b */
    Toolbar f11206b;

    /* loaded from: classes.dex */
    public static class a extends h {
        public /* synthetic */ boolean T(Preference preference) {
            v.W((ImportExportSettings) getActivity(), true);
            return false;
        }

        public /* synthetic */ boolean U(Preference preference) {
            v.W((ImportExportSettings) getActivity(), false);
            return false;
        }

        public /* synthetic */ void V() {
            v.T(getActivity());
        }

        public /* synthetic */ boolean W(Preference preference) {
            if (j8.m()) {
                h3.g((d) getActivity()).f(new q0(this));
                return false;
            }
            b0(getActivity());
            return false;
        }

        public /* synthetic */ boolean X(Preference preference) {
            v.X((ImportExportSettings) getActivity());
            return true;
        }

        public static /* synthetic */ void Y(Activity activity, b0 b0Var) {
            SAFImportModel sAFImportModel = new SAFImportModel();
            sAFImportModel.activity = activity;
            sAFImportModel.pickerData = b0Var;
            v.x(activity, sAFImportModel);
        }

        public static /* synthetic */ void Z(Activity activity, DialogInterface dialogInterface, int i10) {
            ImportExportSettings.f11204c.q(new t0(activity));
        }

        private void b0(Activity activity) {
            new bb.b(activity).i(q3.e(R.string.search_and_select_camscanner_folder_in_your_internal_storage_to_import_files_from_camscanner)).p(R.string.f11025ok, new r0(activity)).k(R.string.close, new s0()).d(false).w();
        }

        @Override // androidx.preference.h
        public void y(Bundle bundle, String str) {
            q(R.xml.import_export_preferences);
            Preference i10 = i("backup_data");
            i10.q0(k2.p(CommunityMaterial.Icon.cmd_export));
            i10.v0(new m0(this));
            Preference i11 = i("restore_data");
            i11.q0(k2.p(CommunityMaterial.Icon2.cmd_import));
            i11.v0(new n0(this));
            Preference i12 = i("import_other_app");
            i12.q0(k2.p(CommunityMaterial.Icon.cmd_cellphone_arrow_down));
            i12.v0(new o0(this));
            Preference i13 = i("export_pdf_files");
            i13.q0(k2.p(CommunityMaterial.Icon2.cmd_file_export));
            i13.z0(q3.e(R.string.save_documents_to_internal_storage));
            i13.v0(new p0(this));
        }
    }

    private void O() {
        androidx.appcompat.app.a supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.s(true);
        }
    }

    public /* synthetic */ void lambda$onCreate$0(View view) {
        finish();
    }

    public void N(String str) {
        Toolbar toolbar = this.f11206b;
        if (toolbar == null) {
            return;
        }
        toolbar.setTitle(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.j, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (f11204c.k(i10) && i11 == -1) {
            f11204c.j(i10, intent);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_import_and_export);
        getSupportFragmentManager().q().s(R.id.content_import_and_export, new a()).i();
        O();
        this.f11205a = this;
        this.f11206b = (Toolbar) findViewById(R.id.toolbar);
        N("");
        setSupportActionBar(this.f11206b);
        N(q3.e(R.string.document_import_and_export));
        getSupportActionBar().s(true);
        this.f11206b.setNavigationOnClickListener(new l0(this));
        initGlobal(r6.b.f51797p);
        f11204c = new j8(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.cv.lufick.common.activity.b, androidx.fragment.app.j, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
    }
}

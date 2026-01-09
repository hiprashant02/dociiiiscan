package d6;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.Toast;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.ImportExportSettings;
import com.cv.docscanner.model.SAFImportModel;
import com.cv.docscanner.model.SuccessInfoModel;
import com.cv.lufick.cloudsystem.sync.CONFLICT_MODE;
import com.cv.lufick.cloudsystem.sync.b0;
import com.cv.lufick.cloudsystem.sync.c0;
import com.cv.lufick.common.helper.c4;
import com.cv.lufick.common.helper.k3;
import com.cv.lufick.common.helper.o4;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.r0;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.Callable;
/* compiled from: ExportImportUIHelper.java */
/* loaded from: classes2.dex */
public class v {

    /* compiled from: ExportImportUIHelper.java */
    /* loaded from: classes2.dex */
    public class a implements Callable<w> {

        /* renamed from: a */
        final /* synthetic */ SAFImportModel f41350a;

        /* renamed from: b */
        final /* synthetic */ Activity f41351b;

        a(SAFImportModel sAFImportModel, Activity activity) {
            this.f41350a = sAFImportModel;
            this.f41351b = activity;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public w call() {
            try {
                if (this.f41350a != null) {
                    return new b0(null).h(this.f41350a);
                }
                d6.a aVar = new d6.a();
                return b0.g(this.f41351b, aVar.b(), aVar.c(), aVar.a());
            } catch (Exception e10) {
                throw e10;
            } catch (Throwable th2) {
                throw o6.a.l(th2);
            }
        }
    }

    public static /* synthetic */ w B(SAFImportModel sAFImportModel, CONFLICT_MODE conflict_mode) {
        try {
            return new b0(null).o(sAFImportModel, conflict_mode);
        } catch (Exception e10) {
            throw e10;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    public static /* synthetic */ Object C(k3 k3Var, Activity activity, m2.e eVar) {
        k3Var.e();
        to.c.d().p(new r0());
        if (eVar.m()) {
            w4.z1(activity, o6.a.h(eVar.i()));
            return null;
        }
        w wVar = (w) eVar.j();
        if (wVar != null) {
            if (wVar.f41352a > 0) {
                wVar.f41355d.setHeaderTitle(q3.e(R.string.imported_successfully));
                wVar.f41355d.setThumbType(SuccessInfoModel.THUMB_TYPE.IMPORT);
                o4.l(activity, wVar.f41355d);
                return null;
            }
            w4.z1(activity, "There is nothing to import in selected zip file.");
            return null;
        }
        return null;
    }

    public static /* synthetic */ boolean D(SAFImportModel sAFImportModel, Activity activity, MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
        CONFLICT_MODE conflict_mode;
        if (i10 == 0) {
            conflict_mode = CONFLICT_MODE.KEEP_LOCAL;
        } else {
            conflict_mode = CONFLICT_MODE.KEEP_REMOTE;
        }
        w(sAFImportModel, activity, conflict_mode);
        return true;
    }

    public static /* synthetic */ Object E(k3 k3Var, Activity activity, m2.e eVar) {
        k3Var.e();
        to.c.d().p(new r0());
        w4.j1("IMPORT_FROM_OTHER_APPS");
        if (eVar.m()) {
            w4.z1(activity, o6.a.h(eVar.i()));
            return null;
        }
        w wVar = (w) eVar.j();
        wVar.f41355d.setHeaderTitle(q3.e(R.string.imported_successfully));
        wVar.f41355d.setThumbType(SuccessInfoModel.THUMB_TYPE.IMPORT);
        o4.l(activity, wVar.f41355d);
        return null;
    }

    public static /* synthetic */ void F(SAFImportModel sAFImportModel, ImportExportSettings importExportSettings, Uri uri) {
        sAFImportModel.isZipFileImport = true;
        sAFImportModel.pickerData = new com.cv.lufick.common.model.b0().b(uri);
        v(sAFImportModel, importExportSettings);
    }

    public static /* synthetic */ void G(SAFImportModel sAFImportModel, ImportExportSettings importExportSettings, com.cv.lufick.common.model.b0 b0Var) {
        sAFImportModel.isZipFileImport = false;
        sAFImportModel.pickerData = b0Var;
        v(sAFImportModel, importExportSettings);
    }

    public static /* synthetic */ boolean H(ImportExportSettings importExportSettings, MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
        SAFImportModel sAFImportModel = new SAFImportModel();
        sAFImportModel.activity = importExportSettings;
        if (i10 == 0) {
            ImportExportSettings.f11204c.r(new g(sAFImportModel, importExportSettings));
            return true;
        }
        ImportExportSettings.f11204c.q(new h(sAFImportModel, importExportSettings));
        return true;
    }

    public static /* synthetic */ void L(ImportExportSettings importExportSettings, boolean z10, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        u(importExportSettings, z10);
    }

    public static /* synthetic */ void M(ImportExportSettings importExportSettings, View view) {
        importExportSettings.startActivity(new Intent(importExportSettings, com.cv.lufick.common.helper.c.f13337n));
    }

    public static /* synthetic */ void O(ImportExportSettings importExportSettings, boolean z10, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        V(importExportSettings, z10);
    }

    public static /* synthetic */ boolean Q(ImportExportSettings importExportSettings, MaterialDialog materialDialog, View view, int i10, CharSequence charSequence) {
        if (i10 == 0) {
            U(importExportSettings, true);
        } else if (i10 == 1) {
            U(importExportSettings, false);
        }
        return true;
    }

    public static /* synthetic */ w R(com.cv.lufick.common.model.b0 b0Var, ImportExportSettings importExportSettings) {
        try {
            return b0.e(b0Var, importExportSettings);
        } catch (Exception e10) {
            throw e10;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    public static /* synthetic */ Object S(k3 k3Var, ImportExportSettings importExportSettings, m2.e eVar) {
        k3Var.e();
        if (eVar.m()) {
            w4.z1(importExportSettings, o6.a.h(eVar.i()));
            return null;
        }
        w wVar = (w) eVar.j();
        wVar.f41355d.setHeaderTitle(q3.e(R.string.export_successfully));
        wVar.f41355d.setThumbType(SuccessInfoModel.THUMB_TYPE.EXPORT);
        o4.l(importExportSettings, wVar.f41355d);
        return null;
    }

    public static void T(Activity activity) {
        File file = new File(new File(c4.v()), "CamScanner");
        if (!file.exists()) {
            Toast.makeText(activity, (int) R.string.no_other_apps_found_to_import, 1).show();
            return;
        }
        new bb.b(activity).u(q3.e(R.string.import_from_camera_scanner_app)).E(new String[]{"Path : " + file.getPath(), q3.e(R.string.only_documents_will_be_imported_warning)}, null).q(q3.e(R.string.continu), new o(activity)).l(q3.e(R.string.cancel), new p()).w();
    }

    public static void U(ImportExportSettings importExportSettings, boolean z10) {
        String e10 = q3.e(R.string.save_all_pdf_msg_des);
        if (w2.h()) {
            e10 = e10 + q3.e(R.string.export_pdf_ocr_slow_warning);
        }
        androidx.appcompat.app.c a10 = new bb.b(importExportSettings).i(e10).p(R.string.continu, new q(importExportSettings, z10)).m(R.string.pdf_settings, null).d(true).a();
        a10.show();
        a10.c(-3).setOnClickListener(new r(importExportSettings));
    }

    public static void V(ImportExportSettings importExportSettings, boolean z10) {
        if (z10) {
            ImportExportSettings.f11204c.f(c0.h(), new s(importExportSettings));
        } else {
            y(importExportSettings);
        }
    }

    public static void W(ImportExportSettings importExportSettings, boolean z10) {
        int i10;
        if (z10) {
            i10 = R.string.export_documents;
        } else {
            i10 = R.string.import_documents;
        }
        new bb.b(importExportSettings).u(q3.e(i10)).h(R.string.selection_location_msg).p(R.string.continu, new b(importExportSettings, z10)).k(R.string.cancel, new m()).d(true).w();
    }

    public static void X(ImportExportSettings importExportSettings) {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(q3.e(R.string.all_document));
            arrayList.add(q3.e(R.string.only_pdf));
            new MaterialDialog.e(importExportSettings).T(q3.e(R.string.select_documents_to_export)).y(arrayList).C(0, new n(importExportSettings)).L(R.string.f11025ok).E(R.string.cancel).P();
        } catch (Exception unused) {
        }
    }

    public static void Y(com.cv.lufick.common.model.b0 b0Var, ImportExportSettings importExportSettings) {
        k3 k3Var = new k3(importExportSettings);
        k3Var.f13499h = true;
        k3Var.j();
        m2.e.d(new d(b0Var, importExportSettings)).g(new e(k3Var, importExportSettings), m2.e.f48664k);
    }

    public static void u(ImportExportSettings importExportSettings, boolean z10) {
        ImportExportSettings.f11204c.q(new f(importExportSettings, z10));
    }

    public static void v(SAFImportModel sAFImportModel, Activity activity) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(q3.e(R.string.restore_keep_local_msg));
        arrayList.add(q3.e(R.string.restore_keep_backup_msg));
        new MaterialDialog.e(activity).T(q3.e(R.string.restore_conflict_msg)).f(false).y(arrayList).C(0, new i(sAFImportModel, activity)).L(R.string.continu).E(R.string.cancel).I(new j()).P();
    }

    public static void w(SAFImportModel sAFImportModel, Activity activity, CONFLICT_MODE conflict_mode) {
        k3 k3Var = new k3(activity);
        k3Var.f13499h = true;
        k3Var.j();
        m2.e.d(new k(sAFImportModel, conflict_mode)).g(new l(k3Var, activity), m2.e.f48664k);
    }

    public static void x(Activity activity, SAFImportModel sAFImportModel) {
        k3 k3Var = new k3(activity);
        k3Var.f13499h = true;
        k3Var.j();
        m2.e.d(new a(sAFImportModel, activity)).g(new t(k3Var, activity), m2.e.f48664k);
    }

    public static void y(ImportExportSettings importExportSettings) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(q3.e(R.string.select_zip_file_to_import));
        arrayList.add(q3.e(R.string.select_backup_folder_deprecated));
        new MaterialDialog.e(importExportSettings).T(q3.e(R.string.select_import_data_type)).f(false).y(arrayList).C(0, new u(importExportSettings)).L(R.string.continu).E(R.string.cancel).I(new c()).P();
    }
}
